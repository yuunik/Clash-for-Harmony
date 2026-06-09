package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.ui.CombinedModifier;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class LayerMatrixCache {
    public Matrix androidMatrixCache;
    public final Function2 getMatrix;
    public float[] inverseMatrixCache;
    public boolean isDirty = true;
    public boolean isInverseDirty = true;
    public boolean isInverseValid = true;
    public float[] matrixCache;
    public Matrix previousAndroidMatrix;

    public LayerMatrixCache(CombinedModifier.AnonymousClass1 anonymousClass1) {
        this.getMatrix = anonymousClass1;
    }

    /* JADX INFO: renamed from: calculateInverseMatrix-bWbORWo, reason: not valid java name */
    public final float[] m403calculateInverseMatrixbWbORWo(Object obj) {
        float[] fArrM263constructorimpl$default = this.inverseMatrixCache;
        if (fArrM263constructorimpl$default == null) {
            fArrM263constructorimpl$default = androidx.compose.ui.graphics.Matrix.m263constructorimpl$default();
            this.inverseMatrixCache = fArrM263constructorimpl$default;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = UnsignedKt.m566invertToJiSxe2E(m404calculateMatrixGrdbGEg(obj), fArrM263constructorimpl$default);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArrM263constructorimpl$default;
        }
        return null;
    }

    /* JADX INFO: renamed from: calculateMatrix-GrdbGEg, reason: not valid java name */
    public final float[] m404calculateMatrixGrdbGEg(Object obj) {
        float[] fArrM263constructorimpl$default = this.matrixCache;
        if (fArrM263constructorimpl$default == null) {
            fArrM263constructorimpl$default = androidx.compose.ui.graphics.Matrix.m263constructorimpl$default();
            this.matrixCache = fArrM263constructorimpl$default;
        }
        if (!this.isDirty) {
            return fArrM263constructorimpl$default;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(obj, matrix);
        Matrix matrix2 = this.previousAndroidMatrix;
        if (matrix2 == null || !UnsignedKt.areEqual(matrix, matrix2)) {
            androidx.compose.ui.graphics.Matrix.m272setFromtUYjHk(matrix, fArrM263constructorimpl$default);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArrM263constructorimpl$default;
    }

    public final void invalidate() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }
}
