package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;

/* JADX INFO: loaded from: classes.dex */
public final class NodeChainKt$SentinelHead$1 extends Modifier.Node {
    public final /* synthetic */ int $r8$classId;

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "<Head>";
            default:
                return "<tail>";
        }
    }
}
