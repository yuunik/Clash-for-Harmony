package j$.time.format;

import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class w extends v {
    private static final Map i = new ConcurrentHashMap();
    private final H e;
    private final boolean f;
    private final Map g;
    private final Map h;

    w(H h, boolean z) {
        super(j$.time.temporal.s.f(), "ZoneText(" + h + ")");
        this.g = new HashMap();
        this.h = new HashMap();
        Objects.requireNonNull(h, "textStyle");
        this.e = h;
        this.f = z;
    }

    @Override // j$.time.format.v
    protected final p a(y yVar) {
        p pVarF;
        H h = H.NARROW;
        H h2 = this.e;
        if (h2 == h) {
            return super.a(yVar);
        }
        Locale localeI = yVar.i();
        boolean zK = yVar.k();
        Set setA = j$.time.zone.i.a();
        int size = setA.size();
        Map map = zK ? this.g : this.h;
        Map.Entry entry = (Map.Entry) map.get(localeI);
        if (entry == null || ((Integer) entry.getKey()).intValue() != size || (pVarF = (p) ((SoftReference) entry.getValue()).get()) == null) {
            pVarF = p.f(yVar);
            String[][] zoneStrings = DateFormatSymbols.getInstance(localeI).getZoneStrings();
            int length = zoneStrings.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String[] strArr = zoneStrings[i2];
                String str = strArr[0];
                if (setA.contains(str)) {
                    pVarF.a(str, str);
                    String strA = I.a(str, localeI);
                    for (int i3 = h2 == H.FULL ? 1 : 2; i3 < strArr.length; i3 += 2) {
                        pVarF.a(strArr[i3], strA);
                    }
                }
                i2++;
            }
            map.put(localeI, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(pVarF)));
        }
        return pVarF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    @Override // j$.time.format.v, j$.time.format.InterfaceC0060g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean o(j$.time.format.A r14, java.lang.StringBuilder r15) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.w.o(j$.time.format.A, java.lang.StringBuilder):boolean");
    }
}
