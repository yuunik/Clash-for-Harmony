package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LazyListScopeImpl$item$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $key;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LazyListScopeImpl$item$1(int i, Object obj) {
        super(1);
        this.$r8$classId = i;
        this.$key = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.$key;
        switch (i) {
            case 0:
                ((Number) obj).intValue();
                break;
            case 1:
                ((Number) obj).intValue();
                break;
            case 2:
                ((Number) obj).intValue();
                break;
            default:
                ((Number) obj).intValue();
                break;
        }
        return obj2;
    }
}
