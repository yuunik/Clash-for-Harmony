package androidx.compose.ui.layout;

import androidx.compose.ui.node.NodeMeasuringIntrinsics$IntrinsicMinMax;
import androidx.compose.ui.node.NodeMeasuringIntrinsics$IntrinsicWidthHeight;
import androidx.compose.ui.unit.Constraints;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultIntrinsicMeasurable implements Measurable {
    public final /* synthetic */ int $r8$classId = 0;
    public final IntrinsicMeasurable measurable;
    public final Enum minMax;
    public final Enum widthHeight;

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMinMax intrinsicMinMax, IntrinsicWidthHeight intrinsicWidthHeight) {
        this.measurable = intrinsicMeasurable;
        this.minMax = intrinsicMinMax;
        this.widthHeight = intrinsicWidthHeight;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final Object getParentData() {
        int i = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        switch (i) {
        }
        return intrinsicMeasurable.getParentData();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicHeight(int i) {
        int i2 = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        switch (i2) {
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int maxIntrinsicWidth(int i) {
        int i2 = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        switch (i2) {
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.layout.Measurable
    /* JADX INFO: renamed from: measure-BRTryo0, reason: not valid java name */
    public final Placeable mo333measureBRTryo0(long j) {
        int i = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        Enum r2 = this.minMax;
        Enum r3 = this.widthHeight;
        switch (i) {
            case 0:
                IntrinsicWidthHeight intrinsicWidthHeight = (IntrinsicWidthHeight) r3;
                IntrinsicWidthHeight intrinsicWidthHeight2 = IntrinsicWidthHeight.Width;
                IntrinsicMinMax intrinsicMinMax = IntrinsicMinMax.Max;
                IntrinsicMinMax intrinsicMinMax2 = (IntrinsicMinMax) r2;
                if (intrinsicWidthHeight == intrinsicWidthHeight2) {
                    int iM450getMaxHeightimpl = Constraints.m450getMaxHeightimpl(j);
                    return new FixedSizeIntrinsicsPlaceable(intrinsicMinMax2 == intrinsicMinMax ? intrinsicMeasurable.maxIntrinsicWidth(iM450getMaxHeightimpl) : intrinsicMeasurable.minIntrinsicWidth(iM450getMaxHeightimpl), Constraints.m450getMaxHeightimpl(j), 0);
                }
                int iM451getMaxWidthimpl = Constraints.m451getMaxWidthimpl(j);
                return new FixedSizeIntrinsicsPlaceable(Constraints.m451getMaxWidthimpl(j), intrinsicMinMax2 == intrinsicMinMax ? intrinsicMeasurable.maxIntrinsicHeight(iM451getMaxWidthimpl) : intrinsicMeasurable.minIntrinsicHeight(iM451getMaxWidthimpl), 0);
            case 1:
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight = (MeasuringIntrinsics$IntrinsicWidthHeight) r3;
                MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight2 = MeasuringIntrinsics$IntrinsicWidthHeight.Width;
                MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax = MeasuringIntrinsics$IntrinsicMinMax.Max;
                MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax2 = (MeasuringIntrinsics$IntrinsicMinMax) r2;
                if (measuringIntrinsics$IntrinsicWidthHeight == measuringIntrinsics$IntrinsicWidthHeight2) {
                    int iM450getMaxHeightimpl2 = Constraints.m450getMaxHeightimpl(j);
                    return new FixedSizeIntrinsicsPlaceable(measuringIntrinsics$IntrinsicMinMax2 == measuringIntrinsics$IntrinsicMinMax ? intrinsicMeasurable.maxIntrinsicWidth(iM450getMaxHeightimpl2) : intrinsicMeasurable.minIntrinsicWidth(iM450getMaxHeightimpl2), Constraints.m450getMaxHeightimpl(j), 1);
                }
                int iM451getMaxWidthimpl2 = Constraints.m451getMaxWidthimpl(j);
                return new FixedSizeIntrinsicsPlaceable(Constraints.m451getMaxWidthimpl(j), measuringIntrinsics$IntrinsicMinMax2 == measuringIntrinsics$IntrinsicMinMax ? intrinsicMeasurable.maxIntrinsicHeight(iM451getMaxWidthimpl2) : intrinsicMeasurable.minIntrinsicHeight(iM451getMaxWidthimpl2), 1);
            default:
                NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight = (NodeMeasuringIntrinsics$IntrinsicWidthHeight) r3;
                NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight2 = NodeMeasuringIntrinsics$IntrinsicWidthHeight.Width;
                NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = NodeMeasuringIntrinsics$IntrinsicMinMax.Max;
                NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax2 = (NodeMeasuringIntrinsics$IntrinsicMinMax) r2;
                if (nodeMeasuringIntrinsics$IntrinsicWidthHeight == nodeMeasuringIntrinsics$IntrinsicWidthHeight2) {
                    int iM450getMaxHeightimpl3 = Constraints.m450getMaxHeightimpl(j);
                    return new FixedSizeIntrinsicsPlaceable(nodeMeasuringIntrinsics$IntrinsicMinMax2 == nodeMeasuringIntrinsics$IntrinsicMinMax ? intrinsicMeasurable.maxIntrinsicWidth(iM450getMaxHeightimpl3) : intrinsicMeasurable.minIntrinsicWidth(iM450getMaxHeightimpl3), Constraints.m450getMaxHeightimpl(j), 2);
                }
                int iM451getMaxWidthimpl3 = Constraints.m451getMaxWidthimpl(j);
                return new FixedSizeIntrinsicsPlaceable(Constraints.m451getMaxWidthimpl(j), nodeMeasuringIntrinsics$IntrinsicMinMax2 == nodeMeasuringIntrinsics$IntrinsicMinMax ? intrinsicMeasurable.maxIntrinsicHeight(iM451getMaxWidthimpl3) : intrinsicMeasurable.minIntrinsicHeight(iM451getMaxWidthimpl3), 2);
        }
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicHeight(int i) {
        int i2 = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        switch (i2) {
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasurable
    public final int minIntrinsicWidth(int i) {
        int i2 = this.$r8$classId;
        IntrinsicMeasurable intrinsicMeasurable = this.measurable;
        switch (i2) {
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, MeasuringIntrinsics$IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax, MeasuringIntrinsics$IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight) {
        this.measurable = intrinsicMeasurable;
        this.minMax = measuringIntrinsics$IntrinsicMinMax;
        this.widthHeight = measuringIntrinsics$IntrinsicWidthHeight;
    }

    public DefaultIntrinsicMeasurable(IntrinsicMeasurable intrinsicMeasurable, NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax, NodeMeasuringIntrinsics$IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight) {
        this.measurable = intrinsicMeasurable;
        this.minMax = nodeMeasuringIntrinsics$IntrinsicMinMax;
        this.widthHeight = nodeMeasuringIntrinsics$IntrinsicWidthHeight;
    }
}
