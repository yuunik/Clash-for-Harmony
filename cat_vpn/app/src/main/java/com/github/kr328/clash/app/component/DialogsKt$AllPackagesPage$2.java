package com.github.kr328.clash.app.component;

import androidx.compose.runtime.Composer;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class DialogsKt$AllPackagesPage$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function1 $addPackage;
    public final /* synthetic */ Function0 $onSearchRequest;
    public final /* synthetic */ Set $packages;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Function1 $removePackage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DialogsKt$AllPackagesPage$2(Function0 function0, Set set, Function1 function1, Function1 function12, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$onSearchRequest = function0;
        this.$packages = set;
        this.$addPackage = function1;
        this.$removePackage = function12;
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
        int i3 = this.$$changed;
        switch (i2) {
            case 0:
                DialogsKt.access$AllPackagesPage(this.$onSearchRequest, this.$packages, this.$addPackage, this.$removePackage, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            case 1:
                DialogsKt.AccessControlPackagesDialog(this.$onSearchRequest, this.$packages, this.$addPackage, this.$removePackage, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
            default:
                DialogsKt.access$FilteredPackagesPage(this.$onSearchRequest, this.$packages, this.$addPackage, this.$removePackage, composer, _UtilKt.updateChangedFlags(i3 | 1));
                break;
        }
    }
}
