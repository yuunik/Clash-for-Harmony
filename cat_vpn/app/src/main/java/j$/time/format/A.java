package j$.time.format;

import j$.time.DateTimeException;
import j$.time.temporal.TemporalAccessor;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
final class A {
    private TemporalAccessor a;
    private DateTimeFormatter b;
    private int c;

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    A(j$.time.temporal.TemporalAccessor r10, j$.time.format.DateTimeFormatter r11) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.A.<init>(j$.time.temporal.TemporalAccessor, j$.time.format.DateTimeFormatter):void");
    }

    final void a() {
        this.c--;
    }

    final D b() {
        return this.b.b();
    }

    final Locale c() {
        return this.b.c();
    }

    final TemporalAccessor d() {
        return this.a;
    }

    final Long e(j$.time.temporal.q qVar) {
        if (this.c <= 0 || this.a.g(qVar)) {
            return Long.valueOf(this.a.h(qVar));
        }
        return null;
    }

    final Object f(j$.time.temporal.t tVar) {
        Object objB = this.a.b(tVar);
        if (objB != null || this.c != 0) {
            return objB;
        }
        throw new DateTimeException("Unable to extract " + tVar + " from temporal " + this.a);
    }

    final void g() {
        this.c++;
    }

    public final String toString() {
        return this.a.toString();
    }
}
