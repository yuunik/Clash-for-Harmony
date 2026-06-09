package com.github.kr328.clash.app.main.settings;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationRailItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.tokens.NavigationBarTokens;
import androidx.compose.material3.tokens.NavigationRailTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.State;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.github.kr328.clash.app.pref.LaunchMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class CategoriesKt$CategoryLaunching$2 extends Lambda implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ boolean $focused;
    public final /* synthetic */ Object $launchMode;
    public final /* synthetic */ Object $onClick;
    public final /* synthetic */ int $r8$classId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CategoriesKt$CategoryLaunching$2(Object obj, boolean z, int i, Function2 function2, int i2) {
        super(2);
        this.$r8$classId = i2;
        this.$onClick = obj;
        this.$focused = z;
        this.$$changed = i;
        this.$launchMode = function2;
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
    public CategoriesKt$CategoryLaunching$2(Function0 function0, boolean z, LaunchMode launchMode, int i) {
        super(2);
        this.$r8$classId = 0;
        this.$onClick = function0;
        this.$focused = z;
        this.$launchMode = launchMode;
        this.$$changed = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesKt$CategoryLaunching$2(boolean z, ResolvedTextDirection resolvedTextDirection, TextFieldSelectionManager textFieldSelectionManager, int i) {
        super(2);
        this.$r8$classId = 1;
        this.$focused = z;
        this.$onClick = resolvedTextDirection;
        this.$launchMode = textFieldSelectionManager;
        this.$$changed = i;
    }

    public final void invoke(Composer composer, int i) {
        int i2 = this.$r8$classId;
        int i3 = 2;
        boolean z = this.$focused;
        int i4 = 1;
        int i5 = this.$$changed;
        Object obj = this.$launchMode;
        Object obj2 = this.$onClick;
        switch (i2) {
            case 0:
                Okio.CategoryLaunching((Function0) obj2, z, (LaunchMode) obj, composer, _UtilKt.updateChangedFlags(i5 | 1));
                break;
            case 1:
                ActualKt.TextFieldSelectionHandle(z, (ResolvedTextDirection) obj2, (TextFieldSelectionManager) obj, composer, _UtilKt.updateChangedFlags(i5 | 1));
                break;
            case 2:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                    }
                }
                ComposerImpl composerImpl2 = (ComposerImpl) composer;
                TextStyle textStyleFromToken = TypographyKt.fromToken((Typography) composerImpl2.consume(TypographyKt.LocalTypography), NavigationBarTokens.LabelTextFont);
                NavigationBarItemColors navigationBarItemColors = (NavigationBarItemColors) obj2;
                navigationBarItemColors.getClass();
                composerImpl2.startReplaceableGroup(1773887143);
                State stateM4animateColorAsStateKTwxG1Y = SingleValueAnimationKt.m4animateColorAsStateKTwxG1Y(z ? navigationBarItemColors.selectedTextColor : navigationBarItemColors.unselectedTextColor, Okio.tween$default(100, null, 6), composerImpl2, 48);
                composerImpl2.end(false);
                _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((Color) stateM4animateColorAsStateKTwxG1Y.getValue()).value, ContentColorKt.LocalContentColor)}, Okio.composableLambda(composer, 2061683080, new TextKt.AnonymousClass1(textStyleFromToken, (Function2) obj, i5, i4)), composer, 56);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                ComposerImpl composerImpl4 = (ComposerImpl) composer;
                TextStyle textStyleFromToken2 = TypographyKt.fromToken((Typography) composerImpl4.consume(TypographyKt.LocalTypography), NavigationRailTokens.LabelTextFont);
                NavigationRailItemColors navigationRailItemColors = (NavigationRailItemColors) obj2;
                navigationRailItemColors.getClass();
                composerImpl4.startReplaceableGroup(253888561);
                State stateM4animateColorAsStateKTwxG1Y2 = SingleValueAnimationKt.m4animateColorAsStateKTwxG1Y(z ? navigationRailItemColors.selectedTextColor : navigationRailItemColors.unselectedTextColor, Okio.tween$default(150, null, 6), composerImpl4, 48);
                composerImpl4.end(false);
                _UtilKt.CompositionLocalProvider(new ProvidedValue[]{_BOUNDARY$$ExternalSyntheticOutline0.m(((Color) stateM4animateColorAsStateKTwxG1Y2.getValue()).value, ContentColorKt.LocalContentColor)}, Okio.composableLambda(composer, -288191647, new TextKt.AnonymousClass1(textStyleFromToken2, (Function2) obj, i5, i3)), composer, 56);
                break;
        }
    }
}
