package androidx.compose.material3;

import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.geometry.Size;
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
import androidx.compose.ui.unit.LayoutDirection;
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
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {
    public final float animationProgress;
    public final Function1 onLabelMeasured;
    public final PaddingValuesImpl paddingValues;
    public final boolean singleLine;

    public OutlinedTextFieldMeasurePolicy(Function1 function1, boolean z, float f, PaddingValuesImpl paddingValuesImpl) {
        this.onLabelMeasured = function1;
        this.singleLine = z;
        this.animationProgress = f;
        this.paddingValues = paddingValuesImpl;
    }

    public final int intrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i, Function2 function2) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        for (Object obj2 : list) {
            if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) obj2), "TextField")) {
                ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = (ScrollState$Companion$Saver$1) function2;
                int iIntValue = ((Number) scrollState$Companion$Saver$1.invoke(obj2, Integer.valueOf(i))).intValue();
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
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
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
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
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
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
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
                int iIntValue5 = intrinsicMeasurable4 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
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
                return OutlinedTextFieldKt.m139access$calculateHeightO3s9Psw(iIntValue4, iIntValue3, iIntValue, iIntValue2, iIntValue5, intrinsicMeasurable5 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0, TextFieldImplKt.ZeroConstraints, nodeCoordinator.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int intrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i, ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        for (Object obj2 : list) {
            if (UnsignedKt.areEqual(TextFieldImplKt.getLayoutId((IntrinsicMeasurable) obj2), "TextField")) {
                int iIntValue = ((Number) scrollState$Companion$Saver$1.invoke(obj2, Integer.valueOf(i))).intValue();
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
                int iIntValue2 = intrinsicMeasurable != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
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
                int iIntValue3 = intrinsicMeasurable2 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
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
                int iIntValue4 = intrinsicMeasurable3 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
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
                return OutlinedTextFieldKt.m140access$calculateWidthO3s9Psw(iIntValue4, iIntValue3, iIntValue, iIntValue2, intrinsicMeasurable4 != null ? ((Number) scrollState$Companion$Saver$1.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0, this.animationProgress < 1.0f, TextFieldImplKt.ZeroConstraints, nodeCoordinator.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicHeight(nodeCoordinator, list, i, ScrollState$Companion$Saver$1.INSTANCE$25);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicWidth(nodeCoordinator, list, i, ScrollState$Companion$Saver$1.INSTANCE$26);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(final MeasureScope measureScope, List list, long j) {
        Object next;
        Object next2;
        Object next3;
        Object obj;
        Object next4;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        PaddingValuesImpl paddingValuesImpl = outlinedTextFieldMeasurePolicy.paddingValues;
        int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(paddingValuesImpl.bottom);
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
        Placeable placeableMo333measureBRTryo0 = measurable != null ? measurable.mo333measureBRTryo0(jM444copyZbe2FdA$default) : null;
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
        Placeable placeableMo333measureBRTryo02 = measurable2 != null ? measurable2.mo333measureBRTryo0(Utf8.m641offsetNN6EwU$default(-iWidthOrZero, 0, 2, jM444copyZbe2FdA$default)) : null;
        int iWidthOrZero2 = TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo02) + iWidthOrZero;
        int iMax2 = Math.max(iMax, TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo02));
        boolean z = outlinedTextFieldMeasurePolicy.animationProgress < 1.0f;
        int iMo30roundToPx0680j_42 = measureScope.mo30roundToPx0680j_4(paddingValuesImpl.m54calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection())) + measureScope.mo30roundToPx0680j_4(paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection()));
        int i = z ? (-iWidthOrZero2) - iMo30roundToPx0680j_42 : -iMo30roundToPx0680j_42;
        int i2 = -iMo30roundToPx0680j_4;
        long jM640offsetNN6EwU = Utf8.m640offsetNN6EwU(i, i2, jM444copyZbe2FdA$default);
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
        final Placeable placeableMo333measureBRTryo03 = measurable3 != null ? measurable3.mo333measureBRTryo0(jM640offsetNN6EwU) : null;
        if (placeableMo333measureBRTryo03 != null) {
            outlinedTextFieldMeasurePolicy.onLabelMeasured.invoke(new Size(_UtilKt.Size(placeableMo333measureBRTryo03.width, placeableMo333measureBRTryo03.height)));
        }
        int iMax3 = Math.max(TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo03) / 2, measureScope.mo30roundToPx0680j_4(paddingValuesImpl.top));
        long jM444copyZbe2FdA$default2 = Constraints.m444copyZbe2FdA$default(Utf8.m640offsetNN6EwU(-iWidthOrZero2, i2 - iMax3, j), 0, 0, 0, 0, 11);
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            Measurable measurable4 = (Measurable) it4.next();
            Iterator it5 = it4;
            if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable4), "TextField")) {
                final Placeable placeableMo333measureBRTryo04 = measurable4.mo333measureBRTryo0(jM444copyZbe2FdA$default2);
                long jM444copyZbe2FdA$default3 = Constraints.m444copyZbe2FdA$default(jM444copyZbe2FdA$default2, 0, 0, 0, 0, 14);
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
                Placeable placeableMo333measureBRTryo05 = measurable5 != null ? measurable5.mo333measureBRTryo0(jM444copyZbe2FdA$default3) : null;
                long jM444copyZbe2FdA$default4 = Constraints.m444copyZbe2FdA$default(Utf8.m641offsetNN6EwU$default(0, -Math.max(iMax2, Math.max(TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo04), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo05)) + iMax3 + iMo30roundToPx0680j_4), 1, jM444copyZbe2FdA$default), 0, 0, 0, 0, 11);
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
                Placeable placeableMo333measureBRTryo06 = measurable6 != null ? measurable6.mo333measureBRTryo0(jM444copyZbe2FdA$default4) : null;
                int iHeightOrZero = TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo06);
                final int iM140access$calculateWidthO3s9Psw = OutlinedTextFieldKt.m140access$calculateWidthO3s9Psw(TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo0), TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo02), placeableMo333measureBRTryo04.width, TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo03), TextFieldImplKt.widthOrZero(placeableMo333measureBRTryo05), z, j, measureScope.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                final int iM139access$calculateHeightO3s9Psw = OutlinedTextFieldKt.m139access$calculateHeightO3s9Psw(TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo0), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo02), placeableMo333measureBRTryo04.height, TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo03), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo05), TextFieldImplKt.heightOrZero(placeableMo333measureBRTryo06), j, measureScope.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                int i3 = iM139access$calculateHeightO3s9Psw - iHeightOrZero;
                Iterator it9 = list.iterator();
                while (it9.hasNext()) {
                    Measurable measurable7 = (Measurable) it9.next();
                    if (UnsignedKt.areEqual(LayoutKt.getLayoutId(measurable7), "Container")) {
                        final Placeable placeableMo333measureBRTryo07 = measurable7.mo333measureBRTryo0(Utf8.Constraints(iM140access$calculateWidthO3s9Psw != Integer.MAX_VALUE ? iM140access$calculateWidthO3s9Psw : 0, iM140access$calculateWidthO3s9Psw, i3 != Integer.MAX_VALUE ? i3 : 0, i3));
                        final Placeable placeable = placeableMo333measureBRTryo0;
                        final Placeable placeable2 = placeableMo333measureBRTryo02;
                        final Placeable placeable3 = placeableMo333measureBRTryo05;
                        final Placeable placeable4 = placeableMo333measureBRTryo06;
                        return measureScope.layout(iM140access$calculateWidthO3s9Psw, iM139access$calculateHeightO3s9Psw, EmptyMap.INSTANCE, new Function1() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj2;
                                OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy2 = this;
                                float f = outlinedTextFieldMeasurePolicy2.animationProgress;
                                MeasureScope measureScope2 = measureScope;
                                float density = measureScope2.getDensity();
                                LayoutDirection layoutDirection = measureScope2.getLayoutDirection();
                                float f2 = OutlinedTextFieldKt.OutlinedTextFieldInnerPadding;
                                Placeable.PlacementScope.m346place70tqf50$default(placementScope, placeableMo333measureBRTryo07, IntOffset.Zero);
                                Placeable placeable5 = placeable4;
                                int iHeightOrZero2 = iM139access$calculateHeightO3s9Psw - TextFieldImplKt.heightOrZero(placeable5);
                                PaddingValuesImpl paddingValuesImpl2 = outlinedTextFieldMeasurePolicy2.paddingValues;
                                int iRoundToInt = ResultKt.roundToInt(paddingValuesImpl2.top * density);
                                int iRoundToInt2 = ResultKt.roundToInt(Sui.calculateStartPadding(paddingValuesImpl2, layoutDirection) * density);
                                float f3 = density * TextFieldImplKt.HorizontalIconPadding;
                                Placeable placeable6 = placeable;
                                if (placeable6 != null) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable6, 0, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable6.height) / 2.0f)));
                                }
                                Placeable placeable7 = placeable2;
                                if (placeable7 != null) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable7, iM140access$calculateWidthO3s9Psw - placeable7.width, ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable7.height) / 2.0f)));
                                }
                                boolean z2 = outlinedTextFieldMeasurePolicy2.singleLine;
                                Placeable placeable8 = placeableMo333measureBRTryo03;
                                if (placeable8 != null) {
                                    float f4 = 1 - f;
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable8, ResultKt.roundToInt(placeable6 == null ? 0.0f : (TextFieldImplKt.widthOrZero(placeable6) - f3) * f4) + iRoundToInt2, ResultKt.roundToInt(((z2 ? ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable8.height) / 2.0f)) : iRoundToInt) * f4) - ((placeable8.height / 2) * f)));
                                }
                                Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo333measureBRTryo04, TextFieldImplKt.widthOrZero(placeable6), Math.max(z2 ? ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - r3.height) / 2.0f)) : iRoundToInt, TextFieldImplKt.heightOrZero(placeable8) / 2));
                                Placeable placeable9 = placeable3;
                                if (placeable9 != null) {
                                    if (z2) {
                                        iRoundToInt = ResultKt.roundToInt((1 + 0.0f) * ((iHeightOrZero2 - placeable9.height) / 2.0f));
                                    }
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable9, TextFieldImplKt.widthOrZero(placeable6), iRoundToInt);
                                }
                                if (placeable5 != null) {
                                    Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, 0, iHeightOrZero2);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            outlinedTextFieldMeasurePolicy = this;
            it4 = it5;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicHeight(nodeCoordinator, list, i, ScrollState$Companion$Saver$1.INSTANCE$27);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return intrinsicWidth(nodeCoordinator, list, i, ScrollState$Companion$Saver$1.INSTANCE$28);
    }
}
