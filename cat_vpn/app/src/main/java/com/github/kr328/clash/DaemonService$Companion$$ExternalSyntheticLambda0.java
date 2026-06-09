package com.github.kr328.clash;

import android.content.Intent;
import android.os.Build;
import com.github.kr328.clash.DaemonService;
import com.github.kr328.clash.MainApp;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DaemonService$Companion$$ExternalSyntheticLambda0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        DaemonService.Companion.getClass();
        AtomicInteger atomicInteger = DaemonService.aliveLocksCount$delegate;
        KProperty kProperty = DaemonService.Companion.$$delegatedProperties[0];
        if (atomicInteger.get() <= 0 || DaemonService.vpnServiceAvailable) {
            MainApp mainApp = MainApp.app;
            MainApp current = MainApp.Companion.getCurrent();
            Intent intent = new Intent(MainApp.Companion.getCurrent(), (Class<?>) DaemonService.class);
            current.stopService(intent);
            return;
        }
        MainApp mainApp2 = MainApp.app;
        MainApp current2 = MainApp.Companion.getCurrent();
        Intent intent2 = new Intent(MainApp.Companion.getCurrent(), (Class<?>) DaemonService.class);
        if (Build.VERSION.SDK_INT >= 26) {
            current2.startForegroundService(intent2);
        } else {
            current2.startService(intent2);
        }
    }
}
