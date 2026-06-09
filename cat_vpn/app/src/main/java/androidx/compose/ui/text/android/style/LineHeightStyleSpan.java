package androidx.compose.ui.text.android.style;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class LineHeightStyleSpan implements android.text.style.LineHeightSpan {
    public int ascent;
    public int descent;
    public final int endIndex;
    public int firstAscent;
    public int firstAscentDiff;
    public int lastDescent;
    public int lastDescentDiff;
    public final float lineHeight;
    public final int startIndex = 0;
    public final float topRatio;
    public final boolean trimFirstLineTop;
    public final boolean trimLastLineBottom;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public LineHeightStyleSpan(float r1, int r2, boolean r3, boolean r4, float r5) {
        /*
            r0 = this;
            r0.<init>()
            r0.lineHeight = r1
            r1 = 0
            r0.startIndex = r1
            r0.endIndex = r2
            r0.trimFirstLineTop = r3
            r0.trimLastLineBottom = r4
            r0.topRatio = r5
            r2 = 0
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r3 = 1
            if (r2 > 0) goto L1e
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 > 0) goto L1e
            r2 = r3
            goto L1f
        L1e:
            r2 = r1
        L1f:
            if (r2 != 0) goto L2c
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L29
            r2 = r3
            goto L2a
        L29:
            r2 = r1
        L2a:
            if (r2 == 0) goto L2d
        L2c:
            r1 = r3
        L2d:
            if (r1 == 0) goto L30
            return
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "topRatio should be in [0..1] range or -1"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.style.LineHeightStyleSpan.<init>(float, int, boolean, boolean, float):void");
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        int i5 = fontMetricsInt.descent;
        int i6 = fontMetricsInt.ascent;
        if (i5 - i6 <= 0) {
            return;
        }
        boolean z = i == this.startIndex;
        boolean z2 = i2 == this.endIndex;
        boolean z3 = this.trimLastLineBottom;
        boolean z4 = this.trimFirstLineTop;
        if (z && z2 && z4 && z3) {
            return;
        }
        if (z) {
            int i7 = i5 - i6;
            int iCeil = (int) Math.ceil(this.lineHeight);
            int i8 = iCeil - i7;
            float fAbs = this.topRatio;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int i9 = fontMetricsInt.descent;
            int iCeil2 = ((int) Math.ceil(i8 <= 0 ? i8 * fAbs : (1.0f - fAbs) * i8)) + i9;
            this.descent = iCeil2;
            int i10 = iCeil2 - iCeil;
            this.ascent = i10;
            if (z4) {
                i10 = fontMetricsInt.ascent;
            }
            this.firstAscent = i10;
            if (z3) {
                iCeil2 = i9;
            }
            this.lastDescent = iCeil2;
            this.firstAscentDiff = fontMetricsInt.ascent - i10;
            this.lastDescentDiff = iCeil2 - i9;
        }
        fontMetricsInt.ascent = z ? this.firstAscent : this.ascent;
        fontMetricsInt.descent = z2 ? this.lastDescent : this.descent;
    }
}
