package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;

/* JADX INFO: loaded from: classes.dex */
public interface Canvas {
    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo219clipPathmtrdDE(Path path, int i);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo220clipRectN_I0leg(float f, float f2, float f3, float f4, int i);

    /* JADX INFO: renamed from: concat-58bKbWc */
    void mo221concat58bKbWc(float[] fArr);

    void disableZ();

    void drawArc(float f, float f2, float f3, float f4, float f5, float f6, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    void mo222drawCircle9KIMszo(float f, long j, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    void mo223drawImaged4ec7I(AndroidImageBitmap androidImageBitmap, long j, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    void mo224drawImageRectHPBpro0(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, long j4, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    void mo225drawLineWko1d7g(long j, long j2, AndroidPaint androidPaint);

    void drawPath(Path path, AndroidPaint androidPaint);

    void drawRect(float f, float f2, float f3, float f4, AndroidPaint androidPaint);

    void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, AndroidPaint androidPaint);

    void enableZ();

    void restore();

    void rotate();

    void save();

    void saveLayer(Rect rect, AndroidPaint androidPaint);

    void scale();

    void translate(float f, float f2);
}
