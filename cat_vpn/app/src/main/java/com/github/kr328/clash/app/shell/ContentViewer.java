package com.github.kr328.clash.app.shell;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class ContentViewer {
    public final Context context;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.shell.ContentViewer$view$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentViewer.this.view(null, false, this);
        }
    }

    public ContentViewer(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object view(com.github.kr328.clash.app.shell.ShellFile r8, boolean r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.github.kr328.clash.app.shell.ContentViewer.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.github.kr328.clash.app.shell.ContentViewer$view$1 r0 = (com.github.kr328.clash.app.shell.ContentViewer.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.github.kr328.clash.app.shell.ContentViewer$view$1 r0 = new com.github.kr328.clash.app.shell.ContentViewer$view$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            boolean r9 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L60
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r10)
            if (r9 == 0) goto L38
            r10 = 3
            goto L39
        L38:
            r10 = r3
        L39:
            android.content.Context r2 = r7.context
            android.app.Activity r2 = (android.app.Activity) r2
            androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult r4 = new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult
            r4.<init>()
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r6 = "android.intent.action.VIEW"
            r5.<init>(r6)
            android.net.Uri r8 = r8.uri
            java.lang.String r6 = "text/plain"
            android.content.Intent r8 = r5.setDataAndType(r8, r6)
            android.content.Intent r8 = r8.setFlags(r10)
            r0.Z$0 = r9
            r0.label = r3
            java.lang.Object r8 = com.github.kr328.clash.app.util.ActivityKt.startActivityForResult(r2, r4, r8, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.shell.ContentViewer.view(com.github.kr328.clash.app.shell.ShellFile, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
