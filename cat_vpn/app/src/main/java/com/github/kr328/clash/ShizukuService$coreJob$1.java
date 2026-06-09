package com.github.kr328.clash;

import com.github.kr328.clash.app.core.CoreManager;
import com.github.kr328.clash.core.AndroidPlatform;
import com.github.kr328.clash.core.RunKt$runCore$2;
import com.github.kr328.clash.misc.Logger;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuService$coreJob$1 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ ShizukuService this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.ShizukuService$coreJob$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i, Object obj) {
            this.$r8$classId = i;
            this.this$0 = obj;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 330
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.ShizukuService$coreJob$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShizukuService$coreJob$1(ShizukuService shizukuService, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shizukuService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShizukuService$coreJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShizukuService$coreJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoreManager.Stage failed;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        ShizukuService shizukuService = this.this$0;
        try {
            try {
            } catch (Exception e) {
                Logger.debug$default("Shizuku", "Run core failed", e, null, 8);
                if (e instanceof CancellationException) {
                    failed = CoreManager.Stage.Dead.INSTANCE;
                } else {
                    CoreManager.Stage.Failed.Reason reason = CoreManager.Stage.Failed.Reason.Unknown;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.toString();
                    }
                    failed = new CoreManager.Stage.Failed(reason, message);
                }
                ShizukuService.access$setStage(shizukuService, failed);
                UnsignedKt.cancel$default(shizukuService);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidPlatform.Shizuku shizuku = new AndroidPlatform.Shizuku(shizukuService.context, shizukuService.notifier);
                Logger.debug$default("Shizuku", "Launching core", null, null, 12);
                this.label = 1;
                obj = ResultKt.channelFlow(new RunKt$runCore$2(shizuku, null));
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    UnsignedKt.cancel$default(shizukuService);
                    ArrayList arrayList = Logger.providers;
                    Logger.debug$default("Shizuku", "Core exited", null, null, 12);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0, shizukuService);
            this.label = 2;
            if (((Flow) obj).collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            UnsignedKt.cancel$default(shizukuService);
            ArrayList arrayList2 = Logger.providers;
            Logger.debug$default("Shizuku", "Core exited", null, null, 12);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            UnsignedKt.cancel$default(shizukuService);
            Logger.debug$default("Shizuku", "Core exited", null, null, 12);
            throw th;
        }
    }
}
