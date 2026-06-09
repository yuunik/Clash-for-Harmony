package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
public final class HoverableKt$hoverable$2$3 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $hoverInteraction$delegate;
    public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
    public final /* synthetic */ CoroutineScope $scope;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1, reason: invalid class name */
    public final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        public final /* synthetic */ CoroutineContext $currentContext;
        public final /* synthetic */ MutableState $hoverInteraction$delegate;
        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
        public final /* synthetic */ CoroutineScope $scope;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00001 extends SuspendLambda implements Function2 {
            public final /* synthetic */ MutableState $hoverInteraction$delegate;
            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00001(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation) {
                super(2, continuation);
                this.$interactionSource = mutableInteractionSourceImpl;
                this.$hoverInteraction$delegate = mutableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00001(this.$interactionSource, this.$hoverInteraction$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00001) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (FocusableKt$focusable$2.access$invoke$emitEnter(this.$interactionSource, this.$hoverInteraction$delegate, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2, reason: invalid class name */
        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
            public final /* synthetic */ MutableState $hoverInteraction$delegate;
            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation) {
                super(2, continuation);
                this.$hoverInteraction$delegate = mutableState;
                this.$interactionSource = mutableInteractionSourceImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.$interactionSource, this.$hoverInteraction$delegate, continuation);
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
                    if (FocusableKt$focusable$2.access$invoke$emitExit(this.$interactionSource, this.$hoverInteraction$delegate, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineContext coroutineContext, CoroutineScope coroutineScope, MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation) {
            super(2, continuation);
            this.$currentContext = coroutineContext;
            this.$scope = coroutineScope;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$hoverInteraction$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$scope, this.$interactionSource, this.$hoverInteraction$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuspendingPointerInputFilter.PointerEventHandlerCoroutine) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0038 -> B:15:0x003d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 1
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L14
                java.lang.Object r1 = r10.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r1
                kotlin.ResultKt.throwOnFailure(r11)
                r3 = r1
                r1 = r0
                r0 = r10
                goto L3d
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1c:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                androidx.compose.ui.input.pointer.SuspendingPointerInputFilter$PointerEventHandlerCoroutine r11 = (androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine) r11
                r1 = r11
                r11 = r10
            L25:
                kotlin.coroutines.CoroutineContext r3 = r11.$currentContext
                boolean r3 = rikka.sui.Sui.isActive(r3)
                if (r3 == 0) goto L6c
                r11.L$0 = r1
                r11.label = r2
                java.lang.Object r3 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter.PointerEventHandlerCoroutine.awaitPointerEvent$default(r1, r11)
                if (r3 != r0) goto L38
                return r0
            L38:
                r9 = r0
                r0 = r11
                r11 = r3
                r3 = r1
                r1 = r9
            L3d:
                androidx.compose.ui.input.pointer.PointerEvent r11 = (androidx.compose.ui.input.pointer.PointerEvent) r11
                int r11 = r11.type
                r4 = 4
                r5 = 0
                if (r11 != r4) goto L47
                r4 = r2
                goto L48
            L47:
                r4 = r5
            L48:
                r6 = 0
                androidx.compose.runtime.MutableState r7 = r0.$hoverInteraction$delegate
                androidx.compose.foundation.interaction.MutableInteractionSourceImpl r8 = r0.$interactionSource
                if (r4 == 0) goto L55
                androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1 r11 = new androidx.compose.foundation.HoverableKt$hoverable$2$3$1$1
                r11.<init>(r8, r7, r6)
                goto L62
            L55:
                r4 = 5
                if (r11 != r4) goto L5a
                r11 = r2
                goto L5b
            L5a:
                r11 = r5
            L5b:
                if (r11 == 0) goto L68
                androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2 r11 = new androidx.compose.foundation.HoverableKt$hoverable$2$3$1$2
                r11.<init>(r8, r7, r6)
            L62:
                r4 = 3
                kotlinx.coroutines.CoroutineScope r7 = r0.$scope
                rikka.sui.Sui.launch$default(r7, r6, r5, r11, r4)
            L68:
                r11 = r0
                r0 = r1
                r1 = r3
                goto L25
            L6c:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.HoverableKt$hoverable$2$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoverableKt$hoverable$2$3(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation, CoroutineScope coroutineScope) {
        super(2, continuation);
        this.$scope = coroutineScope;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$hoverInteraction$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HoverableKt$hoverable$2$3 hoverableKt$hoverable$2$3 = new HoverableKt$hoverable$2$3(this.$interactionSource, this.$hoverInteraction$delegate, continuation, this.$scope);
        hoverableKt$hoverable$2$3.L$0 = obj;
        return hoverableKt$hoverable$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HoverableKt$hoverable$2$3) create((PointerInputScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this._context, this.$scope, this.$interactionSource, this.$hoverInteraction$delegate, null);
            this.label = 1;
            if (((SuspendingPointerInputFilter) pointerInputScope).awaitPointerEventScope(anonymousClass1, this) == coroutineSingletons) {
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
