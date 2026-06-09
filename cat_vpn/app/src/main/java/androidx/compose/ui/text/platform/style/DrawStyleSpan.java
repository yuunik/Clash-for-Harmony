package androidx.compose.ui.text.platform.style;

import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.ui.graphics.drawscope.DrawStyle;

/* JADX INFO: loaded from: classes.dex */
public final class DrawStyleSpan extends CharacterStyle implements UpdateAppearance {
    public final DrawStyle drawStyle;

    public DrawStyleSpan(DrawStyle drawStyle) {
        this.drawStyle = drawStyle;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    @Override // android.text.style.CharacterStyle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDrawState(android.text.TextPaint r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L83
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r6.drawStyle
            boolean r0 = kotlin.UnsignedKt.areEqual(r1, r0)
            if (r0 == 0) goto L13
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r7.setStyle(r0)
            goto L83
        L13:
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.drawscope.Stroke
            if (r0 == 0) goto L83
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r7.setStyle(r0)
            r0 = r1
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.width
            r7.setStrokeWidth(r0)
            r0 = r1
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            float r0 = r0.miter
            r7.setStrokeMiter(r0)
            r0 = r1
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.join
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L37
            r4 = r2
            goto L38
        L37:
            r4 = r3
        L38:
            r5 = 2
            if (r4 == 0) goto L3c
            goto L50
        L3c:
            if (r0 != r2) goto L40
            r4 = r2
            goto L41
        L40:
            r4 = r3
        L41:
            if (r4 == 0) goto L46
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.ROUND
            goto L52
        L46:
            if (r0 != r5) goto L4a
            r0 = r2
            goto L4b
        L4a:
            r0 = r3
        L4b:
            if (r0 == 0) goto L50
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.BEVEL
            goto L52
        L50:
            android.graphics.Paint$Join r0 = android.graphics.Paint.Join.MITER
        L52:
            r7.setStrokeJoin(r0)
            r0 = r1
            androidx.compose.ui.graphics.drawscope.Stroke r0 = (androidx.compose.ui.graphics.drawscope.Stroke) r0
            int r0 = r0.cap
            if (r0 != 0) goto L5e
            r4 = r2
            goto L5f
        L5e:
            r4 = r3
        L5f:
            if (r4 == 0) goto L62
            goto L75
        L62:
            if (r0 != r2) goto L66
            r4 = r2
            goto L67
        L66:
            r4 = r3
        L67:
            if (r4 == 0) goto L6c
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.ROUND
            goto L77
        L6c:
            if (r0 != r5) goto L6f
            goto L70
        L6f:
            r2 = r3
        L70:
            if (r2 == 0) goto L75
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.SQUARE
            goto L77
        L75:
            android.graphics.Paint$Cap r0 = android.graphics.Paint.Cap.BUTT
        L77:
            r7.setStrokeCap(r0)
            androidx.compose.ui.graphics.drawscope.Stroke r1 = (androidx.compose.ui.graphics.drawscope.Stroke) r1
            r1.getClass()
            r0 = 0
            r7.setPathEffect(r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.style.DrawStyleSpan.updateDrawState(android.text.TextPaint):void");
    }
}
