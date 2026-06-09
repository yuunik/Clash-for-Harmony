package androidx.compose.animation.core;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.gestures.DefaultFlingBehavior;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.material3.SwitchKt$Switch$3$invoke$$inlined$onDispose$1;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ReferentialEqualityPolicy;
import androidx.compose.runtime.SnapshotMutableStateImpl;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.CertificatePinner$check$1;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class InfiniteTransition$run$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ MutableState $toolingOverride;
    public /* synthetic */ Object L$0;
    public Ref$FloatRef L$1;
    public int label;
    public final /* synthetic */ InfiniteTransition this$0;

    /* JADX INFO: renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function1 {
        public final /* synthetic */ Object $$this$LaunchedEffect;
        public final /* synthetic */ Object $durationScale;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $toolingOverride;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
            super(1);
            this.$r8$classId = i;
            this.$toolingOverride = obj;
            this.this$0 = obj2;
            this.$durationScale = obj3;
            this.$$this$LaunchedEffect = obj4;
        }

        public final DisposableEffectResult invoke() {
            StringBuilder sb;
            String str;
            String string;
            int i = this.$r8$classId;
            Object obj = this.$$this$LaunchedEffect;
            Object obj2 = this.$durationScale;
            Object obj3 = this.this$0;
            Object obj4 = this.$toolingOverride;
            switch (i) {
                case 3:
                    TextInputService textInputService = (TextInputService) obj4;
                    if (textInputService != null) {
                        TextFieldState textFieldState = (TextFieldState) obj3;
                        if (textFieldState.getHasFocus()) {
                            textFieldState.inputSession = ArtificialStackFrames.restartInput$foundation_release(textInputService, (TextFieldValue) obj2, textFieldState.processor, (ImeOptions) obj, textFieldState.onValueChange, textFieldState.onImeActionPerformed);
                        }
                    }
                    return new SwitchKt$Switch$3$invoke$$inlined$onDispose$1(2);
                default:
                    SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) obj4;
                    CertificatePinner$check$1 certificatePinner$check$1 = new CertificatePinner$check$1((State) obj2, (State) obj, saveableStateRegistry, 6);
                    Object objInvoke = certificatePinner$check$1.invoke();
                    if (objInvoke == null || saveableStateRegistry.canBeSaved(objInvoke)) {
                        final SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3RegisterProvider = saveableStateRegistry.registerProvider((String) obj3, certificatePinner$check$1);
                        return new DisposableEffectResult() { // from class: androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public final void dispose() {
                                SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = anonymousClass3RegisterProvider;
                                SaveableStateRegistryImpl saveableStateRegistryImpl = SaveableStateRegistryImpl.this;
                                LinkedHashMap linkedHashMap = saveableStateRegistryImpl.valueProviders;
                                String str2 = anonymousClass3.$key;
                                List list = (List) linkedHashMap.remove(str2);
                                if (list != null) {
                                    list.remove(anonymousClass3.$valueProvider);
                                }
                                if (list == null || !(!list.isEmpty())) {
                                    return;
                                }
                                saveableStateRegistryImpl.valueProviders.put(str2, list);
                            }
                        };
                    }
                    if (objInvoke instanceof SnapshotMutableStateImpl) {
                        SnapshotMutableStateImpl snapshotMutableStateImpl = (SnapshotMutableStateImpl) objInvoke;
                        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE;
                        SnapshotMutationPolicy snapshotMutationPolicy = snapshotMutableStateImpl.policy;
                        if (snapshotMutationPolicy != neverEqualPolicy && snapshotMutationPolicy != StructuralEqualityPolicy.INSTANCE && snapshotMutationPolicy != ReferentialEqualityPolicy.INSTANCE) {
                            string = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                            throw new IllegalArgumentException(string);
                        }
                        sb = new StringBuilder("MutableState containing ");
                        sb.append(snapshotMutableStateImpl.getValue());
                        str = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                    } else {
                        sb = new StringBuilder();
                        sb.append(objInvoke);
                        str = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
                    }
                    sb.append(str);
                    string = sb.toString();
                    throw new IllegalArgumentException(string);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$FloatRef ref$FloatRef, ScrollScope scrollScope, Ref$FloatRef ref$FloatRef2, DefaultFlingBehavior defaultFlingBehavior) {
            super(1);
            this.$r8$classId = 2;
            this.$durationScale = ref$FloatRef;
            this.$toolingOverride = scrollScope;
            this.this$0 = ref$FloatRef2;
            this.$$this$LaunchedEffect = defaultFlingBehavior;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 280
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransition$run$1.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
        }

        public final void invoke(AnimationScope animationScope) {
            int i = this.$r8$classId;
            Object obj = this.$$this$LaunchedEffect;
            Object obj2 = this.this$0;
            Object obj3 = this.$durationScale;
            Object obj4 = this.$toolingOverride;
            switch (i) {
                case 1:
                    Animatable animatable = (Animatable) obj4;
                    Okio.updateState(animationScope, animatable.internalState);
                    Object objClampToBounds = animatable.clampToBounds(animationScope.getValue());
                    if (!UnsignedKt.areEqual(objClampToBounds, animationScope.getValue())) {
                        animatable.internalState.value$delegate.setValue(objClampToBounds);
                        ((AnimationState) obj2).value$delegate.setValue(objClampToBounds);
                        Function1 function1 = (Function1) obj3;
                        if (function1 != null) {
                            function1.invoke(animatable);
                        }
                        animationScope.isRunning$delegate.setValue(Boolean.FALSE);
                        animationScope.onCancel.invoke();
                        ((Ref$BooleanRef) obj).element = true;
                    } else {
                        Function1 function12 = (Function1) obj3;
                        if (function12 != null) {
                            function12.invoke(animatable);
                        }
                    }
                    break;
                default:
                    Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj3;
                    float fFloatValue = ((Number) animationScope.getValue()).floatValue() - ref$FloatRef.element;
                    float fScrollBy = ((ScrollScope) obj4).scrollBy(fFloatValue);
                    ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
                    ((Ref$FloatRef) obj2).element = ((Number) animationScope.typeConverter.convertFromVector.invoke(animationScope.velocityVector)).floatValue();
                    if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
                        animationScope.isRunning$delegate.setValue(Boolean.FALSE);
                        animationScope.onCancel.invoke();
                    }
                    ((DefaultFlingBehavior) obj).getClass();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.InfiniteTransition$run$1$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public /* synthetic */ float F$0;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.F$0 = ((Number) obj).floatValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(this.F$0 > 0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$1(MutableState mutableState, InfiniteTransition infiniteTransition, Continuation continuation) {
        super(2, continuation);
        this.$toolingOverride = mutableState;
        this.this$0 = infiniteTransition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InfiniteTransition$run$1 infiniteTransition$run$1 = new InfiniteTransition$run$1(this.$toolingOverride, this.this$0, continuation);
        infiniteTransition$run$1.L$0 = obj;
        return infiniteTransition$run$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InfiniteTransition$run$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0089 -> B:12:0x003d). Please report as a decompilation issue!!! */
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
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2a
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            kotlin.jvm.internal.Ref$FloatRef r1 = r12.L$1
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto L3b
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1e:
            kotlin.jvm.internal.Ref$FloatRef r1 = r12.L$1
            java.lang.Object r4 = r12.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.ResultKt.throwOnFailure(r13)
            r10 = r12
            r13 = r4
            goto L64
        L2a:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r4 = r13
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r13 = 1065353216(0x3f800000, float:1.0)
            r1.element = r13
        L3b:
            r10 = r12
            r13 = r4
        L3d:
            androidx.compose.animation.core.InfiniteTransition$run$1$1 r11 = new androidx.compose.animation.core.InfiniteTransition$run$1$1
            androidx.compose.runtime.MutableState r5 = r10.$toolingOverride
            androidx.compose.animation.core.InfiniteTransition r6 = r10.this$0
            r9 = 0
            r4 = r11
            r7 = r1
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r10.L$0 = r13
            r10.L$1 = r1
            r10.label = r3
            kotlin.coroutines.CoroutineContext r4 = r10.getContext()
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion.$$INSTANCE$2
            kotlin.coroutines.CoroutineContext$Element r4 = r4.get(r5)
            androidx.compose.animation.core.AnimationEndReason$EnumUnboxingLocalUtility.m(r4)
            java.lang.Object r4 = okio._UtilKt.withFrameNanos(r11, r10)
            if (r4 != r0) goto L64
            return r0
        L64:
            float r4 = r1.element
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L6d
            r4 = r3
            goto L6e
        L6d:
            r4 = 0
        L6e:
            if (r4 == 0) goto L3d
            androidx.compose.ui.node.LayoutNode$_foldedChildren$1 r4 = new androidx.compose.ui.node.LayoutNode$_foldedChildren$1
            r4.<init>(r3, r13)
            kotlinx.coroutines.flow.SafeFlow r4 = okio._UtilKt.snapshotFlow(r4)
            androidx.compose.animation.core.InfiniteTransition$run$1$3 r5 = new androidx.compose.animation.core.InfiniteTransition$run$1$3
            r6 = 0
            r5.<init>(r6)
            r10.L$0 = r13
            r10.L$1 = r1
            r10.label = r2
            java.lang.Object r4 = kotlin.ResultKt.first(r4, r5, r10)
            if (r4 != r0) goto L3d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransition$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
