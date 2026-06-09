package androidx.compose.ui.node;

import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BuildDrawCacheParams;
import androidx.compose.ui.draw.DrawContentCacheModifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusProperties$exit$1;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusRequesterModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputModifier;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilter;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifier;
import androidx.compose.ui.layout.OnPlacedModifier;
import androidx.compose.ui.layout.OnRemeasuredModifier;
import androidx.compose.ui.layout.ParentDataModifier;
import androidx.compose.ui.layout.RemeasurementModifier;
import androidx.compose.ui.modifier.BackwardsCompatLocalMap;
import androidx.compose.ui.modifier.EmptyMap;
import androidx.compose.ui.modifier.ModifierLocalConsumer;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.modifier.ModifierLocalNode;
import androidx.compose.ui.modifier.ModifierLocalProvider;
import androidx.compose.ui.modifier.ModifierLocalReadScope;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifier;
import androidx.compose.ui.semantics.SemanticsModifierCore;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class BackwardsCompatNode extends Modifier.Node implements LayoutModifierNode, IntermediateLayoutModifierNode, DrawModifierNode, SemanticsModifierNode, PointerInputModifierNode, ModifierLocalNode, ModifierLocalReadScope, ParentDataModifierNode, LayoutAwareModifierNode, GlobalPositionAwareModifierNode, FocusEventModifierNode, FocusPropertiesModifierNode, FocusRequesterModifierNode, OwnerScope, BuildDrawCacheParams {
    public BackwardsCompatLocalMap _providedValues;
    public Modifier.Element element;
    public boolean invalidateCache;
    public LayoutCoordinates lastOnPlacedCoordinates;
    public final HashSet readValues;

    /* JADX INFO: renamed from: androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BackwardsCompatNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(BackwardsCompatNode backwardsCompatNode, int i) {
            super(0);
            this.$r8$classId = i;
            this.this$0 = backwardsCompatNode;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit = Unit.INSTANCE;
            BackwardsCompatNode backwardsCompatNode = this.this$0;
            int i = this.$r8$classId;
            switch (i) {
                case 0:
                    switch (i) {
                        case 0:
                            backwardsCompatNode.updateModifierLocalConsumer();
                            break;
                        default:
                            ((ModifierLocalConsumer) backwardsCompatNode.element).onModifierLocalsUpdated(backwardsCompatNode);
                            break;
                    }
                    break;
                default:
                    switch (i) {
                        case 0:
                            backwardsCompatNode.updateModifierLocalConsumer();
                            break;
                        default:
                            ((ModifierLocalConsumer) backwardsCompatNode.element).onModifierLocalsUpdated(backwardsCompatNode);
                            break;
                    }
                    break;
            }
            return unit;
        }
    }

    public BackwardsCompatNode(Modifier.Element element) {
        this.kindSet = Sui.calculateNodeKindSetFrom(element);
        this.element = element;
        this.invalidateCache = true;
        this.readValues = new HashSet();
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        Modifier.Element element = this.element;
        DrawModifier drawModifier = (DrawModifier) element;
        if (this.invalidateCache && (element instanceof DrawContentCacheModifier)) {
            if (element instanceof DrawContentCacheModifier) {
                OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(this).getSnapshotObserver();
                int i = ResultKt.$r8$clinit;
                snapshotObserver.observeReads$ui_release(this, FocusProperties$exit$1.INSTANCE$22, new NodeCoordinator.AnonymousClass1(element, 12, this));
            }
            this.invalidateCache = false;
        }
        drawModifier.draw(contentDrawScope);
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public final Object getCurrent(ProvidableModifierLocal providableModifierLocal) {
        NodeChain nodeChain;
        this.readValues.add(providableModifierLocal);
        Modifier.Node node = this.node;
        if (!node.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Node node2 = node.parent;
        LayoutNode layoutNodeRequireLayoutNode = Sui.requireLayoutNode(this);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & 32) != 0) {
                while (node2 != null) {
                    if ((node2.kindSet & 32) != 0 && (node2 instanceof ModifierLocalNode)) {
                        ModifierLocalNode modifierLocalNode = (ModifierLocalNode) node2;
                        if (modifierLocalNode.getProvidedValues().contains$ui_release(providableModifierLocal)) {
                            return modifierLocalNode.getProvidedValues().get$ui_release(providableModifierLocal);
                        }
                    }
                    node2 = node2.parent;
                }
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
        }
        return providableModifierLocal.defaultFactory.invoke();
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final Density getDensity() {
        return Sui.requireLayoutNode(this).density;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public final LayoutDirection getLayoutDirection() {
        return Sui.requireLayoutNode(this).layoutDirection;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalNode
    public final _UtilKt getProvidedValues() {
        BackwardsCompatLocalMap backwardsCompatLocalMap = this._providedValues;
        return backwardsCompatLocalMap != null ? backwardsCompatLocalMap : EmptyMap.INSTANCE;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final SemanticsConfiguration getSemanticsConfiguration() {
        return ((SemanticsModifierCore) ((SemanticsModifier) this.element)).semanticsConfiguration;
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public final long mo179getSizeNHjbRc() {
        return UnsignedKt.m567toSizeozmzZPI(Sui.m682requireCoordinator64DMado(this, 128).measuredSize);
    }

    public final void initializeModifier(boolean z) {
        if (!this.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Element element = this.element;
        int i = 0;
        if ((this.kindSet & 32) != 0) {
            if (element instanceof ModifierLocalProvider) {
                ModifierLocalProvider modifierLocalProvider = (ModifierLocalProvider) element;
                BackwardsCompatLocalMap backwardsCompatLocalMap = this._providedValues;
                if (backwardsCompatLocalMap == null || !backwardsCompatLocalMap.contains$ui_release(modifierLocalProvider.getKey())) {
                    this._providedValues = new BackwardsCompatLocalMap(modifierLocalProvider);
                    if (Sui.requireLayoutNode(this).nodes.tail.isAttached) {
                        ModifierLocalManager modifierLocalManager = Sui.requireOwner(this).getModifierLocalManager();
                        ProvidableModifierLocal key = modifierLocalProvider.getKey();
                        modifierLocalManager.inserted.add(this);
                        modifierLocalManager.insertedLocal.add(key);
                        modifierLocalManager.invalidate();
                    }
                } else {
                    backwardsCompatLocalMap.element = modifierLocalProvider;
                    ModifierLocalManager modifierLocalManager2 = Sui.requireOwner(this).getModifierLocalManager();
                    ProvidableModifierLocal key2 = modifierLocalProvider.getKey();
                    modifierLocalManager2.inserted.add(this);
                    modifierLocalManager2.insertedLocal.add(key2);
                    modifierLocalManager2.invalidate();
                }
            }
            if (element instanceof ModifierLocalConsumer) {
                if (z) {
                    updateModifierLocalConsumer();
                } else {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, i);
                    MutableVector mutableVector = ((AndroidComposeView) Sui.requireOwner(this)).endApplyChangesListeners;
                    if (!mutableVector.contains(anonymousClass1)) {
                        mutableVector.add(anonymousClass1);
                    }
                }
            }
        }
        if ((this.kindSet & 4) != 0) {
            if (element instanceof DrawContentCacheModifier) {
                this.invalidateCache = true;
            }
            if (!z) {
                Sui.m682requireCoordinator64DMado(this, 2).invalidateLayer();
            }
        }
        if ((this.kindSet & 2) != 0) {
            if (Sui.requireLayoutNode(this).nodes.tail.isAttached) {
                NodeCoordinator nodeCoordinator = this.coordinator;
                ((LayoutModifierNodeCoordinator) nodeCoordinator).layoutModifierNode = this;
                nodeCoordinator.onLayoutModifierNodeChanged();
            }
            if (!z) {
                Sui.m682requireCoordinator64DMado(this, 2).invalidateLayer();
                Sui.requireLayoutNode(this).invalidateMeasurements$ui_release();
            }
        }
        if (element instanceof RemeasurementModifier) {
            LazyListState$remeasurementModifier$1 lazyListState$remeasurementModifier$1 = (LazyListState$remeasurementModifier$1) ((RemeasurementModifier) element);
            int i2 = lazyListState$remeasurementModifier$1.$r8$classId;
            ScrollableState scrollableState = lazyListState$remeasurementModifier$1.this$0;
            switch (i2) {
                case 0:
                    ((LazyListState) scrollableState).remeasurement$delegate.setValue(this);
                    break;
                default:
                    ((LazyGridState) scrollableState).remeasurement$delegate.setValue(this);
                    break;
            }
        }
        if ((this.kindSet & 128) != 0) {
            if ((element instanceof OnRemeasuredModifier) && Sui.requireLayoutNode(this).nodes.tail.isAttached) {
                Sui.requireLayoutNode(this).invalidateMeasurements$ui_release();
            }
            if (element instanceof OnPlacedModifier) {
                this.lastOnPlacedCoordinates = null;
                if (Sui.requireLayoutNode(this).nodes.tail.isAttached) {
                    AndroidComposeView androidComposeView = (AndroidComposeView) Sui.requireOwner(this);
                    androidComposeView.measureAndLayoutDelegate.onLayoutCompletedListeners.add(new Owner.OnLayoutCompletedListener() { // from class: androidx.compose.ui.node.BackwardsCompatNode.initializeModifier.2
                        @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
                        public final void onLayoutComplete() {
                            BackwardsCompatNode backwardsCompatNode = BackwardsCompatNode.this;
                            if (backwardsCompatNode.lastOnPlacedCoordinates == null) {
                                NodeCoordinator nodeCoordinatorM682requireCoordinator64DMado = Sui.m682requireCoordinator64DMado(backwardsCompatNode, 128);
                                backwardsCompatNode.lastOnPlacedCoordinates = nodeCoordinatorM682requireCoordinator64DMado;
                                Modifier.Element element2 = backwardsCompatNode.element;
                                if (element2 instanceof OnPlacedModifier) {
                                    ((OnPlacedModifier) element2).onPlaced(nodeCoordinatorM682requireCoordinator64DMado);
                                }
                            }
                        }
                    });
                    androidComposeView.scheduleMeasureAndLayout(null);
                }
            }
        }
        if (((this.kindSet & 256) != 0) && (element instanceof OnGloballyPositionedModifier) && Sui.requireLayoutNode(this).nodes.tail.isAttached) {
            Sui.requireLayoutNode(this).invalidateMeasurements$ui_release();
        }
        if (((this.kindSet & 16) != 0) && (element instanceof PointerInputModifier)) {
            SuspendingPointerInputFilter suspendingPointerInputFilter = (SuspendingPointerInputFilter) ((PointerInputModifier) element);
            suspendingPointerInputFilter.getClass();
            suspendingPointerInputFilter.layoutCoordinates = this.coordinator;
        }
        if ((this.kindSet & 8) != 0) {
            ((AndroidComposeView) Sui.requireOwner(this)).onSemanticsChange();
        }
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean isValidOwnerScope() {
        return this.isAttached;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ((LayoutModifier) this.element).maxIntrinsicHeight(measureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ((LayoutModifier) this.element).maxIntrinsicWidth(measureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo183measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        return ((LayoutModifier) this.element).mo3measure3p2s80s(measureScope, measurable, j);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ((LayoutModifier) this.element).minIntrinsicHeight(measureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(MeasureScope measureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return ((LayoutModifier) this.element).minIntrinsicWidth(measureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void modifyFocusProperties(FocusProperties focusProperties) {
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public final Object modifyParentData(Density density, Object obj) {
        return ((ParentDataModifier) this.element).modifyParentData(density, obj);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        initializeModifier(true);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        unInitializeModifier();
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void onFocusEvent(FocusStateImpl focusStateImpl) {
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void onMeasureResultChanged() {
        this.invalidateCache = true;
        Sui.invalidateDraw(this);
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY, reason: not valid java name */
    public final void m350onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        SuspendingPointerInputFilter suspendingPointerInputFilter = (SuspendingPointerInputFilter) ((PointerInputModifier) this.element);
        suspendingPointerInputFilter.boundsSize = j;
        if (pointerEventPass == PointerEventPass.Initial) {
            suspendingPointerInputFilter.currentEvent = pointerEvent;
        }
        suspendingPointerInputFilter.dispatchPointerEvent(pointerEvent, pointerEventPass);
        List list = pointerEvent.changes;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!Utf8.changedToUpIgnoreConsumed((PointerInputChange) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!(!z)) {
            pointerEvent = null;
        }
        suspendingPointerInputFilter.lastPointerEvent = pointerEvent;
    }

    public final String toString() {
        return this.element.toString();
    }

    public final void unInitializeModifier() {
        if (!this.isAttached) {
            throw new IllegalStateException("Check failed.".toString());
        }
        Modifier.Element element = this.element;
        if ((this.kindSet & 32) != 0) {
            if (element instanceof ModifierLocalProvider) {
                ModifierLocalManager modifierLocalManager = Sui.requireOwner(this).getModifierLocalManager();
                ProvidableModifierLocal key = ((ModifierLocalProvider) element).getKey();
                modifierLocalManager.removed.add(Sui.requireLayoutNode(this));
                modifierLocalManager.removedLocal.add(key);
                modifierLocalManager.invalidate();
            }
            if (element instanceof ModifierLocalConsumer) {
                ((ModifierLocalConsumer) element).onModifierLocalsUpdated(ResultKt.DetachedModifierLocalReadScope);
            }
        }
        if ((this.kindSet & 8) != 0) {
            ((AndroidComposeView) Sui.requireOwner(this)).onSemanticsChange();
        }
    }

    public final void updateModifierLocalConsumer() {
        if (this.isAttached) {
            this.readValues.clear();
            OwnerSnapshotObserver snapshotObserver = Sui.requireOwner(this).getSnapshotObserver();
            int i = ResultKt.$r8$clinit;
            snapshotObserver.observeReads$ui_release(this, FocusProperties$exit$1.INSTANCE$23, new AnonymousClass1(this, 1));
        }
    }
}
