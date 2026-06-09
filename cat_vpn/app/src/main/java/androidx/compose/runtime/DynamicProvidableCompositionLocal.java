package androidx.compose.runtime;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class DynamicProvidableCompositionLocal extends ProvidableCompositionLocal {
    public final SnapshotMutationPolicy policy;

    public DynamicProvidableCompositionLocal(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        super(function0);
        this.policy = snapshotMutationPolicy;
    }

    @Override // androidx.compose.runtime.CompositionLocal
    public final State provided$runtime_release(Object obj, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl, -84026900, -492369756);
        if (objM0m == Alignment.Companion.Empty) {
            objM0m = new ParcelableSnapshotMutableState(obj, this.policy);
            composerImpl.updateValue(objM0m);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objM0m;
        mutableState.setValue(obj);
        composerImpl.end(false);
        return mutableState;
    }
}
