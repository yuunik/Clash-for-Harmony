package com.github.kr328.clash;

import com.github.kr328.clash.misc.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuService$notificationJob$1 extends SuspendLambda implements Function2 {
    public int label;
    public final /* synthetic */ ShizukuService this$0;

    /* JADX INFO: renamed from: com.github.kr328.clash.ShizukuService$notificationJob$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public /* synthetic */ int I$0;
        public int label;
        public final /* synthetic */ ShizukuService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ShizukuService shizukuService, Continuation continuation) {
            super(2, continuation);
            this.this$0 = shizukuService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.I$0 > 0) {
                    Notifier notifier = this.this$0.notifier;
                    int i2 = ShizukuService.NotificationId;
                    this.label = 1;
                    if (notifier.showStatusNotification(i2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShizukuService$notificationJob$1(ShizukuService shizukuService, Continuation continuation) {
        super(2, continuation);
        this.this$0 = shizukuService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShizukuService$notificationJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShizukuService$notificationJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Exception exc = null;
        byte b = 0;
        byte b2 = 0;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = new FlowKt__ZipKt$combine$$inlined$unsafeFlow$1(AliveLocks.usingListeners, AliveLocks.updatingTasks, new AnonymousClass1(0, b == true ? 1 : 0));
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
                    this.label = 1;
                    if (ResultKt.collectLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, anonymousClass2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Logger.warn$default("Shizuku", "Notify notification failed", e, null, 8);
            }
            return Unit.INSTANCE;
        } finally {
            Logger.debug$default("Shizuku", "Notification job exited", null, null, 12);
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.ShizukuService$notificationJob$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function3 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ int I$0;
        public /* synthetic */ int I$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(int i, Continuation continuation) {
            super(3, continuation);
            this.$r8$classId = i;
        }

        public final Integer invoke(int i, int i2, Continuation continuation) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0, continuation);
                    anonymousClass1.I$0 = i;
                    anonymousClass1.I$1 = i2;
                    return (Integer) anonymousClass1.invokeSuspend(unit);
                default:
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(1, continuation);
                    anonymousClass12.I$0 = i;
                    anonymousClass12.I$1 = i2;
                    return (Integer) anonymousClass12.invokeSuspend(unit);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    ResultKt.throwOnFailure(obj);
                    break;
            }
            return new Integer(this.I$0 + this.I$1);
        }

        @Override // kotlin.jvm.functions.Function3
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            switch (this.$r8$classId) {
            }
            return invoke(((Number) obj).intValue(), ((Number) obj2).intValue(), (Continuation) obj3);
        }
    }
}
