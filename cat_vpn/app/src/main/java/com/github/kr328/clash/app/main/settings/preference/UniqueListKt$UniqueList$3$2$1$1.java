package com.github.kr328.clash.app.main.settings.preference;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class UniqueListKt$UniqueList$3$2$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ MutableState $showList$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ UniqueListKt$UniqueList$3$2$1$1(MutableState mutableState, int i) {
        super(0);
        this.$r8$classId = i;
        this.$showList$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$showList$delegate;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                switch (i) {
                    case 0:
                        mutableState.setValue(Boolean.FALSE);
                        break;
                    default:
                        mutableState.setValue(Boolean.TRUE);
                        break;
                }
                break;
            default:
                switch (i) {
                    case 0:
                        mutableState.setValue(Boolean.FALSE);
                        break;
                    default:
                        mutableState.setValue(Boolean.TRUE);
                        break;
                }
                break;
        }
        return unit;
    }
}
