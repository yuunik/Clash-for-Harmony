package androidx.compose.foundation.gestures;

import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: loaded from: classes.dex */
public final class DragGestureDetectorKt$VerticalPointerDirectionConfig$1 implements PointerDirectionConfig {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DragGestureDetectorKt$VerticalPointerDirectionConfig$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX INFO: renamed from: crossAxisDelta-k-4lQ0M, reason: not valid java name */
    public final float m27crossAxisDeltak4lQ0M(long j) {
        switch (this.$r8$classId) {
            case 0:
                return Offset.m203getXimpl(j);
            default:
                return Offset.m204getYimpl(j);
        }
    }

    /* JADX INFO: renamed from: mainAxisDelta-k-4lQ0M, reason: not valid java name */
    public final float m28mainAxisDeltak4lQ0M(long j) {
        switch (this.$r8$classId) {
            case 0:
                return Offset.m204getYimpl(j);
            default:
                return Offset.m203getXimpl(j);
        }
    }

    /* JADX INFO: renamed from: offsetFromChanges-dBAh8RU, reason: not valid java name */
    public final long m29offsetFromChangesdBAh8RU(float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                return ActualKt.Offset(f2, f);
            default:
                return ActualKt.Offset(f, f2);
        }
    }
}
