package androidx.compose.foundation.text;

import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;

/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutResultProxy {
    public LayoutCoordinates decorationBoxCoordinates;
    public LayoutCoordinates innerTextFieldCoordinates;
    public final TextLayoutResult value;

    public TextLayoutResultProxy(TextLayoutResult textLayoutResult) {
        this.value = textLayoutResult;
    }

    /* JADX INFO: renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U, reason: not valid java name */
    public final long m89coercedInVisibleBoundsOfInputTextMKHz9U(long j) {
        Rect rectLocalBoundingBoxOf;
        LayoutCoordinates layoutCoordinates = this.innerTextFieldCoordinates;
        Rect rect = Rect.Zero;
        if (layoutCoordinates != null) {
            if (layoutCoordinates.isAttached()) {
                LayoutCoordinates layoutCoordinates2 = this.decorationBoxCoordinates;
                rectLocalBoundingBoxOf = layoutCoordinates2 != null ? layoutCoordinates2.localBoundingBoxOf(layoutCoordinates, true) : null;
            } else {
                rectLocalBoundingBoxOf = rect;
            }
            if (rectLocalBoundingBoxOf != null) {
                rect = rectLocalBoundingBoxOf;
            }
        }
        float fM203getXimpl = Offset.m203getXimpl(j);
        float fM203getXimpl2 = rect.left;
        if (fM203getXimpl >= fM203getXimpl2) {
            float fM203getXimpl3 = Offset.m203getXimpl(j);
            fM203getXimpl2 = rect.right;
            if (fM203getXimpl3 <= fM203getXimpl2) {
                fM203getXimpl2 = Offset.m203getXimpl(j);
            }
        }
        float fM204getYimpl = Offset.m204getYimpl(j);
        float fM204getYimpl2 = rect.top;
        if (fM204getYimpl >= fM204getYimpl2) {
            float fM204getYimpl3 = Offset.m204getYimpl(j);
            fM204getYimpl2 = rect.bottom;
            if (fM204getYimpl3 <= fM204getYimpl2) {
                fM204getYimpl2 = Offset.m204getYimpl(j);
            }
        }
        return ActualKt.Offset(fM203getXimpl2, fM204getYimpl2);
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m90getOffsetForPosition3MmeM6k(long j, boolean z) {
        if (z) {
            j = m89coercedInVisibleBoundsOfInputTextMKHz9U(j);
        }
        return this.value.m423getOffsetForPositionk4lQ0M(m91relativeToInputTextMKHz9U(j));
    }

    /* JADX INFO: renamed from: relativeToInputText-MK-Hz9U, reason: not valid java name */
    public final long m91relativeToInputTextMKHz9U(long j) {
        Offset offset;
        LayoutCoordinates layoutCoordinates = this.innerTextFieldCoordinates;
        if (layoutCoordinates == null) {
            return j;
        }
        LayoutCoordinates layoutCoordinates2 = this.decorationBoxCoordinates;
        if (layoutCoordinates2 != null) {
            offset = new Offset((layoutCoordinates.isAttached() && layoutCoordinates2.isAttached()) ? layoutCoordinates.mo336localPositionOfR5De75A(layoutCoordinates2, j) : j);
        } else {
            offset = null;
        }
        return offset != null ? offset.packedValue : j;
    }
}
