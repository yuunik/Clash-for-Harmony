package j$.time;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Clock {
    protected Clock() {
    }

    public static Clock c() {
        return new C0043a(ZoneId.systemDefault());
    }

    public static Clock systemUTC() {
        return C0043a.b;
    }

    public abstract ZoneId a();

    public long b() {
        return instant().toEpochMilli();
    }

    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    public int hashCode() {
        return super.hashCode();
    }

    public abstract Instant instant();
}
