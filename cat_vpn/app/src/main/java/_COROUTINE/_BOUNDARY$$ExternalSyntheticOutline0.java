package _COROUTINE;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.github.kr328.clash.app.AppKt$App$1$2$1;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.Locale;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class _BOUNDARY$$ExternalSyntheticOutline0 {
    public static int m(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static /* synthetic */ String stringValueOf(int i) {
        return i == 1 ? "Measuring" : i == 2 ? "LookaheadMeasuring" : i == 3 ? "LayingOut" : i == 4 ? "LookaheadLayingOut" : i == 5 ? "Idle" : "null";
    }

    public static /* synthetic */ String stringValueOf$1(int i) {
        return i == 1 ? "InMeasureBlock" : i == 2 ? "InLayoutBlock" : i == 3 ? "NotUsed" : "null";
    }

    public static int m(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int m(long j, int i, int i2) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static ProvidedValue m(long j, DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal) {
        return dynamicProvidableCompositionLocal.provides(new Color(j));
    }

    public static SkippableUpdater m(ComposerImpl composerImpl, MeasurePolicy measurePolicy, CombinedModifier.AnonymousClass1 anonymousClass1, ComposerImpl composerImpl2, Density density, CombinedModifier.AnonymousClass1 anonymousClass12, ComposerImpl composerImpl3, LayoutDirection layoutDirection, CombinedModifier.AnonymousClass1 anonymousClass13, ComposerImpl composerImpl4, ViewConfiguration viewConfiguration, CombinedModifier.AnonymousClass1 anonymousClass14, ComposerImpl composerImpl5) {
        _UtilKt.m659setimpl(composerImpl, measurePolicy, anonymousClass1);
        _UtilKt.m659setimpl(composerImpl2, density, anonymousClass12);
        _UtilKt.m659setimpl(composerImpl3, layoutDirection, anonymousClass13);
        _UtilKt.m659setimpl(composerImpl4, viewConfiguration, anonymousClass14);
        composerImpl.enableReusing();
        return new SkippableUpdater(composerImpl5);
    }

    public static SkippableUpdater m(ComposerImpl composerImpl, ViewConfiguration viewConfiguration, CombinedModifier.AnonymousClass1 anonymousClass1, ComposerImpl composerImpl2) {
        _UtilKt.m659setimpl(composerImpl, viewConfiguration, anonymousClass1);
        composerImpl.enableReusing();
        return new SkippableUpdater(composerImpl2);
    }

    public static MeasurePolicy m(ComposerImpl composerImpl, int i, BiasAlignment biasAlignment, boolean z, ComposerImpl composerImpl2, int i2) {
        composerImpl.startReplaceableGroup(i);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(biasAlignment, z, composerImpl2);
        composerImpl.startReplaceableGroup(i2);
        return measurePolicyRememberBoxMeasurePolicy;
    }

    public static AppKt$App$1$2$1 m(MutableState mutableState, int i, ComposerImpl composerImpl) {
        AppKt$App$1$2$1 appKt$App$1$2$1 = new AppKt$App$1$2$1(mutableState, i);
        composerImpl.updateValue(appKt$App$1$2$1);
        return appKt$App$1$2$1;
    }

    public static I18nImpl m(ComposerImpl composerImpl, int i, int i2) {
        I18nImpl t = TextKt.getT(composerImpl);
        composerImpl.startReplaceableGroup(i);
        composerImpl.startReplaceableGroup(i2);
        return t;
    }

    public static I18nImpl m(ComposerImpl composerImpl, int i, ComposerImpl composerImpl2, int i2, int i3) {
        composerImpl.startReplaceableGroup(i);
        I18nImpl t = TextKt.getT(composerImpl2);
        composerImpl.startReplaceableGroup(i2);
        composerImpl.startReplaceableGroup(i3);
        return t;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static Object m0m(ComposerImpl composerImpl, int i, int i2) {
        composerImpl.startReplaceableGroup(i);
        composerImpl.startReplaceableGroup(i2);
        return composerImpl.nextSlot();
    }

    public static String m(String str, int i) {
        return str + i;
    }

    public static String m(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String m(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static StringBuilder m1m(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static Locale m(Resources resources, int i) {
        return resources.getConfiguration().getLocales().get(i);
    }

    public static /* synthetic */ void m() {
    }

    public static void m(int i, ComposableLambdaImpl composableLambdaImpl, SkippableUpdater skippableUpdater, ComposerImpl composerImpl, int i2) {
        composableLambdaImpl.invoke(skippableUpdater, composerImpl, Integer.valueOf(i));
        composerImpl.startReplaceableGroup(i2);
    }

    public static void m(int i, ComposableLambdaImpl composableLambdaImpl, SkippableUpdater skippableUpdater, ComposerImpl composerImpl, int i2, int i3) {
        composableLambdaImpl.invoke(skippableUpdater, composerImpl, Integer.valueOf(i));
        composerImpl.startReplaceableGroup(i2);
        composerImpl.startReplaceableGroup(i3);
    }

    public static void m(ComposerImpl composerImpl, ViewConfiguration viewConfiguration, CombinedModifier.AnonymousClass1 anonymousClass1, ComposerImpl composerImpl2, ComposableLambdaImpl composableLambdaImpl, ComposerImpl composerImpl3, Integer num, int i) {
        _UtilKt.m659setimpl(composerImpl, viewConfiguration, anonymousClass1);
        composerImpl.enableReusing();
        composableLambdaImpl.invoke(new SkippableUpdater(composerImpl2), composerImpl3, num);
        composerImpl.startReplaceableGroup(i);
    }

    public static void m(ComposerImpl composerImpl, boolean z, boolean z2, boolean z3) {
        composerImpl.end(z);
        composerImpl.end(z2);
        composerImpl.end(z3);
    }

    public static void m(ComposerImpl composerImpl, boolean z, boolean z2, boolean z3, boolean z4) {
        composerImpl.end(z);
        composerImpl.end(z2);
        composerImpl.end(z3);
        composerImpl.end(z4);
    }

    public static /* synthetic */ void m(Modifier.Element element) {
        if (element != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static boolean m(ComposerImpl composerImpl, int i, int i2, I18nImpl i18nImpl) {
        composerImpl.startReplaceableGroup(i);
        composerImpl.startReplaceableGroup(i2);
        return composerImpl.changed(i18nImpl);
    }
}
