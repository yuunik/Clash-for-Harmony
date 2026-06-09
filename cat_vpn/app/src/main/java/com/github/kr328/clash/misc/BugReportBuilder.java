package com.github.kr328.clash.misc;

import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import net.lingala.zip4j.io.outputstream.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class BugReportBuilder {
    public final Map comments;
    public final boolean encrypt;
    public final Object zip;

    public BugReportBuilder(LinkedHashMap linkedHashMap, PointerInputEvent pointerInputEvent) {
        this.comments = linkedHashMap;
        this.zip = pointerInputEvent;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:139|(1:141)(24:142|(1:146)(1:147)|148|149|(1:151)|152|(1:154)(1:155)|156|(1:158)|159|(1:161)|(1:163)|164|(1:166)|167|168|(1:170)(2:171|(2:202|203)(3:175|(1:177)(1:(1:180)(2:196|(2:198|199)(2:200|201)))|178))|181|(1:183)(1:184)|185|215|186|187|193))(1:143)|215|186|187|193) */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0462, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0463, code lost:
    
        r1 = com.github.kr328.clash.misc.Logger.providers;
        r6 = true;
        com.github.kr328.clash.misc.Logger.log(3, "BugReport", "Generate bug report file failed", r0, new com.github.kr328.clash.misc.BugReportBuilder$withFile$2(r21, r6));
     */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0305 A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0330 A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036f A[Catch: all -> 0x049c, TRY_ENTER, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0387 A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0393 A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0398 A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03bf A[Catch: all -> 0x049c, TryCatch #2 {all -> 0x049c, blocks: (B:137:0x0291, B:139:0x02f7, B:146:0x0305, B:148:0x0363, B:151:0x036f, B:152:0x0375, B:156:0x0383, B:158:0x0387, B:159:0x0389, B:161:0x0393, B:163:0x0398, B:164:0x03bb, B:166:0x03bf, B:167:0x0408, B:147:0x0330), top: B:219:0x0291 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void withFile$default(com.github.kr328.clash.misc.BugReportBuilder r20, final java.lang.String r21, com.github.kr328.clash.misc.Logger$warn$1 r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.misc.BugReportBuilder.withFile$default(com.github.kr328.clash.misc.BugReportBuilder, java.lang.String, com.github.kr328.clash.misc.Logger$warn$1):void");
    }

    public final void addCommentFields(Pair... pairArr) {
        for (Pair pair : pairArr) {
            this.comments.put(pair.first, pair.second);
        }
    }

    /* JADX INFO: renamed from: issuesEnterExitEvent-0FcD4WY, reason: not valid java name */
    public final boolean m546issuesEnterExitEvent0FcD4WY(long j) {
        Object obj;
        List list = ((PointerInputEvent) this.zip).pointers;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (PointerId.m330equalsimpl0(((PointerInputEventData) obj).id, j)) {
                break;
            }
            i++;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        if (pointerInputEventData != null) {
            return pointerInputEventData.issuesEnterExit;
        }
        return false;
    }

    public BugReportBuilder(ZipOutputStream zipOutputStream, boolean z, LinkedHashMap linkedHashMap) {
        this.zip = zipOutputStream;
        this.encrypt = z;
        this.comments = linkedHashMap;
    }
}
