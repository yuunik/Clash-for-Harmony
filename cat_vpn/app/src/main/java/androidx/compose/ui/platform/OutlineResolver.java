package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.os.Build;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Outline$Rectangle;
import androidx.compose.ui.graphics.Outline$Rounded;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;
import kotlin.UnsignedKt;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class OutlineResolver {
    public boolean cacheIsDirty;
    public final Outline cachedOutline;
    public AndroidPath cachedRrectPath;
    public Matrix calculatedOutline;
    public Density density;
    public boolean isSupportedOutline = true;
    public LayoutDirection layoutDirection;
    public boolean outlineNeeded;
    public Path outlinePath;
    public long rectSize;
    public long rectTopLeft;
    public float roundedCornerRadius;
    public Shape shape;
    public long size;
    public AndroidPath tmpPath;
    public RoundRect tmpRoundRect;
    public boolean usePathForClip;

    public OutlineResolver(Density density) {
        this.density = density;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.cachedOutline = outline;
        long j = Size.Zero;
        this.size = j;
        this.shape = Matrix.RectangleShape;
        this.rectTopLeft = Offset.Zero;
        this.rectSize = j;
        this.layoutDirection = LayoutDirection.Ltr;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void clipToOutline(androidx.compose.ui.graphics.Canvas r12) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.OutlineResolver.clipToOutline(androidx.compose.ui.graphics.Canvas):void");
    }

    public final Outline getOutline() {
        updateCache();
        if (this.outlineNeeded && this.isSupportedOutline) {
            return this.cachedOutline;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a0, code lost:
    
        if ((((r4 * r4) / (r2 * r2)) + ((r3 * r3) / (r1 * r1))) <= 1.0f) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX INFO: renamed from: isInOutline-k-4lQ0M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m405isInOutlinek4lQ0M(long r22) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.OutlineResolver.m405isInOutlinek4lQ0M(long):boolean");
    }

    public final boolean update(Shape shape, float f, boolean z, float f2, LayoutDirection layoutDirection, Density density) {
        this.cachedOutline.setAlpha(f);
        boolean z2 = !UnsignedKt.areEqual(this.shape, shape);
        if (z2) {
            this.shape = shape;
            this.cacheIsDirty = true;
        }
        boolean z3 = z || f2 > 0.0f;
        if (this.outlineNeeded != z3) {
            this.outlineNeeded = z3;
            this.cacheIsDirty = true;
        }
        if (this.layoutDirection != layoutDirection) {
            this.layoutDirection = layoutDirection;
            this.cacheIsDirty = true;
        }
        if (!UnsignedKt.areEqual(this.density, density)) {
            this.density = density;
            this.cacheIsDirty = true;
        }
        return z2;
    }

    public final void updateCache() {
        if (this.cacheIsDirty) {
            this.rectTopLeft = Offset.Zero;
            long j = this.size;
            this.rectSize = j;
            this.roundedCornerRadius = 0.0f;
            this.outlinePath = null;
            this.cacheIsDirty = false;
            this.usePathForClip = false;
            boolean z = this.outlineNeeded;
            Outline outline = this.cachedOutline;
            if (!z || Size.m214getWidthimpl(j) <= 0.0f || Size.m212getHeightimpl(this.size) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            boolean zCanClip = true;
            this.isSupportedOutline = true;
            Matrix matrixMo78createOutlinePq9zytI = this.shape.mo78createOutlinePq9zytI(this.size, this.layoutDirection, this.density);
            this.calculatedOutline = matrixMo78createOutlinePq9zytI;
            if (matrixMo78createOutlinePq9zytI instanceof Outline$Rectangle) {
                Rect rect = ((Outline$Rectangle) matrixMo78createOutlinePq9zytI).rect;
                float f = rect.left;
                float f2 = rect.top;
                this.rectTopLeft = ActualKt.Offset(f, f2);
                float f3 = rect.right;
                float f4 = rect.left;
                float f5 = rect.bottom;
                this.rectSize = _UtilKt.Size(f3 - f4, f5 - f2);
                outline.setRect(ResultKt.roundToInt(f4), ResultKt.roundToInt(f2), ResultKt.roundToInt(f3), ResultKt.roundToInt(f5));
                return;
            }
            if (matrixMo78createOutlinePq9zytI instanceof Outline$Rounded) {
                RoundRect roundRect = ((Outline$Rounded) matrixMo78createOutlinePq9zytI).roundRect;
                float fM198getXimpl = CornerRadius.m198getXimpl(roundRect.topLeftCornerRadius);
                float f6 = roundRect.left;
                float f7 = roundRect.top;
                this.rectTopLeft = ActualKt.Offset(f6, f7);
                float f8 = roundRect.right;
                float f9 = roundRect.bottom;
                this.rectSize = _UtilKt.Size(f8 - f6, f9 - f7);
                if (UnsignedKt.isSimple(roundRect)) {
                    this.cachedOutline.setRoundRect(ResultKt.roundToInt(f6), ResultKt.roundToInt(f7), ResultKt.roundToInt(f8), ResultKt.roundToInt(f9), fM198getXimpl);
                    this.roundedCornerRadius = fM198getXimpl;
                    return;
                }
                AndroidPath androidPathPath = this.cachedRrectPath;
                if (androidPathPath == null) {
                    androidPathPath = Matrix.Path();
                    this.cachedRrectPath = androidPathPath;
                }
                androidPathPath.reset();
                androidPathPath.addRoundRect(roundRect);
                int i = Build.VERSION.SDK_INT;
                android.graphics.Path path = androidPathPath.internalPath;
                if (i > 28 || path.isConvex()) {
                    outline.setConvexPath(path);
                    zCanClip = true ^ outline.canClip();
                } else {
                    this.isSupportedOutline = false;
                    outline.setEmpty();
                }
                this.usePathForClip = zCanClip;
                this.outlinePath = androidPathPath;
            }
        }
    }
}
