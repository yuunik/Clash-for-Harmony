package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class k implements InterfaceC0052i, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;
    private final transient C0049f a;
    private final transient ZoneOffset b;
    private final transient ZoneId c;

    private k(ZoneId zoneId, ZoneOffset zoneOffset, C0049f c0049f) {
        Objects.requireNonNull(c0049f, "dateTime");
        this.a = c0049f;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.c = zoneId;
    }

    static k C(l lVar, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.getRules().d(instant);
        Objects.requireNonNull(zoneOffsetD, "offset");
        return new k(zoneId, zoneOffsetD, (C0049f) lVar.w(LocalDateTime.d0(instant.getEpochSecond(), instant.getNano(), zoneOffsetD)));
    }

    static k p(l lVar, j$.time.temporal.m mVar) {
        k kVar = (k) mVar;
        AbstractC0044a abstractC0044a = (AbstractC0044a) lVar;
        if (abstractC0044a.equals(kVar.i())) {
            return kVar;
        }
        throw new ClassCastException("Chronology mismatch, required: " + abstractC0044a.getId() + ", actual: " + kVar.i().getId());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static j$.time.chrono.InterfaceC0052i r(j$.time.ZoneId r6, j$.time.ZoneOffset r7, j$.time.chrono.C0049f r8) {
        /*
            java.lang.String r0 = "localDateTime"
            java.util.Objects.requireNonNull(r8, r0)
            java.lang.String r0 = "zone"
            java.util.Objects.requireNonNull(r6, r0)
            boolean r0 = r6 instanceof j$.time.ZoneOffset
            if (r0 == 0) goto L17
            j$.time.chrono.k r7 = new j$.time.chrono.k
            r0 = r6
            j$.time.ZoneOffset r0 = (j$.time.ZoneOffset) r0
            r7.<init>(r6, r0, r8)
            return r7
        L17:
            j$.time.zone.ZoneRules r0 = r6.getRules()
            j$.time.LocalDateTime r1 = j$.time.LocalDateTime.r(r8)
            java.util.List r2 = r0.g(r1)
            int r3 = r2.size()
            r4 = 1
            r5 = 0
            if (r3 != r4) goto L32
        L2b:
            java.lang.Object r7 = r2.get(r5)
            j$.time.ZoneOffset r7 = (j$.time.ZoneOffset) r7
            goto L55
        L32:
            int r3 = r2.size()
            if (r3 != 0) goto L4d
            j$.time.zone.b r7 = r0.f(r1)
            j$.time.e r0 = r7.r()
            long r0 = r0.p()
            j$.time.chrono.f r8 = r8.J(r0)
            j$.time.ZoneOffset r7 = r7.C()
            goto L55
        L4d:
            if (r7 == 0) goto L2b
            boolean r0 = r2.contains(r7)
            if (r0 == 0) goto L2b
        L55:
            java.lang.String r0 = "offset"
            java.util.Objects.requireNonNull(r7, r0)
            j$.time.chrono.k r0 = new j$.time.chrono.k
            r0.<init>(r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.chrono.k.r(j$.time.ZoneId, j$.time.ZoneOffset, j$.time.chrono.f):j$.time.chrono.i");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new E((byte) 3, this);
    }

    @Override // j$.time.chrono.InterfaceC0052i
    public final ChronoLocalDateTime A() {
        return this.a;
    }

    @Override // j$.time.chrono.InterfaceC0052i
    public final ZoneOffset F() {
        return this.b;
    }

    @Override // j$.time.temporal.m
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0052i f(long j, j$.time.temporal.u uVar) {
        return uVar instanceof j$.time.temporal.b ? l(this.a.f(j, uVar)) : p(i(), uVar.p(this, j));
    }

    @Override // j$.time.chrono.InterfaceC0052i
    public final InterfaceC0052i K(ZoneId zoneId) {
        return r(zoneId, this.b, this.a);
    }

    @Override // j$.time.chrono.InterfaceC0052i
    public final ZoneId U() {
        return this.c;
    }

    @Override // j$.time.temporal.m
    public final j$.time.temporal.m c(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof j$.time.temporal.a)) {
            return p(i(), qVar.p(this, j));
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) qVar;
        int i = AbstractC0053j.a[aVar.ordinal()];
        if (i == 1) {
            return f(j - S(), j$.time.temporal.b.SECONDS);
        }
        if (i != 2) {
            return r(this.c, this.b, this.a.c(j, qVar));
        }
        ZoneOffset zoneOffsetB0 = ZoneOffset.b0(aVar.a0(j));
        return C(i(), Instant.ofEpochSecond(this.a.Z(zoneOffsetB0), r5.m().R()), this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC0052i) && compareTo((InterfaceC0052i) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.q qVar) {
        return (qVar instanceof j$.time.temporal.a) || (qVar != null && qVar.Y(this));
    }

    public final int hashCode() {
        return (this.a.hashCode() ^ this.b.hashCode()) ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    public final String toString() {
        String str = this.a.toString() + this.b.toString();
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.a);
        objectOutput.writeObject(this.b);
        objectOutput.writeObject(this.c);
    }
}
