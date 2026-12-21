package tunnel

import (
	"errors"
	"fmt"
	"strings"
	"sync"

	"github.com/dop251/goja"

	C "github.com/metacubex/mihomo/constant"
	"github.com/metacubex/mihomo/log"
)

// Script mode, the fourth chip of the reference client's overview.
//
// The reference client runs Clash Premium, whose config may carry a `script:`
// block; selecting Script there asks that block which outbound a connection
// needs instead of walking the rule list. mihomo has neither the mode nor a
// JavaScript engine, so both live here.
//
// The contract, documented in README:
//
//	function main(ctx) { return "PROXY" }
//
// ctx exposes Host, DestinationIP, DestinationPort, SourceIP, SourcePort, Type
// ("tcp" or "udp") and Process. The returned value is a proxy or group name; an
// empty or missing value means DIRECT, and a name the profile does not define
// drops the connection with the reason in the kernel log.
var (
	scriptMu     sync.Mutex
	scriptVM     *goja.Runtime
	scriptMain   goja.Callable
	scriptLoaded bool
)

// SetScript compiles the profile's script and replaces whatever was loaded
// before. An empty source leaves the mode without a script, which is what a
// profile without a `script:` block has.
func SetScript(code string) error {
	scriptMu.Lock()
	defer scriptMu.Unlock()

	scriptVM = nil
	scriptMain = nil
	scriptLoaded = false

	if strings.TrimSpace(code) == "" {
		return nil
	}

	vm := goja.New()
	if _, err := vm.RunString(code); err != nil {
		return fmt.Errorf("script: %w", err)
	}
	main, ok := goja.AssertFunction(vm.Get("main"))
	if !ok {
		return errors.New("script: main(ctx) is not defined")
	}

	scriptVM = vm
	scriptMain = main
	scriptLoaded = true
	log.Infoln("[Script] loaded (%d bytes)", len(code))
	return nil
}

// ScriptLoaded reports whether a script from the active profile is in place.
func ScriptLoaded() bool {
	scriptMu.Lock()
	defer scriptMu.Unlock()
	return scriptLoaded
}

// matchScript resolves one connection through the script, from resolveMetadata's
// Script branch, in place of the rule walk.
//
// goja's runtime is not safe for concurrent use and connections arrive in
// parallel, so the call runs under the lock that guards the runtime; a script is
// expected to answer in microseconds and must not block.
func matchScript(metadata *C.Metadata) (C.Proxy, error) {
	scriptMu.Lock()
	vm, main := scriptVM, scriptMain
	var (
		name    string
		callErr error
	)
	if main == nil {
		callErr = errors.New("script mode is on but the profile has no script")
	} else {
		ctx := vm.NewObject()
		_ = ctx.Set("Host", metadata.Host)
		_ = ctx.Set("DestinationIP", metadata.DstIP.String())
		_ = ctx.Set("DestinationPort", metadata.DstPort)
		_ = ctx.Set("SourceIP", metadata.SrcIP.String())
		_ = ctx.Set("SourcePort", metadata.SrcPort)
		_ = ctx.Set("Type", metadata.NetWork.String())
		_ = ctx.Set("Process", metadata.Process)

		value, err := main(goja.Undefined(), ctx)
		switch {
		case err != nil:
			callErr = fmt.Errorf("script: %w", err)
		case value != nil && !goja.IsUndefined(value) && !goja.IsNull(value):
			name = strings.TrimSpace(value.String())
		}
	}
	scriptMu.Unlock()

	if callErr != nil {
		return nil, callErr
	}
	if name == "" {
		name = "DIRECT"
	}

	configMux.RLock()
	proxy, ok := proxies[name]
	configMux.RUnlock()
	if !ok {
		return nil, fmt.Errorf("script returned an unknown proxy %q", name)
	}

	log.Infoln("[Script] %s --> %s using %s", metadata.SourceDetail(), metadata.RemoteAddress(), name)
	return proxy, nil
}
