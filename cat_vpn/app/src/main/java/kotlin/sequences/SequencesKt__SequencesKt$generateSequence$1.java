package kotlin.sequences;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class SequencesKt__SequencesKt$generateSequence$1 extends Lambda implements Function1 {
    public final /* synthetic */ Function0 $nextFunction;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SequencesKt__SequencesKt$generateSequence$1(Function0 function0, int i) {
        super(1);
        this.$r8$classId = i;
        this.$nextFunction = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function0 function0 = this.$nextFunction;
        switch (i) {
            case 0:
                return function0.invoke();
            default:
                return new Offset(((Offset) function0.invoke()).packedValue);
        }
    }
}
