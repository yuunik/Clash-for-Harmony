package kotlin;

import java.io.Serializable;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class SynchronizedLazyImpl implements Lazy, Serializable {
    public Function0 initializer;
    public volatile Object _value = UInt.Companion.INSTANCE;
    public final Object lock = this;

    public SynchronizedLazyImpl(Function0 function0) {
        this.initializer = function0;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object objInvoke;
        Object obj = this._value;
        UInt.Companion companion = UInt.Companion.INSTANCE;
        if (obj != companion) {
            return obj;
        }
        synchronized (this.lock) {
            objInvoke = this._value;
            if (objInvoke == companion) {
                objInvoke = this.initializer.invoke();
                this._value = objInvoke;
                this.initializer = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return this._value != UInt.Companion.INSTANCE ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
