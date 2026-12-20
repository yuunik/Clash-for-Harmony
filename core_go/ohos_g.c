// Per-thread goroutine pointer for the OHOS build of the Go runtime.
//
// The stock linux/arm64 runtime keeps g in a thread-local slot reached as
// `TP + runtime.tls_g`, where runtime.tls_g is itself an initial-exec TLS
// variable. HarmonyOS loads this library with dlopen, and musl rejects that
// relocation ("initial-exec TLS resolves to dynamic definition"); it also never
// hands out a static TLS offset to a library loaded after the process started,
// so no fixed TP-relative slot exists for us to use.
//
// The patched runtime (core_go/ohos/tls_arm64.s) therefore asks these two hooks
// instead. A pthread key gives real per-thread storage without any TLS
// relocation, and a new thread starts with the value cleared, which is exactly
// the "no g yet" state the runtime expects for threads that never entered Go.
//
// Both functions are called from assembly that saves every caller-saved
// register, so they may use the C ABI freely.

#include <pthread.h>
#include <stddef.h>

static pthread_key_t ohos_g_key;
static pthread_once_t ohos_g_once = PTHREAD_ONCE_INIT;
static int ohos_g_key_ready;

// Fallback used only if the key cannot be created: the runtime then believes no
// thread has ever entered Go, which fails loudly instead of corrupting memory.
static void *ohos_g_nowhere;

static void ohos_g_key_init(void) {
	ohos_g_key_ready = pthread_key_create(&ohos_g_key, NULL) == 0;
}

// Called by runtime.load_g.
void *ohos_g_get(void) {
	if (pthread_once(&ohos_g_once, ohos_g_key_init) != 0 || !ohos_g_key_ready) {
		return NULL;
	}
	return pthread_getspecific(ohos_g_key);
}

// Called by runtime.save_g.
void ohos_g_set(void *g) {
	if (pthread_once(&ohos_g_once, ohos_g_key_init) != 0 || !ohos_g_key_ready) {
		return;
	}
	pthread_setspecific(ohos_g_key, g);
}

// Keeps the compiler from dropping the file's symbols if it ever inlines
// everything above.
void *ohos_g_sink(void) {
	return &ohos_g_nowhere;
}
