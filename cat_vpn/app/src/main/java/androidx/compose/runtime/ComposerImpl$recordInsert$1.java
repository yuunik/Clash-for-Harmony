package androidx.compose.runtime;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.SizeAnimationModifier;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.FocusableKt$focusable$2$1$1;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.IndicationModifier;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.NoIndication;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierLocal;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt$pointerInput$6$2$1;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Listeners$Type;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.CoroutineScope;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ComposerImpl$recordInsert$1 extends Lambda implements Function3 {
    public final /* synthetic */ Object $anchor;
    public final /* synthetic */ Object $insertTable;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposerImpl$recordInsert$1(Object obj, int i, Object obj2) {
        super(3);
        this.$r8$classId = i;
        this.$insertTable = obj;
        this.$anchor = obj2;
    }

    public final Modifier invoke(Modifier modifier, Composer composer) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        int i = this.$r8$classId;
        Object obj = this.$insertTable;
        Object obj2 = this.$anchor;
        switch (i) {
            case 1:
                ComposerImpl composerImpl = (ComposerImpl) composer;
                composerImpl.startReplaceableGroup(-843180607);
                composerImpl.startReplaceableGroup(773894976);
                composerImpl.startReplaceableGroup(-492369756);
                Object objNextSlot = composerImpl.nextSlot();
                if (objNextSlot == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl));
                    composerImpl.updateValue(compositionScopedCoroutineScopeCanceller);
                    objNextSlot = compositionScopedCoroutineScopeCanceller;
                }
                composerImpl.end(false);
                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objNextSlot).coroutineScope;
                composerImpl.end(false);
                FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) obj2;
                composerImpl.startReplaceableGroup(1157296644);
                boolean zChanged = composerImpl.changed(coroutineScope);
                Object objNextSlot2 = composerImpl.nextSlot();
                if (zChanged || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = new SizeAnimationModifier(finiteAnimationSpec, coroutineScope);
                    composerImpl.updateValue(objNextSlot2);
                }
                composerImpl.end(false);
                SizeAnimationModifier sizeAnimationModifier = (SizeAnimationModifier) objNextSlot2;
                sizeAnimationModifier.listener = (Function2) obj;
                Modifier modifierThen = ClipKt.clipToBounds(modifier).then(sizeAnimationModifier);
                composerImpl.end(false);
                return modifierThen;
            case 2:
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                composerImpl2.startReplaceableGroup(-353972293);
                Indication indication = (Indication) obj;
                if (indication == null) {
                    indication = NoIndication.INSTANCE;
                }
                IndicationInstance indicationInstanceRememberUpdatedInstance = indication.rememberUpdatedInstance((InteractionSource) obj2, composerImpl2);
                composerImpl2.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl2.changed(indicationInstanceRememberUpdatedInstance);
                Object objNextSlot3 = composerImpl2.nextSlot();
                if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = new IndicationModifier(indicationInstanceRememberUpdatedInstance);
                    composerImpl2.updateValue(objNextSlot3);
                }
                composerImpl2.end(false);
                IndicationModifier indicationModifier = (IndicationModifier) objNextSlot3;
                composerImpl2.end(false);
                return indicationModifier;
            case 3:
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                composerImpl3.startReplaceableGroup(-102778667);
                composerImpl3.startReplaceableGroup(773894976);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot4 = composerImpl3.nextSlot();
                if (objNextSlot4 == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl3));
                    composerImpl3.updateValue(compositionScopedCoroutineScopeCanceller2);
                    objNextSlot4 = compositionScopedCoroutineScopeCanceller2;
                }
                composerImpl3.end(false);
                CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objNextSlot4).coroutineScope;
                composerImpl3.end(false);
                composerImpl3.startReplaceableGroup(-492369756);
                Object objNextSlot5 = composerImpl3.nextSlot();
                if (objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = _UtilKt.mutableStateOf$default(null);
                    composerImpl3.updateValue(objNextSlot5);
                }
                composerImpl3.end(false);
                MutableState mutableState = (MutableState) objNextSlot5;
                MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState((Function1) obj, composerImpl3);
                MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) obj2;
                composerImpl3.startReplaceableGroup(511388516);
                boolean zChanged3 = composerImpl3.changed(mutableState) | composerImpl3.changed(mutableInteractionSourceImpl);
                Object objNextSlot6 = composerImpl3.nextSlot();
                if (zChanged3 || objNextSlot6 == artificialStackFrames) {
                    objNextSlot6 = new FocusableKt$focusable$2$1$1(mutableState, mutableInteractionSourceImpl, 3);
                    composerImpl3.updateValue(objNextSlot6);
                }
                composerImpl3.end(false);
                UnsignedKt.DisposableEffect(mutableInteractionSourceImpl, (Function1) objNextSlot6, composerImpl3);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(Modifier.Companion.$$INSTANCE, mutableInteractionSourceImpl, new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2(coroutineScope2, mutableState, mutableInteractionSourceImpl, mutableStateRememberUpdatedState, null));
                composerImpl3.end(false);
                return modifierPointerInput;
            case 4:
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                composerImpl4.startReplaceableGroup(759876635);
                Function0 function0 = (Function0) obj;
                AnimationVector2D animationVector2D = SelectionMagnifierKt.UnspecifiedAnimationVector2D;
                Object objM0m = _BOUNDARY$$ExternalSyntheticOutline0.m0m(composerImpl4, -1589795249, -492369756);
                if (objM0m == artificialStackFrames) {
                    objM0m = _UtilKt.derivedStateOf(function0);
                    composerImpl4.updateValue(objM0m);
                }
                composerImpl4.end(false);
                State state = (State) objM0m;
                composerImpl4.startReplaceableGroup(-492369756);
                Object objNextSlot7 = composerImpl4.nextSlot();
                if (objNextSlot7 == artificialStackFrames) {
                    objNextSlot7 = new Animatable(new Offset(((Offset) state.getValue()).packedValue), SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter, new Offset(SelectionMagnifierKt.OffsetDisplacementThreshold), 0);
                    composerImpl4.updateValue(objNextSlot7);
                }
                composerImpl4.end(false);
                Animatable animatable = (Animatable) objNextSlot7;
                UnsignedKt.LaunchedEffect(Unit.INSTANCE, new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1(state, animatable, null), composerImpl4);
                AnimationState animationState = animatable.internalState;
                composerImpl4.end(false);
                Function1 function1 = (Function1) obj2;
                composerImpl4.startReplaceableGroup(1157296644);
                boolean zChanged4 = composerImpl4.changed(animationState);
                Object objNextSlot8 = composerImpl4.nextSlot();
                if (zChanged4 || objNextSlot8 == artificialStackFrames) {
                    objNextSlot8 = new MagnifierKt$magnifier$4$4$1.AnonymousClass1(animationState, 4);
                    composerImpl4.updateValue(objNextSlot8);
                }
                composerImpl4.end(false);
                Modifier modifier2 = (Modifier) function1.invoke(objNextSlot8);
                composerImpl4.end(false);
                return modifier2;
            case 5:
            case 6:
            case 7:
            default:
                ComposerImpl composerImpl5 = (ComposerImpl) composer;
                composerImpl5.startReplaceableGroup(664422852);
                Density density = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl5.consume(CompositionLocalsKt.LocalViewConfiguration);
                composerImpl5.startReplaceableGroup(1157296644);
                boolean zChanged5 = composerImpl5.changed(density);
                Object objNextSlot9 = composerImpl5.nextSlot();
                if (zChanged5 || objNextSlot9 == artificialStackFrames) {
                    objNextSlot9 = new SuspendingPointerInputFilter(viewConfiguration, density);
                    composerImpl5.updateValue(objNextSlot9);
                }
                composerImpl5.end(false);
                Object[] objArr = (Object[]) obj;
                Function2 function2 = (Function2) obj2;
                SuspendingPointerInputFilter suspendingPointerInputFilter = (SuspendingPointerInputFilter) objNextSlot9;
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(suspendingPointerInputFilter);
                if (objArr != null && objArr.length > 0) {
                    arrayList.ensureCapacity(arrayList.size() + objArr.length);
                    Collections.addAll(arrayList, objArr);
                }
                UnsignedKt.LaunchedEffect(arrayList.toArray(new Object[arrayList.size()]), (Function2) new SuspendingPointerInputFilterKt$pointerInput$6$2$1(suspendingPointerInputFilter, function2, null), (Composer) composerImpl5);
                composerImpl5.end(false);
                return suspendingPointerInputFilter;
            case 8:
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                composerImpl6.startReplaceableGroup(410346167);
                composerImpl6.startReplaceableGroup(773894976);
                composerImpl6.startReplaceableGroup(-492369756);
                Object objNextSlot10 = composerImpl6.nextSlot();
                if (objNextSlot10 == artificialStackFrames) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(UnsignedKt.createCompositionCoroutineScope(composerImpl6));
                    composerImpl6.updateValue(compositionScopedCoroutineScopeCanceller3);
                    objNextSlot10 = compositionScopedCoroutineScopeCanceller3;
                }
                composerImpl6.end(false);
                CoroutineScope coroutineScope3 = ((CompositionScopedCoroutineScopeCanceller) objNextSlot10).coroutineScope;
                composerImpl6.end(false);
                NestedScrollDispatcher nestedScrollDispatcher = (NestedScrollDispatcher) obj;
                composerImpl6.startReplaceableGroup(100475956);
                if (nestedScrollDispatcher == null) {
                    composerImpl6.startReplaceableGroup(-492369756);
                    Object objNextSlot11 = composerImpl6.nextSlot();
                    if (objNextSlot11 == artificialStackFrames) {
                        objNextSlot11 = new NestedScrollDispatcher();
                        composerImpl6.updateValue(objNextSlot11);
                    }
                    composerImpl6.end(false);
                    nestedScrollDispatcher = (NestedScrollDispatcher) objNextSlot11;
                }
                composerImpl6.end(false);
                NestedScrollConnection nestedScrollConnection = (NestedScrollConnection) obj2;
                composerImpl6.startReplaceableGroup(1618982084);
                boolean zChanged6 = composerImpl6.changed(nestedScrollConnection) | composerImpl6.changed(nestedScrollDispatcher) | composerImpl6.changed(coroutineScope3);
                Object objNextSlot12 = composerImpl6.nextSlot();
                if (zChanged6 || objNextSlot12 == artificialStackFrames) {
                    nestedScrollDispatcher.originNestedScrollScope = coroutineScope3;
                    objNextSlot12 = new NestedScrollModifierLocal(nestedScrollDispatcher, nestedScrollConnection);
                    composerImpl6.updateValue(objNextSlot12);
                }
                composerImpl6.end(false);
                NestedScrollModifierLocal nestedScrollModifierLocal = (NestedScrollModifierLocal) objNextSlot12;
                composerImpl6.end(false);
                return nestedScrollModifierLocal;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl$recordInsert$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
        int i = this.$r8$classId;
        Object obj = this.$anchor;
        Object obj2 = this.$insertTable;
        switch (i) {
            case 0:
                slotWriter.beginInsert();
                SlotTable slotTable = (SlotTable) obj2;
                Anchor anchor = (Anchor) obj;
                anchor.getClass();
                slotWriter.moveFrom(slotTable, slotTable.anchorIndex(anchor));
                slotWriter.endInsert();
                return;
            case 5:
                ((Function1) obj2).invoke(((ComposerImpl) obj).composition);
                return;
            case 6:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj2;
                int iAnchorIndex = slotWriter.anchorIndex((Anchor) obj);
                Utf8.runtimeCheck(slotWriter.currentGroup < iAnchorIndex);
                ComposerImpl.insertMovableContentGuarded$positionToParentOf(slotWriter, applier, iAnchorIndex);
                int i2 = slotWriter.currentGroup;
                int iParent = slotWriter.parent;
                while (iParent >= 0 && !slotWriter.isNode(iParent)) {
                    iParent = slotWriter.parent(iParent);
                }
                int iGroupSize = iParent + 1;
                int iSkipGroup = 0;
                while (iGroupSize < i2) {
                    if (slotWriter.indexInGroup(i2, iGroupSize)) {
                        if (slotWriter.isNode(iGroupSize)) {
                            iSkipGroup = 0;
                        }
                        iGroupSize++;
                    } else {
                        iSkipGroup += slotWriter.isNode(iGroupSize) ? 1 : _UtilKt.access$nodeCount(slotWriter.groups, slotWriter.groupIndexToAddress(iGroupSize));
                        iGroupSize += slotWriter.groupSize(iGroupSize);
                    }
                }
                while (true) {
                    int i3 = slotWriter.currentGroup;
                    if (i3 < iAnchorIndex) {
                        if (slotWriter.indexInGroup(iAnchorIndex, i3)) {
                            int i4 = slotWriter.currentGroup;
                            if (i4 < slotWriter.currentGroupEnd && _UtilKt.access$isNode(slotWriter.groups, slotWriter.groupIndexToAddress(i4))) {
                                applier.down(slotWriter.node(slotWriter.currentGroup));
                                iSkipGroup = 0;
                            }
                            slotWriter.startGroup();
                        } else {
                            iSkipGroup += slotWriter.skipGroup();
                        }
                    } else {
                        Utf8.runtimeCheck(i3 == iAnchorIndex);
                        ref$IntRef.element = iSkipGroup;
                        return;
                    }
                }
                break;
            default:
                ComposerImpl composerImpl = (ComposerImpl) obj2;
                MovableContentStateReference movableContentStateReference = (MovableContentStateReference) obj;
                composerImpl.getClass();
                SlotTable slotTable2 = new SlotTable();
                SlotWriter slotWriterOpenWriter = slotTable2.openWriter();
                try {
                    slotWriterOpenWriter.beginInsert();
                    movableContentStateReference.getClass();
                    slotWriterOpenWriter.startGroup(126665345, null, Alignment.Companion.Empty, false);
                    SlotWriter.markGroup$default(slotWriterOpenWriter);
                    movableContentStateReference.getClass();
                    slotWriterOpenWriter.update(null);
                    movableContentStateReference.getClass();
                    slotWriter.moveTo(null, slotWriterOpenWriter);
                    slotWriterOpenWriter.skipGroup();
                    slotWriterOpenWriter.endGroup();
                    slotWriterOpenWriter.endInsert();
                    slotWriterOpenWriter.close();
                    composerImpl.parentContext.movableContentStateReleased$runtime_release(movableContentStateReference, new MovableContentState(slotTable2));
                    return;
                } catch (Throwable th) {
                    slotWriterOpenWriter.close();
                    throw th;
                }
        }
    }

    public final void invoke(Composer composer) {
        int i = this.$r8$classId;
        Object obj = this.$anchor;
        Object obj2 = this.$insertTable;
        switch (i) {
            case 12:
                State state = (State) obj2;
                ViewModel viewModel = (ViewModel) obj;
                ComposerImpl composerImpl = (ComposerImpl) composer;
                composerImpl.startReplaceableGroup(-483455358);
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, Alignment.Companion.Start, composerImpl);
                composerImpl.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(companion);
                if (composerImpl.applier instanceof Applier) {
                    composerImpl.startReusableNode();
                    if (composerImpl.inserting) {
                        composerImpl.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl.useNode();
                    }
                    composerImpl.reusing = false;
                    _UtilKt.m659setimpl(composerImpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    int i2 = 0;
                    _BOUNDARY$$ExternalSyntheticOutline0.m(0, composableLambdaImplMaterializerOf, _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl), composerImpl, 2058660585, -93706368);
                    for (Object obj3 : (List) state.getValue()) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            Sui.throwIndexOverflow();
                            throw null;
                        }
                        Pair pair = (Pair) obj3;
                        Listeners$Type listeners$Type = (Listeners$Type) pair.first;
                        Listeners$Listener listeners$Listener = (Listeners$Listener) pair.second;
                        composerImpl.startReplaceableGroup(-1554486565);
                        if (i2 > 0) {
                            Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 10), composerImpl, 6);
                        }
                        composerImpl.end(false);
                        ResultKt.access$Listener(viewModel, listeners$Type, listeners$Listener, composerImpl, 8);
                        i2 = i3;
                    }
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, false, false, true, false);
                    composerImpl.end(false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            default:
                Okio.access$ProxyStickerHeader((UIViewModel) obj2, ((Number) ((Pair) obj).first).intValue(), composer, 8);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ff  */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v22, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v26, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v35, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$3$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v37, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$3$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v41, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$3$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v64, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$5$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v82, types: [com.github.kr328.clash.app.main.settings.ProfileKt$ProfileProperties$1$1$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$5$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.github.kr328.clash.app.main.settings.ProfileKt$ProfileProperties$1$1$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.github.kr328.clash.app.main.settings.NetworkKt$NetworkProperties$1$2$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v41, types: [com.github.kr328.clash.app.main.settings.ProfileKt$ProfileProperties$1$1$2, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r5v43, types: [com.github.kr328.clash.app.main.settings.ProfileKt$ProfileProperties$1$1$2, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 1282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ComposerImpl$recordInsert$1.invoke(com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1, androidx.compose.runtime.Composer, int):void");
    }
}
