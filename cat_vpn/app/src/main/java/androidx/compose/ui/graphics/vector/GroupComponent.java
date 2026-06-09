package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class GroupComponent extends VNode {
    public final ArrayList children = new ArrayList();
    public AndroidPath clipPath;
    public List clipPathData;
    public float[] groupMatrix;
    public Function0 invalidateListener;
    public boolean isClipPathDirty;
    public boolean isMatrixDirty;
    public String name;
    public PathParser parser;
    public float pivotX;
    public float pivotY;
    public float rotation;
    public float scaleX;
    public float scaleY;
    public float translationX;
    public float translationY;

    public GroupComponent() {
        int i = VectorKt.$r8$clinit;
        this.clipPathData = EmptyList.INSTANCE;
        this.isClipPathDirty = true;
        this.name = "";
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMatrixDirty = true;
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void draw(DrawScope drawScope) {
        if (this.isMatrixDirty) {
            float[] fArrM263constructorimpl$default = this.groupMatrix;
            if (fArrM263constructorimpl$default == null) {
                fArrM263constructorimpl$default = Matrix.m263constructorimpl$default();
                this.groupMatrix = fArrM263constructorimpl$default;
            } else {
                Matrix.m271resetimpl(fArrM263constructorimpl$default);
            }
            Matrix.m277translateimpl$default(fArrM263constructorimpl$default, this.pivotX + this.translationX, this.pivotY + this.translationY);
            double d = (((double) this.rotation) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            float f = fArrM263constructorimpl$default[0];
            float f2 = fArrM263constructorimpl$default[4];
            float f3 = (fSin * f2) + (fCos * f);
            float f4 = -fSin;
            float f5 = (f2 * fCos) + (f * f4);
            float f6 = fArrM263constructorimpl$default[1];
            float f7 = fArrM263constructorimpl$default[5];
            float f8 = (fSin * f7) + (fCos * f6);
            float f9 = (f7 * fCos) + (f6 * f4);
            float f10 = fArrM263constructorimpl$default[2];
            float f11 = fArrM263constructorimpl$default[6];
            float f12 = (fSin * f11) + (fCos * f10);
            float f13 = (f11 * fCos) + (f10 * f4);
            float f14 = fArrM263constructorimpl$default[3];
            float f15 = fArrM263constructorimpl$default[7];
            float f16 = (fSin * f15) + (fCos * f14);
            float f17 = (fCos * f15) + (f4 * f14);
            fArrM263constructorimpl$default[0] = f3;
            fArrM263constructorimpl$default[1] = f8;
            fArrM263constructorimpl$default[2] = f12;
            fArrM263constructorimpl$default[3] = f16;
            fArrM263constructorimpl$default[4] = f5;
            fArrM263constructorimpl$default[5] = f9;
            fArrM263constructorimpl$default[6] = f13;
            fArrM263constructorimpl$default[7] = f17;
            float f18 = this.scaleX;
            float f19 = this.scaleY;
            fArrM263constructorimpl$default[0] = f3 * f18;
            fArrM263constructorimpl$default[1] = f8 * f18;
            fArrM263constructorimpl$default[2] = f12 * f18;
            fArrM263constructorimpl$default[3] = f16 * f18;
            fArrM263constructorimpl$default[4] = f5 * f19;
            fArrM263constructorimpl$default[5] = f9 * f19;
            fArrM263constructorimpl$default[6] = f13 * f19;
            fArrM263constructorimpl$default[7] = f17 * f19;
            fArrM263constructorimpl$default[8] = fArrM263constructorimpl$default[8] * 1.0f;
            fArrM263constructorimpl$default[9] = fArrM263constructorimpl$default[9] * 1.0f;
            fArrM263constructorimpl$default[10] = fArrM263constructorimpl$default[10] * 1.0f;
            fArrM263constructorimpl$default[11] = fArrM263constructorimpl$default[11] * 1.0f;
            Matrix.m277translateimpl$default(fArrM263constructorimpl$default, -this.pivotX, -this.pivotY);
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            if (!this.clipPathData.isEmpty()) {
                PathParser pathParser = this.parser;
                if (pathParser == null) {
                    pathParser = new PathParser();
                    this.parser = pathParser;
                } else {
                    ((List) pathParser.nodes).clear();
                }
                AndroidPath androidPathPath = this.clipPath;
                if (androidPathPath == null) {
                    androidPathPath = Matrix.Path();
                    this.clipPath = androidPathPath;
                } else {
                    androidPathPath.reset();
                }
                ((List) pathParser.nodes).addAll(this.clipPathData);
                pathParser.toPath(androidPathPath);
            }
            this.isClipPathDirty = false;
        }
        CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
        long jM304getSizeNHjbRc = drawContext.m304getSizeNHjbRc();
        drawContext.getCanvas().save();
        float[] fArr = this.groupMatrix;
        CanvasDrawScopeKt$asDrawTransform$1 canvasDrawScopeKt$asDrawTransform$1 = drawContext.transform;
        if (fArr != null) {
            canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform.getCanvas().mo221concat58bKbWc(fArr);
        }
        AndroidPath androidPath = this.clipPath;
        if ((!this.clipPathData.isEmpty()) && androidPath != null) {
            canvasDrawScopeKt$asDrawTransform$1.$this_asDrawTransform.getCanvas().mo219clipPathmtrdDE(androidPath, 1);
        }
        ArrayList arrayList = this.children;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((VNode) arrayList.get(i)).draw(drawScope);
        }
        drawContext.getCanvas().restore();
        drawContext.m305setSizeuvyYCjk(jM304getSizeNHjbRc);
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final Function0 getInvalidateListener$ui_release() {
        return this.invalidateListener;
    }

    public final void remove(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList = this.children;
            if (i < arrayList.size()) {
                ((VNode) arrayList.get(i)).setInvalidateListener$ui_release(null);
                arrayList.remove(i);
            }
        }
        invalidate();
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public final void setInvalidateListener$ui_release(Function0 function0) {
        this.invalidateListener = function0;
        ArrayList arrayList = this.children;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((VNode) arrayList.get(i)).setInvalidateListener$ui_release(function0);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.name);
        ArrayList arrayList = this.children;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            VNode vNode = (VNode) arrayList.get(i);
            sb.append("\t");
            sb.append(vNode.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
