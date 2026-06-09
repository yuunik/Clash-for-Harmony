package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.VisualTransformation;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class ButtonKt$Button$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Object $border;
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ Function $content;
    public final /* synthetic */ Object $contentPadding;
    public final /* synthetic */ Object $elevation;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ Object $onClick;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $shape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonKt$Button$3(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, String str, Function1 function1, Function2 function2, Function2 function22, Modifier modifier, boolean z, Function1 function12, VisualTransformation visualTransformation, Function2 function23, int i, int i2) {
        super(2);
        this.$r8$classId = 3;
        this.$onClick = screenKt$Screen$1$1$scope$1;
        this.$shape = str;
        this.$colors = function1;
        this.$elevation = function2;
        this.$border = function22;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$contentPadding = function12;
        this.$interactionSource = visualTransformation;
        this.$content = function23;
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
            case 2:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ButtonKt$Button$3(Function0 function0, Modifier modifier, boolean z, Shape shape, ButtonColors buttonColors, ButtonElevation buttonElevation, BorderStroke borderStroke, PaddingValuesImpl paddingValuesImpl, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function3 function3, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$onClick = function0;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$shape = shape;
        this.$colors = buttonColors;
        this.$elevation = buttonElevation;
        this.$border = borderStroke;
        this.$contentPadding = paddingValuesImpl;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        Function function = this.$content;
        Object obj = this.$interactionSource;
        Object obj2 = this.$contentPadding;
        Object obj3 = this.$border;
        Object obj4 = this.$elevation;
        Object obj5 = this.$colors;
        Object obj6 = this.$shape;
        Object obj7 = this.$onClick;
        switch (i2) {
            case 0:
                ActualKt.Button((Function0) obj7, this.$modifier, this.$enabled, (Shape) obj6, (ButtonColors) obj5, (ButtonElevation) obj4, (BorderStroke) obj3, (PaddingValuesImpl) obj2, (MutableInteractionSourceImpl) obj, (Function3) function, composer, i3 | 1, this.$$default);
                break;
            case 1:
                ActualKt.OutlinedButton((Function0) obj7, this.$modifier, this.$enabled, (Shape) obj6, (ButtonColors) obj5, (ButtonElevation) obj4, (BorderStroke) obj3, (PaddingValuesImpl) obj2, (MutableInteractionSourceImpl) obj, (Function3) function, composer, i3 | 1, this.$$default);
                break;
            case 2:
                ActualKt.TextButton((Function0) obj7, this.$modifier, this.$enabled, (Shape) obj6, (ButtonColors) obj5, (ButtonElevation) obj4, (BorderStroke) obj3, (PaddingValuesImpl) obj2, (MutableInteractionSourceImpl) obj, (Function3) function, composer, i3 | 1, this.$$default);
                break;
            default:
                ActualKt.TextField((ScreenKt$Screen$1$1$scope$1) obj7, (String) obj6, (Function1) obj5, (Function2) obj4, (Function2) obj3, this.$modifier, this.$enabled, (Function1) obj2, (VisualTransformation) obj, (Function2) function, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
        }
    }
}
