package com.github.kr328.clash.misc;

import java.io.Serializable;
import java.security.cert.Certificate;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class BugReportKt$encryptPassword$1 extends Lambda implements Function1 {
    public final /* synthetic */ Serializable $certificate;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BugReportKt$encryptPassword$1(Serializable serializable, int i) {
        super(1);
        this.$r8$classId = i;
        this.$certificate = serializable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Logger$log$builder$1) obj);
                break;
            default:
                invoke((Logger$log$builder$1) obj);
                break;
        }
        return unit;
    }

    public final void invoke(Logger$log$builder$1 logger$log$builder$1) {
        int i = this.$r8$classId;
        Object obj = this.$certificate;
        switch (i) {
            case 0:
                logger$log$builder$1.value((Certificate) obj, "certificate");
                break;
            default:
                logger$log$builder$1.value(FilesKt__UtilsKt.toList((String[]) obj), "command");
                break;
        }
    }
}
