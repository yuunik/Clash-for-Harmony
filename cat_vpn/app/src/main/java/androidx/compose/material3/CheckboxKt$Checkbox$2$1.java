package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class CheckboxKt$Checkbox$2$1 extends Lambda implements Function0 {
    public final /* synthetic */ boolean $checked;
    public final /* synthetic */ Function1 $onCheckedChange;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CheckboxKt$Checkbox$2$1(Function1 function1, boolean z, int i) {
        super(0);
        this.$r8$classId = i;
        this.$onCheckedChange = function1;
        this.$checked = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                m105invoke();
                break;
            case 1:
                m105invoke();
                break;
            case 2:
                m105invoke();
                break;
            default:
                m105invoke();
                break;
        }
        return unit;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m105invoke() {
        int i = this.$r8$classId;
        Function1 function1 = this.$onCheckedChange;
        boolean z = this.$checked;
        switch (i) {
            case 0:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 1:
                function1.invoke(Boolean.valueOf(!z));
                break;
            case 2:
                function1.invoke(Boolean.valueOf(!z));
                break;
            default:
                function1.invoke(Boolean.valueOf(!z));
                break;
        }
    }
}
