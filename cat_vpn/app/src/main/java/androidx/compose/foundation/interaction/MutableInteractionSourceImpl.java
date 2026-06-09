package androidx.compose.foundation.interaction;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MutableInteractionSourceImpl implements InteractionSource {
    public final SharedFlowImpl interactions = Sui.MutableSharedFlow(0, 16, BufferOverflow.DROP_OLDEST);

    public final Object emit(Interaction interaction, Continuation continuation) {
        Object objEmit = this.interactions.emit(interaction, continuation);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public final Flow getInteractions() {
        return this.interactions;
    }

    public final void tryEmit(Interaction interaction) {
        this.interactions.tryEmit(interaction);
    }
}
