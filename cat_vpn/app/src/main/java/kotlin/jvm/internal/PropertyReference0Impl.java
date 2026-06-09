package kotlin.jvm.internal;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.KCallable;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class PropertyReference0Impl extends PropertyReference implements Function0 {
    public PropertyReference0Impl(Object obj) {
        super(obj, _UtilKt.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((LockFreeLinkedListNode.AnonymousClass1) this).receiver.getClass().getSimpleName();
    }
}
