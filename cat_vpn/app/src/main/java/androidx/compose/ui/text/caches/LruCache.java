package androidx.compose.ui.text.caches;

import androidx.compose.ui.Alignment;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class LruCache {
    public int hitCount;
    public int missCount;
    public int size;
    public final Alignment.Companion monitor = new Alignment.Companion();
    public final HashMap map = new HashMap(0, 0.75f);
    public final LinkedHashSet keySet = new LinkedHashSet();

    public final Object get(Object obj) {
        synchronized (this.monitor) {
            Object obj2 = this.map.get(obj);
            if (obj2 == null) {
                this.missCount++;
                return null;
            }
            this.keySet.remove(obj);
            this.keySet.add(obj);
            this.hitCount++;
            return obj2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        throw new java.lang.IllegalStateException("map/keySet size inconsistency");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object put(java.lang.Object r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto Lad
            if (r6 == 0) goto Lad
            androidx.compose.ui.Alignment$Companion r1 = r4.monitor
            monitor-enter(r1)
            int r2 = r4.size()     // Catch: java.lang.Throwable -> Laa
            int r2 = r2 + 1
            r4.size = r2     // Catch: java.lang.Throwable -> Laa
            java.util.HashMap r2 = r4.map     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r6 = r2.put(r5, r6)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L20
            int r2 = r4.size()     // Catch: java.lang.Throwable -> Laa
            int r2 = r2 + (-1)
            r4.size = r2     // Catch: java.lang.Throwable -> Laa
        L20:
            java.util.LinkedHashSet r2 = r4.keySet     // Catch: java.lang.Throwable -> Laa
            boolean r2 = r2.contains(r5)     // Catch: java.lang.Throwable -> Laa
            if (r2 == 0) goto L2d
            java.util.LinkedHashSet r2 = r4.keySet     // Catch: java.lang.Throwable -> Laa
            r2.remove(r5)     // Catch: java.lang.Throwable -> Laa
        L2d:
            java.util.LinkedHashSet r2 = r4.keySet     // Catch: java.lang.Throwable -> Laa
            r2.add(r5)     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r1)
        L33:
            androidx.compose.ui.Alignment$Companion r5 = r4.monitor
            monitor-enter(r5)
            int r1 = r4.size()     // Catch: java.lang.Throwable -> La7
            if (r1 < 0) goto L9f
            java.util.HashMap r1 = r4.map     // Catch: java.lang.Throwable -> La7
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> La7
            if (r1 == 0) goto L4a
            int r1 = r4.size()     // Catch: java.lang.Throwable -> La7
            if (r1 != 0) goto L9f
        L4a:
            java.util.HashMap r1 = r4.map     // Catch: java.lang.Throwable -> La7
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> La7
            java.util.LinkedHashSet r2 = r4.keySet     // Catch: java.lang.Throwable -> La7
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> La7
            if (r1 != r2) goto L9f
            int r1 = r4.size()     // Catch: java.lang.Throwable -> La7
            r2 = 16
            if (r1 <= r2) goto L97
            java.util.HashMap r1 = r4.map     // Catch: java.lang.Throwable -> La7
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> La7
            if (r1 != 0) goto L97
            java.util.LinkedHashSet r1 = r4.keySet     // Catch: java.lang.Throwable -> La7
            java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.first(r1)     // Catch: java.lang.Throwable -> La7
            java.util.HashMap r2 = r4.map     // Catch: java.lang.Throwable -> La7
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> La7
            if (r2 == 0) goto L8f
            java.util.HashMap r3 = r4.map     // Catch: java.lang.Throwable -> La7
            okio.Utf8.asMutableMap(r3)     // Catch: java.lang.Throwable -> La7
            r3.remove(r1)     // Catch: java.lang.Throwable -> La7
            java.util.LinkedHashSet r3 = r4.keySet     // Catch: java.lang.Throwable -> La7
            okio.Utf8.asMutableCollection(r3)     // Catch: java.lang.Throwable -> La7
            r3.remove(r1)     // Catch: java.lang.Throwable -> La7
            int r3 = r4.size()     // Catch: java.lang.Throwable -> La7
            int r3 = r3 + (-1)
            r4.size = r3     // Catch: java.lang.Throwable -> La7
            goto L99
        L8f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = "inconsistent state"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> La7
            throw r6     // Catch: java.lang.Throwable -> La7
        L97:
            r1 = r0
            r2 = r1
        L99:
            monitor-exit(r5)
            if (r1 != 0) goto L33
            if (r2 != 0) goto L33
            return r6
        L9f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La7
            java.lang.String r0 = "map/keySet size inconsistency"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> La7
            throw r6     // Catch: java.lang.Throwable -> La7
        La7:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        Laa:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
        Lad:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.caches.LruCache.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final Object remove(Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.monitor) {
            objRemove = this.map.remove(obj);
            this.keySet.remove(obj);
            if (objRemove != null) {
                this.size = size() - 1;
            }
        }
        return objRemove;
    }

    public final int size() {
        int i;
        synchronized (this.monitor) {
            i = this.size;
        }
        return i;
    }

    public final String toString() {
        String str;
        synchronized (this.monitor) {
            int i = this.hitCount;
            int i2 = this.missCount + i;
            str = "LruCache[maxSize=16,hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
        }
        return str;
    }
}
