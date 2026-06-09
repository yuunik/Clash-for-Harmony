package androidx.compose.foundation.layout;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function5;
import kotlin.ranges.IntProgressionIterator;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RowColumnImplKt$rowColumnMeasurePolicy$1 implements MeasurePolicy {
    public final /* synthetic */ Function5 $arrangement;
    public final /* synthetic */ float $arrangementSpacing;
    public final /* synthetic */ ResultKt $crossAxisAlignment;
    public final /* synthetic */ int $crossAxisSize = 1;
    public final /* synthetic */ int $orientation;

    public RowColumnImplKt$rowColumnMeasurePolicy$1(int i, Function5 function5, float f, CrossAxisAlignment$VerticalCrossAxisAlignment crossAxisAlignment$VerticalCrossAxisAlignment) {
        this.$orientation = i;
        this.$arrangement = function5;
        this.$arrangementSpacing = f;
        this.$crossAxisAlignment = crossAxisAlignment$VerticalCrossAxisAlignment;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return ((Number) (this.$orientation == 1 ? ComposerImpl.C00342.INSTANCE$3 : ComposerImpl.C00342.INSTANCE$7).invoke(list, Integer.valueOf(i), Integer.valueOf(nodeCoordinator.mo30roundToPx0680j_4(this.$arrangementSpacing)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int maxIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return ((Number) (this.$orientation == 1 ? ComposerImpl.C00342.INSTANCE$4 : ComposerImpl.C00342.INSTANCE$8).invoke(list, Integer.valueOf(i), Integer.valueOf(nodeCoordinator.mo30roundToPx0680j_4(this.$arrangementSpacing)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int i;
        List list2;
        RowColumnParentData[] rowColumnParentDataArr;
        Placeable[] placeableArr;
        int i2;
        float f;
        int i3;
        int i4;
        int i5;
        int i6;
        RowColumnMeasurementHelper rowColumnMeasurementHelper;
        int i7;
        int i8;
        RowColumnParentData[] rowColumnParentDataArr2;
        List list3;
        int i9;
        RowColumnMeasurementHelper rowColumnMeasurementHelper2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Placeable[] placeableArr2 = new Placeable[list.size()];
        int i15 = this.$orientation;
        Function5 function5 = this.$arrangement;
        float f2 = this.$arrangementSpacing;
        RowColumnMeasurementHelper rowColumnMeasurementHelper3 = new RowColumnMeasurementHelper(i15, function5, f2, this.$crossAxisSize, this.$crossAxisAlignment, list, placeableArr2);
        int size = list.size();
        int iM453getMinWidthimpl = i15 == 1 ? Constraints.m453getMinWidthimpl(j) : Constraints.m452getMinHeightimpl(j);
        int iM451getMaxWidthimpl = i15 == 1 ? Constraints.m451getMaxWidthimpl(j) : Constraints.m450getMaxHeightimpl(j);
        int iM452getMinHeightimpl = i15 == 1 ? Constraints.m452getMinHeightimpl(j) : Constraints.m453getMinWidthimpl(j);
        int iM450getMaxHeightimpl = i15 == 1 ? Constraints.m450getMaxHeightimpl(j) : Constraints.m451getMaxWidthimpl(j);
        int iMo30roundToPx0680j_4 = measureScope.mo30roundToPx0680j_4(f2);
        int i16 = size + 0;
        int i17 = 0;
        int i18 = 0;
        float f3 = 0.0f;
        int i19 = 0;
        int iMin = 0;
        int iMax = 0;
        while (true) {
            i = rowColumnMeasurementHelper3.orientation;
            list2 = rowColumnMeasurementHelper3.measurables;
            rowColumnParentDataArr = rowColumnMeasurementHelper3.rowColumnParentData;
            placeableArr = rowColumnMeasurementHelper3.placeables;
            if (i17 >= size) {
                break;
            }
            Measurable measurable = (Measurable) list2.get(i17);
            float weight = Sui.getWeight(rowColumnParentDataArr[i17]);
            if (weight > 0.0f) {
                f3 += weight;
                i18++;
                i12 = i16;
            } else {
                Placeable placeableMo333measureBRTryo0 = placeableArr[i17];
                if (placeableMo333measureBRTryo0 == null) {
                    if (iM451getMaxWidthimpl == Integer.MAX_VALUE) {
                        i14 = 1;
                        i13 = Integer.MAX_VALUE;
                    } else {
                        i13 = iM451getMaxWidthimpl - i19;
                        i14 = 1;
                    }
                    long jConstraints = i15 == i14 ? Utf8.Constraints(0, i13, 0, iM450getMaxHeightimpl) : Utf8.Constraints(0, iM450getMaxHeightimpl, 0, i13);
                    i12 = i16;
                    placeableMo333measureBRTryo0 = measurable.mo333measureBRTryo0(jConstraints);
                } else {
                    i12 = i16;
                }
                iMin = Math.min(iMo30roundToPx0680j_4, (iM451getMaxWidthimpl - i19) - (i == 1 ? placeableMo333measureBRTryo0.width : placeableMo333measureBRTryo0.height));
                i19 = (i == 1 ? placeableMo333measureBRTryo0.width : placeableMo333measureBRTryo0.height) + iMin + i19;
                iMax = Math.max(iMax, i == 1 ? placeableMo333measureBRTryo0.height : placeableMo333measureBRTryo0.width);
                placeableArr[i17] = placeableMo333measureBRTryo0;
            }
            i17++;
            i16 = i12;
        }
        int i20 = i16;
        int i21 = iMax;
        if (i18 == 0) {
            i19 -= iMin;
            i4 = i20;
            i5 = iM452getMinHeightimpl;
            i6 = size;
            i7 = 0;
            rowColumnMeasurementHelper = rowColumnMeasurementHelper3;
        } else {
            int i22 = (i18 - 1) * iMo30roundToPx0680j_4;
            int i23 = (((f3 <= 0.0f || iM451getMaxWidthimpl == Integer.MAX_VALUE) ? iM453getMinWidthimpl : iM451getMaxWidthimpl) - i19) - i22;
            if (f3 > 0.0f) {
                f = i23 / f3;
                i2 = 0;
            } else {
                i2 = 0;
                f = 0.0f;
            }
            IntProgressionIterator it = Utf8.until(i2, size).iterator();
            int iRoundToInt = 0;
            while (true) {
                i3 = i21;
                if (!it.hasNext) {
                    break;
                }
                iRoundToInt = ResultKt.roundToInt(Sui.getWeight(rowColumnParentDataArr[it.nextInt()]) * f) + iRoundToInt;
                i21 = i3;
            }
            int i24 = i23 - iRoundToInt;
            i4 = i20;
            int iMax2 = i3;
            int i25 = 0;
            int i26 = 0;
            while (i25 < size) {
                if (placeableArr[i25] == null) {
                    list3 = list2;
                    Measurable measurable2 = (Measurable) list2.get(i25);
                    i8 = size;
                    RowColumnParentData rowColumnParentData = rowColumnParentDataArr[i25];
                    float weight2 = Sui.getWeight(rowColumnParentData);
                    if (!(weight2 > 0.0f)) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    int i27 = i24 < 0 ? -1 : i24 > 0 ? 1 : 0;
                    int i28 = i24 - i27;
                    rowColumnParentDataArr2 = rowColumnParentDataArr;
                    int iMax3 = Math.max(0, ResultKt.roundToInt(weight2 * f) + i27);
                    int i29 = (!(rowColumnParentData != null ? rowColumnParentData.fill : true) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3;
                    long jConstraints2 = i15 == 1 ? Utf8.Constraints(i29, iMax3, 0, iM450getMaxHeightimpl) : Utf8.Constraints(0, iM450getMaxHeightimpl, i29, iMax3);
                    i9 = iM452getMinHeightimpl;
                    rowColumnMeasurementHelper2 = rowColumnMeasurementHelper3;
                    Placeable placeableMo333measureBRTryo02 = measurable2.mo333measureBRTryo0(jConstraints2);
                    int i30 = (i == 1 ? placeableMo333measureBRTryo02.width : placeableMo333measureBRTryo02.height) + i26;
                    iMax2 = Math.max(iMax2, i == 1 ? placeableMo333measureBRTryo02.height : placeableMo333measureBRTryo02.width);
                    placeableArr[i25] = placeableMo333measureBRTryo02;
                    i26 = i30;
                    i24 = i28;
                } else {
                    i8 = size;
                    rowColumnParentDataArr2 = rowColumnParentDataArr;
                    list3 = list2;
                    i9 = iM452getMinHeightimpl;
                    rowColumnMeasurementHelper2 = rowColumnMeasurementHelper3;
                }
                i25++;
                rowColumnMeasurementHelper3 = rowColumnMeasurementHelper2;
                iM452getMinHeightimpl = i9;
                size = i8;
                list2 = list3;
                rowColumnParentDataArr = rowColumnParentDataArr2;
            }
            i5 = iM452getMinHeightimpl;
            i6 = size;
            rowColumnMeasurementHelper = rowColumnMeasurementHelper3;
            int i31 = i26 + i22;
            int i32 = iM451getMaxWidthimpl - i19;
            i21 = iMax2;
            i7 = i31 > i32 ? i32 : i31;
        }
        int iMax4 = Math.max(i19 + i7, iM453getMinWidthimpl);
        if (iM450getMaxHeightimpl == Integer.MAX_VALUE || rowColumnMeasurementHelper.crossAxisSize != 2) {
            i10 = 0;
            iM450getMaxHeightimpl = Math.max(i21, Math.max(i5, 0));
            i11 = i4;
        } else {
            i11 = i4;
            i10 = 0;
        }
        int[] iArr = new int[i11];
        for (int i33 = i10; i33 < i11; i33++) {
            iArr[i33] = i10;
        }
        int[] iArr2 = new int[i11];
        for (int i34 = i10; i34 < i11; i34++) {
            Placeable placeable = placeableArr[i34 + 0];
            iArr2[i34] = i == 1 ? placeable.width : placeable.height;
        }
        RowColumnMeasurementHelper rowColumnMeasurementHelper4 = rowColumnMeasurementHelper;
        rowColumnMeasurementHelper.arrangement.invoke(Integer.valueOf(iMax4), iArr2, measureScope.getLayoutDirection(), measureScope, iArr);
        RowColumnMeasureHelperResult rowColumnMeasureHelperResult = new RowColumnMeasureHelperResult(iM450getMaxHeightimpl, iMax4, i6, iArr);
        if (this.$orientation != 1) {
            int i35 = iM450getMaxHeightimpl;
            iM450getMaxHeightimpl = iMax4;
            iMax4 = i35;
        }
        return measureScope.layout(iMax4, iM450getMaxHeightimpl, EmptyMap.INSTANCE, new PaddingModifier$measure$1(rowColumnMeasurementHelper4, rowColumnMeasureHelperResult, measureScope, 3));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicHeight(NodeCoordinator nodeCoordinator, List list, int i) {
        return ((Number) (this.$orientation == 1 ? ComposerImpl.C00342.INSTANCE$5 : ComposerImpl.C00342.INSTANCE$9).invoke(list, Integer.valueOf(i), Integer.valueOf(nodeCoordinator.mo30roundToPx0680j_4(this.$arrangementSpacing)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int minIntrinsicWidth(NodeCoordinator nodeCoordinator, List list, int i) {
        return ((Number) (this.$orientation == 1 ? ComposerImpl.C00342.INSTANCE$6 : ComposerImpl.C00342.INSTANCE$10).invoke(list, Integer.valueOf(i), Integer.valueOf(nodeCoordinator.mo30roundToPx0680j_4(this.$arrangementSpacing)))).intValue();
    }
}
