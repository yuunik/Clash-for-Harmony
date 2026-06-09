package com.github.kr328.clash.app.main.proxy.layout;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutKt$ProxyListLayout$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$dirty;
    public final /* synthetic */ Function3 $header;
    public final /* synthetic */ LayoutHints $hints;
    public final /* synthetic */ List $holders;
    public final /* synthetic */ Function4 $item;
    public final /* synthetic */ int $r8$classId = 1;
    public final /* synthetic */ ProxyListLayoutState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$ProxyListLayout$1(ProxyListLayoutState proxyListLayoutState, List list, LayoutHints layoutHints, Function3 function3, Function4 function4, int i) {
        super(2);
        this.$state = proxyListLayoutState;
        this.$holders = list;
        this.$hints = layoutHints;
        this.$header = function3;
        this.$item = function4;
        this.$$dirty = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x03d0  */
    /* JADX WARN: Type inference failed for: r7v36, types: [com.github.kr328.clash.app.main.proxy.layout.LayoutKt$ProxyListLayout$1$placeables$1$1$1$placeables$1, kotlin.jvm.internal.Lambda] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r55, java.lang.Object r56) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.proxy.layout.LayoutKt$ProxyListLayout$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutKt$ProxyListLayout$1(List list, ProxyListLayoutState proxyListLayoutState, LayoutHints layoutHints, Function3 function3, int i, Function4 function4) {
        super(2);
        this.$holders = list;
        this.$state = proxyListLayoutState;
        this.$hints = layoutHints;
        this.$header = function3;
        this.$$dirty = i;
        this.$item = function4;
    }
}
