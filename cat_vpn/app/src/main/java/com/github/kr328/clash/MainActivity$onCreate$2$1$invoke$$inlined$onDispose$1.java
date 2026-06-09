package com.github.kr328.clash;

import androidx.activity.Cancellable;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.DisposableSaveableStateRegistry;
import androidx.compose.ui.window.PopupLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.UnsignedKt;
import kotlinx.coroutines.CoroutineScope;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ Object $onBackPressedCallback$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MainActivity$onCreate$2$1$invoke$$inlined$onDispose$1(int i, Object obj) {
        this.$r8$classId = i;
        this.$onBackPressedCallback$inlined = obj;
    }

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        int i = this.$r8$classId;
        Object obj = this.$onBackPressedCallback$inlined;
        switch (i) {
            case 0:
                Iterator it = ((MainActivity$onCreate$2$1$onBackPressedCallback$1) obj).cancellables.iterator();
                while (it.hasNext()) {
                    ((Cancellable) it.next()).cancel();
                }
                break;
            case 1:
                MutableState mutableState = (MutableState) obj;
                LazyLayoutPinnableItem lazyLayoutPinnableItem = (LazyLayoutPinnableItem) mutableState.getValue();
                if (lazyLayoutPinnableItem != null) {
                    lazyLayoutPinnableItem.release();
                }
                mutableState.setValue(null);
                break;
            case 2:
                ((LazyLayoutItemContentFactory.CachedItemContent) obj)._content = null;
                break;
            case 3:
                LazyLayoutPinnableItem lazyLayoutPinnableItem2 = (LazyLayoutPinnableItem) obj;
                int pinsCount = lazyLayoutPinnableItem2.getPinsCount();
                for (int i2 = 0; i2 < pinsCount; i2++) {
                    lazyLayoutPinnableItem2.release();
                }
                break;
            case 4:
                TextFieldState textFieldState = (TextFieldState) obj;
                if (textFieldState.getHasFocus()) {
                    _UtilKt.onBlur(textFieldState);
                }
                break;
            case 5:
                ((TextFieldSelectionManager) obj).hideSelectionToolbar$foundation_release();
                break;
            case 6:
                ((Composition) obj).dispose();
                break;
            case 7:
                LayoutNodeSubcompositionsState state = ((SubcomposeLayoutState) ((State) obj).getValue()).getState();
                LayoutNode layoutNode = state.root;
                layoutNode.ignoreRemeasureRequests = true;
                LinkedHashMap linkedHashMap = state.nodeToNodeState;
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    Composition composition = ((LayoutNodeSubcompositionsState.NodeState) it2.next()).composition;
                    if (composition != null) {
                        composition.dispose();
                    }
                }
                layoutNode.removeAll$ui_release();
                layoutNode.ignoreRemeasureRequests = false;
                linkedHashMap.clear();
                state.slotIdToNode.clear();
                state.precomposedCount = 0;
                state.reusableCount = 0;
                state.precomposeMap.clear();
                state.makeSureStateIsConsistent();
                break;
            case 8:
                ((DisposableSaveableStateRegistry) obj).onDispose.invoke();
                break;
            case 9:
                PopupLayout popupLayout = (PopupLayout) obj;
                popupLayout.disposeComposition();
                popupLayout.setTag(R.id.view_tree_lifecycle_owner, null);
                popupLayout.windowManager.removeViewImmediate(popupLayout);
                break;
            default:
                UnsignedKt.cancel$default((CoroutineScope) obj);
                break;
        }
    }
}
