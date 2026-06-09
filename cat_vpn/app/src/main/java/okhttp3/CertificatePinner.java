package okhttp3;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class CertificatePinner {
    public static final CertificatePinner DEFAULT = new CertificatePinner(CollectionsKt___CollectionsKt.toSet(new ArrayList()), null);
    public final Sui certificateChainCleaner;
    public final Set pins;

    public final class Builder {
        public final List pins = new ArrayList();

        public Builder() {
        }

        public final void add(int i) {
            List list = this.pins;
            if ((!list.isEmpty()) && (((Number) list.get(0)).intValue() == i || ((Number) list.get(list.size() - 1)).intValue() == i)) {
                return;
            }
            int size = list.size();
            list.add(Integer.valueOf(i));
            while (size > 0) {
                int i2 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) list.get(i2)).intValue();
                if (i <= iIntValue) {
                    break;
                }
                list.set(size, Integer.valueOf(iIntValue));
                size = i2;
            }
            list.set(size, Integer.valueOf(i));
        }

        public final void close() {
            this.pins.add(PathNode.Close.INSTANCE);
        }

        public final void curveTo(float f, float f2, float f3, float f4, float f5, float f6) {
            this.pins.add(new PathNode.CurveTo(f, f2, f3, f4, f5, f6));
        }

        public final void curveToRelative(float f, float f2, float f3, float f4, float f5, float f6) {
            this.pins.add(new PathNode.RelativeCurveTo(f, f2, f3, f4, f5, f6));
        }

        public final void horizontalLineTo(float f) {
            this.pins.add(new PathNode.HorizontalTo(f));
        }

        public final void horizontalLineToRelative(float f) {
            this.pins.add(new PathNode.RelativeHorizontalTo(f));
        }

        public final void lineTo(float f, float f2) {
            this.pins.add(new PathNode.LineTo(f, f2));
        }

        public final void lineToRelative(float f, float f2) {
            this.pins.add(new PathNode.RelativeLineTo(f, f2));
        }

        public final void moveTo(float f, float f2) {
            this.pins.add(new PathNode.MoveTo(f, f2));
        }

        public final void reflectiveCurveTo(float f, float f2, float f3, float f4) {
            this.pins.add(new PathNode.ReflectiveCurveTo(f, f2, f3, f4));
        }

        public final void reflectiveCurveToRelative(float f, float f2, float f3, float f4) {
            this.pins.add(new PathNode.RelativeReflectiveCurveTo(f, f2, f3, f4));
        }

        public final int takeMax() {
            int iIntValue;
            List list = this.pins;
            if (!(list.size() > 0)) {
                Utf8.composeRuntimeError("Set is empty".toString());
                throw null;
            }
            int iIntValue2 = ((Number) list.get(0)).intValue();
            while ((!list.isEmpty()) && ((Number) list.get(0)).intValue() == iIntValue2) {
                list.set(0, CollectionsKt___CollectionsKt.last(list));
                list.remove(list.size() - 1);
                int size = list.size();
                int size2 = list.size() >>> 1;
                int i = 0;
                while (i < size2) {
                    int iIntValue3 = ((Number) list.get(i)).intValue();
                    int i2 = (i + 1) * 2;
                    int i3 = i2 - 1;
                    int iIntValue4 = ((Number) list.get(i3)).intValue();
                    if (i2 >= size || (iIntValue = ((Number) list.get(i2)).intValue()) <= iIntValue4) {
                        if (iIntValue4 > iIntValue3) {
                            list.set(i, Integer.valueOf(iIntValue4));
                            list.set(i3, Integer.valueOf(iIntValue3));
                            i = i3;
                        }
                    } else if (iIntValue > iIntValue3) {
                        list.set(i, Integer.valueOf(iIntValue));
                        list.set(i2, Integer.valueOf(iIntValue3));
                        i = i2;
                    }
                }
            }
            return iIntValue2;
        }

        public final void verticalLineTo(float f) {
            this.pins.add(new PathNode.VerticalTo(f));
        }

        public final void verticalLineToRelative(float f) {
            this.pins.add(new PathNode.RelativeVerticalTo(f));
        }

        public Builder(int i) {
        }
    }

    public CertificatePinner(Set set, Sui sui) {
        this.pins = set;
        this.certificateChainCleaner = sui;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (UnsignedKt.areEqual(certificatePinner.pins, this.pins) && UnsignedKt.areEqual(certificatePinner.certificateChainCleaner, this.certificateChainCleaner)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.pins.hashCode() + 1517) * 41;
        Sui sui = this.certificateChainCleaner;
        return iHashCode + (sui != null ? sui.hashCode() : 0);
    }

    public final CertificatePinner withCertificateChainCleaner$okhttp(Sui sui) {
        return UnsignedKt.areEqual(this.certificateChainCleaner, sui) ? this : new CertificatePinner(this.pins, sui);
    }
}
