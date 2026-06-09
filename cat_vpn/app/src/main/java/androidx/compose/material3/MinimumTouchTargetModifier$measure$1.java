package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class MinimumTouchTargetModifier$measure$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $height;
    public final /* synthetic */ Placeable $placeable;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ int $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumTouchTargetModifier$measure$1(int i, Placeable placeable, int i2) {
        super(1);
        this.$width = i;
        this.$placeable = placeable;
        this.$height = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Placeable.PlacementScope) obj);
                break;
            default:
                invoke((Placeable.PlacementScope) obj);
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumTouchTargetModifier$measure$1(Placeable placeable, int i, int i2) {
        super(1);
        this.$placeable = placeable;
        this.$width = i;
        this.$height = i2;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        int i = this.$r8$classId;
        int i2 = this.$height;
        int i3 = this.$width;
        Placeable placeable = this.$placeable;
        switch (i) {
            case 0:
                Placeable.PlacementScope.place$default(placementScope, placeable, ResultKt.roundToInt((i3 - placeable.width) / 2.0f), ResultKt.roundToInt((i2 - placeable.height) / 2.0f));
                break;
            default:
                Placeable.PlacementScope.place$default(placementScope, placeable, i3, i2);
                break;
        }
    }
}
