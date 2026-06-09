package okhttp3;

import androidx.compose.ui.node.LayoutNode;
import java.util.Comparator;
import java.util.Map;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CipherSuite$Companion$ORDER_BY_NAME$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                int iMin = Math.min(str.length(), str2.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str.charAt(i);
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt != cCharAt2) {
                        if (UnsignedKt.compare(cCharAt, cCharAt2) < 0) {
                        }
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length != length2) {
                    if (length < length2) {
                    }
                }
                break;
            case 2:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                int iCompare = UnsignedKt.compare(layoutNode.depth, layoutNode2.depth);
                if (iCompare == 0) {
                    break;
                }
                break;
        }
        return UnsignedKt.compareValues((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
    }
}
