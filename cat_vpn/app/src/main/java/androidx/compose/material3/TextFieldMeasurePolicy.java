package androidx.compose.material3;

import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldMeasurePolicy implements MeasurePolicy {
    public final float animationProgress;
    public final PaddingValuesImpl paddingValues;
    public final boolean singleLine;

    public TextFieldMeasurePolicy(boolean z, float f, PaddingValuesImpl paddingValuesImpl) {
        this.singleLine = z;
        this.animationProgress = f;
        this.paddingValues = paddingValuesImpl;
    }

    public static int intrinsicWidth(List list, int i, CombinedModifier.AnonymousClass1 anonymousClass1) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        for (Object obj2 : list) {
            if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) obj2), "TextField")) {
                int iIntValue = ((Number) anonymousClass1.invoke(obj2, Integer.valueOf(i))).intValue();
                Iterator it = list.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next), "Label")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) next;
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) anonymousClass1.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next2), "Trailing")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) next2;
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) anonymousClass1.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next3), "Leading")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) next3;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) anonymousClass1.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next4 = it4.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next4), "Hint")) {
                        obj = next4;
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) obj;
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) anonymousClass1.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
                long j = TextFieldImplKt.ZeroConstraints;
                float f = TextFieldKt.FirstBaselineOffset;
                return Math.max(Math.max(iIntValue, Math.max(iIntValue2, iIntValue5)) + iIntValue4 + iIntValue3, Constraints.m453getMinWidthimpl(j));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int intrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i, Function2 function2) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        for (Object obj2 : list) {
            if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) obj2), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj2, Integer.valueOf(i))).intValue();
                Iterator it = list.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next), "Label")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) next;
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next2), "Trailing")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) next2;
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next3), "Leading")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) next3;
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it4.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next4), "Hint")) {
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) next4;
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next5 = it5.next();
                    if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) next5), "Supporting")) {
                        obj = next5;
                        break;
                    }
                }
                IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) obj;
                return TextFieldKt.m159access$calculateHeightjCXOeKk(iIntValue, iIntValue2 > 0, iIntValue2, iIntValue4, iIntValue3, iIntValue5, intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0, TextFieldImplKt.ZeroConstraints, nodeCoordinator.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicHeight(nodeCoordinator, list, i, ScrollState$Companion$Saver$1.INSTANCE$29);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicWidth(list, i, CombinedModifier.AnonymousClass1.INSTANCE$1);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        Object next;
        Object next2;
        Object next3;
        int i;
        Object obj;
        Object next4;
        TextFieldMeasurePolicy textFieldMeasurePolicy = this;
        PaddingValuesImpl paddingValuesImpl = textFieldMeasurePolicy.paddingValues;
        final int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(paddingValuesImpl.top);
        int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(paddingValuesImpl.bottom);
        final int iMo30roundToPx0680j_43 = measureScope.mo30roundToPx0680j_4(TextFieldKt.TextFieldTopPadding);
        long jM444copyZbe2FdA$default = Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 10);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next), "Leading")) {
                break;
            }
        }
        Measurable measurable = (Measurable) next;
        final Placeable placeableMo333measureBRTryo0 = measurable != null ? measurable.mo333measureBRTryo0(jM444copyZbe2FdA$default) : null;
        int iWidthOrZero = TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo0) + 0;
        int iMax = Math.max(0, TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo0));
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next2), "Trailing")) {
                break;
            }
        }
        Measurable measurable2 = (Measurable) next2;
        final Placeable placeableMo333measureBRTryo02 = measurable2 != null ? measurable2.mo333measureBRTryo0(Utf8.m641offsetNN6EwU$default(-iWidthOrZero, 0, 2, jM444copyZbe2FdA$default)) : null;
        int iWidthOrZero2 = TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo02) + iWidthOrZero;
        int iMax2 = Math.max(iMax, TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo02));
        int i2 = -iWidthOrZero2;
        long jM640offsetNN6EwU = Utf8.m640offsetNN6EwU(i2, -iMo30roundToPx0680j_42, jM444copyZbe2FdA$default);
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next3), "Label")) {
                break;
            }
        }
        Measurable measurable3 = (Measurable) next3;
        Placeable placeableMo333measureBRTryo03 = measurable3 != null ? measurable3.mo333measureBRTryo0(jM640offsetNN6EwU) : null;
        if (placeableMo333measureBRTryo03 != null) {
            i = placeableMo333measureBRTryo03.get(AlignmentLineKt.LastBaseline);
            if (i == Integer.MIN_VALUE) {
                i = placeableMo333measureBRTryo03.height;
            }
        } else {
            i = 0;
        }
        final int iMax3 = Math.max(i, iMo30roundToPx0680j_4);
        int i3 = placeableMo333measureBRTryo03 != null ? iMax3 + iMo30roundToPx0680j_43 : iMo30roundToPx0680j_4;
        long jM640offsetNN6EwU2 = Utf8.m640offsetNN6EwU(i2, (-i3) - iMo30roundToPx0680j_42, Constraints.m444copyZbe2FdA$default(j, 0, 0, 0, 0, 11));
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            Measurable measurable4 = (Measurable) it4.next();
            Iterator it5 = it4;
            if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable4), "TextField")) {
                final Placeable placeableMo333measureBRTryo04 = measurable4.mo333measureBRTryo0(jM640offsetNN6EwU2);
                long jM444copyZbe2FdA$default2 = Constraints.m444copyZbe2FdA$default(jM640offsetNN6EwU2, 0, 0, 0, 0, 14);
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next5 = it6.next();
                    Iterator it7 = it6;
                    if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next5), "Hint")) {
                        obj = next5;
                        break;
                    }
                    it6 = it7;
                }
                Measurable measurable5 = (Measurable) obj;
                Placeable placeableMo333measureBRTryo05 = measurable5 != null ? measurable5.mo333measureBRTryo0(jM444copyZbe2FdA$default2) : null;
                long jM444copyZbe2FdA$default3 = Constraints.m444copyZbe2FdA$default(Utf8.m641offsetNN6EwU$default(0, -Math.max(iMax2, Math.max(TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo04), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo05)) + i3 + iMo30roundToPx0680j_42), 1, jM444copyZbe2FdA$default), 0, 0, 0, 0, 11);
                Iterator it8 = list.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it8.next();
                    if (UnsignedKt.areEqual(LayoutKt.getLayoutId((Measurable) next4), "Supporting")) {
                        break;
                    }
                }
                Measurable measurable6 = (Measurable) next4;
                final Placeable placeableMo333measureBRTryo06 = measurable6 != null ? measurable6.mo333measureBRTryo0(jM444copyZbe2FdA$default3) : null;
                int iHeightOrZero = TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo06);
                final int iMax4 = Math.max(Math.max(placeableMo333measureBRTryo04.width, Math.max(TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo03), TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo05))) + TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo0) + TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo02), Constraints.m453getMinWidthimpl(j));
                final int iM159access$calculateHeightjCXOeKk = TextFieldKt.m159access$calculateHeightjCXOeKk(placeableMo333measureBRTryo04.height, placeableMo333measureBRTryo03 != null, iMax3, TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo0), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo02), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo05), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo06), j, measureScope.getDensity(), textFieldMeasurePolicy.paddingValues);
                int i4 = iM159access$calculateHeightjCXOeKk - iHeightOrZero;
                Iterator it9 = list.iterator();
                while (it9.hasNext()) {
                    Measurable measurable7 = (Measurable) it9.next();
                    if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable7), "Container")) {
                        final Placeable placeableMo333measureBRTryo07 = measurable7.mo333measureBRTryo0(Utf8.Constraints(iMax4 != Integer.MAX_VALUE ? iMax4 : 0, iMax4, i4 != Integer.MAX_VALUE ? i4 : 0, i4));
                        final Placeable placeable = placeableMo333measureBRTryo03;
                        final int i5 = i;
                        final Placeable placeable2 = placeableMo333measureBRTryo05;
                        return measureScope.layout(iMax4, iM159access$calculateHeightjCXOeKk, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int iRoundToInt;
                                int iRoundToInt2;
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj2;
                                Placeable placeable3 = placeableMo333measureBRTryo07;
                                Placeable placeable4 = placeableMo333measureBRTryo04;
                                MeasureScope measureScope2 = measureScope;
                                Placeable placeable5 = placeableMo333measureBRTryo06;
                                Placeable placeable6 = placeableMo333measureBRTryo02;
                                Placeable placeable7 = placeableMo333measureBRTryo0;
                                Placeable placeable8 = placeable2;
                                int i6 = iM159access$calculateHeightjCXOeKk;
                                int i7 = iMax4;
                                TextFieldMeasurePolicy textFieldMeasurePolicy2 = this;
                                Placeable placeable9 = placeable;
                                if (placeable9 != null) {
                                    int i8 = iMo30roundToPx0680j_4 - i5;
                                    if (i8 < 0) {
                                        i8 = 0;
                                    }
                                    boolean z = textFieldMeasurePolicy2.singleLine;
                                    int i9 = iMax3 + iMo30roundToPx0680j_43;
                                    float density = measureScope2.getDensity();
                                    float f = TextFieldKt.FirstBaselineOffset;
                                    Placeable.PlacementScope.m346place70tqf50$default(placementScope, placeable3, IntOffset.Zero);
                                    int iHeightOrZero2 = i6 - TextFieldImplKt.heightOrZero(placeable5);
                                    if (placeable7 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable7, 0, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable7.height) / 2.0f)));
                                    }
                                    if (placeable6 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable6, i7 - placeable6.width, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable6.height) / 2.0f)));
                                    }
                                    if (z) {
                                        iRoundToInt2 = ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable9.height) / 2.0f));
                                    } else {
                                        iRoundToInt2 = ResultKt.roundToInt(TextFieldImplKt.TextFieldPadding * density);
                                    }
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable9, TextFieldImplKt.widthOrZero(placeable7), iRoundToInt2 - ResultKt.roundToInt((iRoundToInt2 - i8) * textFieldMeasurePolicy2.animationProgress));
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, TextFieldImplKt.widthOrZero(placeable7), i9);
                                    if (placeable8 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, TextFieldImplKt.widthOrZero(placeable7), i9);
                                    }
                                    if (placeable5 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, iHeightOrZero2);
                                    }
                                } else {
                                    boolean z2 = textFieldMeasurePolicy2.singleLine;
                                    float density2 = measureScope2.getDensity();
                                    float f2 = TextFieldKt.FirstBaselineOffset;
                                    Placeable.PlacementScope.m346place70tqf50$default(placementScope, placeable3, IntOffset.Zero);
                                    int iHeightOrZero3 = i6 - TextFieldImplKt.heightOrZero(placeable5);
                                    int iRoundToInt3 = ResultKt.roundToInt(textFieldMeasurePolicy2.paddingValues.top * density2);
                                    if (placeable7 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable7, 0, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero3 - placeable7.height) / 2.0f)));
                                    }
                                    if (placeable6 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable6, i7 - placeable6.width, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero3 - placeable6.height) / 2.0f)));
                                    }
                                    if (z2) {
                                        iRoundToInt = ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero3 - placeable4.height) / 2.0f));
                                    } else {
                                        iRoundToInt = iRoundToInt3;
                                    }
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, TextFieldImplKt.widthOrZero(placeable7), iRoundToInt);
                                    if (placeable8 != null) {
                                        if (z2) {
                                            iRoundToInt3 = ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero3 - placeable8.height) / 2.0f));
                                        }
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, TextFieldImplKt.widthOrZero(placeable7), iRoundToInt3);
                                    }
                                    if (placeable5 != null) {
                                        Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, iHeightOrZero3);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            textFieldMeasurePolicy = this;
            it4 = it5;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicHeight(nodeCoordinator, list, i, CombinedModifier.AnonymousClass1.INSTANCE$2);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicWidth(list, i, CombinedModifier.AnonymousClass1.INSTANCE$3);
    }
}
