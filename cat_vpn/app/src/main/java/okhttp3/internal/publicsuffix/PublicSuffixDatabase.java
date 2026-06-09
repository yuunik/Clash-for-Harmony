package okhttp3.internal.publicsuffix;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt__StringsKt;
import okio.GzipSource;
import okio.InputStreamSource;
import okio.Okio__JvmOkioKt;
import okio.Options;
import okio.RealBufferedSource;
import okio.Timeout;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final List PREVAILING_RULE;
    public static final byte[] WILDCARD_LABEL;
    public static final PublicSuffixDatabase instance;
    public byte[] publicSuffixExceptionListBytes;
    public byte[] publicSuffixListBytes;
    public final AtomicBoolean listRead = new AtomicBoolean(false);
    public final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    static {
        new Options.Companion(5, 0);
        WILDCARD_LABEL = new byte[]{42};
        PREVAILING_RULE = Collections.singletonList("*");
        instance = new PublicSuffixDatabase();
    }

    public static List splitDomain(String str) {
        int i = 0;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new char[]{'.'});
        if (!UnsignedKt.areEqual(CollectionsKt___CollectionsKt.last(listSplit$default), "")) {
            return listSplit$default;
        }
        int size = listSplit$default.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (!(size >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("Requested element count ", size, " is less than zero.").toString());
        }
        if (size == 0) {
            return EmptyList.INSTANCE;
        }
        if (size >= listSplit$default.size()) {
            return CollectionsKt___CollectionsKt.toList(listSplit$default);
        }
        if (size == 1) {
            return Collections.singletonList(CollectionsKt___CollectionsKt.first((Collection) listSplit$default));
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i++;
            if (i == size) {
                break;
            }
        }
        return Sui.optimizeReadOnlyList(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String getEffectiveTldPlusOne(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.publicsuffix.PublicSuffixDatabase.getEffectiveTldPlusOne(java.lang.String):java.lang.String");
    }

    public final void readTheList() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        Logger logger = Okio__JvmOkioKt.logger;
        RealBufferedSource realBufferedSource = new RealBufferedSource(new GzipSource(new InputStreamSource(resourceAsStream, new Timeout())));
        try {
            long j = realBufferedSource.readInt();
            realBufferedSource.require(j);
            byte[] byteArray = realBufferedSource.bufferField.readByteArray(j);
            long j2 = realBufferedSource.readInt();
            realBufferedSource.require(j2);
            byte[] byteArray2 = realBufferedSource.bufferField.readByteArray(j2);
            UnsignedKt.closeFinally(realBufferedSource, null);
            synchronized (this) {
                this.publicSuffixListBytes = byteArray;
                this.publicSuffixExceptionListBytes = byteArray2;
            }
            this.readCompleteLatch.countDown();
        } finally {
        }
    }
}
