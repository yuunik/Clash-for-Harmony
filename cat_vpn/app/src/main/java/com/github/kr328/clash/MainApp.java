package com.github.kr328.clash;

import android.app.Application;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import com.github.kr328.clash.app.util.UnitType;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import java.util.NoSuchElementException;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public final class MainApp extends Application {
    public static MainApp app;

    public final class Companion {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ Companion(int i) {
            this.$r8$classId = i;
        }

        public static MainApp getCurrent() {
            MainApp mainApp = MainApp.app;
            if (mainApp != null) {
                return mainApp;
            }
            UnsignedKt.throwUninitializedPropertyAccessException("app");
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static com.github.kr328.clash.compat.ShizukuState getNow() {
            /*
                Method dump skipped, instruction units count: 204
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.MainApp.Companion.getNow():com.github.kr328.clash.compat.ShizukuState");
        }

        /* JADX INFO: renamed from: pick-VKZWuLQ, reason: not valid java name */
        public static UnitType m509pickVKZWuLQ(long j) {
            for (UnitType unitType : UnitType.units) {
                if (Long.compare(j ^ Long.MIN_VALUE, unitType.minBytes ^ Long.MIN_VALUE) >= 0) {
                    return unitType;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Companion(int i, int i2) {
            this(29);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this(1);
                    break;
                case 2:
                    this(2);
                    break;
                case 3:
                    this(3);
                    break;
                case 4:
                    this(4);
                    break;
                case 5:
                    this(5);
                    break;
                case 6:
                    this(6);
                    break;
                case 7:
                    this(7);
                    break;
                case 8:
                    this(8);
                    break;
                case 9:
                    this(9);
                    break;
                case 10:
                    this(10);
                    break;
                case 11:
                    this(11);
                    break;
                case 12:
                    this(12);
                    break;
                case 13:
                    this(13);
                    break;
                case 14:
                    this(14);
                    break;
                case 15:
                    this(15);
                    break;
                case 16:
                    this(16);
                    break;
                case 17:
                    this(17);
                    break;
                case 18:
                    this(18);
                    break;
                case 19:
                    this(19);
                    break;
                case 20:
                    this(20);
                    break;
                case 21:
                    this(21);
                    break;
                case 22:
                    this(22);
                    break;
                case 23:
                    this(23);
                    break;
                case 24:
                    this(24);
                    break;
                case 25:
                    this(25);
                    break;
                case 26:
                    this(26);
                    break;
                case 27:
                    this(27);
                    break;
                case 28:
                    this(28);
                    break;
                case 29:
                    break;
                default:
                    this(0);
                    break;
            }
        }

        public static LayoutInsets getCurrent(Composer composer) {
            ComposerImpl composerImpl = (ComposerImpl) composer;
            composerImpl.startReplaceableGroup(-900861567);
            LayoutInsets layoutInsets = (LayoutInsets) composerImpl.consume(InsetsKt.LocalLayoutInsets);
            composerImpl.end(false);
            return layoutInsets;
        }
    }

    public MainApp() {
        app = this;
    }
}
