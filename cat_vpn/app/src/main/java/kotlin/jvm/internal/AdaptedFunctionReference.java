package kotlin.jvm.internal;

import android.util.Log;
import java.io.Serializable;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.CallableReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class AdaptedFunctionReference implements FunctionBase, Serializable {
    public final String name;
    public final String signature;
    public final Object receiver = CallableReference.NoReceiver.INSTANCE;
    public final Class owner = Log.class;
    public final boolean isTopLevel = false;
    public final int arity = 3;
    public final int flags = 4;

    public AdaptedFunctionReference(String str, String str2) {
        this.name = str;
        this.signature = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.isTopLevel == adaptedFunctionReference.isTopLevel && this.arity == adaptedFunctionReference.arity && this.flags == adaptedFunctionReference.flags && UnsignedKt.areEqual(this.receiver, adaptedFunctionReference.receiver) && UnsignedKt.areEqual(this.owner, adaptedFunctionReference.owner) && this.name.equals(adaptedFunctionReference.name) && this.signature.equals(adaptedFunctionReference.signature);
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
        return this.arity;
    }

    public final int hashCode() {
        Object obj = this.receiver;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.owner;
        return ((((((this.signature.hashCode() + ((this.name.hashCode() + ((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31)) * 31)) * 31) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public final String toString() {
        Reflection.factory.getClass();
        return ReflectionFactory.renderLambdaToString(this);
    }
}
