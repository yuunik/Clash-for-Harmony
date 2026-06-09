package androidx.compose.ui.layout;

import androidx.compose.ui.draw.PainterModifierNode$measure$1;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class RootMeasurePolicy extends LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final RootMeasurePolicy INSTANCE = new RootMeasurePolicy();

    public RootMeasurePolicy() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iM632constrainHeightK40F9xA;
        Function1 painterModifierNode$measure$1;
        int iM453getMinWidthimpl;
        boolean zIsEmpty = list.isEmpty();
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        if (zIsEmpty) {
            iM453getMinWidthimpl = Constraints.m453getMinWidthimpl(j);
            iM632constrainHeightK40F9xA = Constraints.m452getMinHeightimpl(j);
            painterModifierNode$measure$1 = FocusProperties$exit$1.INSTANCE$21;
        } else {
            int i = 0;
            if (list.size() != 1) {
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    arrayList.add(((Measurable) list.get(i2)).mo333measureBRTryo0(j));
                }
                int size2 = arrayList.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    Placeable placeable = (Placeable) arrayList.get(i3);
                    iMax = Math.max(placeable.width, iMax);
                    iMax2 = Math.max(placeable.height, iMax2);
                }
                return measureScope.layout(Utf8.m633constrainWidthK40F9xA(j, iMax), Utf8.m632constrainHeightK40F9xA(j, iMax2), emptyMap, new RootMeasurePolicy$measure$4(i, arrayList));
            }
            Placeable placeableMo333measureBRTryo0 = ((Measurable) list.get(0)).mo333measureBRTryo0(j);
            int iM633constrainWidthK40F9xA = Utf8.m633constrainWidthK40F9xA(j, placeableMo333measureBRTryo0.width);
            iM632constrainHeightK40F9xA = Utf8.m632constrainHeightK40F9xA(j, placeableMo333measureBRTryo0.height);
            painterModifierNode$measure$1 = new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 8);
            iM453getMinWidthimpl = iM633constrainWidthK40F9xA;
        }
        return measureScope.layout(iM453getMinWidthimpl, iM632constrainHeightK40F9xA, emptyMap, painterModifierNode$measure$1);
    }
}
