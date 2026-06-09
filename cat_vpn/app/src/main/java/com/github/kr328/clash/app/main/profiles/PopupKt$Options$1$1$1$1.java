package com.github.kr328.clash.app.main.profiles;

import com.github.kr328.clash.app.api.Profiles;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class PopupKt$Options$1$1$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ Function1 $onEdit;
    public final /* synthetic */ Profiles.Profile $profile;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PopupKt$Options$1$1$1$1(Function1 function1, Profiles.Profile profile, int i) {
        super(0);
        this.$r8$classId = i;
        this.$onEdit = function1;
        this.$profile = profile;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m524invoke();
                break;
            case 1:
                m524invoke();
                break;
            default:
                m524invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m524invoke() {
        int i = this.$r8$classId;
        Profiles.Profile profile = this.$profile;
        Function1 function1 = this.$onEdit;
        switch (i) {
            case 0:
                function1.invoke(profile);
                break;
            case 1:
                function1.invoke(profile);
                break;
            default:
                function1.invoke(profile);
                break;
        }
    }
}
