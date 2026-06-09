package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LongPressTextDragObserverKt$detectDragGesturesWithObserver$2 extends Lambda implements Function1 {
    public final /* synthetic */ TextDragObserver $observer;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongPressTextDragObserverKt$detectDragGesturesWithObserver$2(TextDragObserver textDragObserver, int i) {
        super(1);
        this.$r8$classId = i;
        this.$observer = textDragObserver;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        TextDragObserver textDragObserver = this.$observer;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                long j = ((Offset) obj).packedValue;
                switch (i) {
                    case 0:
                        textDragObserver.mo87onStartk4lQ0M(j);
                        break;
                    default:
                        textDragObserver.mo87onStartk4lQ0M(j);
                        break;
                }
                break;
            default:
                long j2 = ((Offset) obj).packedValue;
                switch (i) {
                    case 0:
                        textDragObserver.mo87onStartk4lQ0M(j2);
                        break;
                    default:
                        textDragObserver.mo87onStartk4lQ0M(j2);
                        break;
                }
                break;
        }
        return unit;
    }
}
