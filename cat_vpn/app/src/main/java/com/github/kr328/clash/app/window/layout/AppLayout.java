package com.github.kr328.clash.app.window.layout;

import com.github.kr328.clash.MainApp;
import java.util.List;
import kotlin.io.FilesKt__UtilsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Small' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class AppLayout {
    public static final /* synthetic */ AppLayout[] $VALUES;
    public static final MainApp.Companion Companion;
    public static final AppLayout Small;
    public static final List available;
    public final float maxWidth;
    public final float minWidth;

    static {
        float f = 500;
        AppLayout appLayout = new AppLayout("Small", 0, 0, f);
        Small = appLayout;
        $VALUES = new AppLayout[]{appLayout, new AppLayout("Medium", 1, f, 600), new AppLayout("Large", 2, 700, 900)};
        Companion = new MainApp.Companion(15, 0);
        available = FilesKt__UtilsKt.toList(values());
    }

    public AppLayout(String str, int i, float f, float f2) {
        this.minWidth = f;
        this.maxWidth = f2;
    }

    public static AppLayout valueOf(String str) {
        return (AppLayout) Enum.valueOf(AppLayout.class, str);
    }

    public static AppLayout[] values() {
        return (AppLayout[]) $VALUES.clone();
    }
}
