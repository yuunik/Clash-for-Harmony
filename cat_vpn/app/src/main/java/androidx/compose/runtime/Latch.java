package androidx.compose.runtime;

import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.TreeSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import kotlin.Lazy;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class Latch {
    public final /* synthetic */ int $r8$classId;
    public boolean _isOpen;
    public Object awaiters;
    public final Object lock;
    public Collection spareList;

    public Latch() {
        this.$r8$classId = 0;
        this.lock = new Object();
        this.awaiters = new ArrayList();
        this.spareList = new ArrayList();
        this._isOpen = true;
    }

    public final void add(LayoutNode layoutNode) {
        if (!layoutNode.isAttached()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this._isOpen) {
            Object obj = this.lock;
            Integer num = (Integer) ((Map) ((Lazy) obj).getValue()).get(layoutNode);
            if (num == null) {
                ((Map) ((Lazy) obj).getValue()).put(layoutNode, Integer.valueOf(layoutNode.depth));
            } else {
                if (!(num.intValue() == layoutNode.depth)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        ((TreeSet) this.spareList).add(layoutNode);
    }

    public final boolean remove(LayoutNode layoutNode) {
        if (!layoutNode.isAttached()) {
            throw new IllegalStateException("Check failed.".toString());
        }
        boolean zRemove = ((TreeSet) this.spareList).remove(layoutNode);
        if (this._isOpen) {
            Integer num = (Integer) ((Map) ((Lazy) this.lock).getValue()).remove(layoutNode);
            if (zRemove) {
                if (!(num != null && num.intValue() == layoutNode.depth)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                if (!(num == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        return zRemove;
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 1:
                return ((TreeSet) this.spareList).toString();
            default:
                return super.toString();
        }
    }

    public Latch(int i) {
        this.$r8$classId = 1;
        this._isOpen = false;
        this.lock = Utf8.lazy(3, ShapesKt$LocalShapes$1.INSTANCE$27);
        this.awaiters = new CipherSuite$Companion$ORDER_BY_NAME$1(2);
        this.spareList = new TreeSet((Comparator) this.awaiters);
    }
}
