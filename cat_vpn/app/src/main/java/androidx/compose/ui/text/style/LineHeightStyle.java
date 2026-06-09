package androidx.compose.ui.text.style;

/* JADX INFO: loaded from: classes.dex */
public final class LineHeightStyle {
    public static final LineHeightStyle Default = new LineHeightStyle(Alignment.Proportional);
    public final float alignment;

    public abstract class Alignment {
        public static final float Bottom;
        public static final float Center;
        public static final float Proportional;

        static {
            m443constructorimpl(0.0f);
            m443constructorimpl(0.5f);
            Center = 0.5f;
            m443constructorimpl(-1.0f);
            Proportional = -1.0f;
            m443constructorimpl(1.0f);
            Bottom = 1.0f;
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static void m443constructorimpl(float f) {
            boolean z = true;
            if (!(0.0f <= f && f <= 1.0f)) {
                if (!(f == -1.0f)) {
                    z = false;
                }
            }
            if (!z) {
                throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
            }
        }
    }

    public LineHeightStyle(float f) {
        this.alignment = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineHeightStyle)) {
            return false;
        }
        float f = ((LineHeightStyle) obj).alignment;
        float f2 = Alignment.Center;
        return Float.compare(this.alignment, f) == 0;
    }

    public final int hashCode() {
        float f = Alignment.Center;
        return Integer.hashCode(17) + (Float.hashCode(this.alignment) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f = Alignment.Center;
        float f2 = this.alignment;
        if (f2 == 0.0f) {
            str = "LineHeightStyle.Alignment.Top";
        } else {
            if (f2 == Alignment.Center) {
                str = "LineHeightStyle.Alignment.Center";
            } else {
                if (f2 == Alignment.Proportional) {
                    str = "LineHeightStyle.Alignment.Proportional";
                } else {
                    if (f2 == Alignment.Bottom) {
                        str = "LineHeightStyle.Alignment.Bottom";
                    } else {
                        str = "LineHeightStyle.Alignment(topPercentage = " + f2 + ')';
                    }
                }
            }
        }
        sb.append((Object) str);
        sb.append(", trim=");
        sb.append((Object) "LineHeightStyle.Trim.Both");
        sb.append(')');
        return sb.toString();
    }
}
