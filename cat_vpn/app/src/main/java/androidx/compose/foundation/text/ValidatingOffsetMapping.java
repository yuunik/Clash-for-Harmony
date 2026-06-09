package androidx.compose.foundation.text;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.input.OffsetMapping;

/* JADX INFO: loaded from: classes.dex */
public final class ValidatingOffsetMapping implements OffsetMapping {
    public final OffsetMapping delegate;
    public final int originalLength;
    public final int transformedLength;

    public ValidatingOffsetMapping(OffsetMapping offsetMapping, int i, int i2) {
        this.delegate = offsetMapping;
        this.originalLength = i;
        this.transformedLength = i2;
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public final int originalToTransformed(int i) {
        int iOriginalToTransformed = this.delegate.originalToTransformed(i);
        int i2 = this.transformedLength;
        boolean z = false;
        if (iOriginalToTransformed >= 0 && iOriginalToTransformed <= i2) {
            z = true;
        }
        if (z) {
            return iOriginalToTransformed;
        }
        StringBuilder sb = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
        sb.append(i);
        sb.append(" -> ");
        sb.append(iOriginalToTransformed);
        sb.append(" is not in range of transformed text [0, ");
        throw new IllegalStateException(_BOUNDARY$$ExternalSyntheticOutline0.m(sb, i2, ']').toString());
    }

    @Override // androidx.compose.ui.text.input.OffsetMapping
    public final int transformedToOriginal(int i) {
        int iTransformedToOriginal = this.delegate.transformedToOriginal(i);
        int i2 = this.originalLength;
        boolean z = false;
        if (iTransformedToOriginal >= 0 && iTransformedToOriginal <= i2) {
            z = true;
        }
        if (z) {
            return iTransformedToOriginal;
        }
        StringBuilder sb = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
        sb.append(i);
        sb.append(" -> ");
        sb.append(iTransformedToOriginal);
        sb.append(" is not in range of original text [0, ");
        throw new IllegalStateException(_BOUNDARY$$ExternalSyntheticOutline0.m(sb, i2, ']').toString());
    }
}
