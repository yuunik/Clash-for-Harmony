package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.AbstractApplier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class VectorApplier extends AbstractApplier {
    public VectorApplier(GroupComponent groupComponent) {
        super(groupComponent);
    }

    public static GroupComponent asGroup(VNode vNode) {
        if (vNode instanceof GroupComponent) {
            return (GroupComponent) vNode;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }

    @Override // androidx.compose.runtime.Applier
    public final /* bridge */ /* synthetic */ void insertBottomUp(int i, Object obj) {
    }

    @Override // androidx.compose.runtime.Applier
    public final void insertTopDown(int i, Object obj) {
        VNode vNode = (VNode) obj;
        GroupComponent groupComponentAsGroup = asGroup((VNode) this.current);
        int size = groupComponentAsGroup.children.size();
        ArrayList arrayList = groupComponentAsGroup.children;
        if (i < size) {
            arrayList.set(i, vNode);
        } else {
            arrayList.add(vNode);
        }
        vNode.setInvalidateListener$ui_release(groupComponentAsGroup.invalidateListener);
        groupComponentAsGroup.invalidate();
    }

    @Override // androidx.compose.runtime.Applier
    public final void move(int i, int i2, int i3) {
        GroupComponent groupComponentAsGroup = asGroup((VNode) this.current);
        ArrayList arrayList = groupComponentAsGroup.children;
        int i4 = 0;
        if (i > i2) {
            while (i4 < i3) {
                VNode vNode = (VNode) arrayList.get(i);
                arrayList.remove(i);
                arrayList.add(i2, vNode);
                i2++;
                i4++;
            }
        } else {
            while (i4 < i3) {
                VNode vNode2 = (VNode) arrayList.get(i);
                arrayList.remove(i);
                arrayList.add(i2 - 1, vNode2);
                i4++;
            }
        }
        groupComponentAsGroup.invalidate();
    }

    @Override // androidx.compose.runtime.AbstractApplier
    public final void onClear() {
        GroupComponent groupComponentAsGroup = asGroup((VNode) this.root);
        groupComponentAsGroup.remove(0, groupComponentAsGroup.children.size());
    }

    @Override // androidx.compose.runtime.Applier
    public final void remove(int i, int i2) {
        asGroup((VNode) this.current).remove(i, i2);
    }
}
