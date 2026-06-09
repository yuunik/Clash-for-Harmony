package com.github.kr328.clash.app.main.profiles;

import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.misc.Logger$log$builder$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModel$update$1 extends Lambda implements Function1 {
    public final /* synthetic */ Profiles.Profile $profile;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewModel$update$1(Profiles.Profile profile, int i) {
        super(1);
        this.$r8$classId = i;
        this.$profile = profile;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                invoke((Logger$log$builder$1) obj);
                break;
            case 1:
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
        Profiles.Profile profile = this.$profile;
        switch (i) {
            case 0:
                logger$log$builder$1.value(profile.id, "id");
                break;
            case 1:
                logger$log$builder$1.value(profile.id, "id");
                break;
            default:
                logger$log$builder$1.value(profile.id, "id");
                break;
        }
    }
}
