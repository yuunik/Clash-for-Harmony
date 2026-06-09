package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class Transition$animateTo$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $targetState;
    public final /* synthetic */ Transition $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Transition$animateTo$2(Transition transition, Object obj, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$tmp0_rcvr = transition;
        this.$targetState = obj;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Object obj = this.$targetState;
        Transition transition = this.$tmp0_rcvr;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                transition.animateTo$animation_core_release(obj, composer, i3 | 1);
                break;
            default:
                transition.updateTarget$animation_core_release(obj, composer, i3 | 1);
                break;
        }
    }
}
