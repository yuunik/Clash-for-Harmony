package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.github.kr328.clash.misc.BugReportBuilder;
import java.util.Map;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public class NodeParent {
    public final MutableVector children = new MutableVector(new Node[16]);

    public boolean buildCache(Map map, LayoutCoordinates layoutCoordinates, BugReportBuilder bugReportBuilder, boolean z) {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = mutableVector.content;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((Node) objArr[i2]).buildCache(map, layoutCoordinates, bugReportBuilder, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public void cleanUpHits(BugReportBuilder bugReportBuilder) {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((Node) mutableVector.content[i]).pointerIds.isEmpty()) {
                mutableVector.removeAt(i);
            }
        }
    }

    public void dispatchCancel() {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            do {
                ((Node) objArr[i2]).dispatchCancel();
                i2++;
            } while (i2 < i);
        }
    }

    public boolean dispatchFinalEventPass(BugReportBuilder bugReportBuilder) {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        boolean z = false;
        if (i > 0) {
            Object[] objArr = mutableVector.content;
            int i2 = 0;
            boolean z2 = false;
            do {
                z2 = ((Node) objArr[i2]).dispatchFinalEventPass(bugReportBuilder) || z2;
                i2++;
            } while (i2 < i);
            z = z2;
        }
        cleanUpHits(bugReportBuilder);
        return z;
    }

    public boolean dispatchMainEventPass(Map map, LayoutCoordinates layoutCoordinates, BugReportBuilder bugReportBuilder, boolean z) {
        MutableVector mutableVector = this.children;
        int i = mutableVector.size;
        if (i <= 0) {
            return false;
        }
        Object[] objArr = mutableVector.content;
        int i2 = 0;
        boolean z2 = false;
        do {
            z2 = ((Node) objArr[i2]).dispatchMainEventPass(map, layoutCoordinates, bugReportBuilder, z) || z2;
            i2++;
        } while (i2 < i);
        return z2;
    }

    public final void removeDetachedPointerInputFilters() {
        int i = 0;
        while (true) {
            MutableVector mutableVector = this.children;
            if (i >= mutableVector.size) {
                return;
            }
            Node node = (Node) mutableVector.content[i];
            if (Sui.isAttached(node.pointerInputNode)) {
                i++;
                node.removeDetachedPointerInputFilters();
            } else {
                mutableVector.removeAt(i);
                node.dispatchCancel();
            }
        }
    }
}
