package com.github.kr328.clash.app.main.profiles.editor;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class BasicKt$BasicPage$4 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function1 $action;
    public final /* synthetic */ Object $attributes;
    public final /* synthetic */ Object $cancel;
    public final /* synthetic */ Object $providers;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $state;
    public final /* synthetic */ Object $updateExpr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BasicKt$BasicPage$4(Object obj, Function1 function1, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$cancel = obj;
        this.$action = function1;
        this.$state = obj2;
        this.$updateExpr = obj3;
        this.$attributes = obj4;
        this.$providers = obj5;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicKt$BasicPage$4(List list, Function2 function2, int i, Function1 function1, MutableState mutableState, Function3 function3, Function3 function32) {
        super(2);
        this.$r8$classId = 2;
        this.$providers = list;
        this.$cancel = function2;
        this.$$changed = i;
        this.$action = function1;
        this.$state = mutableState;
        this.$updateExpr = function3;
        this.$attributes = function32;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void invoke(androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.profiles.editor.BasicKt$BasicPage$4.invoke(androidx.compose.runtime.Composer, int):void");
    }
}
