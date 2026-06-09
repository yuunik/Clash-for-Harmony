package androidx.compose.ui.graphics;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class AndroidImageBitmap {
    public final Bitmap bitmap;

    public AndroidImageBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final int getHeight() {
        return this.bitmap.getHeight();
    }

    public final int getWidth() {
        return this.bitmap.getWidth();
    }
}
