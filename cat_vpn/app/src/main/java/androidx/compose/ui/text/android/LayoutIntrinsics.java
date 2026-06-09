package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import androidx.compose.ui.text.platform.AndroidTextPaint;
import androidx.core.os.BuildCompat;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutIntrinsics {
    public BoringLayout.Metrics _boringMetrics;
    public float _maxIntrinsicWidth = Float.NaN;
    public float _minIntrinsicWidth = Float.NaN;
    public boolean boringMetricsIsInit;
    public final CharSequence charSequence;
    public final int textDirectionHeuristic;
    public final TextPaint textPaint;

    public LayoutIntrinsics(CharSequence charSequence, AndroidTextPaint androidTextPaint, int i) {
        this.charSequence = charSequence;
        this.textPaint = androidTextPaint;
        this.textDirectionHeuristic = i;
    }

    public final BoringLayout.Metrics getBoringMetrics() {
        if (!this.boringMetricsIsInit) {
            TextDirectionHeuristic textDirectionHeuristic = TextLayoutKt.getTextDirectionHeuristic(this.textDirectionHeuristic);
            boolean zIsAtLeastT = BuildCompat.isAtLeastT();
            CharSequence charSequence = this.charSequence;
            TextPaint textPaint = this.textPaint;
            this._boringMetrics = zIsAtLeastT ? BoringLayoutFactory33.isBoring(charSequence, textPaint, textDirectionHeuristic) : BoringLayoutFactoryDefault.isBoring(charSequence, textPaint, textDirectionHeuristic);
            this.boringMetricsIsInit = true;
        }
        return this._boringMetrics;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float getMaxIntrinsicWidth() {
        /*
            r9 = this;
            float r0 = r9._maxIntrinsicWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto Lc
            float r0 = r9._maxIntrinsicWidth
            goto L95
        Lc:
            android.text.BoringLayout$Metrics r0 = r9.getBoringMetrics()
            if (r0 == 0) goto L1a
            int r0 = r0.width
            float r0 = (float) r0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r1 = 0
            android.text.TextPaint r2 = r9.textPaint
            java.lang.CharSequence r3 = r9.charSequence
            if (r0 != 0) goto L34
            int r0 = r3.length()
            float r0 = android.text.Layout.getDesiredWidth(r3, r1, r0, r2)
            double r4 = (double) r0
            double r4 = java.lang.Math.ceil(r4)
            float r0 = (float) r4
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L34:
            float r4 = r0.floatValue()
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 1
            if (r4 != 0) goto L40
            r4 = r6
            goto L41
        L40:
            r4 = r1
        L41:
            if (r4 != 0) goto L82
            boolean r4 = r3 instanceof android.text.Spanned
            if (r4 == 0) goto L74
            android.text.Spanned r3 = (android.text.Spanned) r3
            int r4 = r3.length()
            r7 = -1
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanPx> r8 = androidx.compose.ui.text.android.style.LetterSpacingSpanPx.class
            int r4 = r3.nextSpanTransition(r7, r4, r8)
            int r8 = r3.length()
            if (r4 == r8) goto L5c
            r4 = r6
            goto L5d
        L5c:
            r4 = r1
        L5d:
            if (r4 != 0) goto L81
            int r4 = r3.length()
            java.lang.Class<androidx.compose.ui.text.android.style.LetterSpacingSpanEm> r8 = androidx.compose.ui.text.android.style.LetterSpacingSpanEm.class
            int r4 = r3.nextSpanTransition(r7, r4, r8)
            int r3 = r3.length()
            if (r4 == r3) goto L71
            r3 = r6
            goto L72
        L71:
            r3 = r1
        L72:
            if (r3 != 0) goto L81
        L74:
            float r2 = r2.getLetterSpacing()
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L7e
            r2 = r6
            goto L7f
        L7e:
            r2 = r1
        L7f:
            if (r2 != 0) goto L82
        L81:
            r1 = r6
        L82:
            if (r1 == 0) goto L8f
            float r0 = r0.floatValue()
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L8f:
            float r0 = r0.floatValue()
            r9._maxIntrinsicWidth = r0
        L95:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.LayoutIntrinsics.getMaxIntrinsicWidth():float");
    }
}
