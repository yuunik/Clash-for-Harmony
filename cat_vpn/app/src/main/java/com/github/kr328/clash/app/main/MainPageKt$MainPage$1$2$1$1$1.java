package com.github.kr328.clash.app.main;

import androidx.compose.runtime.MutableState;
import com.github.kr328.clash.app.pref.Property;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class MainPageKt$MainPage$1$2$1$1$1 extends Lambda implements Function0 {
    public final /* synthetic */ MutableState $current$delegate;
    public final /* synthetic */ Destination $destination;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MainPageKt$MainPage$1$2$1$1$1(Destination destination, MutableState mutableState, int i) {
        super(0);
        this.$r8$classId = i;
        this.$destination = destination;
        this.$current$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit unit = Unit.INSTANCE;
        MutableState mutableState = this.$current$delegate;
        Destination destination = this.$destination;
        int i = this.$r8$classId;
        switch (i) {
            case 0:
                switch (i) {
                    case 0:
                        Property.EnumProperty enumProperty = MainPageKt.PropDestination;
                        mutableState.setValue(destination);
                        break;
                    default:
                        Property.EnumProperty enumProperty2 = MainPageKt.PropDestination;
                        mutableState.setValue(destination);
                        break;
                }
                break;
            default:
                switch (i) {
                    case 0:
                        Property.EnumProperty enumProperty3 = MainPageKt.PropDestination;
                        mutableState.setValue(destination);
                        break;
                    default:
                        Property.EnumProperty enumProperty4 = MainPageKt.PropDestination;
                        mutableState.setValue(destination);
                        break;
                }
                break;
        }
        return unit;
    }
}
