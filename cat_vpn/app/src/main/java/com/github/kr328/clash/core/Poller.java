package com.github.kr328.clash.core;

import android.os.HandlerThread;
import java.io.FileDescriptor;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1;

/* JADX INFO: loaded from: classes.dex */
public final class Poller {
    public static final HandlerThread pollerHandler;
    public static final Poller INSTANCE = new Poller();
    public static final LinkedHashMap subscriptions = new LinkedHashMap();

    public final class OnceCallback {
        public final Function1 block;
        public final int events;

        public OnceCallback(int i, ProduceKt$awaitClose$4$1 produceKt$awaitClose$4$1) {
            this.events = i;
            this.block = produceKt$awaitClose$4$1;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.Poller$withFileDescriptorEvents$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public Poller L$0;
        public FileDescriptor L$1;
        public Function1 L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Poller.this.withFileDescriptorEvents(null, 0, null, this);
        }
    }

    public static int $r8$lambda$LMuyros4f2ELiAmhQK5JSH7Ce6I(FileDescriptor fileDescriptor, int i) {
        int events;
        LinkedHashMap linkedHashMap = subscriptions;
        synchronized (linkedHashMap) {
            CopyOnWriteArrayList<OnceCallback> copyOnWriteArrayList = (CopyOnWriteArrayList) linkedHashMap.get(fileDescriptor);
            if (copyOnWriteArrayList != null) {
                for (OnceCallback onceCallback : copyOnWriteArrayList) {
                    int i2 = onceCallback.events & i;
                    if (i2 != 0) {
                        onceCallback.block.invoke(Integer.valueOf(i2));
                        copyOnWriteArrayList.remove(onceCallback);
                    }
                }
                events = getEvents(copyOnWriteArrayList);
            } else {
                events = 0;
            }
        }
        return events;
    }

    static {
        HandlerThread handlerThread = new HandlerThread("Poller");
        handlerThread.start();
        pollerHandler = handlerThread;
    }

    public static final void access$addCallbackLocked(FileDescriptor fileDescriptor, OnceCallback onceCallback) {
        LinkedHashMap linkedHashMap = subscriptions;
        synchronized (linkedHashMap) {
            Object copyOnWriteArrayList = linkedHashMap.get(fileDescriptor);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                linkedHashMap.put(fileDescriptor, copyOnWriteArrayList);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) copyOnWriteArrayList;
            copyOnWriteArrayList2.add(onceCallback);
            pollerHandler.getLooper().getQueue().addOnFileDescriptorEventListener(fileDescriptor, getEvents(copyOnWriteArrayList2), new Poller$$ExternalSyntheticLambda0(1));
        }
    }

    public static int getEvents(CopyOnWriteArrayList copyOnWriteArrayList) {
        int i = 0;
        if (!copyOnWriteArrayList.isEmpty()) {
            ListIterator listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
            while (listIterator.hasPrevious()) {
                i |= ((OnceCallback) listIterator.previous()).events;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062 A[PHI: r15
  0x0062: PHI (r15v6 java.lang.Object) = (r15v10 java.lang.Object), (r15v1 java.lang.Object) binds: [B:23:0x005f, B:17:0x0047] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a9 -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object withFileDescriptorEvents(java.io.FileDescriptor r12, int r13, kotlin.jvm.functions.Function1 r14, kotlin.coroutines.Continuation r15) throws java.io.IOException {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.github.kr328.clash.core.Poller.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r15
            com.github.kr328.clash.core.Poller$withFileDescriptorEvents$1 r0 = (com.github.kr328.clash.core.Poller.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.core.Poller$withFileDescriptorEvents$1 r0 = new com.github.kr328.clash.core.Poller$withFileDescriptorEvents$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            int r12 = r0.I$0
            kotlin.jvm.functions.Function1 r13 = r0.L$2
            java.io.FileDescriptor r14 = r0.L$1
            com.github.kr328.clash.core.Poller r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r15)
        L31:
            r15 = r2
            r9 = r13
            r13 = r12
            r12 = r14
            r14 = r9
            goto L51
        L37:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3f:
            int r12 = r0.I$0
            kotlin.jvm.functions.Function1 r13 = r0.L$2
            java.io.FileDescriptor r14 = r0.L$1
            com.github.kr328.clash.core.Poller r2 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r15)     // Catch: android.system.ErrnoException -> L4b
            goto L62
        L4b:
            r15 = move-exception
            goto L6b
        L4d:
            kotlin.ResultKt.throwOnFailure(r15)
            r15 = r11
        L51:
            r0.L$0 = r15     // Catch: android.system.ErrnoException -> L63
            r0.L$1 = r12     // Catch: android.system.ErrnoException -> L63
            r0.L$2 = r14     // Catch: android.system.ErrnoException -> L63
            r0.I$0 = r13     // Catch: android.system.ErrnoException -> L63
            r0.label = r4     // Catch: android.system.ErrnoException -> L63
            java.lang.Object r15 = r14.invoke(r0)     // Catch: android.system.ErrnoException -> L63
            if (r15 != r1) goto L62
            return r1
        L62:
            return r15
        L63:
            r2 = move-exception
            r9 = r14
            r14 = r12
            r12 = r13
            r13 = r9
            r10 = r2
            r2 = r15
            r15 = r10
        L6b:
            int r5 = r15.errno
            int r6 = android.system.OsConstants.EAGAIN
            if (r5 != r6) goto Laf
            r0.L$0 = r2
            r0.L$1 = r14
            r0.L$2 = r13
            r0.I$0 = r12
            r0.label = r3
            r2.getClass()
            kotlinx.coroutines.CancellableContinuationImpl r15 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r5 = kotlin.ResultKt.intercepted(r0)
            r15.<init>(r4, r5)
            r15.initCancellability()
            java.util.LinkedHashMap r5 = com.github.kr328.clash.core.Poller.subscriptions
            monitor-enter(r5)
            com.github.kr328.clash.core.Poller$OnceCallback r6 = new com.github.kr328.clash.core.Poller$OnceCallback     // Catch: java.lang.Throwable -> Lac
            kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1 r7 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$4$1     // Catch: java.lang.Throwable -> Lac
            r7.<init>(r15, r4)     // Catch: java.lang.Throwable -> Lac
            r6.<init>(r12, r7)     // Catch: java.lang.Throwable -> Lac
            access$addCallbackLocked(r14, r6)     // Catch: java.lang.Throwable -> Lac
            com.github.kr328.clash.MainActivity$onCreate$2$1 r7 = new com.github.kr328.clash.MainActivity$onCreate$2$1     // Catch: java.lang.Throwable -> Lac
            r8 = 19
            r7.<init>(r14, r8, r6)     // Catch: java.lang.Throwable -> Lac
            r15.invokeOnCancellation(r7)     // Catch: java.lang.Throwable -> Lac
            monitor-exit(r5)
            java.lang.Object r15 = r15.getResult()
            if (r15 != r1) goto L31
            return r1
        Lac:
            r12 = move-exception
            monitor-exit(r5)
            throw r12
        Laf:
            java.io.IOException r12 = new java.io.IOException
            java.lang.String r13 = r15.getMessage()
            r12.<init>(r13, r15)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.Poller.withFileDescriptorEvents(java.io.FileDescriptor, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
