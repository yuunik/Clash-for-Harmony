package j$.time;

import j$.time.zone.ZoneRules;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {
    public static final Map a;
    private static final long serialVersionUID = 8352817235686L;

    static {
        Map.Entry[] entryArr = {d.c("ACT", "Australia/Darwin"), d.c("AET", "Australia/Sydney"), d.c("AGT", "America/Argentina/Buenos_Aires"), d.c("ART", "Africa/Cairo"), d.c("AST", "America/Anchorage"), d.c("BET", "America/Sao_Paulo"), d.c("BST", "Asia/Dhaka"), d.c("CAT", "Africa/Harare"), d.c("CNT", "America/St_Johns"), d.c("CST", "America/Chicago"), d.c("CTT", "Asia/Shanghai"), d.c("EAT", "Africa/Addis_Ababa"), d.c("ECT", "Europe/Paris"), d.c("IET", "America/Indiana/Indianapolis"), d.c("IST", "Asia/Kolkata"), d.c("JST", "Asia/Tokyo"), d.c("MIT", "Pacific/Apia"), d.c("NET", "Asia/Yerevan"), d.c("NST", "Pacific/Auckland"), d.c("PLT", "Asia/Karachi"), d.c("PNT", "America/Phoenix"), d.c("PRT", "America/Puerto_Rico"), d.c("PST", "America/Los_Angeles"), d.c("SST", "Pacific/Guadalcanal"), d.c("VST", "Asia/Ho_Chi_Minh"), d.c("EST", "-05:00"), d.c("MST", "-07:00"), d.c("HST", "-10:00")};
        HashMap map = new HashMap(28);
        for (int i = 0; i < 28; i++) {
            Map.Entry entry = entryArr[i];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) != null) {
                throw new IllegalArgumentException("duplicate key: " + key);
            }
        }
        a = Collections.unmodifiableMap(map);
    }

    ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != y.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    private static ZoneId C(String str, int i, boolean z) {
        String strSubstring = str.substring(0, i);
        if (str.length() == i) {
            return r(strSubstring, ZoneOffset.UTC);
        }
        if (str.charAt(i) != '+' && str.charAt(i) != '-') {
            return y.L(str, z);
        }
        try {
            ZoneOffset zoneOffsetOf = ZoneOffset.of(str.substring(i));
            return zoneOffsetOf == ZoneOffset.UTC ? r(strSubstring, zoneOffsetOf) : r(strSubstring, zoneOffsetOf);
        } catch (DateTimeException e) {
            throw new DateTimeException("Invalid ID for offset-based ZoneId: ".concat(str), e);
        }
    }

    public static ZoneId of(String str) {
        return p(str, true);
    }

    static ZoneId p(String str, boolean z) {
        int i;
        Objects.requireNonNull(str, "zoneId");
        if (str.length() <= 1 || str.startsWith("+") || str.startsWith("-")) {
            return ZoneOffset.of(str);
        }
        if (str.startsWith("UTC") || str.startsWith("GMT")) {
            i = 3;
        } else {
            if (!str.startsWith("UT")) {
                return y.L(str, z);
            }
            i = 2;
        }
        return C(str, i, z);
    }

    public static ZoneId r(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.Y() != 0) {
            str = str.concat(zoneOffset.getId());
        }
        return new y(str, ZoneRules.i(zoneOffset));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static ZoneId systemDefault() {
        String id = TimeZone.getDefault().getID();
        Map map = a;
        Objects.requireNonNull(id, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        String str = (String) map.get(id);
        if (str != null) {
            id = str;
        }
        return of(id);
    }

    private Object writeReplace() {
        return new t((byte) 7, this);
    }

    abstract void J(DataOutput dataOutput);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return getId().equals(((ZoneId) obj).getId());
        }
        return false;
    }

    public abstract String getId();

    public abstract ZoneRules getRules();

    public int hashCode() {
        return getId().hashCode();
    }

    public ZoneId normalized() {
        try {
            ZoneRules rules = getRules();
            if (rules.isFixedOffset()) {
                return rules.d(Instant.c);
            }
        } catch (j$.time.zone.f unused) {
        }
        return this;
    }

    public String toString() {
        return getId();
    }
}
