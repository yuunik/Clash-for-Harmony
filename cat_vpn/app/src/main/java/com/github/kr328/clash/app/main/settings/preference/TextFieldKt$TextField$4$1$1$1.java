package com.github.kr328.clash.app.main.settings.preference;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldKt$TextField$4$1$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Function1 $setValue;
    public final /* synthetic */ Object $showDialog$delegate;
    public final /* synthetic */ MutableState $text$delegate;
    public final /* synthetic */ Function1 $validator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldKt$TextField$4$1$1$1(MutableState mutableState, MutableState mutableState2, Function1 function1, Function1 function12) {
        super(0);
        this.$validator = function1;
        this.$setValue = function12;
        this.$text$delegate = mutableState;
        this.$showDialog$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m539invoke();
                break;
            default:
                m539invoke();
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldKt$TextField$4$1$1$1(Function1 function1, UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1 uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1, Function1 function12, MutableState mutableState) {
        super(0);
        this.$validator = function1;
        this.$showDialog$delegate = uniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1;
        this.$setValue = function12;
        this.$text$delegate = mutableState;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m539invoke() {
        int i = this.$r8$classId;
        Function1 function1 = this.$setValue;
        Object obj = this.$showDialog$delegate;
        Function1 function12 = this.$validator;
        MutableState mutableState = this.$text$delegate;
        switch (i) {
            case 0:
                if (((Boolean) function12.invoke((String) mutableState.getValue())).booleanValue()) {
                    function1.invoke((String) mutableState.getValue());
                }
                ((MutableState) obj).setValue(Boolean.FALSE);
                break;
            default:
                if (((Boolean) function12.invoke((String) mutableState.getValue())).booleanValue()) {
                    ((UniqueListKt$UniqueList$3$3$1$1$3$1$1$scope$1) obj).commit(function1.invoke((String) mutableState.getValue()));
                }
                break;
        }
    }
}
