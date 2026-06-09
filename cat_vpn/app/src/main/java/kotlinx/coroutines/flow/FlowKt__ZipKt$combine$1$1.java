package kotlinx.coroutines.flow;

import com.github.kr328.clash.app.main.overview.ProvidersViewModel;
import com.github.kr328.clash.app.main.profiles.editor.Action;
import com.github.kr328.clash.app.main.profiles.editor.ViewModel;
import com.github.kr328.clash.app.util.TaskRunner$submit$launchedJob$1$report$1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;

/* JADX INFO: loaded from: classes.dex */
public final class FlowKt__ZipKt$combine$1$1 extends SuspendLambda implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $transform;
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FlowKt__ZipKt$combine$1$1(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.$r8$classId = i;
        this.$transform = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                return invoke((FlowCollector) obj, (Object[]) obj2, (Continuation) obj3);
            case 1:
                return invoke((FlowCollector) obj, obj2, (Continuation) obj3);
            case 2:
                FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1((ViewModel) this.$transform, (Continuation) obj3, 2);
                flowKt__ZipKt$combine$1$1.L$0 = (TaskRunner$submit$launchedJob$1$report$1) obj;
                flowKt__ZipKt$combine$1$1.L$1 = (Action) obj2;
                return flowKt__ZipKt$combine$1$1.invokeSuspend(Unit.INSTANCE);
            case 3:
                return invoke((FlowCollector) obj, obj2, (Continuation) obj3);
            default:
                return invoke((FlowCollector) obj, (Object[]) obj2, (Continuation) obj3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x015b, code lost:
    
        if (r1 != r8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x027e, code lost:
    
        if (r1 == r8) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0147  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 894
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FlowKt__ZipKt$combine$1$1(Continuation continuation, Object obj, int i) {
        super(3, continuation);
        this.$r8$classId = i;
        this.$transform = obj;
    }

    public final Object invoke(FlowCollector flowCollector, Object obj, Continuation continuation) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj2 = this.$transform;
        switch (i) {
            case 1:
                FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(continuation, (ProvidersViewModel) obj2, 1);
                flowKt__ZipKt$combine$1$1.L$0 = flowCollector;
                flowKt__ZipKt$combine$1$1.L$1 = obj;
                return flowKt__ZipKt$combine$1$1.invokeSuspend(unit);
            default:
                FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$12 = new FlowKt__ZipKt$combine$1$1((Function2) obj2, continuation, 3);
                flowKt__ZipKt$combine$1$12.L$0 = flowCollector;
                flowKt__ZipKt$combine$1$12.L$1 = obj;
                return flowKt__ZipKt$combine$1$12.invokeSuspend(unit);
        }
    }

    public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj = this.$transform;
        switch (i) {
            case 0:
                FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1((Function3) obj, continuation, 0);
                flowKt__ZipKt$combine$1$1.L$0 = flowCollector;
                flowKt__ZipKt$combine$1$1.L$1 = objArr;
                return flowKt__ZipKt$combine$1$1.invokeSuspend(unit);
            default:
                FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$12 = new FlowKt__ZipKt$combine$1$1(continuation, (Function5) obj, 4);
                flowKt__ZipKt$combine$1$12.L$0 = flowCollector;
                flowKt__ZipKt$combine$1$12.L$1 = objArr;
                return flowKt__ZipKt$combine$1$12.invokeSuspend(unit);
        }
    }
}
