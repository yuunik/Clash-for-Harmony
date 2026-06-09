package androidx.compose.ui.draw;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class PainterModifierNode$measure$1 extends Lambda implements Function1 {
    public final /* synthetic */ Placeable $placeable;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PainterModifierNode$measure$1(Placeable placeable, int i) {
        super(1);
        this.$r8$classId = i;
        this.$placeable = placeable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 1:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 2:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 3:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 4:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 5:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 6:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 7:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 8:
                invoke((Placeable.PlacementScope) obj);
                break;
            default:
                invoke((Placeable.PlacementScope) obj);
                break;
        }
        return unit;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        int i = this.$r8$classId;
        Placeable placeable = this.$placeable;
        switch (i) {
            case 0:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 1:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 2:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 3:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 4:
                long jIntOffset = IntOffset.Zero;
                ((Placeable.PlacementScope.Companion) placementScope).getClass();
                if (Placeable.PlacementScope.parentLayoutDirection != LayoutDirection.Ltr && Placeable.PlacementScope.access$getParentWidth(placementScope) != 0) {
                    jIntOffset = ResultKt.IntOffset((Placeable.PlacementScope.access$getParentWidth(placementScope) - placeable.width) - ((int) (jIntOffset >> 32)), IntOffset.m464getYimpl(jIntOffset));
                }
                long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
                placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (jIntOffset >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(jIntOffset)), 0.0f, null);
                break;
            case 5:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 6:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 7:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
            case 8:
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable, 0, 0);
                break;
            default:
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0);
                break;
        }
    }
}
