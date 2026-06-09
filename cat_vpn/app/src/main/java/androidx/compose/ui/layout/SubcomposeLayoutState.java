package androidx.compose.ui.layout;

import androidx.compose.runtime.CompositionContext;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.Constraints;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class SubcomposeLayoutState {
    public LayoutNodeSubcompositionsState _state;
    public final SubcomposeLayoutState$setRoot$1 setCompositionContext;
    public final SubcomposeLayoutState$setRoot$1 setMeasurePolicy;
    public final SubcomposeLayoutState$setRoot$1 setRoot;
    public final SubcomposeSlotReusePolicy slotReusePolicy;

    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1] */
    public SubcomposeLayoutState(SubcomposeSlotReusePolicy subcomposeSlotReusePolicy) {
        this.slotReusePolicy = subcomposeSlotReusePolicy;
        final int i = 0;
        this.setRoot = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            public final /* synthetic */ SubcomposeLayoutState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit = Unit.INSTANCE;
                int i2 = i;
                SubcomposeLayoutState subcomposeLayoutState = this.this$0;
                switch (i2) {
                    case 0:
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeLayoutState.slotReusePolicy);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = state.slotReusePolicy;
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy3 = subcomposeLayoutState.slotReusePolicy;
                        if (subcomposeSlotReusePolicy2 != subcomposeSlotReusePolicy3) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy3;
                            state.disposeOrReuseStartingFromIndex(0);
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(state2.NoIntrinsicsMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                layoutNodeSubcompositionsState2.scope.layoutDirection = measureScope.getLayoutDirection();
                                float density = measureScope.getDensity();
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.density = density;
                                scope.fontScale = measureScope.getFontScale();
                                layoutNodeSubcompositionsState2.currentIndex = 0;
                                final MeasureResult measureResult = (MeasureResult) function2.invoke(scope, new Constraints(j));
                                final int i3 = layoutNodeSubcompositionsState2.currentIndex;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        return measureResult.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        return measureResult.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        return measureResult.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final void placeChildren() {
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        layoutNodeSubcompositionsState3.currentIndex = i3;
                                        measureResult.placeChildren();
                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
        final int i2 = 1;
        this.setCompositionContext = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            public final /* synthetic */ SubcomposeLayoutState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit = Unit.INSTANCE;
                int i22 = i2;
                SubcomposeLayoutState subcomposeLayoutState = this.this$0;
                switch (i22) {
                    case 0:
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeLayoutState.slotReusePolicy);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = state.slotReusePolicy;
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy3 = subcomposeLayoutState.slotReusePolicy;
                        if (subcomposeSlotReusePolicy2 != subcomposeSlotReusePolicy3) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy3;
                            state.disposeOrReuseStartingFromIndex(0);
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(state2.NoIntrinsicsMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                layoutNodeSubcompositionsState2.scope.layoutDirection = measureScope.getLayoutDirection();
                                float density = measureScope.getDensity();
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.density = density;
                                scope.fontScale = measureScope.getFontScale();
                                layoutNodeSubcompositionsState2.currentIndex = 0;
                                final MeasureResult measureResult = (MeasureResult) function2.invoke(scope, new Constraints(j));
                                final int i3 = layoutNodeSubcompositionsState2.currentIndex;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        return measureResult.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        return measureResult.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        return measureResult.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final void placeChildren() {
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        layoutNodeSubcompositionsState3.currentIndex = i3;
                                        measureResult.placeChildren();
                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
        final int i3 = 2;
        this.setMeasurePolicy = new Function2(this) { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            public final /* synthetic */ SubcomposeLayoutState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit = Unit.INSTANCE;
                int i22 = i3;
                SubcomposeLayoutState subcomposeLayoutState = this.this$0;
                switch (i22) {
                    case 0:
                        LayoutNode layoutNode = (LayoutNode) obj;
                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = layoutNode.subcompositionsState;
                        if (layoutNodeSubcompositionsState == null) {
                            layoutNodeSubcompositionsState = new LayoutNodeSubcompositionsState(layoutNode, subcomposeLayoutState.slotReusePolicy);
                            layoutNode.subcompositionsState = layoutNodeSubcompositionsState;
                        }
                        subcomposeLayoutState._state = layoutNodeSubcompositionsState;
                        subcomposeLayoutState.getState().makeSureStateIsConsistent();
                        LayoutNodeSubcompositionsState state = subcomposeLayoutState.getState();
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy2 = state.slotReusePolicy;
                        SubcomposeSlotReusePolicy subcomposeSlotReusePolicy3 = subcomposeLayoutState.slotReusePolicy;
                        if (subcomposeSlotReusePolicy2 != subcomposeSlotReusePolicy3) {
                            state.slotReusePolicy = subcomposeSlotReusePolicy3;
                            state.disposeOrReuseStartingFromIndex(0);
                        }
                        break;
                    case 1:
                        subcomposeLayoutState.getState().compositionContext = (CompositionContext) obj2;
                        break;
                    default:
                        final Function2 function2 = (Function2) obj2;
                        final LayoutNodeSubcompositionsState state2 = subcomposeLayoutState.getState();
                        ((LayoutNode) obj).setMeasurePolicy(new LayoutNode.NoIntrinsicsMeasurePolicy(state2.NoIntrinsicsMessage) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1
                            @Override // androidx.compose.ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: measure-3p2s80s */
                            public final MeasureResult mo2measure3p2s80s(MeasureScope measureScope, List list, long j) {
                                final LayoutNodeSubcompositionsState layoutNodeSubcompositionsState2 = state2;
                                layoutNodeSubcompositionsState2.scope.layoutDirection = measureScope.getLayoutDirection();
                                float density = measureScope.getDensity();
                                LayoutNodeSubcompositionsState.Scope scope = layoutNodeSubcompositionsState2.scope;
                                scope.density = density;
                                scope.fontScale = measureScope.getFontScale();
                                layoutNodeSubcompositionsState2.currentIndex = 0;
                                final MeasureResult measureResult = (MeasureResult) function2.invoke(scope, new Constraints(j));
                                final int i32 = layoutNodeSubcompositionsState2.currentIndex;
                                return new MeasureResult() { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$measure$1
                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final Map getAlignmentLines() {
                                        return measureResult.getAlignmentLines();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getHeight() {
                                        return measureResult.getHeight();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final int getWidth() {
                                        return measureResult.getWidth();
                                    }

                                    @Override // androidx.compose.ui.layout.MeasureResult
                                    public final void placeChildren() {
                                        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState3 = layoutNodeSubcompositionsState2;
                                        layoutNodeSubcompositionsState3.currentIndex = i32;
                                        measureResult.placeChildren();
                                        layoutNodeSubcompositionsState3.disposeOrReuseStartingFromIndex(layoutNodeSubcompositionsState3.currentIndex);
                                    }
                                };
                            }
                        });
                        break;
                }
                return unit;
            }
        };
    }

    public final LayoutNodeSubcompositionsState getState() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this._state;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }

    public final LayoutNodeSubcompositionsState$precompose$1 precompose(Object obj, Function2 function2) {
        LayoutNodeSubcompositionsState state = getState();
        state.makeSureStateIsConsistent();
        if (!state.slotIdToNode.containsKey(obj)) {
            LinkedHashMap linkedHashMap = state.precomposeMap;
            Object objTakeNodeFromReusables = linkedHashMap.get(obj);
            if (objTakeNodeFromReusables == null) {
                objTakeNodeFromReusables = state.takeNodeFromReusables(obj);
                LayoutNode layoutNode = state.root;
                if (objTakeNodeFromReusables != null) {
                    int iIndexOf = layoutNode.getFoldedChildren$ui_release().indexOf(objTakeNodeFromReusables);
                    int size = layoutNode.getFoldedChildren$ui_release().size();
                    layoutNode.ignoreRemeasureRequests = true;
                    layoutNode.move$ui_release(iIndexOf, size, 1);
                    layoutNode.ignoreRemeasureRequests = false;
                } else {
                    int size2 = layoutNode.getFoldedChildren$ui_release().size();
                    LayoutNode layoutNode2 = new LayoutNode(true, 2);
                    layoutNode.ignoreRemeasureRequests = true;
                    layoutNode.insertAt$ui_release(size2, layoutNode2);
                    layoutNode.ignoreRemeasureRequests = false;
                    objTakeNodeFromReusables = layoutNode2;
                }
                state.precomposedCount++;
                linkedHashMap.put(obj, objTakeNodeFromReusables);
            }
            state.subcompose((LayoutNode) objTakeNodeFromReusables, obj, function2);
        }
        return new LayoutNodeSubcompositionsState$precompose$1(state, obj);
    }
}
