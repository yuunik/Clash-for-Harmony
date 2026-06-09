package com.github.kr328.clash.core;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import com.github.kr328.clash.ShizukuService$coreJob$1;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class RunKt$runCore$2$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ ProducerScope $$this$channelFlow;
    public final /* synthetic */ AndroidProcess $process;
    public final /* synthetic */ AndroidPlatform $this_runCore;
    public /* synthetic */ Object L$0;
    public String L$1;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.core.RunKt$runCore$2$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ CoreAPI $api;
        public final /* synthetic */ AndroidPlatform $this_runCore;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AndroidPlatform androidPlatform, CoreAPI coreAPI, Continuation continuation) {
            super(2, continuation);
            this.$this_runCore = androidPlatform;
            this.$api = coreAPI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_runCore, this.$api, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Flow events;
            ShizukuService$coreJob$1.AnonymousClass1 anonymousClass1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                events = this.$this_runCore.getEvents();
                anonymousClass1 = new ShizukuService$coreJob$1.AnonymousClass1(3, this.$api);
                this.label = 1;
            } while (events.collect(anonymousClass1, this) != coroutineSingletons);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.RunKt$runCore$2$1$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ AndroidProcess $process;
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.core.RunKt$runCore$2$1$1$3$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ AndroidProcess $process;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidProcess androidProcess, Continuation continuation) {
                super(2, continuation);
                this.$process = androidProcess;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$process, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) throws IOException {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException {
                ResultKt.throwOnFailure(obj);
                this.$process.channel.channelFd.close();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.github.kr328.clash.core.RunKt$runCore$2$1$1$3$2, reason: invalid class name */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            public final /* synthetic */ AndroidProcess $process;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AndroidProcess androidProcess, Continuation continuation) {
                super(2, continuation);
                this.$process = androidProcess;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$process, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.$process.result.await(this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AndroidProcess androidProcess, Continuation continuation) {
            super(2, continuation);
            this.$process = androidProcess;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$process, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            AndroidProcess androidProcess = this.$process;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DefaultIoScheduler defaultIoScheduler = Dispatchers.IO;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(androidProcess, null);
                this.label = 1;
                if (Sui.withContext(defaultIoScheduler, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            long millis = TimeUnit.SECONDS.toMillis(10L);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(androidProcess, null);
            this.label = 2;
            obj = ResultKt.withTimeoutOrNull(millis, anonymousClass2, this);
            return obj == coroutineSingletons ? coroutineSingletons : obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RunKt$runCore$2$1$1(AndroidPlatform androidPlatform, ProducerScope producerScope, AndroidProcess androidProcess, Continuation continuation) {
        super(2, continuation);
        this.$this_runCore = androidPlatform;
        this.$$this$channelFlow = producerScope;
        this.$process = androidProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RunKt$runCore$2$1$1 runKt$runCore$2$1$1 = new RunKt$runCore$2$1$1(this.$this_runCore, this.$$this$channelFlow, this.$process, continuation);
        runKt$runCore$2$1$1.L$0 = obj;
        return runKt$runCore$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RunKt$runCore$2$1$1) create((CoreAPI) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0167 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0180 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ce A[RETURN] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11, types: [com.github.kr328.clash.core.bridge.Channel$FileDescriptor, java.lang.Exception, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Exception, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.lang.Exception, java.lang.String, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Exception, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v20, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Exception, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.github.kr328.clash.core.bridge.Bridge] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.core.RunKt$runCore$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.core.RunKt$runCore$2$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function1 {
        public final /* synthetic */ int $code;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(int i, int i2) {
            super(1);
            this.$r8$classId = i2;
            this.$code = i;
        }

        public final Integer invoke(IntrinsicMeasurable intrinsicMeasurable) {
            int i = this.$r8$classId;
            int i2 = this.$code;
            switch (i) {
                case 1:
                    return Integer.valueOf(intrinsicMeasurable.maxIntrinsicHeight(i2));
                case 2:
                    return Integer.valueOf(intrinsicMeasurable.maxIntrinsicWidth(i2));
                case 3:
                    return Integer.valueOf(intrinsicMeasurable.minIntrinsicHeight(i2));
                default:
                    return Integer.valueOf(intrinsicMeasurable.minIntrinsicWidth(i2));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            Unit unit = Unit.INSTANCE;
            switch (this.$r8$classId) {
                case 0:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    invoke((Logger$log$builder$1) obj);
                    break;
                case 7:
                    invoke((Logger$log$builder$1) obj);
                    break;
                default:
                    invoke((Logger$log$builder$1) obj);
                    break;
            }
            return unit;
        }

        public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
            int i = this.$r8$classId;
            int i2 = this.$code;
            switch (i) {
                case 0:
                    logger$log$builder$1.value(Integer.valueOf(i2), "code");
                    break;
                case 6:
                    logger$log$builder$1.value(Integer.valueOf(i2), "id");
                    break;
                case 7:
                    logger$log$builder$1.value(Integer.valueOf(i2), "id");
                    break;
                default:
                    logger$log$builder$1.value(Integer.valueOf(i2), "event");
                    break;
            }
        }
    }
}
