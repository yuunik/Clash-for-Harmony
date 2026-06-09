package androidx.compose.material3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class CheckboxKt$CheckboxImpl$1$1 extends Lambda implements Function1 {
    public final /* synthetic */ Object $borderColor;
    public final /* synthetic */ Object $boxColor;
    public final /* synthetic */ Object $checkCache;
    public final /* synthetic */ Object $checkCenterGravitationShiftFraction;
    public final /* synthetic */ Object $checkColor;
    public final /* synthetic */ Object $checkDrawFraction;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CheckboxKt$CheckboxImpl$1$1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(1);
        this.$r8$classId = i;
        this.$boxColor = obj;
        this.$borderColor = obj2;
        this.$checkColor = obj3;
        this.$checkDrawFraction = obj4;
        this.$checkCenterGravitationShiftFraction = obj5;
        this.$checkCache = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011c A[Catch: all -> 0x0257, TRY_LEAVE, TryCatch #11 {all -> 0x0257, blocks: (B:28:0x0075, B:29:0x0077, B:34:0x0095, B:35:0x0096, B:36:0x00a0, B:38:0x00a7, B:41:0x00b0, B:48:0x00d0, B:57:0x00e6, B:65:0x0106, B:74:0x011c, B:82:0x0139, B:91:0x014f, B:92:0x0151, B:94:0x0155, B:95:0x0156, B:98:0x0161, B:99:0x0162, B:89:0x014b, B:90:0x014e, B:88:0x0146, B:72:0x0118, B:73:0x011b, B:71:0x0113, B:55:0x00e2, B:56:0x00e5, B:54:0x00dd, B:106:0x017f, B:111:0x018b, B:112:0x018d, B:134:0x01ea, B:140:0x01f1, B:142:0x01f7, B:143:0x01fc, B:148:0x0217, B:149:0x0218, B:151:0x0220, B:155:0x022b, B:156:0x022c, B:158:0x022f, B:137:0x01ed, B:138:0x01ee, B:170:0x0250, B:171:0x0253, B:166:0x0247, B:173:0x0255, B:174:0x0256, B:60:0x00ed, B:61:0x00f4, B:63:0x00fa, B:70:0x010d, B:113:0x018e, B:115:0x0197, B:117:0x01a5, B:118:0x01af, B:120:0x01b9, B:122:0x01c7, B:129:0x01db, B:77:0x0123, B:78:0x0127, B:80:0x012d, B:100:0x0163, B:102:0x016a, B:104:0x0179, B:44:0x00b8, B:46:0x00c2, B:53:0x00d7, B:30:0x0078, B:32:0x0084, B:33:0x0090, B:165:0x0241, B:87:0x0140, B:93:0x0152), top: B:239:0x0075, inners: #2, #4, #6, #7, #9, #10, #12, #13, #14, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014f A[Catch: all -> 0x0257, TryCatch #11 {all -> 0x0257, blocks: (B:28:0x0075, B:29:0x0077, B:34:0x0095, B:35:0x0096, B:36:0x00a0, B:38:0x00a7, B:41:0x00b0, B:48:0x00d0, B:57:0x00e6, B:65:0x0106, B:74:0x011c, B:82:0x0139, B:91:0x014f, B:92:0x0151, B:94:0x0155, B:95:0x0156, B:98:0x0161, B:99:0x0162, B:89:0x014b, B:90:0x014e, B:88:0x0146, B:72:0x0118, B:73:0x011b, B:71:0x0113, B:55:0x00e2, B:56:0x00e5, B:54:0x00dd, B:106:0x017f, B:111:0x018b, B:112:0x018d, B:134:0x01ea, B:140:0x01f1, B:142:0x01f7, B:143:0x01fc, B:148:0x0217, B:149:0x0218, B:151:0x0220, B:155:0x022b, B:156:0x022c, B:158:0x022f, B:137:0x01ed, B:138:0x01ee, B:170:0x0250, B:171:0x0253, B:166:0x0247, B:173:0x0255, B:174:0x0256, B:60:0x00ed, B:61:0x00f4, B:63:0x00fa, B:70:0x010d, B:113:0x018e, B:115:0x0197, B:117:0x01a5, B:118:0x01af, B:120:0x01b9, B:122:0x01c7, B:129:0x01db, B:77:0x0123, B:78:0x0127, B:80:0x012d, B:100:0x0163, B:102:0x016a, B:104:0x0179, B:44:0x00b8, B:46:0x00c2, B:53:0x00d7, B:30:0x0078, B:32:0x0084, B:33:0x0090, B:165:0x0241, B:87:0x0140, B:93:0x0152), top: B:239:0x0075, inners: #2, #4, #6, #7, #9, #10, #12, #13, #14, #15 }] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [int] */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [int] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 1188
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CheckboxKt$CheckboxImpl$1$1.invoke(java.lang.Object):java.lang.Object");
    }
}
