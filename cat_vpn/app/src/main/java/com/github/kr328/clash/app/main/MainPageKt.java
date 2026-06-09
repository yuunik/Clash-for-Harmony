package com.github.kr328.clash.app.main;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.MagnifierKt$magnifier$4$4$1;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.NavigationRailKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.CombinedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.AppKt$App$2;
import com.github.kr328.clash.app.component.PagerState;
import com.github.kr328.clash.app.main.settings.Category;
import com.github.kr328.clash.app.main.settings.preference.ComposableSingletons$TextFieldKt;
import com.github.kr328.clash.app.main.settings.preference.ComposableSingletons$UniqueListKt;
import com.github.kr328.clash.app.main.settings.preference.UniqueListKt$UniqueList$3$2$1$1;
import com.github.kr328.clash.app.pref.Property;
import com.github.kr328.clash.app.pref.StoreProvider;
import com.github.kr328.clash.app.pref.StoreProviderKt;
import com.github.kr328.clash.app.window.insets.InsetsKt;
import com.github.kr328.clash.app.window.insets.LayoutInsets;
import com.github.kr328.clash.app.window.layout.AppLayout;
import com.github.kr328.clash.app.window.layout.AppLayoutKt;
import com.github.kr328.clash.app.window.snackbar.SnackbarKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class MainPageKt {
    public static final Property.EnumProperty PropDestination;

    /* JADX INFO: renamed from: com.github.kr328.clash.app.main.MainPageKt$MainPage$1, reason: invalid class name */
    public final class AnonymousClass1 extends Lambda implements Function2 {
        public final /* synthetic */ MutableState $current$delegate;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(MutableState mutableState, int i) {
            super(2);
            this.$r8$classId = i;
            this.$current$delegate = mutableState;
        }

        public static final void invoke$NavigationItems(ComposableLambdaImpl composableLambdaImpl, Composer composer) {
            ComposerImpl composerImpl = (ComposerImpl) composer;
            composerImpl.startReplaceableGroup(-415834707);
            Object obj = Destination.Overview;
            ImageVector imageVectorBuild = Utf8._insertChart;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Outlined.InsertChart", 24.0f, 24.0f, 24.0f, 24.0f);
                int i = VectorKt.$r8$clinit;
                SolidColor solidColor = new SolidColor(Color.Black);
                CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                builder2.moveTo(19.0f, 3.0f);
                builder2.lineTo(5.0f, 3.0f);
                builder2.curveToRelative(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                builder2.verticalLineToRelative(14.0f);
                builder2.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                builder2.horizontalLineToRelative(14.0f);
                builder2.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                builder2.lineTo(21.0f, 5.0f);
                builder2.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                builder2.close();
                builder2.moveTo(19.0f, 19.0f);
                builder2.lineTo(5.0f, 19.0f);
                builder2.lineTo(5.0f, 5.0f);
                builder2.horizontalLineToRelative(14.0f);
                builder2.verticalLineToRelative(14.0f);
                builder2.close();
                builder2.moveTo(7.0f, 10.0f);
                builder2.horizontalLineToRelative(2.0f);
                builder2.verticalLineToRelative(7.0f);
                builder2.lineTo(7.0f, 17.0f);
                builder2.close();
                builder2.moveTo(11.0f, 7.0f);
                builder2.horizontalLineToRelative(2.0f);
                builder2.verticalLineToRelative(10.0f);
                builder2.horizontalLineToRelative(-2.0f);
                builder2.close();
                builder2.moveTo(15.0f, 13.0f);
                builder2.horizontalLineToRelative(2.0f);
                builder2.verticalLineToRelative(4.0f);
                builder2.horizontalLineToRelative(-2.0f);
                builder2.close();
                ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
                imageVectorBuild = builder.build();
                Utf8._insertChart = imageVectorBuild;
            }
            Object obj2 = imageVectorBuild;
            I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, 440991684, 1157296644);
            boolean zChanged = composerImpl.changed(i18nImplM);
            Object objNextSlot = composerImpl.nextSlot();
            Object obj3 = Alignment.Companion.Empty;
            if (zChanged || objNextSlot == obj3) {
                objNextSlot = i18nImplM.RES.getString(R.string.i18n_overview_name);
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            composableLambdaImpl.invoke(obj, obj2, objNextSlot, (Object) composerImpl, (Object) 3078);
            Object obj4 = Destination.Profiles;
            Object tableChart = UnsignedKt.getTableChart();
            I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -562326347, 1157296644);
            boolean zChanged2 = composerImpl.changed(i18nImplM2);
            Object objNextSlot2 = composerImpl.nextSlot();
            if (zChanged2 || objNextSlot2 == obj3) {
                objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_profiles_name);
                composerImpl.updateValue(objNextSlot2);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            composableLambdaImpl.invoke(obj4, tableChart, objNextSlot2, (Object) composerImpl, (Object) 3078);
            Object obj5 = Destination.Proxy;
            ImageVector imageVectorBuild2 = UnsignedKt._dataUsage;
            if (imageVectorBuild2 == null) {
                ImageVector.Builder builder3 = new ImageVector.Builder("Outlined.DataUsage", 24.0f, 24.0f, 24.0f, 24.0f);
                int i2 = VectorKt.$r8$clinit;
                SolidColor solidColor2 = new SolidColor(Color.Black);
                CertificatePinner.Builder builder4 = new CertificatePinner.Builder(0);
                builder4.moveTo(13.0f, 2.05f);
                builder4.verticalLineToRelative(3.03f);
                builder4.curveToRelative(3.39f, 0.49f, 6.0f, 3.39f, 6.0f, 6.92f);
                builder4.curveToRelative(0.0f, 0.9f, -0.18f, 1.75f, -0.48f, 2.54f);
                builder4.lineToRelative(2.6f, 1.53f);
                builder4.curveToRelative(0.56f, -1.24f, 0.88f, -2.62f, 0.88f, -4.07f);
                builder4.curveToRelative(0.0f, -5.18f, -3.95f, -9.45f, -9.0f, -9.95f);
                builder4.close();
                builder4.moveTo(12.0f, 19.0f);
                builder4.curveToRelative(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
                builder4.curveToRelative(0.0f, -3.53f, 2.61f, -6.43f, 6.0f, -6.92f);
                builder4.verticalLineTo(2.05f);
                builder4.curveToRelative(-5.06f, 0.5f, -9.0f, 4.76f, -9.0f, 9.95f);
                builder4.curveToRelative(0.0f, 5.52f, 4.47f, 10.0f, 9.99f, 10.0f);
                builder4.curveToRelative(3.31f, 0.0f, 6.24f, -1.61f, 8.06f, -4.09f);
                builder4.lineToRelative(-2.6f, -1.53f);
                builder4.curveTo(16.17f, 17.98f, 14.21f, 19.0f, 12.0f, 19.0f);
                builder4.close();
                ImageVector.Builder.m323addPathoIyEayM$default(builder3, builder4.pins, 0, solidColor2, 1.0f, 2, 1.0f);
                imageVectorBuild2 = builder3.build();
                UnsignedKt._dataUsage = imageVectorBuild2;
            }
            Object obj6 = imageVectorBuild2;
            I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1206643929, 1157296644);
            boolean zChanged3 = composerImpl.changed(i18nImplM3);
            Object objNextSlot3 = composerImpl.nextSlot();
            if (zChanged3 || objNextSlot3 == obj3) {
                objNextSlot3 = i18nImplM3.RES.getString(R.string.i18n_proxy_name);
                composerImpl.updateValue(objNextSlot3);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            composableLambdaImpl.invoke(obj5, obj6, objNextSlot3, (Object) composerImpl, (Object) 3078);
            Object obj7 = Destination.Settings;
            ImageVector imageVectorBuild3 = Okio._settings;
            if (imageVectorBuild3 == null) {
                ImageVector.Builder builder5 = new ImageVector.Builder("Outlined.Settings", 24.0f, 24.0f, 24.0f, 24.0f);
                int i3 = VectorKt.$r8$clinit;
                SolidColor solidColor3 = new SolidColor(Color.Black);
                CertificatePinner.Builder builder6 = new CertificatePinner.Builder(0);
                builder6.moveTo(19.43f, 12.98f);
                builder6.curveToRelative(0.04f, -0.32f, 0.07f, -0.64f, 0.07f, -0.98f);
                builder6.curveToRelative(0.0f, -0.34f, -0.03f, -0.66f, -0.07f, -0.98f);
                builder6.lineToRelative(2.11f, -1.65f);
                builder6.curveToRelative(0.19f, -0.15f, 0.24f, -0.42f, 0.12f, -0.64f);
                builder6.lineToRelative(-2.0f, -3.46f);
                builder6.curveToRelative(-0.09f, -0.16f, -0.26f, -0.25f, -0.44f, -0.25f);
                builder6.curveToRelative(-0.06f, 0.0f, -0.12f, 0.01f, -0.17f, 0.03f);
                builder6.lineToRelative(-2.49f, 1.0f);
                builder6.curveToRelative(-0.52f, -0.4f, -1.08f, -0.73f, -1.69f, -0.98f);
                builder6.lineToRelative(-0.38f, -2.65f);
                builder6.curveTo(14.46f, 2.18f, 14.25f, 2.0f, 14.0f, 2.0f);
                builder6.horizontalLineToRelative(-4.0f);
                builder6.curveToRelative(-0.25f, 0.0f, -0.46f, 0.18f, -0.49f, 0.42f);
                builder6.lineToRelative(-0.38f, 2.65f);
                builder6.curveToRelative(-0.61f, 0.25f, -1.17f, 0.59f, -1.69f, 0.98f);
                builder6.lineToRelative(-2.49f, -1.0f);
                builder6.curveToRelative(-0.06f, -0.02f, -0.12f, -0.03f, -0.18f, -0.03f);
                builder6.curveToRelative(-0.17f, 0.0f, -0.34f, 0.09f, -0.43f, 0.25f);
                builder6.lineToRelative(-2.0f, 3.46f);
                builder6.curveToRelative(-0.13f, 0.22f, -0.07f, 0.49f, 0.12f, 0.64f);
                builder6.lineToRelative(2.11f, 1.65f);
                builder6.curveToRelative(-0.04f, 0.32f, -0.07f, 0.65f, -0.07f, 0.98f);
                builder6.curveToRelative(0.0f, 0.33f, 0.03f, 0.66f, 0.07f, 0.98f);
                builder6.lineToRelative(-2.11f, 1.65f);
                builder6.curveToRelative(-0.19f, 0.15f, -0.24f, 0.42f, -0.12f, 0.64f);
                builder6.lineToRelative(2.0f, 3.46f);
                builder6.curveToRelative(0.09f, 0.16f, 0.26f, 0.25f, 0.44f, 0.25f);
                builder6.curveToRelative(0.06f, 0.0f, 0.12f, -0.01f, 0.17f, -0.03f);
                builder6.lineToRelative(2.49f, -1.0f);
                builder6.curveToRelative(0.52f, 0.4f, 1.08f, 0.73f, 1.69f, 0.98f);
                builder6.lineToRelative(0.38f, 2.65f);
                builder6.curveToRelative(0.03f, 0.24f, 0.24f, 0.42f, 0.49f, 0.42f);
                builder6.horizontalLineToRelative(4.0f);
                builder6.curveToRelative(0.25f, 0.0f, 0.46f, -0.18f, 0.49f, -0.42f);
                builder6.lineToRelative(0.38f, -2.65f);
                builder6.curveToRelative(0.61f, -0.25f, 1.17f, -0.59f, 1.69f, -0.98f);
                builder6.lineToRelative(2.49f, 1.0f);
                builder6.curveToRelative(0.06f, 0.02f, 0.12f, 0.03f, 0.18f, 0.03f);
                builder6.curveToRelative(0.17f, 0.0f, 0.34f, -0.09f, 0.43f, -0.25f);
                builder6.lineToRelative(2.0f, -3.46f);
                builder6.curveToRelative(0.12f, -0.22f, 0.07f, -0.49f, -0.12f, -0.64f);
                builder6.lineToRelative(-2.11f, -1.65f);
                builder6.close();
                builder6.moveTo(17.45f, 11.27f);
                builder6.curveToRelative(0.04f, 0.31f, 0.05f, 0.52f, 0.05f, 0.73f);
                builder6.curveToRelative(0.0f, 0.21f, -0.02f, 0.43f, -0.05f, 0.73f);
                builder6.lineToRelative(-0.14f, 1.13f);
                builder6.lineToRelative(0.89f, 0.7f);
                builder6.lineToRelative(1.08f, 0.84f);
                builder6.lineToRelative(-0.7f, 1.21f);
                builder6.lineToRelative(-1.27f, -0.51f);
                builder6.lineToRelative(-1.04f, -0.42f);
                builder6.lineToRelative(-0.9f, 0.68f);
                builder6.curveToRelative(-0.43f, 0.32f, -0.84f, 0.56f, -1.25f, 0.73f);
                builder6.lineToRelative(-1.06f, 0.43f);
                builder6.lineToRelative(-0.16f, 1.13f);
                builder6.lineToRelative(-0.2f, 1.35f);
                builder6.horizontalLineToRelative(-1.4f);
                builder6.lineToRelative(-0.19f, -1.35f);
                builder6.lineToRelative(-0.16f, -1.13f);
                builder6.lineToRelative(-1.06f, -0.43f);
                builder6.curveToRelative(-0.43f, -0.18f, -0.83f, -0.41f, -1.23f, -0.71f);
                builder6.lineToRelative(-0.91f, -0.7f);
                builder6.lineToRelative(-1.06f, 0.43f);
                builder6.lineToRelative(-1.27f, 0.51f);
                builder6.lineToRelative(-0.7f, -1.21f);
                builder6.lineToRelative(1.08f, -0.84f);
                builder6.lineToRelative(0.89f, -0.7f);
                builder6.lineToRelative(-0.14f, -1.13f);
                builder6.curveToRelative(-0.03f, -0.31f, -0.05f, -0.54f, -0.05f, -0.74f);
                builder6.reflectiveCurveToRelative(0.02f, -0.43f, 0.05f, -0.73f);
                builder6.lineToRelative(0.14f, -1.13f);
                builder6.lineToRelative(-0.89f, -0.7f);
                builder6.lineToRelative(-1.08f, -0.84f);
                builder6.lineToRelative(0.7f, -1.21f);
                builder6.lineToRelative(1.27f, 0.51f);
                builder6.lineToRelative(1.04f, 0.42f);
                builder6.lineToRelative(0.9f, -0.68f);
                builder6.curveToRelative(0.43f, -0.32f, 0.84f, -0.56f, 1.25f, -0.73f);
                builder6.lineToRelative(1.06f, -0.43f);
                builder6.lineToRelative(0.16f, -1.13f);
                builder6.lineToRelative(0.2f, -1.35f);
                builder6.horizontalLineToRelative(1.39f);
                builder6.lineToRelative(0.19f, 1.35f);
                builder6.lineToRelative(0.16f, 1.13f);
                builder6.lineToRelative(1.06f, 0.43f);
                builder6.curveToRelative(0.43f, 0.18f, 0.83f, 0.41f, 1.23f, 0.71f);
                builder6.lineToRelative(0.91f, 0.7f);
                builder6.lineToRelative(1.06f, -0.43f);
                builder6.lineToRelative(1.27f, -0.51f);
                builder6.lineToRelative(0.7f, 1.21f);
                builder6.lineToRelative(-1.07f, 0.85f);
                builder6.lineToRelative(-0.89f, 0.7f);
                builder6.lineToRelative(0.14f, 1.13f);
                builder6.close();
                builder6.moveTo(12.0f, 8.0f);
                builder6.curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f);
                builder6.reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f);
                builder6.reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f);
                builder6.reflectiveCurveToRelative(-1.79f, -4.0f, -4.0f, -4.0f);
                builder6.close();
                builder6.moveTo(12.0f, 14.0f);
                builder6.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                builder6.reflectiveCurveToRelative(0.9f, -2.0f, 2.0f, -2.0f);
                builder6.reflectiveCurveToRelative(2.0f, 0.9f, 2.0f, 2.0f);
                builder6.reflectiveCurveToRelative(-0.9f, 2.0f, -2.0f, 2.0f);
                builder6.close();
                ImageVector.Builder.m323addPathoIyEayM$default(builder5, builder6.pins, 0, solidColor3, 1.0f, 2, 1.0f);
                imageVectorBuild3 = builder5.build();
                Okio._settings = imageVectorBuild3;
            }
            Object obj8 = imageVectorBuild3;
            I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl, -1516384402, 1157296644);
            boolean zChanged4 = composerImpl.changed(i18nImplM4);
            Object objNextSlot4 = composerImpl.nextSlot();
            if (zChanged4 || objNextSlot4 == obj3) {
                objNextSlot4 = i18nImplM4.RES.getString(R.string.i18n_settings_name);
                composerImpl.updateValue(objNextSlot4);
            }
            composerImpl.end(false);
            composerImpl.end(false);
            composableLambdaImpl.invoke(obj7, obj8, objNextSlot4, (Object) composerImpl, (Object) 3078);
            composerImpl.end(false);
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

        /* JADX INFO: renamed from: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$2, reason: invalid class name */
        public final class AnonymousClass2 extends Lambda implements Function3 {
            public final /* synthetic */ MutableState $current$delegate;
            public final /* synthetic */ int $r8$classId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public /* synthetic */ AnonymousClass2(MutableState mutableState, int i) {
                super(3);
                this.$r8$classId = i;
                this.$current$delegate = mutableState;
            }

            public static final void invoke$lambda$3$lambda$2$TypeSelector(Composer composer, ImageVector imageVector, String str, Function0 function0, boolean z) {
                ComposerImpl composerImpl = (ComposerImpl) composer;
                composerImpl.startReplaceableGroup(57532495);
                int i = 0;
                int i2 = 3;
                ResultKt.m550LabeledIconButtonvRFhKjU(function0, z, SizeKt.m56defaultMinSizeVpY3zN4$default(Modifier.Companion.$$INSTANCE, 100, 0.0f, 2), 0L, 0L, Okio.composableLambda(composerImpl, 465335009, new C00181.C00192(imageVector, str, i, i2)), Okio.composableLambda(composerImpl, 89501538, new C00181.AnonymousClass3(i, i2, str)), composerImpl, 1769856, 24);
                composerImpl.end(false);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x01a2  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x01cc  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x01e6  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x02f5  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x03c2  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x0408  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r33, java.lang.Object r34, java.lang.Object r35) {
                /*
                    Method dump skipped, instruction units count: 1092
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.MainPageKt.AnonymousClass1.AnonymousClass2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: renamed from: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$2$1, reason: invalid class name and collision with other inner class name */
            public final class C00181 extends Lambda implements Function5 {
                public final /* synthetic */ Object $current$delegate;
                public final /* synthetic */ int $r8$classId;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public /* synthetic */ C00181(int i, Object obj) {
                    super(5);
                    this.$r8$classId = i;
                    this.$current$delegate = obj;
                }

                /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
                @Override // kotlin.jvm.functions.Function5
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invoke(java.lang.Object r24, java.lang.Object r25, java.lang.Object r26, java.lang.Object r27, java.lang.Object r28) {
                    /*
                        Method dump skipped, instruction units count: 292
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.MainPageKt.AnonymousClass1.AnonymousClass2.C00181.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }

                /* JADX INFO: renamed from: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$2$1$2, reason: invalid class name and collision with other inner class name */
                public final class C00192 extends Lambda implements Function2 {
                    public final /* synthetic */ int $$dirty;
                    public final /* synthetic */ ImageVector $icon;
                    public final /* synthetic */ String $name;
                    public final /* synthetic */ int $r8$classId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ C00192(ImageVector imageVector, String str, int i, int i2) {
                        super(2);
                        this.$r8$classId = i2;
                        this.$icon = imageVector;
                        this.$name = str;
                        this.$$dirty = i;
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

                    public final void invoke(Composer composer, int i) {
                        int i2 = this.$r8$classId;
                        int i3 = this.$$dirty;
                        switch (i2) {
                            case 0:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl = (ComposerImpl) composer;
                                    if (composerImpl.getSkipping()) {
                                        composerImpl.skipToGroupEnd();
                                    }
                                }
                                int i4 = i3 >> 3;
                                IconKt.m137Iconww6aTOc(this.$icon, this.$name, (Modifier) null, 0L, composer, (i4 & 14) | (i4 & 112), 12);
                                break;
                            case 1:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                                    if (composerImpl2.getSkipping()) {
                                        composerImpl2.skipToGroupEnd();
                                    }
                                }
                                int i5 = i3 >> 3;
                                IconKt.m137Iconww6aTOc(this.$icon, this.$name, (Modifier) null, 0L, composer, (i5 & 14) | (i5 & 112), 12);
                                break;
                            case 2:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                                    if (composerImpl3.getSkipping()) {
                                        composerImpl3.skipToGroupEnd();
                                    }
                                }
                                int i6 = i3 >> 3;
                                IconKt.m137Iconww6aTOc(this.$icon, this.$name, (Modifier) null, 0L, composer, (i6 & 14) | (i6 & 112), 12);
                                break;
                            default:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                                    if (composerImpl4.getSkipping()) {
                                        composerImpl4.skipToGroupEnd();
                                    }
                                }
                                int i7 = i3 >> 6;
                                IconKt.m137Iconww6aTOc(this.$icon, this.$name, SizeKt.m58size3ABfNKs(Modifier.Companion.$$INSTANCE, 36), 0L, composer, (i7 & 14) | 384 | (i7 & 112), 8);
                                break;
                        }
                    }
                }

                /* JADX INFO: renamed from: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$2$1$3, reason: invalid class name */
                public final class AnonymousClass3 extends Lambda implements Function2 {
                    public final /* synthetic */ int $$dirty;
                    public final /* synthetic */ String $name;
                    public final /* synthetic */ int $r8$classId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public /* synthetic */ AnonymousClass3(int i, int i2, String str) {
                        super(2);
                        this.$r8$classId = i2;
                        this.$name = str;
                        this.$$dirty = i;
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

                    public final void invoke(Composer composer, int i) {
                        int i2 = this.$r8$classId;
                        int i3 = this.$$dirty;
                        switch (i2) {
                            case 0:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl = (ComposerImpl) composer;
                                    if (composerImpl.getSkipping()) {
                                        composerImpl.skipToGroupEnd();
                                    }
                                }
                                TextKt.m161TextfLXpl1I(this.$name, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, (i3 >> 6) & 14, 0, 65534);
                                break;
                            case 1:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                                    if (composerImpl2.getSkipping()) {
                                        composerImpl2.skipToGroupEnd();
                                    }
                                }
                                TextKt.m161TextfLXpl1I(this.$name, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, (i3 >> 6) & 14, 0, 65534);
                                break;
                            case 2:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                                    if (composerImpl3.getSkipping()) {
                                        composerImpl3.skipToGroupEnd();
                                    }
                                }
                                TextKt.m161TextfLXpl1I(this.$name, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, (i3 >> 6) & 14, 0, 65534);
                                break;
                            default:
                                if ((i & 11) == 2) {
                                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                                    if (composerImpl4.getSkipping()) {
                                        composerImpl4.skipToGroupEnd();
                                    }
                                }
                                TextKt.m161TextfLXpl1I(this.$name, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, ((Typography) ((ComposerImpl) composer).consume(TypographyKt.LocalTypography)).labelLarge, composer, (i3 >> 9) & 14, 0, 32766);
                                break;
                        }
                    }
                }

                public final void invoke(int i, Density density, LayoutDirection layoutDirection, int[] iArr, int[] iArr2) {
                    int i2 = this.$r8$classId;
                    Object obj = this.$current$delegate;
                    switch (i2) {
                        case 1:
                            ((Arrangement.Vertical) obj).arrange(density, i, iArr, iArr2);
                            break;
                        default:
                            ((Arrangement.Horizontal) obj).arrange(i, density, layoutDirection, iArr, iArr2);
                            break;
                    }
                }
            }
        }

        /* JADX WARN: Type inference failed for: r0v11, types: [com.github.kr328.clash.app.main.MainPageKt$MainPage$1$1$1$1, kotlin.jvm.internal.Lambda] */
        public final void invoke(Composer composer, int i) {
            boolean z;
            Orientation orientation;
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            int i2 = 0;
            int i3 = this.$r8$classId;
            int i4 = 6;
            int i5 = 1;
            final MutableState mutableState = this.$current$delegate;
            switch (i3) {
                case 0:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl = (ComposerImpl) composer;
                        if (composerImpl.getSkipping()) {
                            composerImpl.skipToGroupEnd();
                            return;
                        }
                    }
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    int iOrdinal = ((AppLayout) composerImpl2.consume(AppLayoutKt.LocalAppLayout)).ordinal();
                    Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1 || iOrdinal == 2) {
                            composerImpl2.startReplaceableGroup(-705713319);
                            LayoutInsets layoutInsets = LayoutInsets.Zero;
                            NavigationRailKt.m138NavigationRailqi6gXK8(Sui.padding(companion, MainApp.Companion.getCurrent(composer).asPaddingValues(composer)), 0L, 0L, null, null, Okio.composableLambda(composer, -904512375, new AnonymousClass2(mutableState, i2)), composer, 196608, 30);
                        } else {
                            composerImpl2.startReplaceableGroup(-705712655);
                        }
                        composerImpl2.end(false);
                        return;
                    }
                    composerImpl2.startReplaceableGroup(-705714337);
                    long jM125getPrimaryContainer0d7_KjU = ((ColorScheme) composerImpl2.consume(ColorSchemeKt.LocalColorScheme)).m125getPrimaryContainer0d7_KjU();
                    Modifier modifierM609backgroundbw27NRU$default = Okio.m609backgroundbw27NRU$default(companion, Matrix.Color(Color.m257getRedimpl(jM125getPrimaryContainer0d7_KjU), Color.m256getGreenimpl(jM125getPrimaryContainer0d7_KjU), Color.m254getBlueimpl(jM125getPrimaryContainer0d7_KjU), 0.95f, Color.m255getColorSpaceimpl(jM125getPrimaryContainer0d7_KjU)));
                    composerImpl2.startReplaceableGroup(733328855);
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.Companion.TopStart, false, composer);
                    composerImpl2.startReplaceableGroup(-1323940314);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.LocalDensity;
                    Density density = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal2 = CompositionLocalsKt.LocalLayoutDirection;
                    LayoutDirection layoutDirection = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                    StaticProvidableCompositionLocal staticProvidableCompositionLocal3 = CompositionLocalsKt.LocalViewConfiguration;
                    ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM609backgroundbw27NRU$default);
                    boolean z2 = composerImpl2.applier instanceof Applier;
                    if (!z2) {
                        _UtilKt.invalidApplier();
                        throw null;
                    }
                    composerImpl2.startReusableNode();
                    if (composerImpl2.inserting) {
                        composerImpl2.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl2.useNode();
                    }
                    composerImpl2.reusing = false;
                    CombinedModifier.AnonymousClass1 anonymousClass1 = ComposeUiNode.Companion.SetMeasurePolicy;
                    _UtilKt.m659setimpl(composer, measurePolicyRememberBoxMeasurePolicy, anonymousClass1);
                    CombinedModifier.AnonymousClass1 anonymousClass12 = ComposeUiNode.Companion.SetDensity;
                    _UtilKt.m659setimpl(composer, density, anonymousClass12);
                    CombinedModifier.AnonymousClass1 anonymousClass13 = ComposeUiNode.Companion.SetLayoutDirection;
                    _UtilKt.m659setimpl(composer, layoutDirection, anonymousClass13);
                    CombinedModifier.AnonymousClass1 anonymousClass14 = ComposeUiNode.Companion.SetViewConfiguration;
                    _UtilKt.m659setimpl(composer, viewConfiguration, anonymousClass14);
                    composerImpl2.enableReusing();
                    composableLambdaImplMaterializerOf.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                    composerImpl2.startReplaceableGroup(2058660585);
                    Modifier modifierM57height3ABfNKs = SizeKt.m57height3ABfNKs(Sui.padding(companion, LayoutInsets.m541copya9UjIt4$default((LayoutInsets) composerImpl2.consume(InsetsKt.LocalLayoutInsets), 0.0f, 0, 0.0f, 0.0f, 13).asPaddingValues(composer)), 80);
                    composerImpl2.startReplaceableGroup(693286680);
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.Start, Alignment.Companion.Top, composer);
                    composerImpl2.startReplaceableGroup(-1323940314);
                    Density density2 = (Density) composerImpl2.consume(staticProvidableCompositionLocal);
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl2.consume(staticProvidableCompositionLocal2);
                    ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl2.consume(staticProvidableCompositionLocal3);
                    ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(modifierM57height3ABfNKs);
                    if (z2) {
                        composerImpl2.startReusableNode();
                        if (composerImpl2.inserting) {
                            composerImpl2.createNode(shapesKt$LocalShapes$1);
                        } else {
                            composerImpl2.useNode();
                        }
                        composerImpl2.reusing = false;
                        _UtilKt.m659setimpl(composer, measurePolicyRowMeasurePolicy, anonymousClass1);
                        _UtilKt.m659setimpl(composer, density2, anonymousClass12);
                        _UtilKt.m659setimpl(composer, layoutDirection2, anonymousClass13);
                        _UtilKt.m659setimpl(composer, viewConfiguration2, anonymousClass14);
                        composerImpl2.enableReusing();
                        composableLambdaImplMaterializerOf2.invoke((Object) new SkippableUpdater(composer), (Object) composer, (Object) 0);
                        composerImpl2.startReplaceableGroup(2058660585);
                        invoke$NavigationItems(Okio.composableLambda(composer, 295735744, new Function5() { // from class: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$1$1$1
                            {
                                super(5);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
                            @Override // kotlin.jvm.functions.Function5
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23, java.lang.Object r24, java.lang.Object r25) {
                                /*
                                    Method dump skipped, instruction units count: 209
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.github.kr328.clash.app.main.MainPageKt$MainPage$1$1$1$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                            }
                        }), composer);
                        composerImpl2.end(false);
                        composerImpl2.end(true);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, false, false, true);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl2, false, false, false);
                        return;
                    }
                    _UtilKt.invalidApplier();
                    throw null;
                case 1:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl3 = (ComposerImpl) composer;
                        if (composerImpl3.getSkipping()) {
                            composerImpl3.skipToGroupEnd();
                            return;
                        }
                    }
                    MutableState mutableStateCreateViewModel = Utf8.createViewModel(MainPageKt$MainPage$2$1$proxyData$2.INSTANCE, composer);
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    composerImpl4.startReplaceableGroup(-492369756);
                    Object objNextSlot = composerImpl4.nextSlot();
                    if (objNextSlot == artificialStackFrames) {
                        objNextSlot = new PagerState(0);
                        composerImpl4.updateValue(objNextSlot);
                    }
                    composerImpl4.end(false);
                    PagerState pagerState = (PagerState) objNextSlot;
                    pagerState.currentPage$delegate.setValue(Integer.valueOf(((Destination) mutableState.getValue()).ordinal()));
                    int iOrdinal2 = ((AppLayout) composerImpl4.consume(AppLayoutKt.LocalAppLayout)).ordinal();
                    if (iOrdinal2 == 0) {
                        orientation = Orientation.Horizontal;
                    } else {
                        if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                            throw new StartupException();
                        }
                        orientation = Orientation.Vertical;
                    }
                    Orientation orientation2 = orientation;
                    composerImpl4.startReplaceableGroup(1157296644);
                    boolean zChanged = composerImpl4.changed(mutableStateCreateViewModel);
                    Object objNextSlot2 = composerImpl4.nextSlot();
                    if (zChanged || objNextSlot2 == artificialStackFrames) {
                        objNextSlot2 = new MagnifierKt$magnifier$4$4$1(mutableStateCreateViewModel, i4);
                        composerImpl4.updateValue(objNextSlot2);
                    }
                    composerImpl4.end(false);
                    ResultKt.Pager(pagerState, null, orientation2, (Function1) objNextSlot2, composerImpl4, 0, 2);
                    return;
                case 2:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl5 = (ComposerImpl) composer;
                        if (composerImpl5.getSkipping()) {
                            composerImpl5.skipToGroupEnd();
                            return;
                        }
                    }
                    SnackbarKt.BottomSnackbarHost(Okio.composableLambda(composer, -2036774106, new AnonymousClass1(mutableState, i5)), composer, 6);
                    return;
                case 3:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl6 = (ComposerImpl) composer;
                        if (composerImpl6.getSkipping()) {
                            composerImpl6.skipToGroupEnd();
                            return;
                        }
                    }
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    composerImpl7.startReplaceableGroup(1157296644);
                    boolean zChanged2 = composerImpl7.changed(mutableState);
                    Object objNextSlot3 = composerImpl7.nextSlot();
                    if (zChanged2 || objNextSlot3 == artificialStackFrames) {
                        objNextSlot3 = _BOUNDARY$$ExternalSyntheticOutline0.m(mutableState, 27, composerImpl7);
                    }
                    composerImpl7.end(false);
                    ActualKt.TextButton((Function0) objNextSlot3, null, false, null, null, null, null, null, null, ComposableSingletons$TextFieldKt.f193lambda3, composerImpl7, 805306368, 510);
                    return;
                default:
                    if ((i & 11) == 2) {
                        ComposerImpl composerImpl8 = (ComposerImpl) composer;
                        if (composerImpl8.getSkipping()) {
                            composerImpl8.skipToGroupEnd();
                            return;
                        }
                    }
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    composerImpl9.startReplaceableGroup(1157296644);
                    boolean zChanged3 = composerImpl9.changed(mutableState);
                    Object objNextSlot4 = composerImpl9.nextSlot();
                    if (zChanged3 || objNextSlot4 == artificialStackFrames) {
                        z = false;
                        objNextSlot4 = new UniqueListKt$UniqueList$3$2$1$1(mutableState, 0);
                        composerImpl9.updateValue(objNextSlot4);
                    } else {
                        z = false;
                    }
                    composerImpl9.end(z);
                    ActualKt.TextButton((Function0) objNextSlot4, null, false, null, null, null, null, null, null, ComposableSingletons$UniqueListKt.f197lambda3, composerImpl9, 805306368, 510);
                    return;
            }
        }
    }

    static {
        List list;
        Destination destination = Destination.Overview;
        switch (Destination.Companion.$r8$classId) {
            case 10:
                list = Destination.available;
                break;
            default:
                list = Category.available;
                break;
        }
        PropDestination = new Property.EnumProperty("main.destination", destination, list);
    }

    public static final void MainPage(Composer composer, int i) {
        ComposerImpl composerImpl = (ComposerImpl) composer;
        composerImpl.startRestartGroup(-522030527);
        if (i == 0 && composerImpl.getSkipping()) {
            composerImpl.skipToGroupEnd();
        } else {
            StoreProvider storeProvider = (StoreProvider) composerImpl.consume(StoreProviderKt.LocalStoreProvider);
            composerImpl.startReplaceableGroup(-492369756);
            Object objNextSlot = composerImpl.nextSlot();
            ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
            Property.EnumProperty enumProperty = PropDestination;
            if (objNextSlot == artificialStackFrames) {
                objNextSlot = _UtilKt.mutableStateOf$default(enumProperty.get(storeProvider));
                composerImpl.updateValue(objNextSlot);
            }
            composerImpl.end(false);
            MutableState mutableState = (MutableState) objNextSlot;
            enumProperty.put(storeProvider, (Destination) mutableState.getValue());
            Okio.MainPageLayout(Okio.composableLambda(composerImpl, 1325847296, new AnonymousClass1(mutableState, 0)), Okio.composableLambda(composerImpl, 884092801, new AnonymousClass1(mutableState, 2)), composerImpl, 54);
        }
        RecomposeScopeImpl recomposeScopeImplEndRestartGroup = composerImpl.endRestartGroup();
        if (recomposeScopeImplEndRestartGroup == null) {
            return;
        }
        recomposeScopeImplEndRestartGroup.block = new AppKt$App$2(i, 1);
    }
}
