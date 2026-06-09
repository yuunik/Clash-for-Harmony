package androidx.compose.material3;

import androidx.compose.foundation.BorderKt$border$2;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.SaversKt$ColorSaver$2;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Okio;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDefaults {
    public static final float FocusedBorderThickness;
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();
    public static final float MinHeight;
    public static final float MinWidth;
    public static final float UnfocusedBorderThickness;

    static {
        int i = Dp.$r8$clinit;
        MinHeight = 56;
        MinWidth = 280;
        UnfocusedBorderThickness = 1;
        FocusedBorderThickness = 2;
    }

    public static Shape getFilledShape(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(611926497);
        Shape shape = ShapesKt.toShape(Sui.ContainerShape, composerImpl);
        composerImpl.end(false);
        return shape;
    }

    /* JADX INFO: renamed from: outlinedTextFieldColors-l59Burw, reason: not valid java name */
    public static TextFieldColors m154outlinedTextFieldColorsl59Burw(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-1654658683);
        long color = ColorSchemeKt.toColor(ActualKt.InputColor, composerImpl);
        int i = ActualKt.DisabledInputColor;
        long color2 = ColorSchemeKt.toColor(i, composerImpl);
        long jColor = Matrix.Color(Color.m257getRedimpl(color2), Color.m256getGreenimpl(color2), Color.m254getBlueimpl(color2), 0.38f, Color.m255getColorSpaceimpl(color2));
        long j = Color.Transparent;
        long color3 = ColorSchemeKt.toColor(20, composerImpl);
        long color4 = ColorSchemeKt.toColor(ActualKt.ErrorFocusCaretColor, composerImpl);
        TextSelectionColors textSelectionColors = (TextSelectionColors) composerImpl.consume(TextSelectionColorsKt.LocalTextSelectionColors);
        long color5 = ColorSchemeKt.toColor(ActualKt.FocusOutlineColor, composerImpl);
        long color6 = ColorSchemeKt.toColor(ActualKt.OutlineColor, composerImpl);
        long color7 = ColorSchemeKt.toColor(ActualKt.DisabledOutlineColor, composerImpl);
        long jColor2 = Matrix.Color(Color.m257getRedimpl(color7), Color.m256getGreenimpl(color7), Color.m254getBlueimpl(color7), 0.12f, Color.m255getColorSpaceimpl(color7));
        long color8 = ColorSchemeKt.toColor(ActualKt.ErrorOutlineColor, composerImpl);
        long color9 = ColorSchemeKt.toColor(ActualKt.FocusLeadingIconColor, composerImpl);
        long color10 = ColorSchemeKt.toColor(ActualKt.LeadingIconColor, composerImpl);
        long color11 = ColorSchemeKt.toColor(ActualKt.DisabledLeadingIconColor, composerImpl);
        long jColor3 = Matrix.Color(Color.m257getRedimpl(color11), Color.m256getGreenimpl(color11), Color.m254getBlueimpl(color11), 0.38f, Color.m255getColorSpaceimpl(color11));
        long color12 = ColorSchemeKt.toColor(ActualKt.ErrorLeadingIconColor, composerImpl);
        long color13 = ColorSchemeKt.toColor(ActualKt.FocusTrailingIconColor, composerImpl);
        long color14 = ColorSchemeKt.toColor(ActualKt.TrailingIconColor, composerImpl);
        long color15 = ColorSchemeKt.toColor(ActualKt.DisabledTrailingIconColor, composerImpl);
        long jColor4 = Matrix.Color(Color.m257getRedimpl(color15), Color.m256getGreenimpl(color15), Color.m254getBlueimpl(color15), 0.38f, Color.m255getColorSpaceimpl(color15));
        long color16 = ColorSchemeKt.toColor(ActualKt.ErrorTrailingIconColor, composerImpl);
        long color17 = ColorSchemeKt.toColor(ActualKt.FocusLabelColor, composerImpl);
        long color18 = ColorSchemeKt.toColor(ActualKt.LabelColor, composerImpl);
        long color19 = ColorSchemeKt.toColor(ActualKt.DisabledLabelColor, composerImpl);
        long jColor5 = Matrix.Color(Color.m257getRedimpl(color19), Color.m256getGreenimpl(color19), Color.m254getBlueimpl(color19), 0.38f, Color.m255getColorSpaceimpl(color19));
        long color20 = ColorSchemeKt.toColor(ActualKt.ErrorLabelColor, composerImpl);
        long color21 = ColorSchemeKt.toColor(ActualKt.InputPlaceholderColor, composerImpl);
        long color22 = ColorSchemeKt.toColor(i, composerImpl);
        long jColor6 = Matrix.Color(Color.m257getRedimpl(color22), Color.m256getGreenimpl(color22), Color.m254getBlueimpl(color22), 0.38f, Color.m255getColorSpaceimpl(color22));
        long color23 = ColorSchemeKt.toColor(ActualKt.FocusSupportingColor, composerImpl);
        long color24 = ColorSchemeKt.toColor(ActualKt.SupportingColor, composerImpl);
        long color25 = ColorSchemeKt.toColor(ActualKt.DisabledSupportingColor, composerImpl);
        TextFieldColors textFieldColors = new TextFieldColors(color, jColor, j, color3, color4, textSelectionColors, color5, color6, color8, jColor2, color9, color10, jColor3, color12, color13, color14, jColor4, color16, color17, color18, jColor5, color20, color21, jColor6, color23, color24, Matrix.Color(Color.m257getRedimpl(color25), Color.m256getGreenimpl(color25), Color.m254getBlueimpl(color25), 0.38f, Color.m255getColorSpaceimpl(color25)), ColorSchemeKt.toColor(ActualKt.ErrorSupportingColor, composerImpl));
        composerImpl.end(false);
        return textFieldColors;
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3_release$default, reason: not valid java name */
    public static PaddingValuesImpl m155supportingTextPaddinga9UjIt4$material3_release$default() {
        float f = TextFieldImplKt.TextFieldPadding;
        return new PaddingValuesImpl(f, TextFieldImplKt.SupportingTopPadding, f, 0);
    }

    /* JADX INFO: renamed from: textFieldColors-l59Burw, reason: not valid java name */
    public static TextFieldColors m156textFieldColorsl59Burw(Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startReplaceableGroup(-128842621);
        long color = ColorSchemeKt.toColor(Sui.InputColor, composerImpl);
        int i = Sui.DisabledInputColor;
        long color2 = ColorSchemeKt.toColor(i, composerImpl);
        long jColor = Matrix.Color(Color.m257getRedimpl(color2), Color.m256getGreenimpl(color2), Color.m254getBlueimpl(color2), 0.38f, Color.m255getColorSpaceimpl(color2));
        long color3 = ColorSchemeKt.toColor(Sui.ContainerColor, composerImpl);
        long color4 = ColorSchemeKt.toColor(Sui.CaretColor, composerImpl);
        long color5 = ColorSchemeKt.toColor(Sui.ErrorFocusCaretColor, composerImpl);
        TextSelectionColors textSelectionColors = (TextSelectionColors) composerImpl.consume(TextSelectionColorsKt.LocalTextSelectionColors);
        long color6 = ColorSchemeKt.toColor(Sui.FocusActiveIndicatorColor, composerImpl);
        long color7 = ColorSchemeKt.toColor(15, composerImpl);
        long color8 = ColorSchemeKt.toColor(Sui.DisabledActiveIndicatorColor, composerImpl);
        long jColor2 = Matrix.Color(Color.m257getRedimpl(color8), Color.m256getGreenimpl(color8), Color.m254getBlueimpl(color8), 0.38f, Color.m255getColorSpaceimpl(color8));
        long color9 = ColorSchemeKt.toColor(Sui.ErrorActiveIndicatorColor, composerImpl);
        long color10 = ColorSchemeKt.toColor(Sui.FocusLeadingIconColor, composerImpl);
        long color11 = ColorSchemeKt.toColor(Sui.LeadingIconColor, composerImpl);
        long color12 = ColorSchemeKt.toColor(Sui.DisabledLeadingIconColor, composerImpl);
        long jColor3 = Matrix.Color(Color.m257getRedimpl(color12), Color.m256getGreenimpl(color12), Color.m254getBlueimpl(color12), 0.38f, Color.m255getColorSpaceimpl(color12));
        long color13 = ColorSchemeKt.toColor(Sui.ErrorLeadingIconColor, composerImpl);
        long color14 = ColorSchemeKt.toColor(Sui.FocusTrailingIconColor, composerImpl);
        long color15 = ColorSchemeKt.toColor(Sui.TrailingIconColor, composerImpl);
        long color16 = ColorSchemeKt.toColor(Sui.DisabledTrailingIconColor, composerImpl);
        long jColor4 = Matrix.Color(Color.m257getRedimpl(color16), Color.m256getGreenimpl(color16), Color.m254getBlueimpl(color16), 0.38f, Color.m255getColorSpaceimpl(color16));
        long color17 = ColorSchemeKt.toColor(Sui.ErrorTrailingIconColor, composerImpl);
        long color18 = ColorSchemeKt.toColor(Sui.FocusLabelColor, composerImpl);
        long color19 = ColorSchemeKt.toColor(Sui.LabelColor, composerImpl);
        long color20 = ColorSchemeKt.toColor(Sui.DisabledLabelColor, composerImpl);
        long jColor5 = Matrix.Color(Color.m257getRedimpl(color20), Color.m256getGreenimpl(color20), Color.m254getBlueimpl(color20), 0.38f, Color.m255getColorSpaceimpl(color20));
        long color21 = ColorSchemeKt.toColor(Sui.ErrorLabelColor, composerImpl);
        long color22 = ColorSchemeKt.toColor(Sui.InputPlaceholderColor, composerImpl);
        long color23 = ColorSchemeKt.toColor(i, composerImpl);
        long jColor6 = Matrix.Color(Color.m257getRedimpl(color23), Color.m256getGreenimpl(color23), Color.m254getBlueimpl(color23), 0.38f, Color.m255getColorSpaceimpl(color23));
        long color24 = ColorSchemeKt.toColor(Sui.FocusSupportingColor, composerImpl);
        long color25 = ColorSchemeKt.toColor(Sui.SupportingColor, composerImpl);
        long color26 = ColorSchemeKt.toColor(Sui.DisabledSupportingColor, composerImpl);
        TextFieldColors textFieldColors = new TextFieldColors(color, jColor, color3, color4, color5, textSelectionColors, color6, color7, color9, jColor2, color10, color11, jColor3, color13, color14, color15, jColor4, color17, color18, color19, jColor5, color21, color22, jColor6, color24, color25, Matrix.Color(Color.m257getRedimpl(color26), Color.m256getGreenimpl(color26), Color.m254getBlueimpl(color26), 0.38f, Color.m255getColorSpaceimpl(color26)), ColorSchemeKt.toColor(Sui.ErrorSupportingColor, composerImpl));
        composerImpl.end(false);
        return textFieldColors;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FilledContainerBox(final boolean r18, final boolean r19, final androidx.compose.foundation.interaction.InteractionSource r20, final androidx.compose.material3.TextFieldColors r21, androidx.compose.ui.graphics.Shape r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.FilledContainerBox(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: OutlinedBorderContainerBox-nbWgWpA, reason: not valid java name */
    public final void m157OutlinedBorderContainerBoxnbWgWpA(final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Shape shape2;
        float f3;
        float f4;
        float f5;
        final Shape shape3;
        final float f6;
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-1998946250);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerImpl.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerImpl.changed(z2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerImpl.changed(interactionSource) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerImpl.changed(textFieldColors) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                int i4 = composerImpl.changed(shape2) ? 16384 : 8192;
                i3 |= i4;
            } else {
                shape2 = shape;
            }
            i3 |= i4;
        } else {
            shape2 = shape;
        }
        if ((i & 458752) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                int i5 = composerImpl.changed(f3) ? 131072 : 65536;
                i3 |= i5;
            } else {
                f3 = f;
            }
            i3 |= i5;
        } else {
            f3 = f;
        }
        if ((3670016 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                int i6 = composerImpl.changed(f4) ? 1048576 : 524288;
                i3 |= i6;
            } else {
                f4 = f2;
            }
            i3 |= i6;
        } else {
            f4 = f2;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((29360128 & i) == 0) {
            i3 |= composerImpl.changed(this) ? 8388608 : 4194304;
        }
        if ((23967451 & i3) == 4793490 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
            shape3 = shape2;
            f6 = f3;
            f5 = f4;
        } else {
            composerImpl.startDefaults();
            if ((i & 1) == 0 || composerImpl.getDefaultsInvalid()) {
                if ((i2 & 16) != 0) {
                    shape2 = ShapesKt.toShape(ActualKt.ContainerShape, composerImpl);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                    f3 = FocusedBorderThickness;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                    f4 = UnfocusedBorderThickness;
                }
            } else {
                composerImpl.skipToGroupEnd();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    i3 &= -3670017;
                }
            }
            Shape shape4 = shape2;
            float f7 = f3;
            f5 = f4;
            composerImpl.endDefaults();
            int i7 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
            int i8 = i3 >> 3;
            BorderStroke borderStroke = (BorderStroke) _UtilKt.m653access$animateBorderStrokeAsStateNuRrP5Q(z, z2, interactionSource, textFieldColors, f7, f5, composerImpl, (57344 & i8) | i7 | (i8 & 458752)).getValue();
            Modifier modifierComposed = _UtilKt.composed(Modifier.Companion.$$INSTANCE, SaversKt$ColorSaver$2.INSTANCE$3, new BorderKt$border$2(borderStroke.width, shape4, borderStroke.brush));
            composerImpl.startReplaceableGroup(954653884);
            MutableState mutableStateRememberUpdatedState = _UtilKt.rememberUpdatedState(new Color(textFieldColors.containerColor), composerImpl);
            composerImpl.end(false);
            BoxKt.Box(Okio.m608backgroundbw27NRU(modifierComposed, ((Color) mutableStateRememberUpdatedState.getValue()).value, shape4), composerImpl, 0);
            shape3 = shape4;
            f6 = f7;
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        final float f8 = f5;
        recomposeScopeImplEndRestartGroup.block = new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$OutlinedBorderContainerBox$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                this.$tmp0_rcvr.m157OutlinedBorderContainerBoxnbWgWpA(z, z2, interactionSource, textFieldColors, shape3, f6, f8, (Composer) obj, i | 1, i2);
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.material3.TextFieldDefaults$OutlinedTextFieldDecorationBox$1, kotlin.jvm.internal.Lambda] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OutlinedTextFieldDecorationBox(java.lang.String r39, kotlin.jvm.functions.Function2 r40, final boolean r41, boolean r42, androidx.compose.ui.text.input.VisualTransformation r43, final androidx.compose.foundation.interaction.InteractionSource r44, boolean r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function2 r48, kotlin.jvm.functions.Function2 r49, kotlin.jvm.functions.Function2 r50, androidx.compose.material3.TextFieldColors r51, androidx.compose.foundation.layout.PaddingValuesImpl r52, kotlin.jvm.functions.Function2 r53, androidx.compose.runtime.Composer r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instruction units count: 877
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.OutlinedTextFieldDecorationBox(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValuesImpl, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void TextFieldDecorationBox(final java.lang.String r39, final kotlin.jvm.functions.Function2 r40, final boolean r41, final boolean r42, final androidx.compose.ui.text.input.VisualTransformation r43, final androidx.compose.foundation.interaction.InteractionSource r44, boolean r45, kotlin.jvm.functions.Function2 r46, kotlin.jvm.functions.Function2 r47, kotlin.jvm.functions.Function2 r48, kotlin.jvm.functions.Function2 r49, kotlin.jvm.functions.Function2 r50, androidx.compose.ui.graphics.Shape r51, androidx.compose.material3.TextFieldColors r52, androidx.compose.foundation.layout.PaddingValuesImpl r53, kotlin.jvm.functions.Function2 r54, androidx.compose.runtime.Composer r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instruction units count: 978
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.TextFieldDecorationBox(java.lang.String, kotlin.jvm.functions.Function2, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValuesImpl, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int, int):void");
    }
}
