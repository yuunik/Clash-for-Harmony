package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class RootMeasurePolicy$measure$4 extends Lambda implements Function1 {
    public final /* synthetic */ List $placeables;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RootMeasurePolicy$measure$4(int i, List list) {
        super(1);
        this.$r8$classId = i;
        this.$placeables = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        List list = this.$placeables;
        switch (i) {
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
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Function1) list.get(i2)).invoke(obj);
                }
                break;
            case 7:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 8:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 9:
                invoke((Placeable.PlacementScope) obj);
                break;
            case 10:
                invoke((Placeable.PlacementScope) obj);
                break;
            default:
                list.get(((Number) obj).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(androidx.compose.ui.layout.Placeable.PlacementScope r23) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.RootMeasurePolicy$measure$4.invoke(androidx.compose.ui.layout.Placeable$PlacementScope):void");
    }
}
