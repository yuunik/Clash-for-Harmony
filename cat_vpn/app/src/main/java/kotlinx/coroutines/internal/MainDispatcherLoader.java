package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import kotlin.io.LinesSequence;
import kotlin.reflect.KVariance$EnumUnboxingLocalUtility;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract class MainDispatcherLoader {
    public static final MainCoroutineDispatcher dispatcher;

    static {
        String property;
        Object next;
        int i = SystemPropsKt__SystemPropsKt.AVAILABLE_PROCESSORS;
        MainCoroutineDispatcher mainCoroutineDispatcherCreateDispatcher = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        Sequence linesSequence = new LinesSequence(4, KVariance$EnumUnboxingLocalUtility.m$1());
        if (!(linesSequence instanceof ConstrainedOnceSequence)) {
            linesSequence = new ConstrainedOnceSequence(linesSequence);
        }
        List list = SequencesKt.toList(linesSequence);
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int loadPriority = ((MainDispatcherFactory) next).getLoadPriority();
                do {
                    Object next2 = it.next();
                    int loadPriority2 = ((MainDispatcherFactory) next2).getLoadPriority();
                    if (loadPriority < loadPriority2) {
                        next = next2;
                        loadPriority = loadPriority2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
        if (mainDispatcherFactory == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        try {
            mainCoroutineDispatcherCreateDispatcher = mainDispatcherFactory.createDispatcher(list);
        } catch (Throwable unused2) {
            mainDispatcherFactory.hintOnError();
        }
        if (mainCoroutineDispatcherCreateDispatcher != null) {
            dispatcher = mainCoroutineDispatcherCreateDispatcher;
            return;
        }
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }
}
