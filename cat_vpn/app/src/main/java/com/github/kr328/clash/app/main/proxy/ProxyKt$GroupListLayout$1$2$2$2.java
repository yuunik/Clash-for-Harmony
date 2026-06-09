package com.github.kr328.clash.app.main.proxy;

import com.github.kr328.clash.app.main.proxy.layout.ProxyListLayoutState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class ProxyKt$GroupListLayout$1$2$2$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ProxyListLayoutState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProxyKt$GroupListLayout$1$2$2$2(ProxyListLayoutState proxyListLayoutState, int i) {
        super(1);
        this.$r8$classId = i;
        this.$state = proxyListLayoutState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ProxyListLayoutState proxyListLayoutState = this.$state;
        switch (i) {
            case 0:
                proxyListLayoutState.offsetState.setValue(Float.valueOf(Utf8.coerceIn(((Number) obj).floatValue(), 0.0f, ((Number) proxyListLayoutState.maxOffsetState.getValue()).floatValue())));
                return Unit.INSTANCE;
            default:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) proxyListLayoutState.offsetState.getValue()).floatValue();
                float fCoerceIn = Utf8.coerceIn(fFloatValue2 - fFloatValue, 0.0f, ((Number) proxyListLayoutState.maxOffsetState.getValue()).floatValue());
                float f = fCoerceIn - fFloatValue2;
                proxyListLayoutState.offsetState.setValue(Float.valueOf(fCoerceIn));
                return Float.valueOf(-f);
        }
    }
}
