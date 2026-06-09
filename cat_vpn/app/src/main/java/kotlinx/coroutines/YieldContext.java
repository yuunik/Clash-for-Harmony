package kotlinx.coroutines;

import kotlin.UInt;
import kotlin.coroutines.AbstractCoroutineContextElement;

/* JADX INFO: loaded from: classes.dex */
public final class YieldContext extends AbstractCoroutineContextElement {
    public static final UInt.Companion Key = new UInt.Companion();

    public YieldContext() {
        super(Key);
    }
}
