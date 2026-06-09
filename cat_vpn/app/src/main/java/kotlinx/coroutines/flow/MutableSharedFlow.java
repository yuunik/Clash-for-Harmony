package kotlinx.coroutines.flow;

/* JADX INFO: loaded from: classes.dex */
public interface MutableSharedFlow extends SharedFlow, FlowCollector {
    void resetReplayCache();

    boolean tryEmit(Object obj);
}
