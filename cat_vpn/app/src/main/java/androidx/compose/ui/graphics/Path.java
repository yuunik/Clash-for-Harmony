package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public interface Path {
    /* JADX INFO: renamed from: addPath-Uv8p0NA$default, reason: not valid java name */
    static void m278addPathUv8p0NA$default(AndroidPath androidPath, AndroidPath androidPath2) {
        long j = Offset.Zero;
        androidPath.getClass();
        if (!(androidPath2 instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        androidPath.internalPath.addPath(androidPath2.internalPath, Offset.m203getXimpl(j), Offset.m204getYimpl(j));
    }
}
