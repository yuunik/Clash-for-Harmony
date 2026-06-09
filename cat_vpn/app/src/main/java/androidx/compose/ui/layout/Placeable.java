package androidx.compose.ui.layout;

import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class Placeable implements Measured {
    public int height;
    public long measuredSize = UnsignedKt.IntSize(0, 0);
    public long measurementConstraints = PlaceableKt.DefaultConstraints;
    public int width;

    public abstract class PlacementScope {
        public static final Companion Companion = new Companion();
        public static LayoutDirection parentLayoutDirection = LayoutDirection.Ltr;
        public static int parentWidth;

        public final class Companion extends PlacementScope {
            public static final boolean access$configureForPlacingForAlignment(LookaheadCapablePlaceable lookaheadCapablePlaceable) {
                boolean z = false;
                if (lookaheadCapablePlaceable == null) {
                    return false;
                }
                boolean z2 = lookaheadCapablePlaceable.isPlacingForAlignment;
                LookaheadCapablePlaceable parent = lookaheadCapablePlaceable.getParent();
                if (parent != null && parent.isPlacingForAlignment) {
                    z = true;
                }
                if (z) {
                    lookaheadCapablePlaceable.isPlacingForAlignment = true;
                }
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = lookaheadCapablePlaceable.getLayoutNode().layoutDelegate;
                if (!lookaheadCapablePlaceable.isPlacingForAlignment && !lookaheadCapablePlaceable.isShallowPlacing) {
                    lookaheadCapablePlaceable.getCoordinates();
                }
                return z2;
            }
        }

        public static final int access$getParentWidth(PlacementScope placementScope) {
            ((Companion) placementScope).getClass();
            return parentWidth;
        }

        public static void place$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            placementScope.getClass();
            long jIntOffset = ResultKt.IntOffset(i, i2);
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (jIntOffset >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(jIntOffset)), 0.0f, null);
        }

        /* JADX INFO: renamed from: place-70tqf50, reason: not valid java name */
        public static void m345place70tqf50(Placeable placeable, long j, float f) {
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (j >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(j)), f, null);
        }

        /* JADX INFO: renamed from: place-70tqf50$default, reason: not valid java name */
        public static /* synthetic */ void m346place70tqf50$default(PlacementScope placementScope, Placeable placeable, long j) {
            placementScope.getClass();
            m345place70tqf50(placeable, j, 0.0f);
        }

        public static void placeRelative$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            placementScope.getClass();
            long jIntOffset = ResultKt.IntOffset(i, i2);
            if (parentLayoutDirection != LayoutDirection.Ltr && access$getParentWidth(placementScope) != 0) {
                jIntOffset = ResultKt.IntOffset((access$getParentWidth(placementScope) - placeable.width) - ((int) (jIntOffset >> 32)), IntOffset.m464getYimpl(jIntOffset));
            }
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (jIntOffset >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(jIntOffset)), 0.0f, null);
        }

        public static void placeRelativeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2) {
            int i3 = PlaceableKt.$r8$clinit;
            FocusProperties$exit$1 focusProperties$exit$1 = FocusProperties$exit$1.INSTANCE$20;
            placementScope.getClass();
            long jIntOffset = ResultKt.IntOffset(i, i2);
            if (parentLayoutDirection != LayoutDirection.Ltr && access$getParentWidth(placementScope) != 0) {
                jIntOffset = ResultKt.IntOffset((access$getParentWidth(placementScope) - placeable.width) - ((int) (jIntOffset >> 32)), IntOffset.m464getYimpl(jIntOffset));
            }
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (jIntOffset >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(jIntOffset)), 0.0f, focusProperties$exit$1);
        }

        /* JADX INFO: renamed from: placeRelativeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static void m347placeRelativeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j) {
            int i = PlaceableKt.$r8$clinit;
            FocusProperties$exit$1 focusProperties$exit$1 = FocusProperties$exit$1.INSTANCE$20;
            placementScope.getClass();
            if (parentLayoutDirection != LayoutDirection.Ltr && access$getParentWidth(placementScope) != 0) {
                j = ResultKt.IntOffset((access$getParentWidth(placementScope) - placeable.width) - ((int) (j >> 32)), IntOffset.m464getYimpl(j));
            }
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (j >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(j)), 0.0f, focusProperties$exit$1);
        }

        public static void placeWithLayer$default(PlacementScope placementScope, Placeable placeable, int i, int i2, Function1 function1, int i3) {
            if ((i3 & 8) != 0) {
                int i4 = PlaceableKt.$r8$clinit;
                function1 = FocusProperties$exit$1.INSTANCE$20;
            }
            placementScope.getClass();
            long jIntOffset = ResultKt.IntOffset(i, i2);
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (jIntOffset >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(jIntOffset)), 0.0f, function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM, reason: not valid java name */
        public static void m348placeWithLayeraW9wM(Placeable placeable, long j, float f, Function1 function1) {
            long jM342getApparentToRealOffsetnOccac = placeable.m342getApparentToRealOffsetnOccac();
            placeable.mo334placeAtf8xVGno(ResultKt.IntOffset(((int) (j >> 32)) + ((int) (jM342getApparentToRealOffsetnOccac >> 32)), IntOffset.m464getYimpl(jM342getApparentToRealOffsetnOccac) + IntOffset.m464getYimpl(j)), f, function1);
        }

        /* JADX INFO: renamed from: placeWithLayer-aW-9-wM$default, reason: not valid java name */
        public static /* synthetic */ void m349placeWithLayeraW9wM$default(PlacementScope placementScope, Placeable placeable, long j) {
            int i = PlaceableKt.$r8$clinit;
            FocusProperties$exit$1 focusProperties$exit$1 = FocusProperties$exit$1.INSTANCE$20;
            placementScope.getClass();
            m348placeWithLayeraW9wM(placeable, j, 0.0f, focusProperties$exit$1);
        }
    }

    /* JADX INFO: renamed from: getApparentToRealOffset-nOcc-ac, reason: not valid java name */
    public final long m342getApparentToRealOffsetnOccac() {
        int i = this.width;
        long j = this.measuredSize;
        int i2 = IntSize.$r8$clinit;
        return ResultKt.IntOffset((i - ((int) (j >> 32))) / 2, (this.height - IntSize.m468getHeightimpl(j)) / 2);
    }

    public int getMeasuredHeight() {
        return IntSize.m468getHeightimpl(this.measuredSize);
    }

    public int getMeasuredWidth() {
        long j = this.measuredSize;
        int i = IntSize.$r8$clinit;
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: placeAt-f8xVGno */
    public abstract void mo334placeAtf8xVGno(long j, float f, Function1 function1);

    public final void recalculateWidthAndHeight() {
        long j = this.measuredSize;
        int i = IntSize.$r8$clinit;
        this.width = Utf8.coerceIn((int) (j >> 32), Constraints.m453getMinWidthimpl(this.measurementConstraints), Constraints.m451getMaxWidthimpl(this.measurementConstraints));
        this.height = Utf8.coerceIn(IntSize.m468getHeightimpl(this.measuredSize), Constraints.m452getMinHeightimpl(this.measurementConstraints), Constraints.m450getMaxHeightimpl(this.measurementConstraints));
    }

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI, reason: not valid java name */
    public final void m343setMeasuredSizeozmzZPI(long j) {
        if (IntSize.m467equalsimpl0(this.measuredSize, j)) {
            return;
        }
        this.measuredSize = j;
        recalculateWidthAndHeight();
    }

    /* JADX INFO: renamed from: setMeasurementConstraints-BRTryo0, reason: not valid java name */
    public final void m344setMeasurementConstraintsBRTryo0(long j) {
        if (Constraints.m445equalsimpl0(this.measurementConstraints, j)) {
            return;
        }
        this.measurementConstraints = j;
        recalculateWidthAndHeight();
    }
}
