package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import androidx.compose.ui.ActualKt;
import java.io.File;
import okhttp3.ConnectionPool;
import okhttp3.TlsVersion;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            ActualKt.writeProfile(context, new ProfileInstaller$$ExternalSyntheticLambda1(3), new ConnectionPool(this), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        ConnectionPool connectionPool = new ConnectionPool(this);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        new ProfileInstaller$$ExternalSyntheticLambda0(connectionPool, 11, null, 0).run();
                        return;
                    }
                    return;
                }
                ConnectionPool connectionPool2 = new ConnectionPool(this);
                try {
                    ActualKt.noteProfileWrittenFor(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    new ProfileInstaller$$ExternalSyntheticLambda0(connectionPool2, 10, null, 0).run();
                    return;
                } catch (PackageManager.NameNotFoundException e) {
                    new ProfileInstaller$$ExternalSyntheticLambda0(connectionPool2, 7, e, 0).run();
                    return;
                }
            }
            return;
        }
        boolean zEquals = "androidx.profileinstaller.action.SAVE_PROFILE".equals(action);
        TlsVersion.Companion companion = ActualKt.LOG_DIAGNOSTICS;
        if (zEquals) {
            Process.sendSignal(Process.myPid(), 10);
            companion.onResultReceived(12, null);
            setResultCode(12);
        } else {
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            if (!"DROP_SHADER_CACHE".equals(extras.getString("EXTRA_BENCHMARK_OPERATION"))) {
                companion.onResultReceived(16, null);
                setResultCode(16);
            } else {
                int i = _UtilKt.deleteFilesRecursively(context.createDeviceProtectedStorageContext().getCodeCacheDir()) ? 14 : 15;
                companion.onResultReceived(i, null);
                setResultCode(i);
            }
        }
    }
}
