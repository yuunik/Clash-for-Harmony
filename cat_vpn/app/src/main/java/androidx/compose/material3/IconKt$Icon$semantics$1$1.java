package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.IntSize;
import java.util.Collections;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final class IconKt$Icon$semantics$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $contentDescription;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IconKt$Icon$semantics$1$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.$contentDescription = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj2 = this.$contentDescription;
        switch (i) {
            case 0:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                ((SemanticsConfiguration) semanticsPropertyReceiver).set(SemanticsProperties.ContentDescription, Collections.singletonList((String) obj2));
                SemanticsPropertiesKt.m416setRolekuIjeqM(semanticsPropertyReceiver, 5);
                break;
            default:
                int i2 = (int) (((IntSize) obj).packedValue >> 32);
                float f = NavigationBarKt.NavigationBarItemHorizontalPadding;
                ((MutableState) obj2).setValue(Integer.valueOf(i2));
                break;
        }
        return unit;
    }
}
