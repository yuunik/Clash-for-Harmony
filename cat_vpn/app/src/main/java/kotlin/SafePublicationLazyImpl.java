package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class SafePublicationLazyImpl implements Lazy, Serializable {
    public static final AtomicReferenceFieldUpdater valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    public volatile Object _value = UInt.Companion.INSTANCE;
    public volatile Function0 initializer;

    public SafePublicationLazyImpl(Function0 function0) {
        this.initializer = function0;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        boolean z;
        Object obj = this._value;
        UInt.Companion companion = UInt.Companion.INSTANCE;
        if (obj != companion) {
            return obj;
        }
        Function0 function0 = this.initializer;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = valueUpdater;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, companion, objInvoke)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != companion) {
                    z = false;
                    break;
                }
            }
            if (z) {
                this.initializer = null;
                return objInvoke;
            }
        }
        return this._value;
    }

    public final String toString() {
        return this._value != UInt.Companion.INSTANCE ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
