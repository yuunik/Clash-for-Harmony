package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import com.github.kr328.clash.app.shell.AutoStartState$special$$inlined$map$1;
import java.util.LinkedHashMap;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes.dex */
public final class MappedInteractionSource implements InteractionSource {
    public final long delta;
    public final AutoStartState$special$$inlined$map$1 interactions;
    public final LinkedHashMap mappedPresses = new LinkedHashMap();

    public MappedInteractionSource(MutableInteractionSourceImpl mutableInteractionSourceImpl, long j) {
        this.delta = j;
        this.interactions = new AutoStartState$special$$inlined$map$1(mutableInteractionSourceImpl.interactions, 1, this);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public final Flow getInteractions() {
        return this.interactions;
    }
}
