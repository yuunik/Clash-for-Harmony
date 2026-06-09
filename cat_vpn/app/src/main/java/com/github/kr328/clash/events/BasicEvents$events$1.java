package com.github.kr328.clash.events;

import com.github.kr328.clash.app.text.TextKt$LocalI18n$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class BasicEvents$events$1 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: com.github.kr328.clash.events.BasicEvents$events$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProducerScope $$this$callbackFlow;
        public int label;

        /* JADX INFO: renamed from: com.github.kr328.clash.events.BasicEvents$events$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00241 extends SuspendLambda implements Function2 {
            public final /* synthetic */ ProducerScope $$this$callbackFlow;
            public /* synthetic */ boolean Z$0;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00241(ProducerScope producerScope, Continuation continuation) {
                super(2, continuation);
                this.$$this$callbackFlow = producerScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00241 c00241 = new C00241(this.$$this$callbackFlow, continuation);
                c00241.Z$0 = ((Boolean) obj).booleanValue();
                return c00241;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00241) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.Z$0;
                    ProducerScope producerScope = this.$$this$callbackFlow;
                    if (z) {
                        Integer num = new Integer(4);
                        this.label = 1;
                        if (((ProducerCoroutine) producerScope).send(num, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        Integer num2 = new Integer(3);
                        this.label = 2;
                        if (((ProducerCoroutine) producerScope).send(num2, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$callbackFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BasicScreenReceiver.INSTANCE.getClass();
                ReadonlyStateFlow readonlyStateFlow = BasicScreenReceiver.current;
                C00241 c00241 = new C00241(this.$$this$callbackFlow, null);
                this.label = 1;
                if (ResultKt.collectLatest(readonlyStateFlow, c00241, this) == coroutineSingletons) {
                    return coroutineSingletons;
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

    /* JADX INFO: renamed from: com.github.kr328.clash.events.BasicEvents$events$1$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProducerScope $$this$callbackFlow;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$$this$callbackFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0039 -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L1a
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L15:
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = r5
                goto L29
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                r6 = r5
            L1e:
                kotlinx.coroutines.channels.BufferedChannel r1 = com.github.kr328.clash.TimeZoneReceiver.TimeZoneChangedEvents
                r6.label = r3
                java.lang.Object r1 = r1.receive(r6)
                if (r1 != r0) goto L29
                return r0
            L29:
                java.lang.Integer r1 = new java.lang.Integer
                r4 = 0
                r1.<init>(r4)
                r6.label = r2
                kotlinx.coroutines.channels.ProducerScope r4 = r6.$$this$callbackFlow
                kotlinx.coroutines.channels.ProducerCoroutine r4 = (kotlinx.coroutines.channels.ProducerCoroutine) r4
                java.lang.Object r1 = r4.send(r1, r6)
                if (r1 != r0) goto L1e
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.events.BasicEvents$events$1.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.github.kr328.clash.events.BasicEvents$events$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ ProducerScope $$this$callbackFlow;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.$$this$callbackFlow = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$$this$callbackFlow, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005e -> B:12:0x0022). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto Lf
                if (r1 == r4) goto L1b
                if (r1 == r3) goto Lf
                if (r1 != r2) goto L13
            Lf:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L21
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                r1 = r0
                r0 = r7
                goto L31
            L21:
                r8 = r7
            L22:
                kotlinx.coroutines.channels.BufferedChannel r1 = com.github.kr328.clash.VpnService.Events
                r8.label = r4
                java.lang.Object r1 = r1.receive(r8)
                if (r1 != r0) goto L2d
                return r0
            L2d:
                r6 = r0
                r0 = r8
                r8 = r1
                r1 = r6
            L31:
                com.github.kr328.clash.VpnService$Event r8 = (com.github.kr328.clash.VpnService.Event) r8
                int r8 = r8.ordinal()
                kotlinx.coroutines.channels.ProducerScope r5 = r0.$$this$callbackFlow
                if (r8 == 0) goto L4e
                if (r8 == r4) goto L3e
                goto L5e
            L3e:
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r3)
                r0.label = r2
                kotlinx.coroutines.channels.ProducerCoroutine r5 = (kotlinx.coroutines.channels.ProducerCoroutine) r5
                java.lang.Object r8 = r5.send(r8, r0)
                if (r8 != r1) goto L5e
                return r1
            L4e:
                java.lang.Integer r8 = new java.lang.Integer
                r8.<init>(r4)
                r0.label = r3
                kotlinx.coroutines.channels.ProducerCoroutine r5 = (kotlinx.coroutines.channels.ProducerCoroutine) r5
                java.lang.Object r8 = r5.send(r8, r0)
                if (r8 != r1) goto L5e
                return r1
            L5e:
                r8 = r0
                r0 = r1
                goto L22
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.events.BasicEvents$events$1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BasicEvents$events$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BasicEvents$events$1 basicEvents$events$1 = new BasicEvents$events$1(continuation);
        basicEvents$events$1.L$0 = obj;
        return basicEvents$events$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicEvents$events$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Sui.launch$default(producerScope, null, 0, new AnonymousClass1(producerScope, null), 3);
            Sui.launch$default(producerScope, null, 0, new AnonymousClass2(producerScope, null), 3);
            Sui.launch$default(producerScope, null, 0, new AnonymousClass3(producerScope, null), 3);
            this.label = 1;
            if (UnsignedKt.awaitClose(producerScope, TextKt$LocalI18n$1.INSTANCE$10, this) == coroutineSingletons) {
                return coroutineSingletons;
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
