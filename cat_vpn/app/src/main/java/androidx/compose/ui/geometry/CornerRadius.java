package androidx.compose.ui.geometry;

import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CornerRadius {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long Zero = _UtilKt.CornerRadius(0.0f, 0.0f);

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m197equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m198getXimpl(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m199getYimpl(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m200toStringimpl(long j) {
        StringBuilder sb;
        float fM199getYimpl;
        if (m198getXimpl(j) == m199getYimpl(j)) {
            sb = new StringBuilder("CornerRadius.circular(");
            fM199getYimpl = m198getXimpl(j);
        } else {
            sb = new StringBuilder("CornerRadius.elliptical(");
            sb.append(UnsignedKt.toStringAsFixed(m198getXimpl(j)));
            sb.append(", ");
            fM199getYimpl = m199getYimpl(j);
        }
        sb.append(UnsignedKt.toStringAsFixed(fM199getYimpl));
        sb.append(')');
        return sb.toString();
    }
}
