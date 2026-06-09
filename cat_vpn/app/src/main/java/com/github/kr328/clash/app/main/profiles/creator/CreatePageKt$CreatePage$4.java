package com.github.kr328.clash.app.main.profiles.creator;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class CreatePageKt$CreatePage$4 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function0 $onCloseRequest;
    public final /* synthetic */ Function1 $onCreateRequest;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CreatePageKt$CreatePage$4(Function0 function0, Function1 function1, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$onCloseRequest = function0;
        this.$onCreateRequest = function1;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            case 1:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        Function1 function1 = this.$onCreateRequest;
        Function0 function0 = this.$onCloseRequest;
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                _UtilKt.CreatePage(function0, function1, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                _UtilKt.CreatePage(function0, function1, composer, (i3 & 14) | (i3 & 112));
                break;
            default:
                ResultKt.ProfileCreator(function0, function1, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
