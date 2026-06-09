package androidx.startup;

/* JADX INFO: loaded from: classes.dex */
public final class StartupException extends RuntimeException {
    public /* synthetic */ StartupException() {
    }

    public StartupException(int i) {
        super("Context cannot be null");
    }

    public StartupException(String str) {
        super(str);
    }

    public /* synthetic */ StartupException(String str, Throwable th) {
        super(str, th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StartupException(Throwable th, int i) {
        super(th);
        if (i != 5) {
        } else {
            super(th);
        }
    }
}
