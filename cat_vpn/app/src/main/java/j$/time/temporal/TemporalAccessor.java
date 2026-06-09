package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    default Object b(t tVar) {
        if (tVar == s.a || tVar == s.b || tVar == s.c) {
            return null;
        }
        return tVar.a(this);
    }

    boolean g(q qVar);

    long h(q qVar);

    default w j(q qVar) {
        if (!(qVar instanceof a)) {
            Objects.requireNonNull(qVar, "field");
            return qVar.L(this);
        }
        if (g(qVar)) {
            return qVar.C();
        }
        throw new v(j$.time.b.a("Unsupported field: ", qVar));
    }

    default int k(q qVar) {
        w wVarJ = j(qVar);
        if (!wVarJ.h()) {
            throw new v("Invalid field " + qVar + " for get() method, use getLong() instead");
        }
        long jH = h(qVar);
        if (wVarJ.i(jH)) {
            return (int) jH;
        }
        throw new DateTimeException("Invalid value for " + qVar + " (valid values " + wVarJ + "): " + jH);
    }
}
