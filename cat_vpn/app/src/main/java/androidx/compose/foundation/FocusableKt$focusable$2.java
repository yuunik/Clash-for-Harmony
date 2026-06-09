package androidx.compose.foundation;

import _COROUTINE.ArtificialStackFrames;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.interaction.FocusInteraction$Focus;
import androidx.compose.foundation.interaction.FocusInteraction$Unfocus;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import androidx.compose.material3.SwitchKt$Switch$3$invoke$$inlined$onDispose$1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerImpl$recordInsert$2;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.Latch$await$2$2;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetModifierNode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt$pointerHoverIcon$2$1;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.PinnableContainerKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import com.github.kr328.clash.app.api.client.Http;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class FocusableKt$focusable$2 extends Lambda implements Function3 {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusableKt$focusable$2(MutableInteractionSourceImpl mutableInteractionSourceImpl, boolean z) {
        super(3);
        this.$r8$classId = 1;
        this.$enabled = z;
        this.$interactionSource = mutableInteractionSourceImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$invoke$emitEnter(androidx.compose.foundation.interaction.MutableInteractionSourceImpl r4, androidx.compose.runtime.MutableState r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitEnter$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitEnter$1 r0 = (androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitEnter$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitEnter$1 r0 = new androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitEnter$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            androidx.compose.foundation.interaction.HoverInteraction$Enter r4 = r0.L$1
            androidx.compose.runtime.MutableState r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.getValue()
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = (androidx.compose.foundation.interaction.HoverInteraction$Enter) r6
            if (r6 != 0) goto L54
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = new androidx.compose.foundation.interaction.HoverInteraction$Enter
            r6.<init>()
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r4 = r4.emit(r6, r0)
            if (r4 != r1) goto L50
            goto L56
        L50:
            r4 = r6
        L51:
            r5.setValue(r4)
        L54:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.FocusableKt$focusable$2.access$invoke$emitEnter(androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.MutableState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$invoke$emitExit(androidx.compose.foundation.interaction.MutableInteractionSourceImpl r4, androidx.compose.runtime.MutableState r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitExit$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitExit$1 r0 = (androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitExit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitExit$1 r0 = new androidx.compose.foundation.HoverableKt$hoverable$2$invoke$emitExit$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            androidx.compose.runtime.MutableState r5 = r0.L$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.getValue()
            androidx.compose.foundation.interaction.HoverInteraction$Enter r6 = (androidx.compose.foundation.interaction.HoverInteraction$Enter) r6
            if (r6 == 0) goto L50
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.emit(r2, r0)
            if (r4 != r1) goto L4c
            goto L52
        L4c:
            r4 = 0
            r5.setValue(r4)
        L50:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L52:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.FocusableKt$focusable$2.access$invoke$emitExit(androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.MutableState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean invoke$lambda$2(MutableState mutableState) {
        return ((Boolean) mutableState.getValue()).booleanValue();
    }

    public final Modifier invoke(Modifier modifier, Composer composer) {
        boolean z;
        Modifier modifier2;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$3;
        Modifier modifierComposed = Modifier.Companion.$$INSTANCE;
        int i = this.$r8$classId;
        int i2 = 1;
        int i3 = 4;
        final boolean z2 = this.$enabled;
        Object obj = this.$interactionSource;
        int i4 = 0;
        switch (i) {
            case 0:
                ComposerImpl composerImpl = (ComposerImpl) composer;
                composerImpl.startReplaceableGroup(1871352361);
                composerImpl.startReplaceableGroup(773894976);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl.nextSlot();
                if (objNextSlot == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
                    composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
                    objNextSlot = compositionScopedCoroutineScopeCanceller;
                }
                composerImpl.end(false);
                final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
                composerImpl.end(false);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot2 = composerImpl.nextSlot();
                if (objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = _UtilKt.mutableStateOf$default(null);
                    composerImpl.updateValue(objNextSlot2);
                }
                composerImpl.end(false);
                final MutableState mutableState = (MutableState) objNextSlot2;
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot3 = composerImpl.nextSlot();
                if (objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = _UtilKt.mutableStateOf$default(Boolean.FALSE);
                    composerImpl.updateValue(objNextSlot3);
                }
                composerImpl.end(false);
                final MutableState mutableState2 = (MutableState) objNextSlot3;
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot4 = composerImpl.nextSlot();
                if (objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = new FocusRequester();
                    composerImpl.updateValue(objNextSlot4);
                }
                composerImpl.end(false);
                FocusRequester focusRequester = (FocusRequester) objNextSlot4;
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot5 = composerImpl.nextSlot();
                if (objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = new BringIntoViewRequesterImpl();
                    composerImpl.updateValue(objNextSlot5);
                }
                composerImpl.end(false);
                final BringIntoViewRequester bringIntoViewRequester = (BringIntoViewRequester) objNextSlot5;
                final MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) obj;
                composerImpl.startReplaceableGroup(511388516);
                boolean zChanged = composerImpl.changed(mutableState) | composerImpl.changed(mutableInteractionSourceImpl);
                Object objNextSlot6 = composerImpl.nextSlot();
                if (zChanged || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = new FocusableKt$focusable$2$1$1(mutableState, mutableInteractionSourceImpl, i4);
                    composerImpl.updateValue(objNextSlot6);
                }
                composerImpl.end(false);
                UnsignedKt.DisposableEffect(mutableInteractionSourceImpl, (Function1) objNextSlot6, composerImpl);
                UnsignedKt.DisposableEffect(Boolean.valueOf(z2), new Function1() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.2

                    /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$2$1, reason: invalid class name */
                    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                        public final /* synthetic */ MutableState $focusedInteraction;
                        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
                        public MutableState L$0;
                        public int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass1(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation) {
                            super(2, continuation);
                            this.$focusedInteraction = mutableState;
                            this.$interactionSource = mutableInteractionSourceImpl;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation create(Object obj, Continuation continuation) {
                            return new AnonymousClass1(this.$interactionSource, this.$focusedInteraction, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            MutableState mutableState;
                            MutableState mutableState2;
                            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                mutableState = this.$focusedInteraction;
                                FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState.getValue();
                                if (focusInteraction$Focus != null) {
                                    FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                    MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                                    if (mutableInteractionSourceImpl != null) {
                                        this.L$0 = mutableState;
                                        this.label = 1;
                                        if (mutableInteractionSourceImpl.emit(focusInteraction$Unfocus, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                        mutableState2 = mutableState;
                                    }
                                    mutableState.setValue(null);
                                }
                                return Unit.INSTANCE;
                            }
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutableState2 = this.L$0;
                            ResultKt.throwOnFailure(obj);
                            mutableState = mutableState2;
                            mutableState.setValue(null);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        if (!z2) {
                            Sui.launch$default((CoroutineScope) coroutineScope, null, 0, new AnonymousClass1((MutableInteractionSourceImpl) mutableInteractionSourceImpl, (MutableState) mutableState, null), 3);
                        }
                        return new SwitchKt$Switch$3$invoke$$inlined$onDispose$1(1);
                    }
                }, composerImpl);
                if (z2) {
                    composerImpl.startReplaceableGroup(1407540673);
                    if (invoke$lambda$2(mutableState2)) {
                        composerImpl.startReplaceableGroup(-492369756);
                        Object objNextSlot7 = composerImpl.nextSlot();
                        if (objNextSlot7 == artificialStackFrames) {
                            objNextSlot7 = new FocusedBoundsModifier();
                            composerImpl.updateValue(objNextSlot7);
                        }
                        composerImpl.end(false);
                        modifier2 = (Modifier) objNextSlot7;
                    } else {
                        modifier2 = modifierComposed;
                    }
                    composerImpl.end(false);
                    final LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) composerImpl.consume(PinnableContainerKt.LocalPinnableContainer);
                    composerImpl.startReplaceableGroup(-492369756);
                    Object objNextSlot8 = composerImpl.nextSlot();
                    if (objNextSlot8 == artificialStackFrames) {
                        objNextSlot8 = _UtilKt.mutableStateOf$default(null);
                        composerImpl.updateValue(objNextSlot8);
                    }
                    composerImpl.end(false);
                    final MutableState mutableState3 = (MutableState) objNextSlot8;
                    composerImpl.startReplaceableGroup(1618982084);
                    boolean zChanged2 = composerImpl.changed(mutableState2) | composerImpl.changed(mutableState3) | composerImpl.changed(lazyLayoutPinnableItem);
                    Object objNextSlot9 = composerImpl.nextSlot();
                    if (zChanged2 || objNextSlot9 == artificialStackFrames) {
                        objNextSlot9 = new Http.AnonymousClass3.AnonymousClass2(lazyLayoutPinnableItem, mutableState2, mutableState3, 3);
                        composerImpl.updateValue(objNextSlot9);
                    }
                    composerImpl.end(false);
                    UnsignedKt.DisposableEffect(lazyLayoutPinnableItem, (Function1) objNextSlot9, composerImpl);
                    composerImpl.startReplaceableGroup(511388516);
                    boolean zChanged3 = composerImpl.changed(mutableState2) | composerImpl.changed(focusRequester);
                    Object objNextSlot10 = composerImpl.nextSlot();
                    if (zChanged3 || objNextSlot10 == artificialStackFrames) {
                        objNextSlot10 = new Latch$await$2$2(mutableState2, 4, focusRequester);
                        composerImpl.updateValue(objNextSlot10);
                    }
                    composerImpl.end(false);
                    modifierComposed = FocusModifierKt.onFocusChanged(FocusModifierKt.focusRequester(_UtilKt.composed(ResultKt.semantics(modifierComposed, false, (Function1) objNextSlot10), saversKt$ColorSaver$2, new LayoutKt.AnonymousClass1(2, bringIntoViewRequester)), focusRequester).then(modifier2), new Function1() { // from class: androidx.compose.foundation.FocusableKt$focusable$2.5

                        /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$5$1, reason: invalid class name */
                        public final class AnonymousClass1 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
                            public final /* synthetic */ MutableState $focusedInteraction;
                            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
                            public Object L$0;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(MutableState mutableState, MutableInteractionSourceImpl mutableInteractionSourceImpl, BringIntoViewRequester bringIntoViewRequester, Continuation continuation) {
                                super(2, continuation);
                                this.$focusedInteraction = mutableState;
                                this.$interactionSource = mutableInteractionSourceImpl;
                                this.$bringIntoViewRequester = bringIntoViewRequester;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass1(this.$focusedInteraction, this.$interactionSource, this.$bringIntoViewRequester, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
                            /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[RETURN] */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                                /*
                                    r8 = this;
                                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                                    int r1 = r8.label
                                    androidx.compose.foundation.interaction.MutableInteractionSourceImpl r2 = r8.$interactionSource
                                    r3 = 3
                                    r4 = 2
                                    r5 = 1
                                    r6 = 0
                                    androidx.compose.runtime.MutableState r7 = r8.$focusedInteraction
                                    if (r1 == 0) goto L30
                                    if (r1 == r5) goto L28
                                    if (r1 == r4) goto L20
                                    if (r1 != r3) goto L18
                                    kotlin.ResultKt.throwOnFailure(r9)
                                    goto L75
                                L18:
                                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                    r9.<init>(r0)
                                    throw r9
                                L20:
                                    java.lang.Object r1 = r8.L$0
                                    androidx.compose.foundation.interaction.FocusInteraction$Focus r1 = (androidx.compose.foundation.interaction.FocusInteraction$Focus) r1
                                    kotlin.ResultKt.throwOnFailure(r9)
                                    goto L63
                                L28:
                                    java.lang.Object r1 = r8.L$0
                                    androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
                                    kotlin.ResultKt.throwOnFailure(r9)
                                    goto L4e
                                L30:
                                    kotlin.ResultKt.throwOnFailure(r9)
                                    java.lang.Object r9 = r7.getValue()
                                    androidx.compose.foundation.interaction.FocusInteraction$Focus r9 = (androidx.compose.foundation.interaction.FocusInteraction$Focus) r9
                                    if (r9 == 0) goto L51
                                    androidx.compose.foundation.interaction.FocusInteraction$Unfocus r1 = new androidx.compose.foundation.interaction.FocusInteraction$Unfocus
                                    r1.<init>(r9)
                                    if (r2 == 0) goto L4d
                                    r8.L$0 = r7
                                    r8.label = r5
                                    java.lang.Object r9 = r2.emit(r1, r8)
                                    if (r9 != r0) goto L4d
                                    return r0
                                L4d:
                                    r1 = r7
                                L4e:
                                    r1.setValue(r6)
                                L51:
                                    androidx.compose.foundation.interaction.FocusInteraction$Focus r1 = new androidx.compose.foundation.interaction.FocusInteraction$Focus
                                    r1.<init>()
                                    if (r2 == 0) goto L63
                                    r8.L$0 = r1
                                    r8.label = r4
                                    java.lang.Object r9 = r2.emit(r1, r8)
                                    if (r9 != r0) goto L63
                                    return r0
                                L63:
                                    r7.setValue(r1)
                                    r8.L$0 = r6
                                    r8.label = r3
                                    androidx.compose.foundation.relocation.BringIntoViewRequester r9 = r8.$bringIntoViewRequester
                                    androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r9 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r9
                                    java.lang.Object r9 = r9.bringIntoView(r6, r8)
                                    if (r9 != r0) goto L75
                                    return r0
                                L75:
                                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                                    return r9
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.FocusableKt$focusable$2.AnonymousClass5.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }

                        /* JADX INFO: renamed from: androidx.compose.foundation.FocusableKt$focusable$2$5$2, reason: invalid class name */
                        public final class AnonymousClass2 extends SuspendLambda implements Function2 {
                            public final /* synthetic */ MutableState $focusedInteraction;
                            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
                            public MutableState L$0;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass2(MutableInteractionSourceImpl mutableInteractionSourceImpl, MutableState mutableState, Continuation continuation) {
                                super(2, continuation);
                                this.$focusedInteraction = mutableState;
                                this.$interactionSource = mutableInteractionSourceImpl;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation create(Object obj, Continuation continuation) {
                                return new AnonymousClass2(this.$interactionSource, this.$focusedInteraction, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                MutableState mutableState;
                                MutableState mutableState2;
                                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    mutableState = this.$focusedInteraction;
                                    FocusInteraction$Focus focusInteraction$Focus = (FocusInteraction$Focus) mutableState.getValue();
                                    if (focusInteraction$Focus != null) {
                                        FocusInteraction$Unfocus focusInteraction$Unfocus = new FocusInteraction$Unfocus(focusInteraction$Focus);
                                        MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                                        if (mutableInteractionSourceImpl != null) {
                                            this.L$0 = mutableState;
                                            this.label = 1;
                                            if (mutableInteractionSourceImpl.emit(focusInteraction$Unfocus, this) == coroutineSingletons) {
                                                return coroutineSingletons;
                                            }
                                            mutableState2 = mutableState;
                                        }
                                        mutableState.setValue(null);
                                    }
                                    return Unit.INSTANCE;
                                }
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                mutableState2 = this.L$0;
                                ResultKt.throwOnFailure(obj);
                                mutableState = mutableState2;
                                mutableState.setValue(null);
                                return Unit.INSTANCE;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Function2 anonymousClass2;
                            Boolean boolValueOf = Boolean.valueOf(((FocusStateImpl) ((FocusState) obj2)).isFocused());
                            MutableState mutableState4 = mutableState2;
                            mutableState4.setValue(boolValueOf);
                            boolean zInvoke$lambda$2 = FocusableKt$focusable$2.invoke$lambda$2(mutableState4);
                            MutableInteractionSourceImpl mutableInteractionSourceImpl2 = mutableInteractionSourceImpl;
                            MutableState mutableState5 = mutableState;
                            MutableState mutableState6 = mutableState3;
                            if (zInvoke$lambda$2) {
                                LazyLayoutPinnableItem lazyLayoutPinnableItem2 = lazyLayoutPinnableItem;
                                if (lazyLayoutPinnableItem2 != null) {
                                    lazyLayoutPinnableItem2.pin();
                                } else {
                                    lazyLayoutPinnableItem2 = null;
                                }
                                mutableState6.setValue(lazyLayoutPinnableItem2);
                                anonymousClass2 = new AnonymousClass1(mutableState5, mutableInteractionSourceImpl2, bringIntoViewRequester, null);
                            } else {
                                LazyLayoutPinnableItem lazyLayoutPinnableItem3 = (LazyLayoutPinnableItem) mutableState6.getValue();
                                if (lazyLayoutPinnableItem3 != null) {
                                    lazyLayoutPinnableItem3.release();
                                }
                                mutableState6.setValue(null);
                                anonymousClass2 = new AnonymousClass2(mutableInteractionSourceImpl2, mutableState5, null);
                            }
                            Sui.launch$default(coroutineScope, null, 0, anonymousClass2, 3);
                            return Unit.INSTANCE;
                        }
                    }).then(FocusTargetModifierNode.FocusTargetModifierElement.INSTANCE);
                    z = false;
                } else {
                    z = false;
                }
                composerImpl.end(z);
                return modifierComposed;
            case 1:
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-618949501);
                Modifier modifierComposed2 = _UtilKt.composed(FocusModifierKt.focusProperties(modifierComposed, new MagnifierKt$magnifier$4.AnonymousClass3(i3, (InputModeManager) composerImpl2.consume(CompositionLocalsKt.LocalInputModeManager))), saversKt$ColorSaver$2, new FocusableKt$focusable$2((MutableInteractionSourceImpl) obj, z2, i4));
                composerImpl2.end(false);
                return modifierComposed2;
            case 2:
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(1294013553);
                composerImpl3.startReplaceableGroup(773894976);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot11 = composerImpl3.nextSlot();
                if (objNextSlot11 == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl3));
                    composerImpl3.updateValue(compositionScopedCoroutineScopeCanceller2);
                    objNextSlot11 = compositionScopedCoroutineScopeCanceller2;
                }
                composerImpl3.end(false);
                CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objNextSlot11).coroutineScope;
                composerImpl3.end(false);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot12 = composerImpl3.nextSlot();
                if (objNextSlot12 == artificialStackFrames) {
                    objNextSlot12 = _UtilKt.mutableStateOf$default(null);
                    composerImpl3.updateValue(objNextSlot12);
                }
                composerImpl3.end(false);
                MutableState mutableState4 = (MutableState) objNextSlot12;
                MutableInteractionSourceImpl mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) obj;
                composerImpl3.startReplaceableGroup(511388516);
                boolean zChanged4 = composerImpl3.changed(mutableState4) | composerImpl3.changed(mutableInteractionSourceImpl2);
                Object objNextSlot13 = composerImpl3.nextSlot();
                if (zChanged4 || objNextSlot13 == artificialStackFrames) {
                    objNextSlot13 = new FocusableKt$focusable$2$1$1(mutableState4, mutableInteractionSourceImpl2, i2);
                    composerImpl3.updateValue(objNextSlot13);
                }
                composerImpl3.end(false);
                UnsignedKt.DisposableEffect(mutableInteractionSourceImpl2, (Function1) objNextSlot13, composerImpl3);
                Boolean boolValueOf = Boolean.valueOf(z2);
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                composerImpl3.startReplaceableGroup(1618982084);
                boolean zChanged5 = composerImpl3.changed(boolValueOf2) | composerImpl3.changed(mutableState4) | composerImpl3.changed(mutableInteractionSourceImpl2);
                Object objNextSlot14 = composerImpl3.nextSlot();
                if (zChanged5 || objNextSlot14 == artificialStackFrames) {
                    objNextSlot14 = new HoverableKt$hoverable$2$2$1(mutableInteractionSourceImpl2, mutableState4, null, z2);
                    composerImpl3.updateValue(objNextSlot14);
                }
                composerImpl3.end(false);
                UnsignedKt.LaunchedEffect(boolValueOf, (Function2) objNextSlot14, composerImpl3);
                if (z2) {
                    modifierComposed = SuspendingPointerInputFilterKt.pointerInput(modifierComposed, mutableInteractionSourceImpl2, new HoverableKt$hoverable$2$3(mutableInteractionSourceImpl2, mutableState4, null, coroutineScope2));
                }
                composerImpl3.end(false);
                return modifierComposed;
            default:
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(811087536);
                PointerIconService pointerIconService = (PointerIconService) composerImpl4.consume(CompositionLocalsKt.LocalPointerIconService);
                if (pointerIconService != null) {
                    PointerIcon pointerIcon = (PointerIcon) obj;
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    PointerIconKt$pointerHoverIcon$2$1 pointerIconKt$pointerHoverIcon$2$1 = new PointerIconKt$pointerHoverIcon$2$1(z2, pointerIconService, pointerIcon, null);
                    PointerEvent pointerEvent = SuspendingPointerInputFilterKt.EmptyPointerEvent;
                    modifierComposed = _UtilKt.composed(modifier, saversKt$ColorSaver$2, new ComposerImpl$recordInsert$2(pointerIcon, boolValueOf3, pointerIconKt$pointerHoverIcon$2$1, i2));
                }
                composerImpl4.end(false);
                return modifierComposed;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FocusableKt$focusable$2(Object obj, boolean z, int i) {
        super(3);
        this.$r8$classId = i;
        this.$interactionSource = obj;
        this.$enabled = z;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                ((Number) obj3).intValue();
                break;
            case 1:
                ((Number) obj3).intValue();
                break;
            case 2:
                ((Number) obj3).intValue();
                break;
            default:
                ((Number) obj3).intValue();
                break;
        }
        return invoke((Modifier) obj, (Composer) obj2);
    }
}
