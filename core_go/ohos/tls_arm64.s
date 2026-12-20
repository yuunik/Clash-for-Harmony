// Copyright 2015 The Go Authors. All rights reserved.
// Use of this source code is governed by a BSD-style
// license that can be found in the LICENSE file.
//
// OHOS PATCH. Copy of GOROOT/src/runtime/tls_arm64.s, injected with
// `go build -overlay` (see core_go/build.ps1). Changes:
//
//   * load_g/save_g keep g in a per-thread slot owned by core_go/ohos_g.c,
//     reached through a pthread key, instead of `TP + runtime.tls_g`.
//   * tls_g itself stays a plain variable (`TLSG_IS_VARIABLE`) so no .tbss
//     section and no initial-exec relocation is emitted.
//
// Why: HarmonyOS loads the kernel with dlopen, and musl refuses to resolve an
// initial-exec TLS relocation that points into the module itself
// ("initial-exec TLS resolves to dynamic definition"), which is what the stock
// linux/arm64 runtime emits for `runtime.tls_g`. Neither a static TLS offset nor
// `-ftls-model=global-dynamic` on the runtime is available, so the thread-local
// lookup is delegated to libc (a pthread key), which is what the C helpers
// below use. They must be called with a full caller-saved save, because Go's
// callers only expect R0 (and the offset register) to be clobbered.

#include "go_asm.h"
#include "go_tls.h"
#include "funcdata.h"
#include "textflag.h"
#include "tls_arm64.h"

#ifdef GOOS_linux
#define TLSG_IS_VARIABLE 1
#endif

TEXT runtime·load_g(SB),NOSPLIT|NOFRAME,$0
	// No iscgo check: these builds are always cgo.
	SUB	$160, RSP
	MOVD	R30, 152(RSP)
	MOVD	R1, 0(RSP)
	MOVD	R2, 8(RSP)
	MOVD	R3, 16(RSP)
	MOVD	R4, 24(RSP)
	MOVD	R5, 32(RSP)
	MOVD	R6, 40(RSP)
	MOVD	R7, 48(RSP)
	MOVD	R8, 56(RSP)
	MOVD	R9, 64(RSP)
	MOVD	R10, 72(RSP)
	MOVD	R11, 80(RSP)
	MOVD	R12, 88(RSP)
	MOVD	R13, 96(RSP)
	MOVD	R14, 104(RSP)
	MOVD	R15, 112(RSP)
	MOVD	R16, 120(RSP)
	MOVD	R17, 128(RSP)
	BL	ohos_g_get(SB)
	MOVD	0(RSP), R1
	MOVD	8(RSP), R2
	MOVD	16(RSP), R3
	MOVD	24(RSP), R4
	MOVD	32(RSP), R5
	MOVD	40(RSP), R6
	MOVD	48(RSP), R7
	MOVD	56(RSP), R8
	MOVD	64(RSP), R9
	MOVD	72(RSP), R10
	MOVD	80(RSP), R11
	MOVD	88(RSP), R12
	MOVD	96(RSP), R13
	MOVD	104(RSP), R14
	MOVD	112(RSP), R15
	MOVD	120(RSP), R16
	MOVD	128(RSP), R17
	MOVD	152(RSP), R30
	ADD	$160, RSP
	MOVD	R0, g		// nil if this thread never called into Go
	RET

TEXT runtime·save_g(SB),NOSPLIT|NOFRAME,$0
	SUB	$160, RSP
	MOVD	R30, 152(RSP)
	MOVD	R1, 0(RSP)
	MOVD	R2, 8(RSP)
	MOVD	R3, 16(RSP)
	MOVD	R4, 24(RSP)
	MOVD	R5, 32(RSP)
	MOVD	R6, 40(RSP)
	MOVD	R7, 48(RSP)
	MOVD	R8, 56(RSP)
	MOVD	R9, 64(RSP)
	MOVD	R10, 72(RSP)
	MOVD	R11, 80(RSP)
	MOVD	R12, 88(RSP)
	MOVD	R13, 96(RSP)
	MOVD	R14, 104(RSP)
	MOVD	R15, 112(RSP)
	MOVD	R16, 120(RSP)
	MOVD	R17, 128(RSP)
	MOVD	g, R0
	BL	ohos_g_set(SB)
	MOVD	0(RSP), R1
	MOVD	8(RSP), R2
	MOVD	16(RSP), R3
	MOVD	24(RSP), R4
	MOVD	32(RSP), R5
	MOVD	40(RSP), R6
	MOVD	48(RSP), R7
	MOVD	56(RSP), R8
	MOVD	64(RSP), R9
	MOVD	72(RSP), R10
	MOVD	80(RSP), R11
	MOVD	88(RSP), R12
	MOVD	96(RSP), R13
	MOVD	104(RSP), R14
	MOVD	112(RSP), R15
	MOVD	120(RSP), R16
	MOVD	128(RSP), R17
	MOVD	152(RSP), R30
	ADD	$160, RSP
	RET

#ifdef TLSG_IS_VARIABLE
#ifdef GOOS_android
// Use the free TLS_SLOT_APP slot #2 on Android Q.
// Earlier androids are set up in gcc_android.c.
DATA runtime·tls_g+0(SB)/8, $16
#endif
// Unused on OHOS (load_g/save_g no longer read it), but keeping it a plain
// variable avoids emitting a .tbss section into the library.
GLOBL runtime·tls_g+0(SB), NOPTR, $8
#else
GLOBL runtime·tls_g+0(SB), TLSBSS, $8
#endif
