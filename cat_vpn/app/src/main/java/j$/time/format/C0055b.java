package j$.time.format;

import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: j$.time.format.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0055b extends C {
    final /* synthetic */ B e;

    C0055b(B b) {
        this.e = b;
    }

    @Override // j$.time.format.C
    public final String e(j$.time.chrono.l lVar, j$.time.temporal.q qVar, long j, H h, Locale locale) {
        return this.e.a(j, h);
    }

    @Override // j$.time.format.C
    public final String f(j$.time.temporal.q qVar, long j, H h, Locale locale) {
        return this.e.a(j, h);
    }

    @Override // j$.time.format.C
    public final Iterator g(j$.time.chrono.l lVar, j$.time.temporal.q qVar, H h, Locale locale) {
        return this.e.b(h);
    }

    @Override // j$.time.format.C
    public final Iterator h(j$.time.temporal.q qVar, H h, Locale locale) {
        return this.e.b(h);
    }
}
