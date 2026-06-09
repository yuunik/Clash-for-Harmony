package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class StaticProvidableCompositionLocal extends ProvidableCompositionLocal {
    public StaticProvidableCompositionLocal(Function0 function0) {
        super(function0);
    }

    @Override // androidx.compose.runtime.CompositionLocal
    public final State provided$runtime_release(Object obj, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1121811719);
        StaticValueHolder staticValueHolder = new StaticValueHolder(obj);
        composerImpl.end(false);
        return staticValueHolder;
    }
}
