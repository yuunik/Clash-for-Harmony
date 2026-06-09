package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollState$canScrollForward$2 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ScrollState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ScrollState$canScrollForward$2(ScrollState scrollState, int i) {
        super(0);
        this.$r8$classId = i;
        this.this$0 = scrollState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$r8$classId) {
        }
        return m18invoke$1();
    }

    public final Boolean invoke$1() {
        int i = this.$r8$classId;
        ScrollState scrollState = this.this$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(scrollState.getValue() < ((Number) scrollState._maxValueState.getValue()).intValue());
            default:
                return Boolean.valueOf(scrollState.getValue() > 0);
        }
    }

    /* JADX INFO: renamed from: invoke$1, reason: collision with other method in class */
    public final Float m18invoke$1() {
        int i = this.$r8$classId;
        ScrollState scrollState = this.this$0;
        switch (i) {
            case 1:
                return Float.valueOf(scrollState.getValue());
            default:
                return Float.valueOf(((Number) scrollState._maxValueState.getValue()).intValue());
        }
    }
}
