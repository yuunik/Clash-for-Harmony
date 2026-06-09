package kotlin;

/* JADX INFO: loaded from: classes.dex */
public final class NotImplementedError extends Error {
    public NotImplementedError() {
        super("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public NotImplementedError(String str) {
        super(str);
    }

    public NotImplementedError(String str, Throwable th) {
        super(str, th);
    }
}
