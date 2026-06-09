package com.github.kr328.clash.app.component;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$2 extends Lambda implements Function1 {
    public final /* synthetic */ List $items;
    public final /* synthetic */ Function1 $key;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DialogsKt$AllPackagesPage$1$invoke$$inlined$items$default$2(Function1 function1, List list, int i) {
        super(1);
        this.$r8$classId = i;
        this.$key = function1;
        this.$items = list;
    }

    public final Object invoke(int i) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.$key;
        List list = this.$items;
        switch (i2) {
        }
        return function1.invoke(list.get(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
        }
        return invoke(((Number) obj).intValue());
    }
}
