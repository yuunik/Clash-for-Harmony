package rikka.shizuku;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rikka.shizuku.Shizuku;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShizukuServiceConnections {
    public static final Map CACHE = Collections.synchronizedMap(new HashMap());

    public static ShizukuServiceConnection get(Shizuku.UserServiceArgs userServiceArgs) {
        String className = userServiceArgs.tag;
        if (className == null) {
            className = userServiceArgs.componentName.getClassName();
        }
        Map map = CACHE;
        ShizukuServiceConnection shizukuServiceConnection = (ShizukuServiceConnection) map.get(className);
        if (shizukuServiceConnection != null) {
            return shizukuServiceConnection;
        }
        ShizukuServiceConnection shizukuServiceConnection2 = new ShizukuServiceConnection(userServiceArgs);
        map.put(className, shizukuServiceConnection2);
        return shizukuServiceConnection2;
    }

    public static void remove(ShizukuServiceConnection shizukuServiceConnection) {
        ArrayList arrayList = new ArrayList();
        Map map = CACHE;
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == shizukuServiceConnection) {
                arrayList.add((String) entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
    }
}
