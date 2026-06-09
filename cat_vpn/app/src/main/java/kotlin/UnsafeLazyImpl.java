package kotlin;

import java.io.Serializable;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class UnsafeLazyImpl implements Lazy, Serializable {
    public Object _value = UInt.Companion.INSTANCE;
    public Function0 initializer;

    public UnsafeLazyImpl(Function0 function0) {
        this.initializer = function0;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        if (this._value == UInt.Companion.INSTANCE) {
            this._value = this.initializer.invoke();
            this.initializer = null;
        }
        return this._value;
    }

    public final String toString() {
        return this._value != UInt.Companion.INSTANCE ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
