package rikka.shizuku;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import moe.shizuku.server.IShizukuServiceConnection$Stub;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public final class ShizukuServiceConnection extends IShizukuServiceConnection$Stub {
    public static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    public final ComponentName componentName;
    public final HashSet connections = new HashSet();
    public boolean dead = false;

    public ShizukuServiceConnection(Shizuku.UserServiceArgs userServiceArgs) {
        this.componentName = userServiceArgs.componentName;
    }
}
