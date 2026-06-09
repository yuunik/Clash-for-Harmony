package com.github.kr328.clash.app.main.settings;

import androidx.compose.runtime.MutableState;
import com.github.kr328.clash.VpnService$createTun$1$1;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: com.github.kr328.clash.app.main.settings.ComposableSingletons$NetworkKt$lambda-32$1$1$3, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class ComposableSingletons$NetworkKt$lambda32$1$1$3 extends Lambda implements Function0 {
    public final /* synthetic */ MutableState $address$delegate;
    public final /* synthetic */ MutableState $domain$delegate;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 $this_UniqueList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposableSingletons$NetworkKt$lambda32$1$1$3(UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, MutableState mutableState, MutableState mutableState2, int i) {
        super(0);
        this.$r8$classId = i;
        this.$this_UniqueList = uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
        this.$domain$delegate = mutableState;
        this.$address$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m537invoke();
                break;
            default:
                m537invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m537invoke() {
        int i = this.$r8$classId;
        UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 = this.$this_UniqueList;
        MutableState mutableState = this.$address$delegate;
        MutableState mutableState2 = this.$domain$delegate;
        switch (i) {
            case 0:
                if ((!StringsKt__StringsKt.isBlank((String) mutableState2.getValue())) && ((Boolean) VpnService$createTun$1$1.INSTANCE$26.invoke(mutableState.getValue())).booleanValue()) {
                    uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1.commit(new Pair((String) mutableState2.getValue(), (String) mutableState.getValue()));
                    break;
                }
                break;
            default:
                if ((!StringsKt__StringsKt.isBlank((String) mutableState2.getValue())) && (!StringsKt__StringsKt.isBlank((String) mutableState.getValue()))) {
                    uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1.commit(new Pair((String) mutableState2.getValue(), (String) mutableState.getValue()));
                    break;
                }
                break;
        }
    }
}
