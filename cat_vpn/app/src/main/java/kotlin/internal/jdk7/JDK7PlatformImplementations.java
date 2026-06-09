package kotlin.internal.jdk7;

import java.lang.reflect.InvocationTargetException;
import kotlin.internal.PlatformImplementations;

/* JADX INFO: loaded from: classes.dex */
public class JDK7PlatformImplementations extends PlatformImplementations {

    public abstract class ReflectSdkVersion {
        public static final Integer sdkVersion;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null) {
                if (num2.intValue() > 0) {
                    num = num2;
                }
            }
            sdkVersion = num;
        }
    }

    @Override // kotlin.internal.PlatformImplementations
    public final void addSuppressed(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        Integer num = ReflectSdkVersion.sdkVersion;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.addSuppressed(th, th2);
        }
    }
}
