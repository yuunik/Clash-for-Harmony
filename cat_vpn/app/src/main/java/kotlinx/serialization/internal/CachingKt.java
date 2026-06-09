package kotlinx.serialization.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class CachingKt {
    public static final boolean useClassValue;

    static {
        boolean z;
        try {
            Class.forName("java.lang.ClassValue");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        useClassValue = z;
    }
}
