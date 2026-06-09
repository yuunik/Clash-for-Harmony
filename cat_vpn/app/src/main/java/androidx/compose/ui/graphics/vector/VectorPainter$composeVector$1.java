package androidx.compose.ui.graphics.vector;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.MagnifierKt$magnifier$4;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.material3.MappedInteractionSource;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.ShapesKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionImpl;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.State;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.PainterModifierNode$measure$1;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.RootMeasurePolicy$measure$4;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1;
import androidx.compose.ui.window.PopupLayout;
import com.github.kr328.clash.MainActivity;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Listeners$Listener;
import com.github.kr328.clash.app.api.Providers$Type;
import com.github.kr328.clash.app.main.MainPageKt$MainPage$2$1$1$1$1;
import com.github.kr328.clash.app.main.overview.ViewModel;
import com.github.kr328.clash.app.main.profiles.editor.AutoUpdateExpr;
import com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$3$2$1;
import com.github.kr328.clash.app.main.profiles.editor.EditPageKt$EditPage$1$3$3$1;
import com.github.kr328.clash.app.main.proxy.ProxyKt$ProxyList$2$1;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import com.github.kr328.clash.app.main.proxy.vm.UIViewModel;
import com.github.kr328.clash.app.shell.Clipboard;
import com.github.kr328.clash.app.shell.ContentViewer;
import com.github.kr328.clash.app.shell.FilePicker;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.app.window.overlays.OverlayState;
import com.github.kr328.clash.app.window.overlays.OverlaysHostState$doCompose$1$1$children$1$4$1$1;
import com.github.kr328.clash.i18n.FormatterKt$DefaultFormatter$1;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.reflect.KProperty;
import okhttp3.CertificatePinner$check$1;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class VectorPainter$composeVector$1 extends Lambda implements Function2 {
    public final /* synthetic */ Object $composable;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VectorPainter$composeVector$1(Object obj, int i, Object obj2) {
        super(2);
        this.$r8$classId = i;
        this.$composable = obj;
        this.this$0 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        int i = this.$r8$classId;
        Object obj3 = this.this$0;
        Object obj4 = this.$composable;
        switch (i) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                long j = ((Offset) obj2).packedValue;
                UnsignedKt.addPointerInputChange((VelocityTracker) obj4, pointerInputChange);
                pointerInputChange.consume();
                ((Ref$LongRef) obj3).element = j;
                break;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj4;
                float f = ref$FloatRef.element;
                ref$FloatRef.element = ((ScrollScope) obj3).scrollBy(fFloatValue - f) + f;
                break;
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 4:
                break;
            case 5:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 6:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 7:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 8:
                ((Number) obj2).intValue();
                ComposerImpl composerImpl = (ComposerImpl) ((Composer) obj);
                composerImpl.startReplaceableGroup(935231726);
                PersistentMap persistentMap = (PersistentMap) obj3;
                composerImpl.startReplaceableGroup(721128344);
                PersistentHashMapBuilder persistentHashMapBuilder = new PersistentHashMapBuilder(PersistentHashMap.EMPTY);
                for (ProvidedValue providedValue : (ProvidedValue[]) obj4) {
                    composerImpl.startReplaceableGroup(680853375);
                    boolean z = providedValue.canOverride;
                    CompositionLocal compositionLocal = providedValue.compositionLocal;
                    if (z || !((PersistentHashMap) persistentMap).containsKey(compositionLocal)) {
                        persistentHashMapBuilder.put(compositionLocal, compositionLocal.provided$runtime_release(providedValue.value, composerImpl));
                    }
                    composerImpl.end(false);
                }
                PersistentHashMap persistentHashMapBuild = persistentHashMapBuilder.build();
                composerImpl.end(false);
                composerImpl.end(false);
                break;
            case 9:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 10:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 11:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 12:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 13:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 14:
                invoke((Providers$Type) obj, (String) obj2);
                break;
            case 15:
                invoke((Providers$Type) obj, (String) obj2);
                break;
            case 16:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 17:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) throws Throwable {
        int iIntValue;
        int i2;
        Function3 function3;
        boolean z;
        String strM611disabledimpl;
        int i3;
        ComposerImpl composerImpl;
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        final int i4 = 0;
        Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
        Modifier modifierM169clickableXHw0xAI$default = null;
        int i5 = this.$r8$classId;
        int i6 = 12;
        int i7 = 3;
        Object obj = this.this$0;
        Object obj2 = this.$composable;
        int i8 = 2;
        switch (i5) {
            case 0:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                VectorPainter vectorPainter = (VectorPainter) obj;
                ((Function4) obj2).invoke(Float.valueOf(vectorPainter.vector.viewportWidth), Float.valueOf(vectorPainter.vector.viewportHeight), composer, 0);
                return;
            case 1:
            case 2:
            case 4:
            case 8:
            case 14:
            case 15:
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                        return;
                    }
                }
                OverlayState overlayState = (OverlayState) obj;
                _UtilKt.AnimatedVisibility((MutableTransitionState) obj2, SuspendingPointerInputFilterKt.pointerInput(companion, Unit.INSTANCE, new OverlaysHostState$doCompose$1$1$children$1$4$1$1(null)), overlayState.enter, overlayState.exit, (String) null, Okio.composableLambda(composer, 858119790, new LayoutKt.AnonymousClass1(i6, overlayState)), composer, 196608, 16);
                return;
            case 3:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                LazyLayoutItemContentFactory lazyLayoutItemContentFactory = (LazyLayoutItemContentFactory) obj2;
                LazyLayoutItemProvider lazyLayoutItemProvider = (LazyLayoutItemProvider) lazyLayoutItemContentFactory.itemProvider.invoke();
                LazyLayoutItemContentFactory.CachedItemContent cachedItemContent = (LazyLayoutItemContentFactory.CachedItemContent) obj;
                Integer num = (Integer) lazyLayoutItemProvider.getKeyToIndexMap().get(cachedItemContent.key);
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = cachedItemContent.lastKnownIndex$delegate;
                if (num != null) {
                    parcelableSnapshotMutableState.setValue(Integer.valueOf(num.intValue()));
                    iIntValue = num.intValue();
                } else {
                    iIntValue = ((Number) parcelableSnapshotMutableState.getValue()).intValue();
                }
                ComposerImpl composerImpl5 = (ComposerImpl) composer;
                composerImpl5.startReplaceableGroup(-715770513);
                int itemCount = lazyLayoutItemProvider.getItemCount();
                Object obj3 = cachedItemContent.key;
                if (iIntValue < itemCount) {
                    Object key = lazyLayoutItemProvider.getKey(iIntValue);
                    if (UnsignedKt.areEqual(key, obj3)) {
                        lazyLayoutItemContentFactory.saveableStateHolder.SaveableStateProvider(key, Okio.composableLambda(composer, -1238863364, new PopupLayout.AnonymousClass4(iIntValue, i7, lazyLayoutItemProvider)), composer, 568);
                    }
                }
                composerImpl5.end(false);
                UnsignedKt.DisposableEffect(obj3, new MagnifierKt$magnifier$4.AnonymousClass3(14, cachedItemContent), composer);
                return;
            case 5:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    if (composerImpl6.getSkipping()) {
                        composerImpl6.skipToGroupEnd();
                        return;
                    }
                }
                Modifier modifierLayoutId = LayoutKt.layoutId("indicator");
                long j = ((NavigationBarItemColors) obj2).selectedIndicatorColor;
                float f = NavigationBarKt.NavigationBarItemHorizontalPadding;
                BoxKt.Box(Okio.m608backgroundbw27NRU(modifierLayoutId, Matrix.Color(Color.m257getRedimpl(j), Color.m256getGreenimpl(j), Color.m254getBlueimpl(j), ((Number) ((State) obj).getValue()).floatValue(), Color.m255getColorSpaceimpl(j)), ShapesKt.toShape(NavigationBarTokens.ActiveIndicatorShape, composer)), composer, 0);
                return;
            case 6:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                        return;
                    }
                }
                BoxKt.Box(IndicationKt.indication(ClipKt.clip(LayoutKt.layoutId("indicatorRipple"), (Shape) obj2), (MappedInteractionSource) obj, RippleKt.m103rememberRipple9IZ8Weo(0.0f, composer, 0, 7)), composer, 0);
                return;
            case 7:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                        return;
                    }
                }
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj2);
                throw null;
            case 9:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                        return;
                    }
                }
                ResultKt.RenderVectorGroup((VectorGroup) ((VectorNode) obj2), (Map) obj, composer, 64, 0);
                return;
            case 10:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                        return;
                    }
                }
                boolean zBooleanValue = ((Boolean) ((LayoutNodeSubcompositionsState.NodeState) obj2).active$delegate.getValue()).booleanValue();
                Function2 function2 = (Function2) obj;
                ComposerImpl composerImpl11 = (ComposerImpl) composer;
                composerImpl11.startReusableGroup(Boolean.valueOf(zBooleanValue));
                boolean zChanged = composerImpl11.changed(zBooleanValue);
                if (zBooleanValue) {
                    function2.invoke(composer, 0);
                } else {
                    if (composerImpl11.groupNodeCount == 0) {
                        if (!composerImpl11.inserting) {
                            if (!zChanged) {
                                composerImpl11.skipReaderToGroupEnd();
                            } else {
                                SlotReader slotReader = composerImpl11.reader;
                                int i9 = slotReader.currentGroup;
                                int i10 = slotReader.currentEnd;
                                final int i11 = i9;
                                while (i11 < i10) {
                                    if (composerImpl11.reader.isNode(i11)) {
                                        Object objNode = composerImpl11.reader.node(i11);
                                        if (objNode instanceof ComposeNodeLifecycleCallback) {
                                            composerImpl11.record(new ComposerImpl.C00331(i, objNode));
                                        }
                                    }
                                    SlotReader slotReader2 = composerImpl11.reader;
                                    int iAccess$slotAnchor = _UtilKt.access$slotAnchor(slotReader2.groups, i11);
                                    int i12 = i11 + 1;
                                    SlotTable slotTable = slotReader2.table;
                                    if (i12 < slotTable.groupsSize) {
                                        i2 = slotTable.groups[(i12 * 5) + 4];
                                    } else {
                                        i2 = slotTable.slotsSize;
                                    }
                                    int i13 = iAccess$slotAnchor;
                                    while (i13 < i2) {
                                        Integer numValueOf = Integer.valueOf(i13 - iAccess$slotAnchor);
                                        final Object obj4 = slotReader2.slots[i13];
                                        final int iIntValue2 = numValueOf.intValue();
                                        if (obj4 instanceof RememberObserver) {
                                            composerImpl11.reader.reposition(i11);
                                            function3 = new Function3() { // from class: androidx.compose.runtime.ComposerImpl$deactivateToEndGroup$3$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public final /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6, Object obj7) {
                                                    Unit unit = Unit.INSTANCE;
                                                    switch (i4) {
                                                        case 0:
                                                            invoke((Applier) obj5, (SlotWriter) obj6, (CompositionImpl.RememberEventDispatcher) obj7);
                                                            break;
                                                        default:
                                                            invoke((Applier) obj5, (SlotWriter) obj6, (CompositionImpl.RememberEventDispatcher) obj7);
                                                            break;
                                                    }
                                                    return unit;
                                                }

                                                public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
                                                    ArtificialStackFrames artificialStackFrames2 = Alignment.Companion.Empty;
                                                    int i14 = i4;
                                                    Object obj5 = obj4;
                                                    int i15 = iIntValue2;
                                                    int i16 = i11;
                                                    switch (i14) {
                                                        case 0:
                                                            if (!UnsignedKt.areEqual(obj5, slotWriter.slot(i16, i15))) {
                                                                Utf8.composeRuntimeError("Slot table is out of sync".toString());
                                                                throw null;
                                                            }
                                                            rememberEventDispatcher.forgetting((RememberObserver) obj5);
                                                            slotWriter.set(i15, artificialStackFrames2);
                                                            return;
                                                        default:
                                                            if (UnsignedKt.areEqual(obj5, slotWriter.slot(i16, i15))) {
                                                                slotWriter.set(i15, artificialStackFrames2);
                                                                return;
                                                            } else {
                                                                Utf8.composeRuntimeError("Slot table is out of sync".toString());
                                                                throw null;
                                                            }
                                                    }
                                                }
                                            };
                                        } else if (obj4 instanceof RecomposeScopeImpl) {
                                            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj4;
                                            CompositionImpl compositionImpl = recomposeScopeImpl.composition;
                                            if (compositionImpl != null) {
                                                compositionImpl.pendingInvalidScopes = true;
                                                recomposeScopeImpl.composition = null;
                                                recomposeScopeImpl.trackedInstances = null;
                                                recomposeScopeImpl.trackedDependencies = null;
                                            }
                                            composerImpl11.reader.reposition(i11);
                                            function3 = new Function3() { // from class: androidx.compose.runtime.ComposerImpl$deactivateToEndGroup$3$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public final /* bridge */ /* synthetic */ Object invoke(Object obj5, Object obj6, Object obj7) {
                                                    Unit unit = Unit.INSTANCE;
                                                    switch (i) {
                                                        case 0:
                                                            invoke((Applier) obj5, (SlotWriter) obj6, (CompositionImpl.RememberEventDispatcher) obj7);
                                                            break;
                                                        default:
                                                            invoke((Applier) obj5, (SlotWriter) obj6, (CompositionImpl.RememberEventDispatcher) obj7);
                                                            break;
                                                    }
                                                    return unit;
                                                }

                                                public final void invoke(Applier applier, SlotWriter slotWriter, CompositionImpl.RememberEventDispatcher rememberEventDispatcher) {
                                                    ArtificialStackFrames artificialStackFrames2 = Alignment.Companion.Empty;
                                                    int i14 = i;
                                                    Object obj5 = obj4;
                                                    int i15 = iIntValue2;
                                                    int i16 = i11;
                                                    switch (i14) {
                                                        case 0:
                                                            if (!UnsignedKt.areEqual(obj5, slotWriter.slot(i16, i15))) {
                                                                Utf8.composeRuntimeError("Slot table is out of sync".toString());
                                                                throw null;
                                                            }
                                                            rememberEventDispatcher.forgetting((RememberObserver) obj5);
                                                            slotWriter.set(i15, artificialStackFrames2);
                                                            return;
                                                        default:
                                                            if (UnsignedKt.areEqual(obj5, slotWriter.slot(i16, i15))) {
                                                                slotWriter.set(i15, artificialStackFrames2);
                                                                return;
                                                            } else {
                                                                Utf8.composeRuntimeError("Slot table is out of sync".toString());
                                                                throw null;
                                                            }
                                                    }
                                                }
                                            };
                                        } else {
                                            i13++;
                                            i4 = 0;
                                        }
                                        composerImpl11.recordSlotTableOperation(false, function3);
                                        i13++;
                                        i4 = 0;
                                    }
                                    i11 = i12;
                                }
                                Utf8.access$removeRange(i9, i10, composerImpl11.invalidations);
                                composerImpl11.reader.reposition(i9);
                                composerImpl11.reader.skipToGroupEnd();
                            }
                        }
                    } else {
                        Utf8.composeRuntimeError("No nodes can be emitted before calling dactivateToEndGroup".toString());
                        throw null;
                    }
                }
                if (composerImpl11.reusing && composerImpl11.reader.parent == composerImpl11.reusingGroup) {
                    composerImpl11.reusingGroup = -1;
                    z = false;
                    composerImpl11.reusing = false;
                } else {
                    z = false;
                }
                composerImpl11.end(z);
                return;
            case 11:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    if (composerImpl12.getSkipping()) {
                        composerImpl12.skipToGroupEnd();
                        return;
                    }
                }
                PopupLayout popupLayout = (PopupLayout) obj2;
                Modifier modifierAlpha = ClipKt.alpha(LayoutKt.onSizeChanged(ResultKt.semantics(companion, false, new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.IsPopup;
                        Unit unit = Unit.INSTANCE;
                        ((SemanticsConfiguration) ((SemanticsPropertyReceiver) obj5)).set(semanticsPropertyKey, unit);
                        return unit;
                    }
                }), new AndroidPopup_androidKt.AnonymousClass7(popupLayout, i)), popupLayout.getCanCalculatePosition() ? 1.0f : 0.0f);
                ComposableLambdaImpl composableLambdaImplComposableLambda = Okio.composableLambda(composer, 606497925, new MainPageKt$MainPage$2$1$1$1$1((State) obj, i));
                ComposerImpl composerImpl13 = (ComposerImpl) composer;
                composerImpl13.startReplaceableGroup(1406149896);
                AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j2) {
                        Function1 painterModifierNode$measure$1;
                        int i14;
                        int iMax;
                        int size = list.size();
                        EmptyMap emptyMap = EmptyMap.INSTANCE;
                        int i15 = 0;
                        if (size == 0) {
                            painterModifierNode$measure$1 = new Function1() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$measure$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                    return Unit.INSTANCE;
                                }
                            };
                            i14 = 0;
                        } else {
                            if (size != 1) {
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i16 = 0; i16 < size2; i16++) {
                                    arrayList.add(((Measurable) list.get(i16)).mo333measureBRTryo0(j2));
                                }
                                int lastIndex = Sui.getLastIndex(arrayList);
                                if (lastIndex >= 0) {
                                    int iMax2 = 0;
                                    iMax = 0;
                                    while (true) {
                                        Placeable placeable = (Placeable) arrayList.get(i15);
                                        iMax2 = Math.max(iMax2, placeable.width);
                                        iMax = Math.max(iMax, placeable.height);
                                        if (i15 == lastIndex) {
                                            break;
                                        }
                                        i15++;
                                    }
                                    i15 = iMax2;
                                } else {
                                    iMax = 0;
                                }
                                return measureScope.layout(i15, iMax, emptyMap, new RootMeasurePolicy$measure$4(7, arrayList));
                            }
                            Placeable placeableMo333measureBRTryo0 = ((Measurable) list.get(0)).mo333measureBRTryo0(j2);
                            i15 = placeableMo333measureBRTryo0.width;
                            i14 = placeableMo333measureBRTryo0.height;
                            painterModifierNode$measure$1 = new PainterModifierNode$measure$1(placeableMo333measureBRTryo0, 9);
                        }
                        return measureScope.layout(i15, i14, emptyMap, painterModifierNode$measure$1);
                    }
                };
                composerImpl13.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl13.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl13.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl13.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierAlpha);
                if (composerImpl13.applier instanceof Applier) {
                    composerImpl13.startReusableNode();
                    if (composerImpl13.inserting) {
                        composerImpl13.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl13.useNode();
                    }
                    _UtilKt.m659setimpl(composer, androidPopup_androidKt$SimpleStack$1, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composer, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composer, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _UtilKt.m659setimpl(composer, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration);
                    composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl13.startReplaceableGroup(2058660585);
                    composableLambdaImplComposableLambda.invoke(composer, 6);
                    composerImpl13.end(false);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl13, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 12:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl15 = (ComposerImpl) composer;
                composerImpl15.startReplaceableGroup(-244365311);
                Context context = (Context) composerImpl15.consume(AndroidCompositionLocals_androidKt.LocalContext);
                composerImpl15.startReplaceableGroup(1157296644);
                boolean zChanged2 = composerImpl15.changed(context);
                Object objNextSlot = composerImpl15.nextSlot();
                if (zChanged2 || objNextSlot == artificialStackFrames) {
                    objNextSlot = new Clipboard(context);
                    composerImpl15.updateValue(objNextSlot);
                }
                composerImpl15.end(false);
                Clipboard clipboard = (Clipboard) objNextSlot;
                composerImpl15.end(false);
                Listeners$Listener listeners$Listener = (Listeners$Listener) obj2;
                if ((((Listeners$Listener.Status.ExternalController) listeners$Listener.status).secret.length() != 0 ? 0 : 1) != 0) {
                    composerImpl15.startReplaceableGroup(1161337191);
                    strM611disabledimpl = Okio.m611disabledimpl(TextKt.getT(composerImpl15), composerImpl15);
                    i3 = 65534;
                } else {
                    composerImpl15.startReplaceableGroup(1161337303);
                    strM611disabledimpl = ((Listeners$Listener.Status.ExternalController) listeners$Listener.status).secret;
                    modifierM169clickableXHw0xAI$default = ActualKt.m169clickableXHw0xAI$default(companion, false, new Role(0), new CertificatePinner$check$1((ViewModel) obj, clipboard, listeners$Listener, 10), 3);
                    i3 = 65532;
                }
                androidx.compose.material3.TextKt.m161TextfLXpl1I(strM611disabledimpl, modifierM169clickableXHw0xAI$default, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl15, 0, 0, i3);
                composerImpl15.end(false);
                return;
            case 13:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                        return;
                    }
                }
                MutableState mutableState = (MutableState) obj2;
                ComposerImpl composerImpl17 = (ComposerImpl) composer;
                composerImpl17.startReplaceableGroup(1157296644);
                boolean zChanged3 = composerImpl17.changed(mutableState);
                Object objNextSlot2 = composerImpl17.nextSlot();
                if (zChanged3 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 12, composerImpl17);
                }
                composerImpl17.end(false);
                Function0 function0 = (Function0) objNextSlot2;
                MutableState mutableState2 = (MutableState) obj;
                composerImpl17.startReplaceableGroup(511388516);
                boolean zChanged4 = composerImpl17.changed(mutableState2) | composerImpl17.changed(mutableState);
                Object objNextSlot3 = composerImpl17.nextSlot();
                if (zChanged4 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = new MainActivity.AnonymousClass2.AnonymousClass1(mutableState2, 9, mutableState);
                    composerImpl17.updateValue(objNextSlot3);
                }
                composerImpl17.end(false);
                Okio.AutoUpdatePage(function0, (Function1) objNextSlot3, (AutoUpdateExpr) mutableState2.getValue(), composerImpl17, 0);
                return;
            case 16:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl18 = (ComposerImpl) composer;
                    if (composerImpl18.getSkipping()) {
                        composerImpl18.skipToGroupEnd();
                        return;
                    }
                }
                UIViewModel uIViewModel = (UIViewModel) obj;
                DataViewModel.Group group = (DataViewModel.Group) obj2;
                Utf8.Header(new ProxyKt$ProxyList$2$1(uIViewModel, group, i8), new ProxyKt$ProxyList$2$1(uIViewModel, group, i7), group, uIViewModel.isVisible(group), composer, 512);
                return;
            case 17:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl19 = (ComposerImpl) composer;
                    if (composerImpl19.getSkipping()) {
                        composerImpl19.skipToGroupEnd();
                        return;
                    }
                }
                if (!((List) obj2).isEmpty()) {
                    composerImpl = (ComposerImpl) composer;
                    composerImpl.startReplaceableGroup(-1458652863);
                    I18nImpl t = TextKt.getT(composerImpl);
                    long size = ((Map) obj).size();
                    composerImpl.startReplaceableGroup(1139238158);
                    FormatterKt$DefaultFormatter$1 formatterKt$DefaultFormatter$1 = FormatterKt$DefaultFormatter$1.INSTANCE;
                    composerImpl.startReplaceableGroup(154773879);
                    Long lValueOf = Long.valueOf(size);
                    composerImpl.startReplaceableGroup(1618982084);
                    boolean zChanged5 = composerImpl.changed(lValueOf) | composerImpl.changed(t) | composerImpl.changed(formatterKt$DefaultFormatter$1);
                    Object objNextSlot4 = composerImpl.nextSlot();
                    if (zChanged5 || objNextSlot4 == artificialStackFrames) {
                        Resources resources = t.RES;
                        objNextSlot4 = formatterKt$DefaultFormatter$1.format(_BOUNDARY$$ExternalSyntheticOutline0.m(resources, 0), resources.getString(R.string.i18n_settings_network_hosts_summary_some), new Object[]{Long.valueOf(size)});
                        composerImpl.updateValue(objNextSlot4);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                } else {
                    composerImpl = (ComposerImpl) composer;
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1458652737, composerImpl, -1071819858, 1157296644);
                    boolean zChanged6 = composerImpl.changed(i18nImplM);
                    Object objNextSlot5 = composerImpl.nextSlot();
                    if (zChanged6 || objNextSlot5 == artificialStackFrames) {
                        objNextSlot5 = i18nImplM.RES.getString(R.string.i18n_settings_network_hosts_summary_none);
                        composerImpl.updateValue(objNextSlot5);
                    }
                    composerImpl.end(false);
                    composerImpl.end(false);
                    androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl, 0, 0, 65534);
                }
                composerImpl.end(false);
                return;
        }
    }

    public final void invoke(Providers$Type providers$Type, String str) {
        int i = this.$r8$classId;
        Object obj = this.this$0;
        Object obj2 = this.$composable;
        switch (i) {
            case 14:
                com.github.kr328.clash.app.main.profiles.editor.ViewModel viewModel = (com.github.kr328.clash.app.main.profiles.editor.ViewModel) obj2;
                Sui.launch$default(viewModel, null, 0, new EditPageKt$EditPage$1$3$2$1(viewModel, providers$Type, str, (ContentViewer) obj, null), 3);
                break;
            default:
                com.github.kr328.clash.app.main.profiles.editor.ViewModel viewModel2 = (com.github.kr328.clash.app.main.profiles.editor.ViewModel) obj2;
                Sui.launch$default(viewModel2, null, 0, new EditPageKt$EditPage$1$3$3$1(providers$Type, (FilePicker) obj, viewModel2, str, null), 3);
                break;
        }
    }
}
