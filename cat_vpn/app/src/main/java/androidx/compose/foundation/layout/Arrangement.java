package androidx.compose.foundation.layout;

import androidx.compose.foundation.ScrollState$Companion$Saver$1;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class Arrangement {
    public static final Arrangement$Top$1 Bottom;
    public static final Arrangement$End$1 End;
    public static final Arrangement$End$1 Start;
    public static final Arrangement$Top$1 Top;
    public static final Arrangement$Center$1 Center = new Arrangement$Center$1(0);
    public static final Arrangement$Center$1 SpaceEvenly = new Arrangement$Center$1(3);
    public static final Arrangement$Center$1 SpaceBetween = new Arrangement$Center$1(2);

    public interface Horizontal {
        void arrange(int i, Density density, LayoutDirection layoutDirection, int[] iArr, int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo46getSpacingD9Ej5fM() {
            float f = 0;
            int i = Dp.$r8$clinit;
            return f;
        }
    }

    public final class SpacedAligned implements Horizontal, Vertical {
        public final float space;
        public final float spacing;

        public SpacedAligned(float f) {
            this.space = f;
            this.spacing = f;
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal
        public final void arrange(int i, Density density, LayoutDirection layoutDirection, int[] iArr, int[] iArr2) {
            int i2;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iMo30roundToPx0680j_4 = density.mo30roundToPx0680j_4(this.space);
            boolean z = layoutDirection == LayoutDirection.Rtl;
            Arrangement$End$1 arrangement$End$1 = Arrangement.Start;
            if (z) {
                i2 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i3 = iArr[length];
                    int iMin2 = Math.min(i2, i - i3);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iMo30roundToPx0680j_4, (i - iMin2) - i3);
                    i2 = iArr2[length] + i3 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i4 = 0;
                i2 = 0;
                iMin = 0;
                int i5 = 0;
                while (i4 < length2) {
                    int i6 = iArr[i4];
                    int iMin3 = Math.min(i2, i - i6);
                    iArr2[i5] = iMin3;
                    int iMin4 = Math.min(iMo30roundToPx0680j_4, (i - iMin3) - i6);
                    int i7 = iArr2[i5] + i6 + iMin4;
                    i4++;
                    i5++;
                    iMin = iMin4;
                    i2 = i7;
                }
            }
            int i8 = i2 - iMin;
            if (i8 < i) {
                int iIntValue = ((Number) ScrollState$Companion$Saver$1.INSTANCE$1.invoke(Integer.valueOf(i - i8), layoutDirection)).intValue();
                int length3 = iArr2.length;
                for (int i9 = 0; i9 < length3; i9++) {
                    iArr2[i9] = iArr2[i9] + iIntValue;
                }
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpacedAligned) || !Dp.m455equalsimpl0(this.space, ((SpacedAligned) obj).space)) {
                return false;
            }
            ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = ScrollState$Companion$Saver$1.INSTANCE$1;
            return UnsignedKt.areEqual(scrollState$Companion$Saver$1, scrollState$Companion$Saver$1);
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Horizontal, androidx.compose.foundation.layout.Arrangement.Vertical
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public final float mo46getSpacingD9Ej5fM() {
            return this.spacing;
        }

        public final int hashCode() {
            int i = Dp.$r8$clinit;
            return ScrollState$Companion$Saver$1.INSTANCE$1.hashCode() + (((Float.hashCode(this.space) * 31) + 1) * 31);
        }

        public final String toString() {
            return "Arrangement#spacedAligned(" + ((Object) Dp.m456toStringimpl(this.space)) + ", " + ScrollState$Companion$Saver$1.INSTANCE$1 + ')';
        }

        @Override // androidx.compose.foundation.layout.Arrangement.Vertical
        public final void arrange(Density density, int i, int[] iArr, int[] iArr2) {
            arrange(i, density, LayoutDirection.Ltr, iArr, iArr2);
        }
    }

    public interface Vertical {
        void arrange(Density density, int i, int[] iArr, int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo46getSpacingD9Ej5fM() {
            float f = 0;
            int i = Dp.$r8$clinit;
            return f;
        }
    }

    static {
        int i = 1;
        Start = new Arrangement$End$1(i);
        int i2 = 0;
        End = new Arrangement$End$1(i2);
        Top = new Arrangement$Top$1(i2);
        Bottom = new Arrangement$Top$1(i);
        new Arrangement$Center$1(1);
    }

    public static void placeCenter$foundation_layout_release(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = (i - i3) / 2;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                iArr2[length] = ResultKt.roundToInt(f);
                f += i5;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        while (i2 < length2) {
            int i7 = iArr[i2];
            iArr2[i6] = ResultKt.roundToInt(f);
            f += i7;
            i2++;
            i6++;
        }
    }

    public static void placeLeftOrTop$foundation_layout_release(int[] iArr, int[] iArr2, boolean z) {
        int i = 0;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i2 = iArr[length];
                iArr2[length] = i;
                i += i2;
            }
            return;
        }
        int length2 = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            int i5 = iArr[i];
            iArr2[i3] = i4;
            i4 += i5;
            i++;
            i3++;
        }
    }

    public static void placeRightOrBottom$foundation_layout_release(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int i5 = i - i3;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = i5;
                i5 += i6;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i2 < length2) {
            int i8 = iArr[i2];
            iArr2[i7] = i5;
            i5 += i8;
            i2++;
            i7++;
        }
    }

    public static void placeSpaceAround$foundation_layout_release(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (iArr.length == 0) ^ true ? (i - i3) / iArr.length : 0.0f;
        float f = length / 2;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = ResultKt.roundToInt(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = ResultKt.roundToInt(f);
            f += i7 + length;
            i2++;
            i6++;
        }
    }

    public static void placeSpaceBetween$foundation_layout_release(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f = 0.0f;
        float length = iArr.length > 1 ? (i - i3) / (iArr.length - 1) : 0.0f;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = ResultKt.roundToInt(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = ResultKt.roundToInt(f);
            f += i7 + length;
            i2++;
            i6++;
        }
    }

    public static void placeSpaceEvenly$foundation_layout_release(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (i - i3) / (iArr.length + 1);
        if (z) {
            float f = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = ResultKt.roundToInt(f);
                f += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f2 = length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = ResultKt.roundToInt(f2);
            f2 += i7 + length;
            i2++;
            i6++;
        }
    }
}
