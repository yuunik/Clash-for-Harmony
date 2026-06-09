package rikka.shizuku;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class SystemServiceHelper {
    public static final HashMap SYSTEM_SERVICE_CACHE = new HashMap();
    public static final Method getService;

    static {
        new HashMap();
        try {
            getService = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.w("SystemServiceHelper", Log.getStackTraceString(e));
        }
    }
}
