package kotlin.jvm.internal;

import kotlin.NotImplementedError;
import kotlin.jvm.internal.CallableReference;
import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
public abstract class MutablePropertyReference1 extends PropertyReference implements KMutableProperty1 {
    public MutablePropertyReference1(Class cls, String str, String str2, int i) {
        super(CallableReference.NoReceiver.INSTANCE, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    public final void getGetter() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        KCallable kCallableCompute = compute();
        if (kCallableCompute == this) {
            throw new NotImplementedError();
        }
        ((MutablePropertyReference1) ((KMutableProperty1) ((KProperty) kCallableCompute))).getGetter();
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((MutablePropertyReference1Impl) this).getGetter();
        throw null;
    }
}
