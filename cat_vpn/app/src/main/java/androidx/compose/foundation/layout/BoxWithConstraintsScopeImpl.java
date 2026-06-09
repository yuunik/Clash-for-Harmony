package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class BoxWithConstraintsScopeImpl implements BoxScope {
    public final long constraints;
    public final Density density;

    public BoxWithConstraintsScopeImpl(Density density, long j) {
        this.density = density;
        this.constraints = j;
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier align() {
        return new BoxChildData(Alignment.Companion.Center);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) obj;
        return UnsignedKt.areEqual(this.density, boxWithConstraintsScopeImpl.density) && Constraints.m445equalsimpl0(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m51getMaxWidthD9Ej5fM() {
        long j = this.constraints;
        if (Constraints.m447getHasBoundedWidthimpl(j)) {
            return this.density.mo33toDpu2uoSUM(Constraints.m451getMaxWidthimpl(j));
        }
        int i = Dp.$r8$clinit;
        return Float.POSITIVE_INFINITY;
    }

    public final int hashCode() {
        int iHashCode = this.density.hashCode() * 31;
        int[] iArr = Constraints.MinHeightOffsets;
        return Long.hashCode(this.constraints) + iHashCode;
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) Constraints.m454toStringimpl(this.constraints)) + ')';
    }
}
