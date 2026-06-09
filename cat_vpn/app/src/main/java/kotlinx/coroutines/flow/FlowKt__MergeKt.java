package kotlinx.coroutines.flow;

import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__MergeKt {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        Okio.systemProp("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);
    }
}
