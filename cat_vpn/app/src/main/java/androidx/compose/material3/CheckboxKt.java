package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.unit.Dp;
import com.github.kr328.clash.app.main.proxy.vm.DataViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class CheckboxKt {
    public static final float CheckboxDefaultPadding;
    public static final float CheckboxSize;
    public static final float RadiusSize;
    public static final float StrokeWidth;

    /* JADX INFO: renamed from: androidx.compose.material3.CheckboxKt$Checkbox$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ int $$default;
        public final /* synthetic */ boolean $checked;
        public final /* synthetic */ Object $colors;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ Object $interactionSource;
        public final /* synthetic */ Object $modifier;
        public final /* synthetic */ Object $onCheckedChange;
        public final /* synthetic */ int $r8$classId = 1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(TextFieldDefaults textFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, int i, int i2) {
            super(2);
            this.$onCheckedChange = textFieldDefaults;
            this.$checked = z;
            this.$enabled = z2;
            this.$modifier = interactionSource;
            this.$colors = textFieldColors;
            this.$interactionSource = shape;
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
                default:
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    break;
            }
            return unit;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(boolean z, Function1 function1, Modifier modifier, boolean z2, CheckboxColors checkboxColors, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i, int i2) {
            super(2);
            this.$checked = z;
            this.$onCheckedChange = function1;
            this.$modifier = modifier;
            this.$enabled = z2;
            this.$colors = checkboxColors;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$$changed = i;
            this.$$default = i2;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = this.$$changed;
            Object obj = this.$interactionSource;
            Object obj2 = this.$colors;
            Object obj3 = this.$modifier;
            Object obj4 = this.$onCheckedChange;
            switch (i2) {
                case 0:
                    CheckboxKt.Checkbox(this.$checked, (Function1) obj4, (Modifier) obj3, this.$enabled, (CheckboxColors) obj2, (MutableInteractionSourceImpl) obj, composer, i3 | 1, this.$$default);
                    break;
                default:
                    ((TextFieldDefaults) obj4).FilledContainerBox(this.$checked, this.$enabled, (InteractionSource) obj3, (TextFieldColors) obj2, (Shape) obj, composer, i3 | 1, this.$$default);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.CheckboxKt$CheckboxImpl$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ Object $colors;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ Object $modifier;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Function0 function0, Object obj, Object obj2, boolean z, int i, int i2) {
            super(2);
            this.$r8$classId = i2;
            this.$value = function0;
            this.$modifier = obj;
            this.$colors = obj2;
            this.$enabled = z;
            this.$$changed = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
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
        public AnonymousClass2(boolean z, ToggleableState toggleableState, Modifier modifier, CheckboxColors checkboxColors, int i) {
            super(2);
            this.$r8$classId = 0;
            this.$enabled = z;
            this.$value = toggleableState;
            this.$modifier = modifier;
            this.$colors = checkboxColors;
            this.$$changed = i;
        }

        public final void invoke(Composer composer, int i) throws Throwable {
            int i2 = this.$r8$classId;
            int i3 = this.$$changed;
            Object obj = this.$colors;
            Object obj2 = this.$modifier;
            Object obj3 = this.$value;
            switch (i2) {
                case 0:
                    CheckboxKt.CheckboxImpl(this.$enabled, (ToggleableState) obj3, (Modifier) obj2, (CheckboxColors) obj, composer, i3 | 1);
                    break;
                case 1:
                    Utf8.Header((Function0) obj3, (Function0) obj2, (DataViewModel.Group) obj, this.$enabled, composer, _UtilKt.updateChangedFlags(i3 | 1));
                    break;
                default:
                    boolean z = this.$enabled;
                    int iUpdateChangedFlags = _UtilKt.updateChangedFlags(i3 | 1);
                    Okio.CategoryItem(iUpdateChangedFlags, composer, (ImageVector) obj2, (String) obj, (Function0) obj3, z);
                    break;
            }
        }
    }

    static {
        float f = 2;
        int i = Dp.$r8$clinit;
        CheckboxDefaultPadding = f;
        CheckboxSize = 20;
        StrokeWidth = f;
        RadiusSize = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Checkbox(boolean r18, kotlin.jvm.functions.Function1 r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.material3.CheckboxColors r22, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CheckboxKt.Checkbox(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.CheckboxColors, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0313 A[LOOP:0: B:156:0x0311->B:157:0x0313, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CheckboxImpl(boolean r31, androidx.compose.ui.state.ToggleableState r32, androidx.compose.ui.Modifier r33, androidx.compose.material3.CheckboxColors r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instruction units count: 852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CheckboxKt.CheckboxImpl(boolean, androidx.compose.ui.state.ToggleableState, androidx.compose.ui.Modifier, androidx.compose.material3.CheckboxColors, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TriStateCheckbox(androidx.compose.ui.state.ToggleableState r18, kotlin.jvm.functions.Function0 r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.material3.CheckboxColors r22, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CheckboxKt.TriStateCheckbox(androidx.compose.ui.state.ToggleableState, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.CheckboxColors, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.runtime.Composer, int, int):void");
    }
}
