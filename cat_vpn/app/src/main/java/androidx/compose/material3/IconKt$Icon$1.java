package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class IconKt$Icon$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Object $contentDescription;
    public final /* synthetic */ Object $imageVector;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ long $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IconKt$Icon$1(Object obj, String str, Modifier modifier, long j, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$imageVector = obj;
        this.$contentDescription = str;
        this.$modifier = modifier;
        this.$tint = j;
        this.$$changed = i;
        this.$$default = i2;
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
    public IconKt$Icon$1(Function0 function0, long j, Alignment alignment, Function2 function2, int i, int i2) {
        super(2);
        this.$r8$classId = 2;
        this.$imageVector = function0;
        this.$tint = j;
        this.$contentDescription = alignment;
        this.$modifier = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        Object obj = this.$modifier;
        Object obj2 = this.$contentDescription;
        Object obj3 = this.$imageVector;
        switch (i2) {
            case 0:
                IconKt.m137Iconww6aTOc((ImageVector) obj3, (String) obj2, (Modifier) obj, this.$tint, composer, i3 | 1, this.$$default);
                break;
            case 1:
                IconKt.m136Iconww6aTOc((Painter) obj3, (String) obj2, (Modifier) obj, this.$tint, composer, i3 | 1, this.$$default);
                break;
            default:
                Okio.m605Popup60JtlcE((Function0) obj3, this.$tint, (Alignment) obj2, (Function2) obj, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
        }
    }
}
