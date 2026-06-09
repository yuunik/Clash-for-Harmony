package com.github.kr328.clash.app.main.proxy;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class OverviewKt$GroupOverview$1$1$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $idx;
    public final /* synthetic */ Object $onScrollTo;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OverviewKt$GroupOverview$1$1$1$1(int i, int i2, Object obj) {
        super(0);
        this.$r8$classId = i2;
        this.$onScrollTo = obj;
        this.$idx = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m528invoke();
                break;
            default:
                m528invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m528invoke() {
        int i = this.$r8$classId;
        int i2 = this.$idx;
        Object obj = this.$onScrollTo;
        switch (i) {
            case 0:
                ((Function1) obj).invoke(Integer.valueOf(i2));
                break;
            default:
                ((SnapshotStateList) obj).remove(i2);
                break;
        }
    }
}
