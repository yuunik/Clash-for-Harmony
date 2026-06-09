package androidx.compose.material3;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.IntOffset;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class SwitchKt$SwitchImpl$1$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ float $thumbOffset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SwitchKt$SwitchImpl$1$1$1(float f, int i) {
        super(1);
        this.$r8$classId = i;
        this.$thumbOffset = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return new IntOffset(ResultKt.IntOffset(ResultKt.roundToInt(this.$thumbOffset), 0));
            case 1:
            default:
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                invoke$2();
                throw null;
            case 2:
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                invoke$2();
                throw null;
            case 3:
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                invoke$2();
                throw null;
        }
    }

    public final void invoke$2() {
        switch (this.$r8$classId) {
            case 2:
                throw null;
            case 3:
                throw null;
            case 4:
                throw null;
            default:
                throw null;
        }
    }
}
