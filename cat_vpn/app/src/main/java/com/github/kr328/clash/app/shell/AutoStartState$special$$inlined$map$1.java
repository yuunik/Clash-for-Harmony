package com.github.kr328.clash.app.shell;

import androidx.compose.material3.MappedInteractionSource;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1;
import kotlinx.coroutines.flow.StartedLazily;

/* JADX INFO: loaded from: classes.dex */
public final class AutoStartState$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $this_unsafeTransform$inlined;
    public final /* synthetic */ Object this$0;

    public /* synthetic */ AutoStartState$special$$inlined$map$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.$this_unsafeTransform$inlined = obj;
        this.this$0 = obj2;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.$r8$classId;
        int i2 = 4;
        Object obj = this.this$0;
        Object obj2 = this.$this_unsafeTransform$inlined;
        switch (i) {
            case 0:
                Object objCollect = ((Flow) obj2).collect(new StartedLazily.AnonymousClass1.C00251(flowCollector, (AutoStartState) obj, 5), continuation);
                return objCollect == coroutineSingletons ? objCollect : unit;
            case 1:
                Object objCollect2 = ((Flow) obj2).collect(new StartedLazily.AnonymousClass1.C00251(flowCollector, (MappedInteractionSource) obj, 3), continuation);
                return objCollect2 == coroutineSingletons ? objCollect2 : unit;
            case 2:
                Object objCollect3 = ((Flow) obj2).collect(new StartedLazily.AnonymousClass1.C00251(flowCollector, (ViewModel) obj, i2), continuation);
                return objCollect3 == coroutineSingletons ? objCollect3 : unit;
            case 3:
                Object objCollect4 = ((Flow) obj2).collect(new StartedLazily.AnonymousClass1.C00251(flowCollector, (Function1) obj, 6), continuation);
                return objCollect4 == coroutineSingletons ? objCollect4 : unit;
            default:
                Object objCombineInternal = ResultKt.combineInternal(continuation, TextKt$LocalI18n$1.INSTANCE$11, new FlowKt__ZipKt$combine$1$1((Continuation) null, (Function5) obj, i2), flowCollector, (Flow[]) obj2);
                return objCombineInternal == coroutineSingletons ? objCombineInternal : unit;
        }
    }
}
