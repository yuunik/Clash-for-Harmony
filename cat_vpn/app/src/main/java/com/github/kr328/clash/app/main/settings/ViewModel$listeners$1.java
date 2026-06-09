package com.github.kr328.clash.app.main.settings;

import com.github.kr328.clash.Clash;
import com.github.kr328.clash.app.api.General;
import com.github.kr328.clash.app.api.Listeners$Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequencesKt___SequencesJvmKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$listeners$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewModel$listeners$1(ViewModel viewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = viewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ViewModel$listeners$1 viewModel$listeners$1 = new ViewModel$listeners$1(this.this$0, continuation);
        viewModel$listeners$1.L$0 = obj;
        return viewModel$listeners$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewModel$listeners$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        ViewModel viewModel = this.this$0;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            General general = viewModel.context.api.listeners;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = general.getAll(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Map map = (Map) obj;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Listeners$Type) ((Map.Entry) it.next()).getKey());
        }
        List<Listeners$Type> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new CipherSuite$Companion$ORDER_BY_NAME$1(7));
        ArrayList arrayList2 = new ArrayList(SequencesKt___SequencesJvmKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Listeners$Type listeners$Type : listSortedWith) {
            arrayList2.add(ResultKt.subscribe(viewModel.context.api, new Clash.AnonymousClass1.C00151.C00161(27, listeners$Type), new ViewModel$listeners$1$configs$3$2(viewModel, listeners$Type, null)));
        }
        SafeFlow safeFlow = new SafeFlow(1, (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList2).toArray(new Flow[0]));
        this.L$0 = null;
        this.label = 2;
        Object objCollect = safeFlow.collect(flowCollector, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
