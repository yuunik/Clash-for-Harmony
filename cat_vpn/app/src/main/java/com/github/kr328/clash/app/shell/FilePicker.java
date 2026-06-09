package com.github.kr328.clash.app.shell;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class FilePicker {
    public final Context context;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.shell.FilePicker$pick$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public FilePicker L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilePicker.this.pick(this);
        }
    }

    public FilePicker(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object pick(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.github.kr328.clash.app.shell.FilePicker.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.github.kr328.clash.app.shell.FilePicker$pick$1 r0 = (com.github.kr328.clash.app.shell.FilePicker.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.app.shell.FilePicker$pick$1 r0 = new com.github.kr328.clash.app.shell.FilePicker$pick$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.github.kr328.clash.app.shell.FilePicker r0 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            android.content.Context r6 = r5.context
            android.app.Activity r6 = (android.app.Activity) r6
            androidx.activity.result.contract.ActivityResultContracts$GetContent r2 = new androidx.activity.result.contract.ActivityResultContracts$GetContent
            r4 = 0
            r2.<init>(r4)
            r0.L$0 = r5
            r0.label = r3
            java.lang.String r3 = "application/octet-stream"
            java.lang.Object r6 = com.github.kr328.clash.app.util.ActivityKt.startActivityForResult(r6, r2, r3, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0 = r5
        L4c:
            android.net.Uri r6 = (android.net.Uri) r6
            if (r6 != 0) goto L52
            r6 = 0
            return r6
        L52:
            com.github.kr328.clash.app.shell.ShellFile r1 = new com.github.kr328.clash.app.shell.ShellFile
            android.content.Context r0 = r0.context
            r1.<init>(r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.shell.FilePicker.pick(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
