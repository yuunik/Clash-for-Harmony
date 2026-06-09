package androidx.compose.foundation;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Alignment;

/* JADX INFO: loaded from: classes.dex */
public final class NoIndication implements Indication {
    public static final NoIndication INSTANCE = new NoIndication();

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(285654452);
        Alignment.Companion companion = Alignment.Companion.INSTANCE;
        composerImpl.end(false);
        return companion;
    }
}
