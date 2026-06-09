package com.github.kr328.clash.misc;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Printer;
import androidx.compose.ui.ActualKt;
import com.github.kr328.clash.app.api.Events;
import com.github.kr328.clash.app.util.Task;
import com.github.kr328.clash.util.ConnectionKt;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.StateFlowImpl;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class Logger$warn$1 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final Logger$warn$1 INSTANCE$1 = new Logger$warn$1(1);
    public static final Logger$warn$1 INSTANCE$2 = new Logger$warn$1(2);
    public static final Logger$warn$1 INSTANCE$3 = new Logger$warn$1(3);
    public static final Logger$warn$1 INSTANCE$4 = new Logger$warn$1(4);
    public static final Logger$warn$1 INSTANCE$5 = new Logger$warn$1(5);
    public static final Logger$warn$1 INSTANCE$6 = new Logger$warn$1(6);
    public static final Logger$warn$1 INSTANCE$7 = new Logger$warn$1(7);
    public static final Logger$warn$1 INSTANCE$8 = new Logger$warn$1(8);
    public static final Logger$warn$1 INSTANCE$9 = new Logger$warn$1(9);
    public static final Logger$warn$1 INSTANCE$10 = new Logger$warn$1(10);
    public static final Logger$warn$1 INSTANCE$11 = new Logger$warn$1(11);
    public static final Logger$warn$1 INSTANCE$12 = new Logger$warn$1(12);
    public static final Logger$warn$1 INSTANCE$13 = new Logger$warn$1(13);
    public static final Logger$warn$1 INSTANCE$14 = new Logger$warn$1(14);
    public static final Logger$warn$1 INSTANCE$15 = new Logger$warn$1(15);
    public static final Logger$warn$1 INSTANCE$16 = new Logger$warn$1(16);
    public static final Logger$warn$1 INSTANCE$17 = new Logger$warn$1(17);
    public static final Logger$warn$1 INSTANCE$18 = new Logger$warn$1(18);
    public static final Logger$warn$1 INSTANCE$19 = new Logger$warn$1(19);
    public static final Logger$warn$1 INSTANCE$20 = new Logger$warn$1(20);
    public static final Logger$warn$1 INSTANCE$21 = new Logger$warn$1(21);
    public static final Logger$warn$1 INSTANCE$22 = new Logger$warn$1(22);
    public static final Logger$warn$1 INSTANCE$23 = new Logger$warn$1(23);
    public static final Logger$warn$1 INSTANCE$24 = new Logger$warn$1(24);
    public static final Logger$warn$1 INSTANCE = new Logger$warn$1(0);
    public static final Logger$warn$1 INSTANCE$25 = new Logger$warn$1(25);
    public static final Logger$warn$1 INSTANCE$26 = new Logger$warn$1(26);
    public static final Logger$warn$1 INSTANCE$27 = new Logger$warn$1(27);
    public static final Logger$warn$1 INSTANCE$28 = new Logger$warn$1(28);
    public static final Logger$warn$1 INSTANCE$29 = new Logger$warn$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Logger$warn$1(int i) {
        super(1);
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean invoke(com.github.kr328.clash.app.api.Events.Event r2) {
        /*
            r1 = this;
            int r0 = r1.$r8$classId
            switch(r0) {
                case 3: goto L2f;
                case 4: goto L28;
                case 5: goto L21;
                case 6: goto L1a;
                case 7: goto L6;
                default: goto L5;
            }
        L5:
            goto L36
        L6:
            boolean r0 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Profile
            if (r0 == 0) goto L14
            com.github.kr328.clash.app.api.Events$Event$Profile r2 = (com.github.kr328.clash.app.api.Events.Event.Profile) r2
            com.github.kr328.clash.app.api.Events$Event$Profile$Type r0 = com.github.kr328.clash.app.api.Events.Event.Profile.Type.Reconfigured
            com.github.kr328.clash.app.api.Events$Event$Profile$Type r2 = r2.type
            if (r2 != r0) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L1a:
            boolean r2 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Network
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L21:
            boolean r2 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Network
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L28:
            boolean r2 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Network
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L2f:
            boolean r2 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Network
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L36:
            boolean r2 = r2 instanceof com.github.kr328.clash.app.api.Events.Event.Network
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.misc.Logger$warn$1.invoke(com.github.kr328.clash.app.api.Events$Event):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean invoke(java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.misc.Logger$warn$1.invoke(java.lang.String):java.lang.Boolean");
    }

    public final CharSequence invoke(Map.Entry entry) {
        switch (this.$r8$classId) {
            case 10:
                return entry.getKey() + "=" + entry.getValue();
            default:
                return entry.getKey() + ": " + entry.getValue();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IllegalAccessException, InterruptedException, IOException {
        StateFlowImpl stateFlowImpl;
        Unit unit = Unit.INSTANCE;
        int iEnd = 0;
        switch (this.$r8$classId) {
            case 0:
                return unit;
            case 1:
                return invoke((String) obj);
            case 2:
                return invoke((String) obj);
            case 3:
                return invoke((Events.Event) obj);
            case 4:
                return invoke((Events.Event) obj);
            case 5:
                return invoke((Events.Event) obj);
            case 6:
                return invoke((Events.Event) obj);
            case 7:
                return invoke((Events.Event) obj);
            case 8:
                return invoke((Events.Event) obj);
            case 9:
                Task task = (Task) obj;
                return (task == null || (stateFlowImpl = task.state) == null) ? ActualKt.MutableStateFlow(null) : stateFlowImpl;
            case 10:
                return invoke((Map.Entry) obj);
            case 11:
                invoke((OutputStream) obj);
                return unit;
            case 12:
                invoke((OutputStream) obj);
                return unit;
            case 13:
                invoke((OutputStream) obj);
                return unit;
            case 14:
                invoke((OutputStream) obj);
                return unit;
            case 15:
                invoke((OutputStream) obj);
                return unit;
            case 16:
                invoke((OutputStream) obj);
                return unit;
            case 17:
                invoke((OutputStream) obj);
                return unit;
            case 18:
                invoke((OutputStream) obj);
                return unit;
            case 19:
                invoke((OutputStream) obj);
                return unit;
            case 20:
                return invoke((Map.Entry) obj);
            case 21:
                byte bByteValue = ((Number) obj).byteValue();
                return new String(new char[]{"0123456789abcdef".charAt((bByteValue & 240) >> 4), "0123456789abcdef".charAt(bByteValue & 15)});
            case 22:
                Pair pair = (Pair) obj;
                return pair.first + "=" + pair.second;
            case 23:
                return unit;
            case 24:
                return unit;
            case 25:
                String str = (String) obj;
                Regex regex = ConnectionKt.PatternSpaces;
                regex.getClass();
                StringsKt__StringsKt.requireNonNegativeLimit(0);
                Matcher matcher = regex.nativePattern.matcher(str);
                if (!matcher.find()) {
                    return Collections.singletonList(str.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                do {
                    arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(str.subSequence(iEnd, str.length()).toString());
                return arrayList;
            case 26:
                return Boolean.valueOf(((List) obj).size() >= 9);
            case 27:
                return Boolean.valueOf(obj == null);
            case 28:
                return (String) obj;
            default:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof CoroutineDispatcher) {
                    return (CoroutineDispatcher) element;
                }
                return null;
        }
    }

    public final void invoke(OutputStream outputStream) throws IllegalAccessException, InterruptedException, IOException {
        switch (this.$r8$classId) {
            case 11:
                MapBuilder mapBuilderAccess$dumpBuildFields = ResultKt.access$dumpBuildFields(Build.class, "build.");
                MapBuilder mapBuilderAccess$dumpBuildFields2 = ResultKt.access$dumpBuildFields(BugReportImplKt$buildBugReport$1$version$1.class, "build.version.");
                outputStream.write(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.plus((Collection) mapBuilderAccess$dumpBuildFields2.entrySet(), (Collection) mapBuilderAccess$dumpBuildFields.entrySet()), "\n", null, null, INSTANCE$10, 30).getBytes(Charsets.UTF_8));
                break;
            case 12:
                ApplicationInfo applicationInfo = UnsignedKt.getGlobalContext().getApplicationInfo();
                final PrintStream printStream = new PrintStream(outputStream);
                applicationInfo.dump(new Printer() { // from class: com.github.kr328.clash.misc.BugReportImplKt$buildBugReport$2$$ExternalSyntheticLambda0
                    @Override // android.util.Printer
                    public final void println(String str) {
                        printStream.println(str);
                    }
                }, "");
                break;
            case 13:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "logcat", "-d");
                break;
            case 14:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "ip", "route");
                break;
            case 15:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "ip", "-6", "route");
                break;
            case 16:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "ip", "rule");
                break;
            case 17:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "ip", "-6", "rule");
                break;
            case 18:
                ResultKt.access$buildBugReport$dumpCommandShizuku(outputStream, "ip", "route", "show", "table", "1970566510");
                break;
            default:
                Sui.copyTo$default(Runtime.getRuntime().exec(new String[]{"logcat", "-d"}).getInputStream(), outputStream);
                break;
        }
    }
}
