package androidx.compose.material3;

import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.state.ToggleableState;
import com.github.kr328.clash.app.main.settings.preference.ScreenKt$Screen$1$1$scope$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class IconButtonKt$IconButton$3 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ Object $colors;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ Object $interactionSource;
    public final /* synthetic */ Modifier $modifier;
    public final /* synthetic */ Object $onClick;
    public final /* synthetic */ int $r8$classId = 2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconButton$3(ToggleableState toggleableState, Function0 function0, Modifier modifier, boolean z, CheckboxColors checkboxColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i, int i2) {
        super(2);
        this.$colors = toggleableState;
        this.$onClick = function0;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$content = checkboxColors;
        this.$interactionSource = mutableInteractionSourceImpl;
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
            case 3:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconButton$3(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, Function0 function0, Function2 function2, Function2 function22, Modifier modifier, boolean z, int i, int i2) {
        super(2);
        this.$colors = screenKt$Screen$1$1$scope$1;
        this.$onClick = function0;
        this.$content = function2;
        this.$interactionSource = function22;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconButton$3(ScreenKt$Screen$1$1$scope$1 screenKt$Screen$1$1$scope$1, Function2 function2, Function2 function22, Modifier modifier, boolean z, Function2 function23, int i, int i2) {
        super(2);
        this.$onClick = screenKt$Screen$1$1$scope$1;
        this.$content = function2;
        this.$colors = function22;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$interactionSource = function23;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconButton$3(Function0 function0, Modifier modifier, boolean z, IconButtonColors iconButtonColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, Function2 function2, int i, int i2) {
        super(2);
        this.$onClick = function0;
        this.$modifier = modifier;
        this.$enabled = z;
        this.$colors = iconButtonColors;
        this.$interactionSource = mutableInteractionSourceImpl;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconButtonKt$IconButton$3(boolean z, Modifier modifier, EnterTransitionImpl enterTransitionImpl, ExitTransitionImpl exitTransitionImpl, String str, Function3 function3, int i, int i2) {
        super(2);
        this.$enabled = z;
        this.$modifier = modifier;
        this.$onClick = enterTransitionImpl;
        this.$colors = exitTransitionImpl;
        this.$interactionSource = str;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$changed;
        Object obj = this.$content;
        Object obj2 = this.$interactionSource;
        Object obj3 = this.$colors;
        Object obj4 = this.$onClick;
        switch (i2) {
            case 0:
                _UtilKt.IconButton((Function0) obj4, this.$modifier, this.$enabled, (IconButtonColors) obj3, (MutableInteractionSourceImpl) obj2, (Function2) obj, composer, i3 | 1, this.$$default);
                break;
            case 1:
                _UtilKt.AnimatedVisibility(this.$enabled, this.$modifier, (EnterTransitionImpl) obj4, (ExitTransitionImpl) obj3, (String) obj2, (Function3) obj, composer, i3 | 1, this.$$default);
                break;
            case 2:
                CheckboxKt.TriStateCheckbox((ToggleableState) obj3, (Function0) obj4, this.$modifier, this.$enabled, (CheckboxColors) obj, (MutableInteractionSourceImpl) obj2, composer, i3 | 1, this.$$default);
                break;
            case 3:
                ActualKt.Clickable((ScreenKt$Screen$1$1$scope$1) obj3, (Function0) obj4, (Function2) obj, (Function2) obj2, this.$modifier, this.$enabled, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
            default:
                ActualKt.Preference((ScreenKt$Screen$1$1$scope$1) obj4, (Function2) obj, (Function2) obj3, this.$modifier, this.$enabled, (Function2) obj2, composer, _UtilKt.updateChangedFlags(i3 | 1), this.$$default);
                break;
        }
    }
}
