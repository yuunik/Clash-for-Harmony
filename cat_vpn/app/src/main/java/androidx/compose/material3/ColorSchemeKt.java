package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.startup.StartupException;

/* JADX INFO: loaded from: classes.dex */
public abstract class ColorSchemeKt {
    public static final StaticProvidableCompositionLocal LocalColorScheme = new StaticProvidableCompositionLocal(ShapesKt$LocalShapes$1.INSTANCE$12);

    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m133contentColorForek8zF_U(long j, Composer composer) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        ColorScheme colorScheme = (ColorScheme) composerImpl.consume(LocalColorScheme);
        long jM116getOnPrimary0d7_KjU = Color.m252equalsimpl0(j, colorScheme.m124getPrimary0d7_KjU()) ? colorScheme.m116getOnPrimary0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m126getSecondary0d7_KjU()) ? colorScheme.m118getOnSecondary0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m131getTertiary0d7_KjU()) ? colorScheme.m122getOnTertiary0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m108getBackground0d7_KjU()) ? colorScheme.m113getOnBackground0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m109getError0d7_KjU()) ? colorScheme.m114getOnError0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m128getSurface0d7_KjU()) ? colorScheme.m120getOnSurface0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m130getSurfaceVariant0d7_KjU()) ? colorScheme.m121getOnSurfaceVariant0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m125getPrimaryContainer0d7_KjU()) ? colorScheme.m117getOnPrimaryContainer0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m127getSecondaryContainer0d7_KjU()) ? colorScheme.m119getOnSecondaryContainer0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m132getTertiaryContainer0d7_KjU()) ? colorScheme.m123getOnTertiaryContainer0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m110getErrorContainer0d7_KjU()) ? colorScheme.m115getOnErrorContainer0d7_KjU() : Color.m252equalsimpl0(j, colorScheme.m112getInverseSurface0d7_KjU()) ? colorScheme.m111getInverseOnSurface0d7_KjU() : Color.Unspecified;
        return (jM116getOnPrimary0d7_KjU > Color.Unspecified ? 1 : (jM116getOnPrimary0d7_KjU == Color.Unspecified ? 0 : -1)) != 0 ? jM116getOnPrimary0d7_KjU : ((Color) composerImpl.consume(ContentColorKt.LocalContentColor)).value;
    }

    public static final long fromToken(ColorScheme colorScheme, int i) {
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case 0:
                return colorScheme.m108getBackground0d7_KjU();
            case 1:
                return colorScheme.m109getError0d7_KjU();
            case 2:
                return colorScheme.m110getErrorContainer0d7_KjU();
            case 3:
                return colorScheme.m111getInverseOnSurface0d7_KjU();
            case 4:
                return ((Color) colorScheme.inversePrimary$delegate.getValue()).value;
            case 5:
                return colorScheme.m112getInverseSurface0d7_KjU();
            case 6:
                return colorScheme.m113getOnBackground0d7_KjU();
            case 7:
                return colorScheme.m114getOnError0d7_KjU();
            case 8:
                return colorScheme.m115getOnErrorContainer0d7_KjU();
            case 9:
                return colorScheme.m116getOnPrimary0d7_KjU();
            case 10:
                return colorScheme.m117getOnPrimaryContainer0d7_KjU();
            case 11:
                return colorScheme.m118getOnSecondary0d7_KjU();
            case 12:
                return colorScheme.m119getOnSecondaryContainer0d7_KjU();
            case 13:
                return colorScheme.m120getOnSurface0d7_KjU();
            case 14:
                return colorScheme.m121getOnSurfaceVariant0d7_KjU();
            case 15:
                return colorScheme.m122getOnTertiary0d7_KjU();
            case 16:
                return colorScheme.m123getOnTertiaryContainer0d7_KjU();
            case 17:
                return ((Color) colorScheme.outline$delegate.getValue()).value;
            case 18:
                return ((Color) colorScheme.outlineVariant$delegate.getValue()).value;
            case 19:
                return colorScheme.m124getPrimary0d7_KjU();
            case 20:
                return colorScheme.m125getPrimaryContainer0d7_KjU();
            case 21:
                return ((Color) colorScheme.scrim$delegate.getValue()).value;
            case 22:
                return colorScheme.m126getSecondary0d7_KjU();
            case 23:
                return colorScheme.m127getSecondaryContainer0d7_KjU();
            case 24:
                return colorScheme.m128getSurface0d7_KjU();
            case 25:
                return colorScheme.m129getSurfaceTint0d7_KjU();
            case 26:
                return colorScheme.m130getSurfaceVariant0d7_KjU();
            case 27:
                return colorScheme.m131getTertiary0d7_KjU();
            case 28:
                return colorScheme.m132getTertiaryContainer0d7_KjU();
            default:
                throw new StartupException();
        }
    }

    /* JADX INFO: renamed from: lightColorScheme-G1PFc-w$default, reason: not valid java name */
    public static ColorScheme m134lightColorSchemeG1PFcw$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, int i) {
        long j28 = (i & 1) != 0 ? ColorLightTokens.Primary : j;
        return new ColorScheme(j28, (i & 2) != 0 ? ColorLightTokens.OnPrimary : j2, (i & 4) != 0 ? ColorLightTokens.PrimaryContainer : j3, (i & 8) != 0 ? ColorLightTokens.OnPrimaryContainer : j4, (i & 16) != 0 ? ColorLightTokens.InversePrimary : j5, (i & 32) != 0 ? ColorLightTokens.Secondary : j6, (i & 64) != 0 ? ColorLightTokens.OnSecondary : j7, (i & 128) != 0 ? ColorLightTokens.SecondaryContainer : j8, (i & 256) != 0 ? ColorLightTokens.OnSecondaryContainer : j9, (i & 512) != 0 ? ColorLightTokens.Tertiary : j10, (i & 1024) != 0 ? ColorLightTokens.OnTertiary : j11, (i & 2048) != 0 ? ColorLightTokens.TertiaryContainer : j12, (i & 4096) != 0 ? ColorLightTokens.OnTertiaryContainer : j13, (i & 8192) != 0 ? ColorLightTokens.Background : j14, (i & 16384) != 0 ? ColorLightTokens.OnBackground : j15, (32768 & i) != 0 ? ColorLightTokens.Surface : j16, (65536 & i) != 0 ? ColorLightTokens.OnSurface : j17, (131072 & i) != 0 ? ColorLightTokens.SurfaceVariant : j18, (262144 & i) != 0 ? ColorLightTokens.OnSurfaceVariant : j19, (524288 & i) != 0 ? j28 : j20, (1048576 & i) != 0 ? ColorLightTokens.InverseSurface : j21, (2097152 & i) != 0 ? ColorLightTokens.InverseOnSurface : j22, (4194304 & i) != 0 ? ColorLightTokens.Error : j23, (8388608 & i) != 0 ? ColorLightTokens.OnError : j24, (16777216 & i) != 0 ? ColorLightTokens.ErrorContainer : j25, (33554432 & i) != 0 ? ColorLightTokens.OnErrorContainer : j26, (67108864 & i) != 0 ? ColorLightTokens.Outline : j27, (134217728 & i) != 0 ? ColorLightTokens.OutlineVariant : 0L, (i & 268435456) != 0 ? ColorLightTokens.Scrim : 0L);
    }

    public static final long toColor(int i, Composer composer) {
        return fromToken((ColorScheme) ((ComposerImpl) composer).consume(LocalColorScheme), i);
    }
}
