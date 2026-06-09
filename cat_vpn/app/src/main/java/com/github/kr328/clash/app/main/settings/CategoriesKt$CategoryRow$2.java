package com.github.kr328.clash.app.main.settings;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class CategoriesKt$CategoryRow$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ boolean $border;
    public final /* synthetic */ Object $content;
    public final /* synthetic */ boolean $focused;
    public final /* synthetic */ Object $modifier;
    public final /* synthetic */ Object $onClick;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesKt$CategoryRow$2(Function0 function0, boolean z, boolean z2, Modifier modifier, Function3 function3, int i, int i2) {
        super(2);
        this.$r8$classId = 0;
        this.$onClick = function0;
        this.$focused = z;
        this.$border = z2;
        this.$modifier = modifier;
        this.$content = function3;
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
    public /* synthetic */ CategoriesKt$CategoryRow$2(boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, int i, int i2, int i3) {
        super(2);
        this.$r8$classId = i3;
        this.$focused = z;
        this.$border = z2;
        this.$onClick = interactionSource;
        this.$modifier = textFieldColors;
        this.$content = shape;
        this.$$changed = i;
        this.$$default = i2;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = this.$$default;
        int i4 = this.$$changed;
        Object obj = this.$content;
        Object obj2 = this.$modifier;
        Object obj3 = this.$onClick;
        switch (i2) {
            case 0:
                Okio.CategoryRow((Function0) obj3, this.$focused, this.$border, (Modifier) obj2, (Function3) obj, composer, _UtilKt.updateChangedFlags(i4 | 1), this.$$default);
                break;
            case 1:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                TextFieldDefaults.INSTANCE.m157OutlinedBorderContainerBoxnbWgWpA(this.$focused, this.$border, (MutableInteractionSourceImpl) obj3, (TextFieldColors) obj2, (Shape) obj, 0.0f, 0.0f, composer, ((i4 >> 9) & 14) | 12582912 | (i3 & 112) | ((i3 >> 15) & 896) | ((i3 >> 18) & 7168) | (57344 & (i3 >> 12)), 96);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                TextFieldDefaults.INSTANCE.FilledContainerBox(this.$focused, this.$border, (InteractionSource) obj3, (TextFieldColors) obj2, (Shape) obj, composer, ((i4 >> 9) & 896) | ((i4 >> 6) & 14) | 196608 | ((i4 >> 15) & 112) | (i3 & 7168) | (57344 & (i3 << 6)), 0);
                break;
        }
    }
}
