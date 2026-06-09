package kotlinx.coroutines.flow;

import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes.dex */
public final class FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 implements Flow {
    public final /* synthetic */ Flow $flow$inlined;
    public final /* synthetic */ Flow $this_combine$inlined;
    public final /* synthetic */ Function3 $transform$inlined;

    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(SharedFlow sharedFlow, Flow flow, Function3 function3) {
        this.$this_combine$inlined = sharedFlow;
        this.$flow$inlined = flow;
        this.$transform$inlined = function3;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        Object objCombineInternal = ResultKt.combineInternal(continuation, TextKt$LocalI18n$1.INSTANCE$11, new FlowKt__ZipKt$combine$1$1(this.$transform$inlined, (Continuation) null, 0), flowCollector, new Flow[]{this.$this_combine$inlined, this.$flow$inlined});
        return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : Unit.INSTANCE;
    }
}
