package okhttp3;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes.dex */
public final class Handshake$Companion$handshake$1 extends Lambda implements Function0 {
    public final /* synthetic */ List $peerCertificatesCopy;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Handshake$Companion$handshake$1(int i, List list) {
        super(0);
        this.$r8$classId = i;
        this.$peerCertificatesCopy = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
        }
        return invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public final KClassifier invoke() {
        int i = this.$r8$classId;
        List list = this.$peerCertificatesCopy;
        switch (i) {
        }
        return ((KType) list.get(0)).getClassifier();
    }
}
