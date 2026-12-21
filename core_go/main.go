package main

/*
#include <stdlib.h>
*/
import "C"

import (
	"bytes"
	"context"
	"crypto/sha256"
	"encoding/hex"
	"encoding/json"
	"fmt"
	"io"
	"net"
	"net/http"
	"net/http/httputil"
	"net/url"
	"os"
	"path/filepath"
	"sort"
	"strconv"
	"strings"
	"sync"
	"sync/atomic"
	"time"

	"github.com/metacubex/mihomo/config"
	"github.com/metacubex/mihomo/constant"
	"github.com/metacubex/mihomo/hub/executor"
	"github.com/metacubex/mihomo/hub/route"
	"github.com/metacubex/mihomo/log"
	"github.com/metacubex/mihomo/tunnel"
	logrus "github.com/sirupsen/logrus"
	"go.yaml.in/yaml/v3"
	"golang.org/x/sys/unix"
)

// The core runs inside the application process through Node-API. It exposes
// the controller surface the UI already speaks (`ClashApi`): a small adapter on
// the loopback serves the endpoints mihomo does not implement (`/status`,
// `/listeners`, counters) and forwards everything else to mihomo's own
// controller, which stays on the next port and is not reachable from the app.

type listenerView struct {
	Enabled bool `json:"enabled"`
}

// The UI reads `/listeners` as a map keyed by listener type.
type listenersView struct {
	Listeners map[string]listenerView `json:"listeners"`
}

type statusView struct {
	Type       string  `json:"type"`
	Error      string  `json:"error,omitempty"`
	ProfileID  *string `json:"profileId"`
	HasChanges bool    `json:"hasChanges,omitempty"`
}

// The UI renders direct and proxied traffic separately, so the counters keep
// the same split as the reference core.
type transmitView struct {
	Up         int64 `json:"up"`
	Down       int64 `json:"down"`
	DirectUp   int64 `json:"directUp"`
	DirectDown int64 `json:"directDown"`
	ProxyUp    int64 `json:"proxyUp"`
	ProxyDown  int64 `json:"proxyDown"`
}

type connectionCount struct {
	Now     int64 `json:"now"`
	History int64 `json:"history"`
}

// Bytes mihomo reported for one connection at the last sample.
type connectionSample struct {
	up    int64
	down  int64
	proxy bool
}

type trafficTotals struct {
	directUp   atomic.Int64
	directDown atomic.Int64
	proxyUp    atomic.Int64
	proxyDown  atomic.Int64
}

func (t *trafficTotals) toView() transmitView {
	return transmitView{
		DirectUp:   t.directUp.Load(),
		DirectDown: t.directDown.Load(),
		ProxyUp:    t.proxyUp.Load(),
		ProxyDown:  t.proxyDown.Load(),
	}
}

func (t *trafficTotals) reset() {
	t.directUp.Store(0)
	t.directDown.Store(0)
	t.proxyUp.Store(0)
	t.proxyDown.Store(0)
}

// Bytes moved during one sampling interval, split the same way.
type trafficDelta struct {
	directUp   int64
	directDown int64
	proxyUp    int64
	proxyDown  int64
}

// add records a delta for one direction. Anything that is not the built-in
// DIRECT chain went through a proxy.
func (d *trafficDelta) add(sample connectionSample, up bool, delta int64) {
	switch {
	case up && sample.proxy:
		d.proxyUp += delta
	case up:
		d.directUp += delta
	case sample.proxy:
		d.proxyDown += delta
	default:
		d.directDown += delta
	}
}

type coreState struct {
	mu         sync.Mutex
	running    atomic.Bool
	profileID  string
	secret     string
	apiAddr    string
	ctrlAddr   string
	configPath string
	// The profile as loaded, plus the port and tunnel descriptor needed to
	// rebuild it after a network setting change.
	raw        []byte
	configPort int
	tunFd      int
	// Digest of the profile bytes that were loaded, so a later edit on disk can
	// be reported as "changes waiting to be applied".
	loadedDigest string
	// The mixed port and the DNS socket the overview switched off, kept so
	// switching them back on restores that address instead of a default one.
	offMixedPort int
	offDNSListen string
	adapter      *http.Server
	proxy        http.Handler
	cfg          *config.Config
	now          atomic.Int64
	history      atomic.Int64
	lastErr      atomic.Value
	stopCh       chan struct{}

	// Total bytes moved since the tunnel came up, and the rate computed from
	// the last sampling interval.
	bandwidth   trafficTotals
	rate        trafficTotals
	connections map[string]connectionSample
	seen        map[string]struct{}
}

var state = &coreState{}

func (s *coreState) setError(message string) {
	s.lastErr.Store(message)
}

func (s *coreState) lastError() string {
	value, _ := s.lastErr.Load().(string)
	return value
}

// StartCore loads the profile, brings the tunnel up on the descriptor owned by
// the VPN extension and publishes the control surface on 127.0.0.1:apiPort.
// It returns 0 on success and a positive error code otherwise; the reason is
// available through LastError.
//
// diagnostics enables the verbose kernel log: DEBUG records and the descriptor
// probe, which cost a few DNS and TCP round trips and are only there to explain
// a tunnel that fails to come up.
//
//export ClashStartCore
func ClashStartCore(configPath *C.char, profileID *C.char, apiPort C.int, secret *C.char, tunFd C.int,
	diagnostics C.int) C.int {
	state.mu.Lock()
	defer state.mu.Unlock()

	if state.running.Load() {
		return 0
	}
	state.lastErr.Store("")

	path := C.GoString(configPath)
	profile := C.GoString(profileID)
	token := C.GoString(secret)
	port := int(apiPort)
	fd := int(tunFd)
	verbose := diagnostics != 0

	raw, err := os.ReadFile(path)
	if err != nil {
		state.setError(fmt.Sprintf("cannot read the active profile: %v", err))
		return 1
	}

	merged, err := buildConfig(raw, port+1, token, fd)
	if err != nil {
		state.setError(fmt.Sprintf("cannot prepare the profile: %v", err))
		return 2
	}

	constant.SetHomeDir(filepath.Dir(path))
	// The process has no console: stdout is not read by anyone, so the kernel
	// log is written next to the profile, where it can be pulled off the device.
	openCoreLog(filepath.Dir(path), verbose)
	if verbose {
		probeTunFd(fd)
	}

	cfg, err := config.Parse(merged)
	if err != nil {
		state.setError(fmt.Sprintf("invalid configuration: %v", err))
		return 3
	}

	// The script mode lives in the tunnel package (see ohos/patches/mihomo), and
	// a script that does not compile is a profile error, reported the same way an
	// unparsable profile is.
	if err := tunnel.SetScript(scriptOf(path, profile, raw)); err != nil {
		state.setError(fmt.Sprintf("invalid configuration: %v", err))
		return 5
	}

	// A tunnel that cannot be opened is only visible through the kernel log
	// (ApplyConfig reports nothing), which now goes to core.log next to the
	// profile.
	executor.ApplyConfig(cfg, true)
	route.ReCreateServer(&route.Config{Addr: fmt.Sprintf("127.0.0.1:%d", port+1), Secret: token})

	listener, err := net.Listen("tcp", fmt.Sprintf("127.0.0.1:%d", port))
	if err != nil {
		executor.Shutdown()
		route.ReCreateServer(&route.Config{})
		state.setError(fmt.Sprintf("cannot open the control surface: %v", err))
		return 4
	}

	state.cfg = cfg
	state.profileID = profile
	state.secret = token
	state.configPath = path
	state.raw = raw
	state.configPort = port
	state.tunFd = fd
	state.loadedDigest = digestOf(raw)
	state.apiAddr = listener.Addr().String()
	state.ctrlAddr = fmt.Sprintf("127.0.0.1:%d", port+1)
	state.bandwidth.reset()
	state.rate.reset()
	state.connections = make(map[string]connectionSample)
	state.seen = make(map[string]struct{})
	state.now.Store(0)
	state.history.Store(0)
	state.stopCh = make(chan struct{})
	state.proxy = state.buildProxy()

	state.adapter = &http.Server{Handler: state.buildMux()}
	go func() {
		if serveErr := state.adapter.Serve(listener); serveErr != nil && serveErr != http.ErrServerClosed {
			state.setError(fmt.Sprintf("control surface stopped: %v", serveErr))
		}
	}()

	state.running.Store(true)
	go state.watchConnections()
	return 0
}

// StopCore tears the tunnel and the control surface down.
//
//export ClashStopCore
func ClashStopCore() C.int {
	state.mu.Lock()
	defer state.mu.Unlock()

	if !state.running.Load() {
		return 0
	}
	state.running.Store(false)
	if state.stopCh != nil {
		close(state.stopCh)
		state.stopCh = nil
	}
	if state.adapter != nil {
		_ = state.adapter.Close()
		state.adapter = nil
	}
	route.ReCreateServer(&route.Config{})
	executor.Shutdown()
	// A script belongs to the profile that is going away, and the mode falls back
	// to the parser's default with the next start.
	_ = tunnel.SetScript("")
	state.cfg = nil
	state.raw = nil
	state.configPath = ""
	state.loadedDigest = ""
	return 0
}

// IsCoreRunning reports whether the tunnel was started successfully.
//
//export ClashIsRunning
func ClashIsRunning() C.int {
	if state.running.Load() {
		return 1
	}
	return 0
}

// LastError returns the reason of the last failure. The caller owns the string
// and frees it with free().
//
//export ClashLastError
func ClashLastError() *C.char {
	return C.CString(state.lastError())
}

// openCoreLog points the kernel log at a file next to the profile. Failing to
// open it is not fatal: the tunnel itself is unaffected. The file is always
// created so a start that fails before anything else still leaves a trace;
// verbose adds DEBUG records on top of the default level.
func openCoreLog(directory string, verbose bool) {
	path := filepath.Join(directory, "core.log")
	file, err := os.OpenFile(path, os.O_CREATE|os.O_WRONLY|os.O_TRUNC, 0o644)
	if err != nil {
		return
	}
	// An earlier run may have left the file private.
	_ = os.Chmod(path, 0o644)
	logrus.SetOutput(file)
	if verbose {
		log.SetLevel(log.DEBUG)
		return
	}
	log.SetLevel(log.INFO)
}

// probeTunFd records what the descriptor the system handed over supports, so
// the kernel log says why a tunnel failed on a platform whose vNIC descriptor
// is not a plain character device.
func probeTunFd(fd int) {
	var stat unix.Stat_t
	if err := unix.Fstat(fd, &stat); err != nil {
		logrus.Warnf("[probe] fstat(%d) failed: %v", fd, err)
	} else {
		logrus.Infof("[probe] fstat(%d) mode=%#o size=%d", fd, stat.Mode, stat.Size)
	}
	if err := unix.SetNonblock(fd, true); err != nil {
		logrus.Warnf("[probe] SetNonblock(%d) failed: %v", fd, err)
	}
	buffer := make([]byte, 2048)
	if n, err := unix.Read(fd, buffer); err != nil {
		logrus.Infof("[probe] read(%d) returned %v", fd, err)
	} else {
		logrus.Infof("[probe] read(%d) returned %d bytes", fd, n)
	}
	ctx, cancel := context.WithTimeout(context.Background(), 5*time.Second)
	defer cancel()
	if names, err := net.DefaultResolver.LookupHost(ctx, "www.baidu.com"); err != nil {
		logrus.Infof("[probe] system lookup failed: %v", err)
	} else {
		logrus.Infof("[probe] system lookup returned %v", names)
	}
	dialer := &net.Dialer{Timeout: 5 * time.Second}
	if connection, err := dialer.DialContext(ctx, "tcp", "223.5.5.5:53"); err != nil {
		logrus.Infof("[probe] direct dial failed: %v", err)
	} else {
		_ = connection.Close()
		logrus.Infof("[probe] direct dial to 223.5.5.5:53 succeeded")
	}
}

// buildConfig injects the runtime sections the extension owns: the tunnel is
// created from the descriptor the system handed over, and the controller is
// pinned to the loopback.
func buildConfig(raw []byte, ctrlPort int, secret string, fd int) ([]byte, error) {
	document := map[string]any{}
	if err := yaml.Unmarshal(raw, &document); err != nil {
		return nil, err
	}
	if document == nil {
		document = map[string]any{}
	}

	document["tun"] = map[string]any{
		"enable":                true,
		"stack":                 "gvisor",
		"file-descriptor":       fd,
		"auto-route":            false,
		"auto-detect-interface": false,
		"dns-hijack":            []string{"any:53"},
		"mtu":                   1500,
	}
	document["external-controller"] = fmt.Sprintf("127.0.0.1:%d", ctrlPort)
	document["secret"] = secret
	// The loopback controller must never be captured by the tunnel.
	if _, exists := document["interface-name"]; !exists {
		document["interface-name"] = ""
	}
	if _, exists := document["dns"]; !exists {
		// fake-ip is not a preference here, it is what makes a tunnel usable:
		// the application only ever asks for a host name, and the answer decides
		// whether the core still knows which host it is dialling. With plain
		// answers the flow arrives as a bare address, so a profile that proxies
		// by domain can only reload that address - and an address handed out by
		// the carrier (or poisoned on the way) never reaches the service.
		//
		// The range deliberately stays away from 198.18.0.2, the address the
		// extension hands the system as its resolver, so the two cannot collide.
		document["dns"] = map[string]any{
			"enable":        true,
			"listen":        "127.0.0.1:1053",
			"ipv6":          false,
			"enhanced-mode": "fake-ip",
			"fake-ip-range": "198.19.0.1/16",
			// Plain UDP answers leave the device as they are and the carrier
			// path rewrites them: `www.youtube.com` came back as a Facebook
			// address more than once during the port. DoH is resolved through
			// the tunnel, so the answer belongs to the question that was asked.
			// `default-nameserver` stays plain on purpose - it only bootstraps
			// the DoH endpoints and must not need the tunnel to work.
			"default-nameserver": []string{"223.5.5.5", "119.29.29.29"},
			"nameserver":         []string{"https://223.5.5.5/dns-query", "https://1.12.12.12/dns-query"},
			// Names that must keep resolving for real: local devices, captive
			// portal probes and time synchronisation never go through a proxy.
			"fake-ip-filter": []string{
				"*.lan",
				"*.local",
				"*.localdomain",
				"*.home.arpa",
				"localhost.*",
				"+.msftconnecttest.com",
				"+.msftncsi.com",
				"time.*.com",
				"ntp.*.com",
			},
		}
	}
	if _, exists := document["sniffer"]; !exists {
		// Not every application asks the resolver first. A browser that keeps
		// its own answers, or a page loaded from a cached address, dials a bare
		// IP, and the flow then carries no host at all: a profile that proxies
		// by name can only replay the address it was given. Reading the name
		// back out of the TLS ClientHello / HTTP request restores it, and the
		// destination is replaced so the proxy dials the name rather than the
		// address that was handed to the application.
		document["sniffer"] = map[string]any{
			"enable":               true,
			"parse-pure-ip":        true,
			"override-destination": true,
			"sniff": map[string]any{
				"HTTP": map[string]any{"ports": []any{80, "8080-8880"}, "override-destination": true},
				"TLS":  map[string]any{"ports": []any{443, 8443}, "override-destination": true},
				"QUIC": map[string]any{"ports": []any{443, 8443}, "override-destination": true},
			},
		}
	}
	return yaml.Marshal(document)
}

func (s *coreState) buildProxy() http.Handler {
	target, _ := url.Parse("http://" + s.ctrlAddr)
	proxy := httputil.NewSingleHostReverseProxy(target)
	director := proxy.Director
	proxy.Director = func(request *http.Request) {
		director(request)
		request.Host = target.Host
		request.Header.Set("Authorization", "Bearer "+s.secret)
	}
	return proxy
}

func (s *coreState) buildMux() *http.ServeMux {
	mux := http.NewServeMux()
	mux.HandleFunc("/status", s.handleStatus)
	mux.HandleFunc("/executor", s.handleExecutor)
	mux.HandleFunc("/events", s.handleEvents)
	mux.HandleFunc("/listeners", s.handleListeners)
	mux.HandleFunc("/listeners/", s.handleListenerConfig)
	mux.HandleFunc("/general", s.handleGeneral)
	mux.HandleFunc("/network/", s.handleNetwork)
	mux.HandleFunc("/traffic", s.handleTraffic)
	mux.HandleFunc("/bandwidth", s.handleBandwidth)
	mux.HandleFunc("/connections/count", s.handleConnectionsCount)
	mux.Handle("/", s.proxy)
	return mux
}

// digestOf fingerprints the profile bytes, so an edit on disk can be told apart
// from the configuration that is actually running.
func digestOf(raw []byte) string {
	sum := sha256.Sum256(raw)
	return hex.EncodeToString(sum[:])
}

// scriptOf pulls the `script:` block out of the profile. Clash Premium accepted
// it either as the code itself or as a block carrying a `code:` field, and
// profiles in the wild use both shapes.
//
// A remote subscription cannot carry the block at all — the provider rewrites the
// document — so the app keeps a sidecar `<id>.script.js` next to the profile and
// the kernel falls back to it when the document has nothing to say.
func scriptOf(configPath string, profileID string, raw []byte) string {
	document := struct {
		Script any `yaml:"script"`
	}{}
	if err := yaml.Unmarshal(raw, &document); err == nil {
		switch value := document.Script.(type) {
		case string:
			if len(value) > 0 {
				return value
			}
		case map[string]any:
			if code, ok := value["code"].(string); ok && len(code) > 0 {
				return code
			}
		}
	}
	if len(profileID) == 0 {
		return ""
	}
	sidecar := filepath.Join(filepath.Dir(configPath), profileID+".script.js")
	if content, err := os.ReadFile(sidecar); err == nil {
		return string(content)
	}
	return ""
}

func writeJSON(writer http.ResponseWriter, status int, payload any) {
	writer.Header().Set("Content-Type", "application/json")
	writer.WriteHeader(status)
	_ = json.NewEncoder(writer).Encode(payload)
}

func (s *coreState) handleStatus(writer http.ResponseWriter, request *http.Request) {
	writeJSON(writer, http.StatusOK, s.statusSnapshot())
}

// executorView is the executor half of the reference API. A start mode does
// not exist here: the system starts the VPN extension once the user consents,
// so the mode is always manual and PATCH has nothing to store.
type executorView struct {
	statusView
	StartMode string `json:"startMode"`
	Running   bool   `json:"running"`
}

func (s *coreState) handleExecutor(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodGet {
		writeJSON(writer, http.StatusNotImplemented, map[string]string{
			"error": "start mode is owned by the system on HarmonyOS",
		})
		return
	}
	writeJSON(writer, http.StatusOK, executorView{
		statusView: s.statusSnapshot(),
		StartMode:  "manual",
		Running:    s.running.Load(),
	})
}

// statusSnapshot is the state the UI renders. `/status` returns it once and
// `/events` streams it, so both read the same fields.
func (s *coreState) statusSnapshot() statusView {
	view := statusView{Type: "Running"}
	if s.profileID != "" {
		profile := s.profileID
		view.ProfileID = &profile
	}
	if message := s.lastError(); message != "" {
		view.Type = "Error"
		view.Error = message
	}
	// A profile edited since the tunnel came up is reported here; applying it
	// needs a new tunnel, so the client decides when to restart.
	if s.configPath != "" {
		if raw, err := os.ReadFile(s.configPath); err == nil {
			view.HasChanges = s.loadedDigest != "" && digestOf(raw) != s.loadedDigest
		}
	}
	return view
}

// eventsView carries the status plus the routing mode, so a subscriber can
// follow both without a second request.
type eventsView struct {
	statusView
	Mode string `json:"mode"`
}

func (s *coreState) handleEvents(writer http.ResponseWriter, request *http.Request) {
	flusher, streamable := writer.(http.Flusher)
	if !streamable {
		writeJSON(writer, http.StatusNotImplemented, map[string]string{"error": "streaming unsupported"})
		return
	}
	writer.Header().Set("Content-Type", "text/event-stream")
	writer.Header().Set("Cache-Control", "no-cache")
	writer.WriteHeader(http.StatusOK)
	logrus.Debugf("[events] subscriber connected")

	previous := ""
	emit := func() bool {
		frame := eventsView{statusView: s.statusSnapshot()}
		if s.running.Load() {
			frame.Mode = tunnel.Mode().String()
		}
		payload, err := json.Marshal(frame)
		if err != nil {
			return true
		}
		text := string(payload)
		if text == previous {
			return true
		}
		previous = text
		if _, err := fmt.Fprintf(writer, "data: %s\n\n", text); err != nil {
			return false
		}
		flusher.Flush()
		return true
	}

	if !emit() {
		return
	}
	poll := time.NewTicker(500 * time.Millisecond)
	defer poll.Stop()
	heartbeat := time.NewTicker(15 * time.Second)
	defer heartbeat.Stop()
	for {
		select {
		case <-request.Context().Done():
			logrus.Debugf("[events] subscriber gone")
			return
		case <-heartbeat.C:
			if _, err := fmt.Fprint(writer, ": ping\n\n"); err != nil {
				return
			}
			flusher.Flush()
		case <-poll.C:
			if !emit() {
				return
			}
		}
	}
}

func (s *coreState) handleListeners(writer http.ResponseWriter, request *http.Request) {
	http5 := false
	dns := false
	if s.cfg != nil {
		inbound := s.cfg.General.Inbound
		http5 = inbound.Port > 0 || inbound.SocksPort > 0 || inbound.MixedPort > 0
		dns = s.cfg.DNS.Enable && s.cfg.DNS.Listen != ""
	}
	running := s.running.Load()
	views := listenersView{Listeners: map[string]listenerView{
		"VPN":         {Enabled: running},
		"SystemProxy": {Enabled: false},
		"TUN":         {Enabled: running},
		// A DNS server with no socket is a resolver only: the switch reports
		// what is actually listening, not whether the profile asked for dns.
		"DNS":                {Enabled: dns},
		"HTTPSocks5":         {Enabled: http5},
		"Redirect":           {Enabled: false},
		"TransProxy":         {Enabled: false},
		"ExternalController": {Enabled: running},
	}}
	writeJSON(writer, http.StatusOK, views)
}

// listenerConfigView is the per-listener document the settings page reads and
// writes. Only the fields a listener really owns are filled in, so a page that
// does not understand a field keeps its own default instead of showing a zero.
type listenerConfigView struct {
	Type       string            `json:"type"`
	ListenAt   string            `json:"listenAt,omitempty"`
	ListenAddr string            `json:"listenAddr,omitempty"`
	Secret     string            `json:"secret,omitempty"`
	Users      map[string]string `json:"users,omitempty"`
	UseHosts   bool              `json:"useHosts,omitempty"`
	IPv6       bool              `json:"ipv6,omitempty"`
}

// listenerPatch mirrors the writable part of listenerConfigView with pointers, so
// an omitted field keeps the running value instead of being reset to zero.
type listenerPatch struct {
	ListenAt   *string           `json:"listenAt"`
	ListenAddr *string           `json:"listenAddr"`
	Secret     *string           `json:"secret"`
	Users      map[string]string `json:"users"`
	UseHosts   *bool             `json:"useHosts"`
	IPv6       *bool             `json:"ipv6"`
}

// handleListenerConfig routes `/listeners/{type}/config` and
// `/listeners/{type}/enabled`.
//
// Only the listeners this build can actually change are writable. System proxy,
// redirect and transparent proxy have no equivalent on this platform, and the
// controller address is fixed by the app's own control channel, so those answer
// 501 and the pages grey them out instead of pretending an edit took effect.
func (s *coreState) handleListenerConfig(writer http.ResponseWriter, request *http.Request) {
	rest := strings.TrimPrefix(request.URL.Path, "/listeners/")
	parts := strings.Split(rest, "/")
	if len(parts) != 2 {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "unknown listener endpoint"})
		return
	}
	kind, err := url.PathUnescape(parts[0])
	if err != nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "invalid listener name"})
		return
	}

	switch parts[1] {
	case "config":
		switch request.Method {
		case http.MethodGet:
			s.readListenerConfig(writer, kind)
		case http.MethodPatch:
			s.writeListenerConfig(writer, request, kind)
		default:
			writeJSON(writer, http.StatusMethodNotAllowed, map[string]string{"message": "method not allowed"})
		}
	case "enabled":
		s.writeListenerEnabled(writer, request, kind)
	default:
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "unknown listener endpoint"})
	}
}

// listenerEnabledPatch is the body of `PUT /listeners/{type}/enabled`.
type listenerEnabledPatch struct {
	Enabled *bool `json:"enabled"`
}

// writeListenerEnabled switches one listener on or off at runtime.
//
// This is the overview's switches: the mixed port and the DNS server socket are
// bound and unbound for real, and the address that was switched off is kept so
// switching it back on restores the same one. Everything else is answered with
// the reason it cannot be switched, which the page shows instead of a switch
// that quietly does nothing.
func (s *coreState) writeListenerEnabled(writer http.ResponseWriter, request *http.Request, kind string) {
	if request.Method != http.MethodPut {
		writeJSON(writer, http.StatusMethodNotAllowed, map[string]string{"message": "method not allowed"})
		return
	}
	body, err := io.ReadAll(io.LimitReader(request.Body, 1<<16))
	if err != nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "cannot read the body"})
		return
	}
	var patch listenerEnabledPatch
	if err := json.Unmarshal(body, &patch); err != nil || patch.Enabled == nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "invalid listener state"})
		return
	}
	enabled := *patch.Enabled

	s.mu.Lock()
	defer s.mu.Unlock()
	if s.cfg == nil {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "core not running"})
		return
	}

	switch kind {
	case "VPN", "TUN":
		writeJSON(writer, http.StatusNotImplemented, map[string]string{
			"message": "the tunnel is switched by the connection, not by its listener",
		})
		return
	case "HTTPSocks5", "DNS":
	default:
		writeJSON(writer, http.StatusNotImplemented, map[string]string{
			"message": kind + " cannot be switched on this platform",
		})
		return
	}

	document, err := s.document()
	if err != nil {
		writeJSON(writer, http.StatusInternalServerError, map[string]string{"message": err.Error()})
		return
	}

	switch kind {
	case "HTTPSocks5":
		if enabled {
			if intField(document, "mixed-port") == 0 {
				port := s.offMixedPort
				if port == 0 {
					port = 7890
				}
				// One mixed port serves both protocols; leaving the http and socks
				// ports set would bind a second listener as well.
				document["mixed-port"] = port
			}
			document["port"] = 0
			document["socks-port"] = 0
		} else if port := intField(document, "mixed-port"); port > 0 {
			s.offMixedPort = port
			document["mixed-port"] = 0
			document["port"] = 0
			document["socks-port"] = 0
		}
	case "DNS":
		dnsView := dnsSection(document)
		listen, _ := dnsView["listen"].(string)
		if enabled {
			if listen == "" {
				next := s.offDNSListen
				if next == "" {
					next = "127.0.0.1:1053"
				}
				dnsView["listen"] = next
			}
			dnsView["enable"] = true
		} else if listen != "" {
			// Only the socket closes. The resolver keeps running, because the
			// tunnel asks it for every host name: taking it down would take the
			// tunnel down with it.
			s.offDNSListen = listen
			delete(dnsView, "listen")
		}
	}

	if err := s.applyDocument(document); err != nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": err.Error()})
		return
	}
	writeJSON(writer, http.StatusOK, map[string]any{"type": kind, "enabled": enabled})
}

func (s *coreState) readListenerConfig(writer http.ResponseWriter, kind string) {
	s.mu.Lock()
	defer s.mu.Unlock()
	if s.cfg == nil {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "core not running"})
		return
	}

	switch kind {
	case "HTTPSocks5":
		port := s.cfg.General.MixedPort
		if port == 0 {
			port = s.cfg.General.Port
		}
		if port == 0 {
			port = s.cfg.General.SocksPort
		}
		users := map[string]string{}
		for _, entry := range s.cfg.General.Authentication {
			if index := strings.IndexByte(entry, ':'); index > 0 {
				users[entry[:index]] = entry[index+1:]
			}
		}
		writeJSON(writer, http.StatusOK, listenerConfigView{
			Type:       kind,
			ListenAt:   strconv.Itoa(port),
			ListenAddr: s.cfg.General.BindAddress,
			Users:      users,
		})
	case "DNS":
		writeJSON(writer, http.StatusOK, listenerConfigView{
			Type:     kind,
			ListenAt: s.cfg.DNS.Listen,
			IPv6:     s.cfg.DNS.IPv6,
			UseHosts: s.cfg.DNS.UseHosts,
		})
	case "ExternalController":
		writeJSON(writer, http.StatusOK, listenerConfigView{
			Type:     kind,
			ListenAt: s.ctrlAddr,
			Secret:   s.secret,
		})
	default:
		writeJSON(writer, http.StatusNotImplemented, map[string]string{
			"message": kind + " cannot be configured on this platform",
		})
	}
}

func (s *coreState) writeListenerConfig(writer http.ResponseWriter, request *http.Request, kind string) {
	body, err := io.ReadAll(io.LimitReader(request.Body, 1<<20))
	if err != nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "cannot read the body"})
		return
	}
	var patch listenerPatch
	if len(body) > 0 {
		if err := json.Unmarshal(body, &patch); err != nil {
			writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "invalid listener configuration"})
			return
		}
	}

	s.mu.Lock()
	defer s.mu.Unlock()
	if s.cfg == nil {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "core not running"})
		return
	}
	document, err := s.document()
	if err != nil {
		writeJSON(writer, http.StatusInternalServerError, map[string]string{"message": err.Error()})
		return
	}

	switch kind {
	case "HTTPSocks5":
		if patch.ListenAt != nil {
			port, err := strconv.Atoi(strings.TrimSpace(*patch.ListenAt))
			if err != nil || port <= 0 || port > 65535 {
				writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "the listen port must be 1-65535"})
				return
			}
			// One mixed port serves both protocols; leaving the http and socks
			// ports set would keep the old listeners bound as well.
			document["mixed-port"] = port
			document["port"] = 0
			document["socks-port"] = 0
		}
		if patch.ListenAddr != nil {
			document["bind-address"] = strings.TrimSpace(*patch.ListenAddr)
		}
		if patch.Users != nil {
			document["authentication"] = authEntries(patch.Users)
		}
	case "DNS":
		dnsView := dnsSection(document)
		if patch.ListenAt != nil {
			listen := strings.TrimSpace(*patch.ListenAt)
			if listen == "" {
				// An empty address closes the socket; the resolver stays up because
				// the tunnel asks it for every host name.
				delete(dnsView, "listen")
			} else {
				dnsView["listen"] = listen
				dnsView["enable"] = true
			}
		}
		if patch.IPv6 != nil {
			dnsView["ipv6"] = *patch.IPv6
		}
		if patch.UseHosts != nil {
			dnsView["use-hosts"] = *patch.UseHosts
		}
	default:
		writeJSON(writer, http.StatusNotImplemented, map[string]string{
			"message": kind + " cannot be configured on this platform",
		})
		return
	}

	if err := s.applyDocument(document); err != nil {
		writeJSON(writer, http.StatusBadRequest, map[string]string{"message": err.Error()})
		return
	}
	writeJSON(writer, http.StatusOK, map[string]string{"type": kind})
}

// authEntries turns the page's user map into the kernel's "user:password" list,
// sorted so the stored form does not depend on map iteration order.
func authEntries(users map[string]string) []string {
	names := make([]string, 0, len(users))
	for name := range users {
		names = append(names, name)
	}
	sort.Strings(names)
	entries := make([]string, 0, len(names))
	for _, name := range names {
		entries = append(entries, name+":"+users[name])
	}
	return entries
}

// generalView carries the routing mode plus whether the active profile brought a
// script with it, so the overview can offer the Script chip only when selecting
// it would actually do something.
type generalView struct {
	Mode   string `json:"mode"`
	Script bool   `json:"script"`
}

func (s *coreState) handleGeneral(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodGet {
		// Mode and general settings live in mihomo's /configs.
		if request.Method == http.MethodPatch {
			body, readErr := io.ReadAll(request.Body)
			_ = request.Body.Close()
			if readErr != nil {
				writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "cannot read the request body"})
				return
			}
			var patch struct {
				Mode string `json:"mode"`
			}
			// The tunnel would accept the mode and then drop every connection, so a
			// profile without a script is answered here instead.
			if err := json.Unmarshal(body, &patch); err == nil &&
				patch.Mode == tunnel.Script.String() && !tunnel.ScriptLoaded() {
				writeJSON(writer, http.StatusBadRequest, map[string]string{
					"message": "the active profile has no script",
				})
				return
			}
			request.Body = io.NopCloser(bytes.NewReader(body))
		}
		request.URL.Path = "/configs"
		s.proxy.ServeHTTP(writer, request)
		return
	}
	view := generalView{Mode: "rule"}
	if s.cfg != nil {
		view.Mode = s.cfg.General.Mode.String()
	}
	// A mode patched at runtime lives in mihomo's tunnel, not in the parsed
	// configuration, so the tunnel wins once the core is up.
	if s.running.Load() {
		view.Mode = tunnel.Mode().String()
		view.Script = tunnel.ScriptLoaded()
	}
	writeJSON(writer, http.StatusOK, view)
}

// ---- Network settings ------------------------------------------------------

// These views mirror what the settings page reads. mihomo has no endpoint for
// them, so the adapter keeps the user's edits as a YAML overlay on top of the
// profile and re-parses the merged document; that is what makes a change take
// effect without rewriting the profile on disk.

type networkInterfaceView struct {
	Name       string `json:"name"`
	AutoDetect bool   `json:"autoDetect"`
}

type networkOutboundView struct {
	IPv6 bool `json:"ipv6"`
}

type resolverFilterView struct {
	GeoIP     bool     `json:"geoip"`
	GeoIPCode string   `json:"geoipCode"`
	IPCIDR    []string `json:"ipcidr"`
	Domains   []string `json:"domains"`
}

type resolverView struct {
	PrimaryServers   []string           `json:"primaryServers"`
	FallbackServers  []string           `json:"fallbackServers"`
	BootstrapServers []string           `json:"bootstrapServers"`
	FallbackFilter   resolverFilterView `json:"fallbackFilter"`
	NameServerPolicy map[string]string  `json:"nameServerPolicy"`
}

type fakeIPView struct {
	Enabled bool     `json:"enabled"`
	Range   string   `json:"range"`
	Filter  []string `json:"filter"`
}

type hostsView struct {
	Hosts map[string]string `json:"hosts"`
}

func (s *coreState) handleNetwork(writer http.ResponseWriter, request *http.Request) {
	kind := strings.TrimPrefix(request.URL.Path, "/network/")
	if strings.Contains(kind, "/") || kind == "" {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "unknown network endpoint"})
		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()
	if s.cfg == nil || len(s.raw) == 0 {
		writeJSON(writer, http.StatusNotFound, map[string]string{"message": "core not running"})
		return
	}

	document, err := s.document()
	if err != nil {
		writeJSON(writer, http.StatusInternalServerError, map[string]string{"message": err.Error()})
		return
	}

	switch request.Method {
	case http.MethodGet:
		writeJSON(writer, http.StatusOK, networkView(document, kind))
	case http.MethodPatch:
		body, readErr := io.ReadAll(io.LimitReader(request.Body, 1<<20))
		if readErr != nil {
			writeJSON(writer, http.StatusBadRequest, map[string]string{"message": "cannot read the body"})
			return
		}
		if err := s.applyNetworkChange(kind, body); err != nil {
			writeJSON(writer, http.StatusBadRequest, map[string]string{"message": err.Error()})
			return
		}
		writeJSON(writer, http.StatusOK, map[string]string{"type": kind})
	default:
		writeJSON(writer, http.StatusMethodNotAllowed, map[string]string{"message": "method not allowed"})
	}
}

// document decodes the configuration the kernel is actually running, with the
// edits applied so far. It reads the merged document rather than the profile, so
// the defaults this adapter adds (DNS servers, interface) are visible instead of
// looking unset.
func (s *coreState) document() (map[string]any, error) {
	merged, err := buildConfig(s.raw, s.configPort+1, s.secret, s.tunFd)
	if err != nil {
		return nil, err
	}
	document := map[string]any{}
	if err := yaml.Unmarshal(merged, &document); err != nil {
		return nil, err
	}
	if document == nil {
		document = map[string]any{}
	}
	return document, nil
}

// dnsSection returns the dns mapping, creating it when the profile has none.
func dnsSection(document map[string]any) map[string]any {
	if existing, ok := document["dns"].(map[string]any); ok {
		return existing
	}
	created := map[string]any{}
	document["dns"] = created
	return created
}

// intField reads a numeric mapping entry, which yaml may hand back as any of
// the integer widths.
func intField(document map[string]any, key string) int {
	switch value := document[key].(type) {
	case int:
		return value
	case int64:
		return int(value)
	case float64:
		return int(value)
	default:
		return 0
	}
}

// applyDocument re-parses an edited overlay document, applies it and adopts the
// result as the running configuration.
//
// It must never be replaced with "mutate the live config and apply it again":
// the executor still owns the instance it is running, so a second apply of that
// same object never returns and wedges every later request behind the mutex.
func (s *coreState) applyDocument(document map[string]any) error {
	raw, err := yaml.Marshal(document)
	if err != nil {
		return err
	}
	merged, err := buildConfig(raw, s.configPort+1, s.secret, s.tunFd)
	if err != nil {
		return err
	}
	cfg, err := config.Parse(merged)
	if err != nil {
		return err
	}
	executor.ApplyConfig(cfg, true)
	s.cfg = cfg
	s.raw = raw
	return nil
}

func networkView(document map[string]any, kind string) any {
	switch kind {
	case "interface":
		name, _ := document["interface-name"].(string)
		return networkInterfaceView{Name: name, AutoDetect: name == ""}
	case "outbound":
		ipv6, _ := document["ipv6"].(bool)
		return networkOutboundView{IPv6: ipv6}
	case "resolver":
		dns := dnsSection(document)
		view := resolverView{
			PrimaryServers:   stringList(dns["nameserver"]),
			FallbackServers:  stringList(dns["fallback"]),
			BootstrapServers: stringList(dns["default-nameserver"]),
			FallbackFilter:   resolverFilterView{GeoIPCode: "CN"},
			NameServerPolicy: map[string]string{},
		}
		if filter, ok := dns["fallback-filter"].(map[string]any); ok {
			view.FallbackFilter.GeoIP, _ = filter["geoip"].(bool)
			if code, ok := filter["geoip-code"].(string); ok && code != "" {
				view.FallbackFilter.GeoIPCode = code
			}
			view.FallbackFilter.IPCIDR = stringList(filter["ipcidr"])
			view.FallbackFilter.Domains = stringList(filter["domain"])
		}
		return view
	case "fakeip":
		dns := dnsSection(document)
		view := fakeIPView{Filter: stringList(dns["fake-ip-filter"])}
		mode, _ := dns["enhanced-mode"].(string)
		view.Enabled = mode == "fake-ip"
		view.Range, _ = dns["fake-ip-range"].(string)
		if view.Range == "" && view.Enabled {
			view.Range = "198.18.0.1/16"
		}
		return view
	default:
		view := hostsView{Hosts: map[string]string{}}
		if hosts, ok := document["hosts"].(map[string]any); ok {
			for domain, value := range hosts {
				list := stringList(value)
				if len(list) > 0 {
					view.Hosts[domain] = strings.Join(list, ",")
				}
			}
		}
		return view
	}
}

// stringList accepts both the scalar and the list form a profile may use.
func stringList(value any) []string {
	switch typed := value.(type) {
	case string:
		if typed == "" {
			return []string{}
		}
		return []string{typed}
	case []string:
		return typed
	case []any:
		list := make([]string, 0, len(typed))
		for _, entry := range typed {
			if text, ok := entry.(string); ok && text != "" {
				list = append(list, text)
			}
		}
		return list
	default:
		return []string{}
	}
}

// applyNetworkChange writes one category into the overlay and re-applies the
// merged configuration, so a value the kernel rejects never sticks.
func (s *coreState) applyNetworkChange(kind string, body []byte) error {
	document, err := s.document()
	if err != nil {
		return err
	}

	switch kind {
	case "interface":
		var view networkInterfaceView
		if err := json.Unmarshal(body, &view); err != nil {
			return err
		}
		name := strings.TrimSpace(view.Name)
		if view.AutoDetect {
			name = ""
		}
		document["interface-name"] = name
	case "outbound":
		var view networkOutboundView
		if err := json.Unmarshal(body, &view); err != nil {
			return err
		}
		document["ipv6"] = view.IPv6
	case "resolver":
		var view resolverView
		if err := json.Unmarshal(body, &view); err != nil {
			return err
		}
		dns := dnsSection(document)
		if len(view.PrimaryServers) > 0 {
			dns["nameserver"] = view.PrimaryServers
			dns["enable"] = true
		} else {
			// No servers means no resolver: leaving dns enabled without a server
			// fails to parse, and the tunnel is left without name resolution.
			dns["enable"] = false
			delete(dns, "nameserver")
		}
		// An empty list is not the same as no value: mihomo rejects an explicitly
		// empty bootstrap list, so an empty one drops the key and keeps the default.
		if len(view.FallbackServers) > 0 {
			dns["fallback"] = view.FallbackServers
		} else {
			delete(dns, "fallback")
		}
		if len(view.BootstrapServers) > 0 {
			dns["default-nameserver"] = view.BootstrapServers
		} else {
			delete(dns, "default-nameserver")
		}
		dns["fallback-filter"] = map[string]any{
			"geoip":      view.FallbackFilter.GeoIP,
			"geoip-code": view.FallbackFilter.GeoIPCode,
			"ipcidr":     view.FallbackFilter.IPCIDR,
			"domain":     view.FallbackFilter.Domains,
		}
	case "fakeip":
		var view fakeIPView
		if err := json.Unmarshal(body, &view); err != nil {
			return err
		}
		dns := dnsSection(document)
		if view.Enabled {
			dns["enhanced-mode"] = "fake-ip"
			rangeValue := strings.TrimSpace(view.Range)
			if rangeValue == "" {
				rangeValue = "198.18.0.1/16"
			}
			dns["fake-ip-range"] = rangeValue
		} else {
			dns["enhanced-mode"] = "normal"
			// Keep no half-configured range behind while the pool is off.
			delete(dns, "fake-ip-range")
		}
		dns["fake-ip-filter"] = view.Filter
	case "hosts":
		var view hostsView
		if err := json.Unmarshal(body, &view); err != nil {
			return err
		}
		hosts := map[string]any{}
		for domain, target := range view.Hosts {
			if strings.TrimSpace(domain) == "" || strings.TrimSpace(target) == "" {
				continue
			}
			hosts[domain] = target
		}
		document["hosts"] = hosts
	default:
		return fmt.Errorf("%s cannot be configured on this platform", kind)
	}

	return s.applyDocument(document)
}

func (s *coreState) handleTraffic(writer http.ResponseWriter, request *http.Request) {
	if request.Method == http.MethodDelete {
		s.rate.reset()
	}
	view := s.rate.toView()
	view.Up = view.DirectUp + view.ProxyUp
	view.Down = view.DirectDown + view.ProxyDown
	writeJSON(writer, http.StatusOK, view)
}

func (s *coreState) handleBandwidth(writer http.ResponseWriter, request *http.Request) {
	if request.Method == http.MethodDelete {
		s.bandwidth.reset()
	}
	view := s.bandwidth.toView()
	view.Up = view.DirectUp + view.ProxyUp
	view.Down = view.DirectDown + view.ProxyDown
	writeJSON(writer, http.StatusOK, view)
}

func (s *coreState) handleConnectionsCount(writer http.ResponseWriter, request *http.Request) {
	if request.Method == http.MethodDelete {
		s.history.Store(0)
	}
	writeJSON(writer, http.StatusOK, connectionCount{Now: s.now.Load(), History: s.history.Load()})
}

// The interval between two connection snapshots. It is also the window the
// traffic rate is computed over.
const connectionPollInterval = time.Second

// watchConnections samples the connection snapshot: it accumulates the bytes
// each connection reports, keeps the direct/proxy split, derives the traffic
// rate from the last interval and counts the connections ever relayed.
func (s *coreState) watchConnections() {
	// Capture the channel of this run: a later start creates its own, and this
	// goroutine must never read the field after it was reset.
	stop := s.stopCh
	client := &http.Client{Timeout: 3 * time.Second}
	ticker := time.NewTicker(connectionPollInterval)
	defer ticker.Stop()
	lastSample := time.Now()
	for {
		select {
		case <-stop:
			return
		case <-ticker.C:
		}
		sample := s.fetchConnections(client)
		if sample == nil {
			continue
		}
		now := time.Now()
		elapsed := now.Sub(lastSample).Seconds()
		lastSample = now

		delta := s.accumulate(sample)
		s.bandwidth.directUp.Add(delta.directUp)
		s.bandwidth.directDown.Add(delta.directDown)
		s.bandwidth.proxyUp.Add(delta.proxyUp)
		s.bandwidth.proxyDown.Add(delta.proxyDown)

		if elapsed <= 0 {
			elapsed = 1
		}
		s.rate.directUp.Store(int64(float64(delta.directUp) / elapsed))
		s.rate.directDown.Store(int64(float64(delta.directDown) / elapsed))
		s.rate.proxyUp.Store(int64(float64(delta.proxyUp) / elapsed))
		s.rate.proxyDown.Store(int64(float64(delta.proxyDown) / elapsed))
	}
}

// fetchConnections returns the current connection snapshot, or nil when the
// controller could not be read.
func (s *coreState) fetchConnections(client *http.Client) map[string]connectionSample {
	request, err := http.NewRequest(http.MethodGet, "http://"+s.ctrlAddr+"/connections", nil)
	if err != nil {
		return nil
	}
	request.Header.Set("Authorization", "Bearer "+s.secret)
	response, err := client.Do(request)
	if err != nil {
		logrus.Warnf("[traffic] reading connections failed: %v", err)
		return nil
	}
	defer response.Body.Close()
	if response.StatusCode != http.StatusOK {
		body, _ := io.ReadAll(io.LimitReader(response.Body, 200))
		logrus.Warnf("[traffic] connections answered %d: %s", response.StatusCode, body)
		return nil
	}

	var snapshot struct {
		Connections []struct {
			ID       string   `json:"id"`
			Upload   int64    `json:"upload"`
			Download int64    `json:"download"`
			Chains   []string `json:"chains"`
		} `json:"connections"`
	}
	if decodeErr := json.NewDecoder(response.Body).Decode(&snapshot); decodeErr != nil {
		logrus.Warnf("[traffic] decoding connections failed: %v", decodeErr)
		return nil
	}
	current := make(map[string]connectionSample, len(snapshot.Connections))
	for _, connection := range snapshot.Connections {
		current[connection.ID] = connectionSample{
			up:    connection.Upload,
			down:  connection.Download,
			proxy: isProxied(connection.Chains),
		}
	}
	return current
}

// isProxied reports whether a connection went through a proxy rather than the
// DIRECT outbound.
func isProxied(chains []string) bool {
	for _, chain := range chains {
		if chain != "DIRECT" && chain != "REJECT" {
			return true
		}
	}
	return len(chains) > 0
}

// accumulate folds a snapshot into the running totals and returns the bytes
// moved since the previous sample.
func (s *coreState) accumulate(snapshot map[string]connectionSample) trafficDelta {
	var delta trafficDelta
	for id, sample := range snapshot {
		before, existed := s.connections[id]
		if !existed {
			before = connectionSample{proxy: sample.proxy}
		}
		if moved := sample.up - before.up; moved > 0 {
			delta.add(sample, true, moved)
		}
		if moved := sample.down - before.down; moved > 0 {
			delta.add(sample, false, moved)
		}
		if _, known := s.seen[id]; !known {
			s.seen[id] = struct{}{}
			s.history.Add(1)
		}
	}
	s.connections = snapshot
	s.now.Store(int64(len(snapshot)))
	return delta
}

func main() {}
