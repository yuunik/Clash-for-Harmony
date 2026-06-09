package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.InterfaceC0045b;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
final class z implements TemporalAccessor {
    final /* synthetic */ InterfaceC0045b a;
    final /* synthetic */ TemporalAccessor b;
    final /* synthetic */ j$.time.chrono.l c;
    final /* synthetic */ ZoneId d;

    z(InterfaceC0045b interfaceC0045b, TemporalAccessor temporalAccessor, j$.time.chrono.l lVar, ZoneId zoneId) {
        this.a = interfaceC0045b;
        this.b = temporalAccessor;
        this.c = lVar;
        this.d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final Object b(j$.time.temporal.t tVar) {
        return tVar == j$.time.temporal.s.a() ? this.c : tVar == j$.time.temporal.s.g() ? this.d : tVar == j$.time.temporal.s.e() ? this.b.b(tVar) : tVar.a(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        InterfaceC0045b interfaceC0045b = this.a;
        return (interfaceC0045b == null || !qVar.o()) ? this.b.g(qVar) : interfaceC0045b.g(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final long h(j$.time.temporal.q qVar) {
        InterfaceC0045b interfaceC0045b = this.a;
        return (interfaceC0045b == null || !qVar.o()) ? this.b.h(qVar) : interfaceC0045b.h(qVar);
    }

    @Override // j$.time.temporal.TemporalAccessor, j$.time.chrono.InterfaceC0052i
    public final j$.time.temporal.w j(j$.time.temporal.q qVar) {
        InterfaceC0045b interfaceC0045b = this.a;
        return (interfaceC0045b == null || !qVar.o()) ? this.b.j(qVar) : interfaceC0045b.j(qVar);
    }

    public final String toString() {
        String str;
        String str2 = "";
        j$.time.chrono.l lVar = this.c;
        if (lVar != null) {
            str = " with chronology " + lVar;
        } else {
            str = "";
        }
        ZoneId zoneId = this.d;
        if (zoneId != null) {
            str2 = " with zone " + zoneId;
        }
        return this.b + str + str2;
    }
}
