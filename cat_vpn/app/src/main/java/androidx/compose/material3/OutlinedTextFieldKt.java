package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class OutlinedTextFieldKt {
    public static final float OutlinedTextFieldInnerPadding;
    public static final float OutlinedTextFieldTopPadding;

    static {
        int i = Dp.$r8$clinit;
        OutlinedTextFieldInnerPadding = 4;
        OutlinedTextFieldTopPadding = 8;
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
    /* JADX WARN: Removed duplicated region for block: B:295:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0518  */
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
    public static final void OutlinedTextField(java.lang.String r47, kotlin.jvm.functions.Function1 r48, androidx.compose.ui.Modifier r49, boolean r50, boolean r51, androidx.compose.ui.text.TextStyle r52, kotlin.jvm.functions.Function2 r53, kotlin.jvm.functions.Function2 r54, kotlin.jvm.functions.Function2 r55, kotlin.jvm.functions.Function2 r56, kotlin.jvm.functions.Function2 r57, boolean r58, androidx.compose.ui.text.input.VisualTransformation r59, androidx.compose.foundation.text.KeyboardOptions r60, androidx.compose.foundation.text.KeyboardActions r61, boolean r62, int r63, androidx.compose.foundation.interaction.MutableInteractionSourceImpl r64, androidx.compose.ui.graphics.Shape r65, androidx.compose.material3.TextFieldColors r66, androidx.compose.runtime.Composer r67, int r68, int r69, int r70) {
        /*
            Method dump skipped, instruction units count: 1333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextField(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, androidx.compose.foundation.interaction.MutableInteractionSourceImpl, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x037c A[PHI: r15
  0x037c: PHI (r15v30 float) = (r15v29 float), (r15v45 float) binds: [B:141:0x036e, B:143:0x0377] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x038d A[PHI: r14
  0x038d: PHI (r14v25 float) = (r14v24 float), (r14v54 float) binds: [B:147:0x0380, B:149:0x0388] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OutlinedTextFieldLayout(final androidx.compose.ui.Modifier r36, final kotlin.jvm.functions.Function2 r37, final kotlin.jvm.functions.Function3 r38, final kotlin.jvm.functions.Function2 r39, final kotlin.jvm.functions.Function2 r40, final kotlin.jvm.functions.Function2 r41, final boolean r42, final float r43, final kotlin.jvm.functions.Function1 r44, final kotlin.jvm.functions.Function2 r45, final kotlin.jvm.functions.Function2 r46, final androidx.compose.foundation.layout.PaddingValuesImpl r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 1482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.OutlinedTextFieldLayout(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, float, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: renamed from: access$calculateHeight-O3s9Psw, reason: not valid java name */
    public static final int m139access$calculateHeightO3s9Psw(int i, int i2, int i3, int i4, int i5, int i6, long j, float f, PaddingValuesImpl paddingValuesImpl) {
        int iMax = Math.max(i3, i5);
        return Math.max(Constraints.m452getMinHeightimpl(j), Math.max(i, Math.max(i2, ResultKt.roundToInt(Math.max(paddingValuesImpl.top * f, i4 / 2.0f) + iMax + (paddingValuesImpl.bottom * f)))) + i6);
    }

    /* JADX INFO: renamed from: access$calculateWidth-O3s9Psw, reason: not valid java name */
    public static final int m140access$calculateWidthO3s9Psw(int i, int i2, int i3, int i4, int i5, boolean z, long j, float f, PaddingValuesImpl paddingValuesImpl) {
        int iRoundToInt = 0;
        int iMax = Math.max(i3, Math.max(z ? i4 : 0, i5)) + i + i2;
        if (!z) {
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            float fM54calculateRightPaddingu2uoSUM = paddingValuesImpl.m54calculateRightPaddingu2uoSUM(layoutDirection) + paddingValuesImpl.m53calculateLeftPaddingu2uoSUM(layoutDirection);
            int i6 = Dp.$r8$clinit;
            iRoundToInt = ResultKt.roundToInt(fM54calculateRightPaddingu2uoSUM * f) + i4;
        }
        return Math.max(iMax, Math.max(iRoundToInt, Constraints.m453getMinWidthimpl(j)));
    }
}
