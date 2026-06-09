package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class LongPressTextDragObserverKt$detectDragGesturesWithObserver$3 extends Lambda implements Function0 {
    public final /* synthetic */ TextDragObserver $observer;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongPressTextDragObserverKt$detectDragGesturesWithObserver$3(TextDragObserver textDragObserver, int i) {
        super(0);
        this.$r8$classId = i;
        this.$observer = textDragObserver;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m83invoke();
                break;
            case 1:
                m83invoke();
                break;
            case 2:
                m83invoke();
                break;
            default:
                m83invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m83invoke() {
        int i = this.$r8$classId;
        TextDragObserver textDragObserver = this.$observer;
        switch (i) {
            case 0:
                textDragObserver.onStop();
                break;
            case 1:
                textDragObserver.onStop();
                break;
            case 2:
                textDragObserver.onCancel();
                break;
            default:
                textDragObserver.onCancel();
                break;
        }
    }
}
