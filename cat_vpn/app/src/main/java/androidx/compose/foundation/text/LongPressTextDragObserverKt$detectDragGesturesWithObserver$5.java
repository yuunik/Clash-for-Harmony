package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LongPressTextDragObserverKt$detectDragGesturesWithObserver$5 extends Lambda implements Function2 {
    public final /* synthetic */ TextDragObserver $observer;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongPressTextDragObserverKt$detectDragGesturesWithObserver$5(TextDragObserver textDragObserver, int i) {
        super(2);
        this.$r8$classId = i;
        this.$observer = textDragObserver;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        TextDragObserver textDragObserver = this.$observer;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                long j = ((Offset) obj2).packedValue;
                switch (i) {
                    case 0:
                        textDragObserver.mo86onDragk4lQ0M(j);
                        break;
                    default:
                        textDragObserver.mo86onDragk4lQ0M(j);
                        break;
                }
                break;
            default:
                long j2 = ((Offset) obj2).packedValue;
                switch (i) {
                    case 0:
                        textDragObserver.mo86onDragk4lQ0M(j2);
                        break;
                    default:
                        textDragObserver.mo86onDragk4lQ0M(j2);
                        break;
                }
                break;
        }
        return unit;
    }
}
