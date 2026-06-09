package com.github.kr328.clash;

import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuService$Companion$withBound$3 extends Lambda implements Function1 {
    public final /* synthetic */ boolean $peek;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShizukuService$Companion$withBound$3(int i, boolean z) {
        super(1);
        this.$r8$classId = i;
        this.$peek = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Logger$log$builder$1) obj);
                break;
            case 1:
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Selected;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[13];
                semanticsPropertyKey.setValue((SemanticsPropertyReceiver) obj, Boolean.valueOf(this.$peek));
                break;
            default:
                invoke((Logger$log$builder$1) obj);
                break;
        }
        return unit;
    }

    public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
        int i = this.$r8$classId;
        boolean z = this.$peek;
        switch (i) {
            case 0:
                logger$log$builder$1.value(Boolean.valueOf(z), "peek");
                break;
            default:
                logger$log$builder$1.value(Boolean.valueOf(z), "encrypt");
                break;
        }
    }
}
