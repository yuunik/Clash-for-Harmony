package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListStateKt$rememberLazyListState$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $initialFirstVisibleItemIndex;
    public final /* synthetic */ int $initialFirstVisibleItemScrollOffset;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListStateKt$rememberLazyListState$1$1(int i, int i2, int i3) {
        super(0);
        this.$r8$classId = i3;
        this.$initialFirstVisibleItemIndex = i;
        this.$initialFirstVisibleItemScrollOffset = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        int i2 = this.$initialFirstVisibleItemScrollOffset;
        int i3 = this.$initialFirstVisibleItemIndex;
        switch (i) {
            case 0:
                return new LazyListState(i3, i2);
            default:
                return new LazyGridState(i3, i2);
        }
    }
}
