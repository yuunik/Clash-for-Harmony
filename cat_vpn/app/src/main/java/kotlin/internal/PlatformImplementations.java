package kotlin.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.random.FallbackThreadLocalRandom;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes.dex */
public class PlatformImplementations {

    public abstract class ReflectThrowable {
        public static final Method addSuppressed;

        /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
        static {
            /*
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                int r2 = r1.length
                r3 = 0
                r4 = r3
            L9:
                r5 = 0
                if (r4 >= r2) goto L33
                r6 = r1[r4]
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = kotlin.UnsignedKt.areEqual(r7, r8)
                if (r7 == 0) goto L2b
                java.lang.Class[] r7 = r6.getParameterTypes()
                int r8 = r7.length
                r9 = 1
                if (r8 != r9) goto L24
                r5 = r7[r3]
            L24:
                boolean r5 = kotlin.UnsignedKt.areEqual(r5, r0)
                if (r5 == 0) goto L2b
                goto L2c
            L2b:
                r9 = r3
            L2c:
                if (r9 == 0) goto L30
                r5 = r6
                goto L33
            L30:
                int r4 = r4 + 1
                goto L9
            L33:
                kotlin.internal.PlatformImplementations.ReflectThrowable.addSuppressed = r5
                int r0 = r1.length
            L36:
                if (r3 >= r0) goto L4a
                r2 = r1[r3]
                java.lang.String r2 = r2.getName()
                java.lang.String r4 = "getSuppressed"
                boolean r2 = kotlin.UnsignedKt.areEqual(r2, r4)
                if (r2 == 0) goto L47
                goto L4a
            L47:
                int r3 = r3 + 1
                goto L36
            L4a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.PlatformImplementations.ReflectThrowable.<clinit>():void");
        }
    }

    public void addSuppressed(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        Method method = ReflectThrowable.addSuppressed;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public Random defaultPlatformRandom() {
        return new FallbackThreadLocalRandom();
    }
}
