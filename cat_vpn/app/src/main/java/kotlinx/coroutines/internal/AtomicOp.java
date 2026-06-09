package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.UnsignedKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class AtomicOp extends OpDescriptor {
    public static final AtomicReferenceFieldUpdater _consensus$FU = AtomicReferenceFieldUpdater.newUpdater(AtomicOp.class, Object.class, "_consensus");
    private volatile Object _consensus = UnsignedKt.NO_DECISION;

    public abstract void complete(Object obj, Object obj2);

    @Override // kotlinx.coroutines.internal.OpDescriptor
    public final Object perform(Object obj) {
        boolean z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _consensus$FU;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        Symbol symbol = UnsignedKt.NO_DECISION;
        if (obj2 == symbol) {
            Symbol symbolPrepare = prepare(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == symbol) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, symbol, symbolPrepare)) {
                        z = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != symbol) {
                        z = false;
                        break;
                    }
                }
                obj2 = z ? symbolPrepare : atomicReferenceFieldUpdater.get(this);
            }
        }
        complete(obj, obj2);
        return obj2;
    }

    public abstract Symbol prepare(Object obj);
}
