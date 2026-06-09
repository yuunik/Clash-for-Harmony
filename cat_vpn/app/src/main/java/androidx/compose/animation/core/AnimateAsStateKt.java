package androidx.compose.animation.core;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.IntOffset;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.Channel;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateAsStateKt {
    public static final SpringSpec defaultAnimation = Okio.spring$default(0.0f, null, 7);

    /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3, reason: invalid class name */
    public final class AnonymousClass3 extends SuspendLambda implements Function2 {
        public final /* synthetic */ State $animSpec$delegate;
        public final /* synthetic */ Animatable $animatable;
        public final /* synthetic */ Channel $channel;
        public final /* synthetic */ State $listener$delegate;
        public /* synthetic */ Object L$0;
        public BufferedChannel.BufferedChannelIterator L$1;
        public int label;

        /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1, reason: invalid class name */
        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
            public final /* synthetic */ State $animSpec$delegate;
            public final /* synthetic */ Animatable $animatable;
            public final /* synthetic */ State $listener$delegate;
            public final /* synthetic */ Object $newTarget;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Object obj, Animatable animatable, State state, State state2, Continuation continuation) {
                super(2, continuation);
                this.$newTarget = obj;
                this.$animatable = animatable;
                this.$animSpec$delegate = state;
                this.$listener$delegate = state2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$newTarget, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Animatable animatable = this.$animatable;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object value = animatable.targetValue$delegate.getValue();
                    Object obj2 = this.$newTarget;
                    if (!UnsignedKt.areEqual(obj2, value)) {
                        SpringSpec springSpec = AnimateAsStateKt.defaultAnimation;
                        AnimationSpec animationSpec = (AnimationSpec) this.$animSpec$delegate.getValue();
                        this.label = 1;
                        if (Animatable.animateTo$default(animatable, obj2, animationSpec, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SpringSpec springSpec2 = AnimateAsStateKt.defaultAnimation;
                Function1 function1 = (Function1) this.$listener$delegate.getValue();
                if (function1 != null) {
                    function1.invoke(animatable.getValue());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Channel channel, Animatable animatable, State state, State state2, Continuation continuation) {
            super(2, continuation);
            this.$channel = channel;
            this.$animatable = animatable;
            this.$animSpec$delegate = state;
            this.$listener$delegate = state2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003f A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003d -> B:12:0x0040). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                r17 = this;
                r0 = r17
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L20
                if (r2 != r3) goto L18
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r2 = r0.L$1
                java.lang.Object r4 = r0.L$0
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                kotlin.ResultKt.throwOnFailure(r18)
                r6 = r18
                r5 = r0
                goto L40
            L18:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L20:
                kotlin.ResultKt.throwOnFailure(r18)
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                kotlinx.coroutines.channels.Channel r4 = r0.$channel
                kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r4 = r4.iterator()
                r5 = r0
                r16 = r4
                r4 = r2
                r2 = r16
            L33:
                r5.L$0 = r4
                r5.L$1 = r2
                r5.label = r3
                java.lang.Object r6 = r2.hasNext(r5)
                if (r6 != r1) goto L40
                return r1
            L40:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L71
                java.lang.Object r6 = r2.next()
                kotlinx.coroutines.channels.Channel r7 = r5.$channel
                java.lang.Object r7 = r7.mo580tryReceivePtdJZtk()
                boolean r8 = r7 instanceof kotlinx.coroutines.channels.ChannelResult.Failed
                r9 = 0
                if (r8 != 0) goto L58
                goto L59
            L58:
                r7 = r9
            L59:
                if (r7 != 0) goto L5d
                r11 = r6
                goto L5e
            L5d:
                r11 = r7
            L5e:
                androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1 r6 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1
                androidx.compose.animation.core.Animatable r12 = r5.$animatable
                androidx.compose.runtime.State r13 = r5.$animSpec$delegate
                androidx.compose.runtime.State r14 = r5.$listener$delegate
                r15 = 0
                r10 = r6
                r10.<init>(r11, r12, r13, r14, r15)
                r7 = 3
                r8 = 0
                rikka.sui.Sui.launch$default(r4, r9, r8, r6, r7)
                goto L33
            L71:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Map map = VisibilityThresholdsKt.visibilityThresholdMap;
        int i = Size.$r8$clinit;
        _UtilKt.Size(0.5f, 0.5f);
        int i2 = Offset.$r8$clinit;
        ActualKt.Offset(0.5f, 0.5f);
        int i3 = IntOffset.$r8$clinit;
        ResultKt.IntOffset(1, 1);
        UnsignedKt.IntSize(1, 1);
    }

    public static final State animateFloatAsState(float f, AnimationSpec animationSpec, float f2, Function1 function1, Composer composer, int i, int i2) {
        AnimationSpec animationSpec2;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(668842840);
        int i3 = i2 & 2;
        SpringSpec springSpec = defaultAnimation;
        if (i3 != 0) {
            animationSpec = springSpec;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.01f;
        }
        String str = (i2 & 8) != 0 ? "FloatAnimation" : null;
        Function1 function12 = (i2 & 16) != 0 ? null : function1;
        composerImpl.startReplaceableGroup(841393662);
        if (animationSpec == springSpec) {
            Float fValueOf = Float.valueOf(f2);
            composerImpl.startReplaceableGroup(1157296644);
            boolean zChanged = composerImpl.changed(fValueOf);
            Object objNextSlot = composerImpl.nextSlot();
            if (zChanged || objNextSlot == Alignment.Companion.Empty) {
                objNextSlot = Okio.spring$default(0.0f, Float.valueOf(f2), 3);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            animationSpec2 = (AnimationSpec) objNextSlot;
        } else {
            animationSpec2 = animationSpec;
        }
        composerImpl.end(false);
        int i4 = i << 3;
        State stateAnimateValueAsState = animateValueAsState(Float.valueOf(f), VectorConvertersKt.FloatToVector, animationSpec2, Float.valueOf(f2), str, function12, composerImpl, (i & 14) | (i4 & 7168) | (57344 & i4) | (i4 & 458752), 0);
        composerImpl.end(false);
        return stateAnimateValueAsState;
    }

    public static final State animateValueAsState(final Object obj, TwoWayConverterImpl twoWayConverterImpl, AnimationSpec animationSpec, Float f, String str, Function1 function1, Composer composer, int i, int i2) {
        AnimationSpec springSpec;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1994373980);
        int i3 = i2 & 4;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        if (i3 != 0) {
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            if (objNextSlot == artificialStackFrames) {
                objNextSlot = Okio.spring$default(0.0f, null, 7);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            springSpec = (AnimationSpec) objNextSlot;
        } else {
            springSpec = animationSpec;
        }
        Float f2 = (i2 & 8) != 0 ? null : f;
        Function1 function12 = (i2 & 32) != 0 ? null : function1;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot2 = composerImpl.nextSlot();
        if (objNextSlot2 == artificialStackFrames) {
            objNextSlot2 = _UtilKt.mutableStateOf$default(null);
            composerImpl.updateValue(objNextSlot2);
        }
        composerImpl.end(false);
        MutableState mutableState = (MutableState) objNextSlot2;
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot3 = composerImpl.nextSlot();
        if (objNextSlot3 == artificialStackFrames) {
            objNextSlot3 = new Animatable(obj, twoWayConverterImpl, f2, 0);
            composerImpl.updateValue(objNextSlot3);
        }
        composerImpl.end(false);
        Animatable animatable = (Animatable) objNextSlot3;
        MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(function12, composerImpl);
        if (f2 != null && (springSpec instanceof SpringSpec)) {
            SpringSpec springSpec2 = (SpringSpec) springSpec;
            if (!UnsignedKt.areEqual(springSpec2.visibilityThreshold, f2)) {
                springSpec = new SpringSpec(springSpec2.dampingRatio, springSpec2.stiffness, f2);
            }
        }
        MutableState mutableStateRememberUpdatedState2 = _UtilKt.rememberUpdatedState(springSpec, composerImpl);
        composerImpl.startReplaceableGroup(-492369756);
        Object objNextSlot4 = composerImpl.nextSlot();
        if (objNextSlot4 == artificialStackFrames) {
            objNextSlot4 = UnsignedKt.Channel$default(-1, null, 6);
            composerImpl.updateValue(objNextSlot4);
        }
        composerImpl.end(false);
        final Channel channel = (Channel) objNextSlot4;
        UnsignedKt.SideEffect(new Function0() { // from class: androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                channel.mo581trySendJP2dKIU(obj);
                return Unit.INSTANCE;
            }
        }, composerImpl);
        UnsignedKt.LaunchedEffect(channel, new AnonymousClass3(channel, animatable, mutableStateRememberUpdatedState2, mutableStateRememberUpdatedState, null), composerImpl);
        State state = (State) mutableState.getValue();
        if (state == null) {
            state = animatable.internalState;
        }
        composerImpl.end(false);
        return state;
    }

    public static final State animateFloatAsState(float f, TweenSpec tweenSpec, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(1091643291);
        State stateAnimateFloatAsState = animateFloatAsState(f, tweenSpec, 0.01f, null, composerImpl, 48, 8);
        composerImpl.end(false);
        return stateAnimateFloatAsState;
    }
}
