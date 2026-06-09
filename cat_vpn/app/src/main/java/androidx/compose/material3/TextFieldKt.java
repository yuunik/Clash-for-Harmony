package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.github.kr328.clash.app.main.settings.CategoriesKt$CategoryRow$2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldKt {
    public static final float FirstBaselineOffset;
    public static final float TextFieldBottomPadding;
    public static final float TextFieldTopPadding;

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldKt$TextField$2, reason: invalid class name */
    public final class AnonymousClass2 extends Lambda implements Function2 {
        public final /* synthetic */ int $$dirty;
        public final /* synthetic */ int $$dirty1;
        public final /* synthetic */ TextFieldColors $colors;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
        public final /* synthetic */ boolean $isError;
        public final /* synthetic */ KeyboardActions $keyboardActions;
        public final /* synthetic */ KeyboardOptions $keyboardOptions;
        public final /* synthetic */ Function2 $label;
        public final /* synthetic */ Function2 $leadingIcon;
        public final /* synthetic */ int $maxLines;
        public final /* synthetic */ TextStyle $mergedTextStyle;
        public final /* synthetic */ Modifier $modifier;
        public final /* synthetic */ Function1 $onValueChange;
        public final /* synthetic */ Function2 $placeholder;
        public final /* synthetic */ int $r8$classId = 0;
        public final /* synthetic */ boolean $readOnly;
        public final /* synthetic */ Shape $shape;
        public final /* synthetic */ boolean $singleLine;
        public final /* synthetic */ Function2 $supportingText;
        public final /* synthetic */ Function2 $trailingIcon;
        public final /* synthetic */ String $value;
        public final /* synthetic */ VisualTransformation $visualTransformation;

        /* JADX INFO: renamed from: androidx.compose.material3.TextFieldKt$TextField$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends Lambda implements Function3 {
            public final /* synthetic */ int $$dirty;
            public final /* synthetic */ int $$dirty1;
            public final /* synthetic */ TextFieldColors $colors;
            public final /* synthetic */ boolean $enabled;
            public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
            public final /* synthetic */ boolean $isError;
            public final /* synthetic */ Function2 $label;
            public final /* synthetic */ Function2 $leadingIcon;
            public final /* synthetic */ Function2 $placeholder;
            public final /* synthetic */ int $r8$classId = 1;
            public final /* synthetic */ Shape $shape;
            public final /* synthetic */ boolean $singleLine;
            public final /* synthetic */ Function2 $supportingText;
            public final /* synthetic */ Function2 $trailingIcon;
            public final /* synthetic */ String $value;
            public final /* synthetic */ VisualTransformation $visualTransformation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, boolean z, boolean z2, VisualTransformation visualTransformation, MutableInteractionSourceImpl mutableInteractionSourceImpl, boolean z3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, TextFieldColors textFieldColors, int i, int i2, Shape shape) {
                super(3);
                this.$value = str;
                this.$enabled = z;
                this.$singleLine = z2;
                this.$visualTransformation = visualTransformation;
                this.$interactionSource = mutableInteractionSourceImpl;
                this.$isError = z3;
                this.$label = function2;
                this.$placeholder = function22;
                this.$leadingIcon = function23;
                this.$trailingIcon = function24;
                this.$supportingText = function25;
                this.$colors = textFieldColors;
                this.$$dirty = i;
                this.$$dirty1 = i2;
                this.$shape = shape;
            }

            @Override // kotlin.jvm.functions.Function3
            public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                Unit unit = Unit.INSTANCE;
                switch (this.$r8$classId) {
                    case 0:
                        invoke((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        break;
                    default:
                        invoke((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        break;
                }
                return unit;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(String str, boolean z, boolean z2, VisualTransformation visualTransformation, MutableInteractionSourceImpl mutableInteractionSourceImpl, boolean z3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Shape shape, TextFieldColors textFieldColors, int i, int i2) {
                super(3);
                this.$value = str;
                this.$enabled = z;
                this.$singleLine = z2;
                this.$visualTransformation = visualTransformation;
                this.$interactionSource = mutableInteractionSourceImpl;
                this.$isError = z3;
                this.$label = function2;
                this.$placeholder = function22;
                this.$leadingIcon = function23;
                this.$trailingIcon = function24;
                this.$supportingText = function25;
                this.$shape = shape;
                this.$colors = textFieldColors;
                this.$$dirty = i;
                this.$$dirty1 = i2;
            }

            public final void invoke(Function2 function2, Composer composer, int i) {
                int i2;
                int i3;
                int i4 = this.$r8$classId;
                int i5 = this.$$dirty1;
                int i6 = this.$$dirty;
                switch (i4) {
                    case 0:
                        if ((i & 14) == 0) {
                            i2 = i | (((ComposerImpl) composer).changed(function2) ? 4 : 2);
                        } else {
                            i2 = i;
                        }
                        if ((i2 & 91) == 18) {
                            ComposerImpl composerImpl = (ComposerImpl) composer;
                            if (composerImpl.getSkipping()) {
                                composerImpl.skipToGroupEnd();
                            }
                        }
                        int i7 = i5 >> 6;
                        int i8 = i6 << 3;
                        int i9 = i5 >> 18;
                        TextFieldDefaults.INSTANCE.TextFieldDecorationBox(this.$value, function2, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$supportingText, this.$shape, this.$colors, null, null, composer, ((i6 >> 3) & 896) | (i6 & 14) | ((i2 << 3) & 112) | (i7 & 7168) | ((i5 << 6) & 57344) | (i7 & 458752) | ((i5 << 15) & 3670016) | (i8 & 29360128) | (i8 & 234881024) | (i8 & 1879048192), ((i6 >> 27) & 14) | 1572864 | ((i5 << 3) & 112) | (i9 & 896) | (i9 & 7168), 49152);
                        break;
                    default:
                        if ((i & 14) == 0) {
                            i3 = i | (((ComposerImpl) composer).changed(function2) ? 4 : 2);
                        } else {
                            i3 = i;
                        }
                        if ((i3 & 91) == 18) {
                            ComposerImpl composerImpl2 = (ComposerImpl) composer;
                            if (composerImpl2.getSkipping()) {
                                composerImpl2.skipToGroupEnd();
                            }
                        }
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
                        String str = this.$value;
                        boolean z = this.$enabled;
                        boolean z2 = this.$singleLine;
                        VisualTransformation visualTransformation = this.$visualTransformation;
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                        boolean z3 = this.$isError;
                        Function2 function22 = this.$label;
                        Function2 function23 = this.$placeholder;
                        Function2 function24 = this.$leadingIcon;
                        Function2 function25 = this.$trailingIcon;
                        Function2 function26 = this.$supportingText;
                        TextFieldColors textFieldColors = this.$colors;
                        int i10 = i5 >> 6;
                        int i11 = ((i3 << 3) & 112) | (i6 & 14) | ((i6 >> 3) & 896) | (i10 & 7168) | ((i5 << 6) & 57344) | (i10 & 458752) | ((i5 << 15) & 3670016);
                        int i12 = i6 << 3;
                        textFieldDefaults.OutlinedTextFieldDecorationBox(str, function2, z, z2, visualTransformation, mutableInteractionSourceImpl, z3, function22, function23, function24, function25, function26, textFieldColors, null, Okio.composableLambda(composer, -839984881, new CategoriesKt$CategoryRow$2(z, z3, mutableInteractionSourceImpl, textFieldColors, this.$shape, this.$$dirty, this.$$dirty1, 1)), composer, i11 | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192), ((i6 >> 27) & 14) | 221184 | ((i5 << 3) & 112) | ((i5 >> 21) & 896), 8192);
                        break;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Modifier modifier, TextFieldColors textFieldColors, boolean z, int i, String str, Function1 function1, boolean z2, boolean z3, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i2, VisualTransformation visualTransformation, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i3, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Shape shape) {
            super(2);
            this.$modifier = modifier;
            this.$colors = textFieldColors;
            this.$isError = z;
            this.$$dirty1 = i;
            this.$value = str;
            this.$onValueChange = function1;
            this.$enabled = z2;
            this.$readOnly = z3;
            this.$mergedTextStyle = textStyle;
            this.$keyboardOptions = keyboardOptions;
            this.$keyboardActions = keyboardActions;
            this.$singleLine = z4;
            this.$maxLines = i2;
            this.$visualTransformation = visualTransformation;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$$dirty = i3;
            this.$label = function2;
            this.$placeholder = function22;
            this.$leadingIcon = function23;
            this.$trailingIcon = function24;
            this.$supportingText = function25;
            this.$shape = shape;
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
        public AnonymousClass2(Function2 function2, Modifier modifier, TextFieldColors textFieldColors, boolean z, int i, String str, Function1 function1, boolean z2, boolean z3, TextStyle textStyle, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i2, VisualTransformation visualTransformation, MutableInteractionSourceImpl mutableInteractionSourceImpl, int i3, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Shape shape) {
            super(2);
            this.$label = function2;
            this.$modifier = modifier;
            this.$colors = textFieldColors;
            this.$isError = z;
            this.$$dirty1 = i;
            this.$value = str;
            this.$onValueChange = function1;
            this.$enabled = z2;
            this.$readOnly = z3;
            this.$mergedTextStyle = textStyle;
            this.$keyboardOptions = keyboardOptions;
            this.$keyboardActions = keyboardActions;
            this.$singleLine = z4;
            this.$maxLines = i2;
            this.$visualTransformation = visualTransformation;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$$dirty = i3;
            this.$placeholder = function22;
            this.$leadingIcon = function23;
            this.$trailingIcon = function24;
            this.$supportingText = function25;
            this.$shape = shape;
        }

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = this.$$dirty;
            boolean z = this.$isError;
            TextFieldColors textFieldColors = this.$colors;
            int i4 = this.$$dirty1;
            Modifier modifierM680paddingqDBjuR0$default = this.$modifier;
            switch (i2) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                        }
                    }
                    Modifier modifierM55defaultMinSizeVpY3zN4 = SizeKt.m55defaultMinSizeVpY3zN4(modifierM680paddingqDBjuR0$default, TextFieldDefaults.MinWidth, TextFieldDefaults.MinHeight);
                    SolidColor solidColor = new SolidColor(((Color) textFieldColors.cursorColor$material3_release(z, composer).getValue()).value);
                    String str = this.$value;
                    Function1 function1 = this.$onValueChange;
                    boolean z2 = this.$enabled;
                    boolean z3 = this.$readOnly;
                    TextStyle textStyle = this.$mergedTextStyle;
                    KeyboardOptions keyboardOptions = this.$keyboardOptions;
                    KeyboardActions keyboardActions = this.$keyboardActions;
                    boolean z4 = this.$singleLine;
                    int i5 = this.$maxLines;
                    VisualTransformation visualTransformation = this.$visualTransformation;
                    MutableInteractionSourceImpl mutableInteractionSourceImpl = this.$interactionSource;
                    int i6 = i4 << 9;
                    ResultKt.BasicTextField(str, function1, modifierM55defaultMinSizeVpY3zN4, z2, z3, textStyle, keyboardOptions, keyboardActions, z4, i5, visualTransformation, null, mutableInteractionSourceImpl, solidColor, Okio.composableLambda(composer, 172557367, new AnonymousClass1(str, z2, z4, visualTransformation, mutableInteractionSourceImpl, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$supportingText, this.$shape, this.$colors, this.$$dirty, this.$$dirty1)), composer, (i3 & 14) | (i3 & 112) | (i3 & 7168) | (i3 & 57344) | (i6 & 3670016) | 0 | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), ((i4 >> 6) & 14) | 24576 | ((i4 >> 15) & 896), 2048);
                    break;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl2 = (ComposerImpl) composer;
                        if (composerImpl2.getSkipping()) {
                            composerImpl2.skipToGroupEnd();
                        }
                    }
                    if (this.$label != null) {
                        modifierM680paddingqDBjuR0$default = Sui.m680paddingqDBjuR0$default(ResultKt.semantics(modifierM680paddingqDBjuR0$default, true, new Function1() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextField$2$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                return Unit.INSTANCE;
                            }
                        }), 0.0f, OutlinedTextFieldKt.OutlinedTextFieldTopPadding, 0.0f, 0.0f, 13);
                    }
                    Modifier modifierM55defaultMinSizeVpY3zN42 = SizeKt.m55defaultMinSizeVpY3zN4(modifierM680paddingqDBjuR0$default, TextFieldDefaults.MinWidth, TextFieldDefaults.MinHeight);
                    SolidColor solidColor2 = new SolidColor(((Color) textFieldColors.cursorColor$material3_release(z, composer).getValue()).value);
                    String str2 = this.$value;
                    Function1 function12 = this.$onValueChange;
                    boolean z5 = this.$enabled;
                    boolean z6 = this.$readOnly;
                    TextStyle textStyle2 = this.$mergedTextStyle;
                    KeyboardOptions keyboardOptions2 = this.$keyboardOptions;
                    KeyboardActions keyboardActions2 = this.$keyboardActions;
                    boolean z7 = this.$singleLine;
                    int i7 = this.$maxLines;
                    VisualTransformation visualTransformation2 = this.$visualTransformation;
                    MutableInteractionSourceImpl mutableInteractionSourceImpl2 = this.$interactionSource;
                    int i8 = i4 << 9;
                    ResultKt.BasicTextField(str2, function12, modifierM55defaultMinSizeVpY3zN42, z5, z6, textStyle2, keyboardOptions2, keyboardActions2, z7, i7, visualTransformation2, null, mutableInteractionSourceImpl2, solidColor2, Okio.composableLambda(composer, 794931831, new AnonymousClass1(str2, z5, z7, visualTransformation2, mutableInteractionSourceImpl2, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$supportingText, this.$colors, this.$$dirty, this.$$dirty1, this.$shape)), composer, (i3 & 14) | (i3 & 112) | (i3 & 7168) | (i3 & 57344) | (i8 & 3670016) | 0 | (i8 & 29360128) | (i8 & 234881024) | (i8 & 1879048192), ((i4 >> 6) & 14) | 24576 | ((i4 >> 15) & 896), 2048);
                    break;
            }
        }
    }

    static {
        int i = Dp.$r8$clinit;
        FirstBaselineOffset = 20;
        TextFieldBottomPadding = 10;
        TextFieldTopPadding = 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:315:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextField(java.lang.String r47, kotlin.jvm.functions.Function1 r48, androidx.compose.ui.Modifier r49, boolean r50, boolean r51, androidx.compose.ui.text.TextStyle r52, kotlin.jvm.functions.Function2 r53, kotlin.jvm.functions.Function2 r54, kotlin.jvm.functions.Function2 r55, kotlin.jvm.functions.Function2 r56, kotlin.jvm.functions.Function2 r57, boolean r58, androidx.compose.ui.text.input.VisualTransformation r59, androidx.compose.foundation.text.KeyboardOptions r60, androidx.compose.foundation.text.KeyboardActions r61, boolean r62, int r63, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r64, androidx.compose.ui.graphics.Shape r65, androidx.compose.material3.TextFieldColors r66, androidx.compose.runtime.Composer r67, int r68, int r69, int r70) {
        /*
            Method dump skipped, instruction units count: 1326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldKt.TextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x033e A[PHI: r14
  0x033e: PHI (r14v28 float) = (r14v27 float), (r14v42 float) binds: [B:130:0x0330, B:132:0x0339] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x034f A[PHI: r13
  0x034f: PHI (r13v27 float) = (r13v26 float), (r13v49 float) binds: [B:136:0x0342, B:138:0x034a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0121  */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TextFieldLayout(final androidx.compose.ui.Modifier r31, final kotlin.jvm.functions.Function2 r32, final kotlin.jvm.functions.Function2 r33, final kotlin.jvm.functions.Function3 r34, final kotlin.jvm.functions.Function2 r35, final kotlin.jvm.functions.Function2 r36, final boolean r37, final float r38, final kotlin.jvm.functions.Function2 r39, final kotlin.jvm.functions.Function2 r40, final androidx.compose.foundation.layout.PaddingValuesImpl r41, androidx.compose.runtime.Composer r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 1399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldKt.TextFieldLayout(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: access$calculateHeight-jCXOeKk, reason: not valid java name */
    public static final int m159access$calculateHeightjCXOeKk(int i, boolean z, int i2, int i3, int i4, int i5, int i6, long j, float f, PaddingValuesImpl paddingValuesImpl) {
        float f2 = TextFieldTopPadding * f;
        float f3 = paddingValuesImpl.top * f;
        float f4 = paddingValuesImpl.bottom * f;
        int iMax = Math.max(i, i5);
        return Math.max(Constraints.m452getMinHeightimpl(j), Math.max(i3, Math.max(i4, ResultKt.roundToInt(z ? i2 + f2 + iMax + f4 : f3 + iMax + f4))) + i6);
    }

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldKt$TextField$3, reason: invalid class name */
    public final class AnonymousClass3 extends Lambda implements Function2 {
        public final /* synthetic */ int $$changed;
        public final /* synthetic */ int $$changed1;
        public final /* synthetic */ int $$default;
        public final /* synthetic */ TextFieldColors $colors;
        public final /* synthetic */ boolean $enabled;
        public final /* synthetic */ MutableInteractionSourceImpl $interactionSource;
        public final /* synthetic */ boolean $isError;
        public final /* synthetic */ KeyboardActions $keyboardActions;
        public final /* synthetic */ KeyboardOptions $keyboardOptions;
        public final /* synthetic */ Function2 $label;
        public final /* synthetic */ Function2 $leadingIcon;
        public final /* synthetic */ int $maxLines;
        public final /* synthetic */ Modifier $modifier;
        public final /* synthetic */ Function1 $onValueChange;
        public final /* synthetic */ Function2 $placeholder;
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ boolean $readOnly;
        public final /* synthetic */ Shape $shape;
        public final /* synthetic */ boolean $singleLine;
        public final /* synthetic */ Function2 $supportingText;
        public final /* synthetic */ TextStyle $textStyle;
        public final /* synthetic */ Function2 $trailingIcon;
        public final /* synthetic */ String $value;
        public final /* synthetic */ VisualTransformation $visualTransformation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass3(String str, Function1 function1, Modifier modifier, boolean z, boolean z2, TextStyle textStyle, Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, boolean z3, VisualTransformation visualTransformation, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z4, int i, MutableInteractionSourceImpl mutableInteractionSourceImpl, Shape shape, TextFieldColors textFieldColors, int i2, int i3, int i4, int i5) {
            super(2);
            this.$r8$classId = i5;
            this.$value = str;
            this.$onValueChange = function1;
            this.$modifier = modifier;
            this.$enabled = z;
            this.$readOnly = z2;
            this.$textStyle = textStyle;
            this.$label = function2;
            this.$placeholder = function22;
            this.$leadingIcon = function23;
            this.$trailingIcon = function24;
            this.$supportingText = function25;
            this.$isError = z3;
            this.$visualTransformation = visualTransformation;
            this.$keyboardOptions = keyboardOptions;
            this.$keyboardActions = keyboardActions;
            this.$singleLine = z4;
            this.$maxLines = i;
            this.$interactionSource = mutableInteractionSourceImpl;
            this.$shape = shape;
            this.$colors = textFieldColors;
            this.$$changed = i2;
            this.$$changed1 = i3;
            this.$$default = i4;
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

        public final void invoke(Composer composer, int i) {
            int i2 = this.$r8$classId;
            int i3 = this.$$changed;
            switch (i2) {
                case 0:
                    TextFieldKt.TextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$interactionSource, this.$shape, this.$colors, composer, i3 | 1, this.$$changed1, this.$$default);
                    break;
                default:
                    OutlinedTextFieldKt.OutlinedTextField(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$readOnly, this.$textStyle, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$supportingText, this.$isError, this.$visualTransformation, this.$keyboardOptions, this.$keyboardActions, this.$singleLine, this.$maxLines, this.$interactionSource, this.$shape, this.$colors, composer, i3 | 1, this.$$changed1, this.$$default);
                    break;
            }
        }
    }
}
