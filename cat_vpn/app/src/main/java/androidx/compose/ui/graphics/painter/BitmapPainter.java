package androidx.compose.ui.graphics.painter;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.ResultKt;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapPainter extends Painter {
    public float alpha;
    public ColorFilter colorFilter;
    public int filterQuality = 1;
    public final AndroidImageBitmap image;
    public final long size;
    public final long srcOffset;
    public final long srcSize;

    public BitmapPainter(AndroidImageBitmap androidImageBitmap, long j, long j2) {
        int i;
        this.image = androidImageBitmap;
        this.srcOffset = j;
        this.srcSize = j2;
        int i2 = IntOffset.$r8$clinit;
        if (!(((int) (j >> 32)) >= 0 && IntOffset.m464getYimpl(j) >= 0 && (i = (int) (j2 >> 32)) >= 0 && IntSize.m468getHeightimpl(j2) >= 0 && i <= androidImageBitmap.getWidth() && IntSize.m468getHeightimpl(j2) <= androidImageBitmap.getHeight())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        this.size = j2;
        this.alpha = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void applyAlpha(float f) {
        this.alpha = f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void applyColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        if (UnsignedKt.areEqual(this.image, bitmapPainter.image) && IntOffset.m463equalsimpl0(this.srcOffset, bitmapPainter.srcOffset) && IntSize.m467equalsimpl0(this.srcSize, bitmapPainter.srcSize)) {
            return this.filterQuality == bitmapPainter.filterQuality;
        }
        return false;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public final long mo322getIntrinsicSizeNHjbRc() {
        return UnsignedKt.m567toSizeozmzZPI(this.size);
    }

    public final int hashCode() {
        int iHashCode = this.image.hashCode() * 31;
        int i = IntOffset.$r8$clinit;
        return Integer.hashCode(this.filterQuality) + _BOUNDARY$$ExternalSyntheticOutline0.m(this.srcSize, _BOUNDARY$$ExternalSyntheticOutline0.m(this.srcOffset, iHashCode, 31), 31);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(DrawScope drawScope) {
        DrawScope.m310drawImageAZ2fEMs$default(drawScope, this.image, this.srcOffset, this.srcSize, UnsignedKt.IntSize(ResultKt.roundToInt(Size.m214getWidthimpl(drawScope.mo321getSizeNHjbRc())), ResultKt.roundToInt(Size.m212getHeightimpl(drawScope.mo321getSizeNHjbRc()))), this.alpha, this.colorFilter, this.filterQuality, 328);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.image);
        sb.append(", srcOffset=");
        sb.append((Object) IntOffset.m465toStringimpl(this.srcOffset));
        sb.append(", srcSize=");
        sb.append((Object) IntSize.m469toStringimpl(this.srcSize));
        sb.append(", filterQuality=");
        int i = this.filterQuality;
        if (i == 0) {
            str = "None";
        } else {
            if (i == 1) {
                str = "Low";
            } else {
                if (i == 2) {
                    str = "Medium";
                } else {
                    str = i == 3 ? "High" : "Unknown";
                }
            }
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
