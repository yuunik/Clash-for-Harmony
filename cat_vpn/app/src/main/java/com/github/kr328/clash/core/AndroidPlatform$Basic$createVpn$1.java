package com.github.kr328.clash.core;

import com.github.kr328.clash.core.AndroidPlatform;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidPlatform$Basic$createVpn$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AndroidPlatform.Basic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidPlatform$Basic$createVpn$1(AndroidPlatform.Basic basic, Continuation continuation) {
        super(continuation);
        this.this$0 = basic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.createVpn(null, this);
    }
}
