package androidx.compose.runtime;

import androidx.compose.runtime.CompositionImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$realizeDowns$1 extends Lambda implements Function3 {
    public final /* synthetic */ Object $nodes;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposerImpl$realizeDowns$1(int i, Object obj) {
        super(3);
        this.$r8$classId = i;
        this.$nodes = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
            case 1:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
            default:
                invoke((Applier) obj, (SlotWriter) obj2, (CompositionImpl.RememberEventDispatcher) obj3);
                break;
        }
        return unit;
    }

    public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
        int i = this.$r8$classId;
        Object obj = this.$nodes;
        switch (i) {
            case 0:
                for (Object obj2 : (Object[]) obj) {
                    applier.down(obj2);
                }
                break;
            case 1:
                rememberEventDispatcher.sideEffects.add((Function0) obj);
                break;
            default:
                slotWriter.ensureStarted(slotWriter.anchorIndex((Anchor) obj));
                break;
        }
    }
}
