package kotlinx.coroutines.internal;

import java.util.List;
import kotlin.io.LinesSequence;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineExceptionHandlerImplKt {
    public static final List platformExceptionHandlers;

    static {
        Sequence linesSequence = new LinesSequence(4, KVariance$EnumUnboxingLocalUtility.m());
        if (!(linesSequence instanceof ConstrainedOnceSequence)) {
            linesSequence = new ConstrainedOnceSequence(linesSequence);
        }
        platformExceptionHandlers = SequencesKt.toList(linesSequence);
    }
}
