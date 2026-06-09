package com.github.kr328.clash.app.util;

import androidx.activity.result.ActivityResultRegistry;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityKt {
    public static final AtomicInteger nextKey = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.github.kr328.clash.app.util.ActivityKt$startActivityForResult$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public ActivityResultRegistry.AnonymousClass3 L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActivityKt.startActivityForResult(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object startActivityForResult(android.app.Activity r11, kotlin.ResultKt r12, java.lang.Object r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.util.ActivityKt.startActivityForResult(android.app.Activity, kotlin.ResultKt, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
