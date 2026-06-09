package com.github.kr328.clash.app.main;

import com.github.kr328.clash.MainApp;
import java.util.List;
import kotlin.io.FilesKt__UtilsKt;

/* JADX INFO: loaded from: classes.dex */
public enum Destination {
    Overview,
    Profiles,
    Proxy,
    Settings;

    public static final MainApp.Companion Companion = new MainApp.Companion(10, 0);
    public static final List available = FilesKt__UtilsKt.toList(values());
}
