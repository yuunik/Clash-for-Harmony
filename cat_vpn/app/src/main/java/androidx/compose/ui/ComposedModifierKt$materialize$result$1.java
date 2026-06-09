package androidx.compose.ui;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.Arrangement$Center$1;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ShapesKt$LocalShapes$1;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.startup.StartupException;
import com.github.kr328.clash.MainApp;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.api.Network$Outbound;
import com.github.kr328.clash.app.api.Profiles;
import com.github.kr328.clash.app.pref.ColorMode;
import com.github.kr328.clash.app.shell.ShellFile;
import com.github.kr328.clash.app.util.UnitType;
import com.github.kr328.clash.i18n.I18n;
import com.github.kr328.clash.i18n.I18nImpl;
import j$.time.DateTimeException;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.time.format.FormatStyle;
import java.text.NumberFormat;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.TimeZone;
import okhttp3.CertificatePinner;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class ComposedModifierKt$materialize$result$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object $this_materialize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ComposedModifierKt$materialize$result$1(int i, Object obj) {
        super(2);
        this.$r8$classId = i;
        this.$this_materialize = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0181  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.ComposedModifierKt$materialize$result$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
    public final long m178invoke5SAbXVA(long j, LayoutDirection layoutDirection) {
        int i = this.$r8$classId;
        Object obj = this.$this_materialize;
        switch (i) {
            case 2:
                return ResultKt.IntOffset(0, ResultKt.roundToInt((1 + ((BiasAlignment.Vertical) ((Alignment.Vertical) obj)).bias) * ((IntSize.m468getHeightimpl(j) - 0) / 2.0f)));
            case 3:
                return ((BiasAlignment) ((Alignment) obj)).m177alignKFBX0sM(0L, j, layoutDirection);
            default:
                return ResultKt.IntOffset(((BiasAlignment.Horizontal) ((Alignment.Horizontal) obj)).align(0, (int) (j >> 32), layoutDirection), 0);
        }
    }

    public final void invoke(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames;
        Pair pair;
        String string;
        boolean z;
        ImageVector imageVector;
        String str;
        String str2;
        ArtificialStackFrames artificialStackFrames2 = Alignment.Companion.Empty;
        int i2 = this.$r8$classId;
        Object obj = this.$this_materialize;
        switch (i2) {
            case 8:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        return;
                    }
                }
                ((AbstractComposeView) obj).Content(composer, 8);
                return;
            case 9:
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                        return;
                    }
                }
                ComposerImpl composerImpl3 = (ComposerImpl) composer;
                if (((Network$Outbound) obj).ipv6) {
                    I18nImpl i18nImplM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, -1458662425, composerImpl3, 1182033633, 1157296644);
                    boolean zChanged = composerImpl3.changed(i18nImplM);
                    Object objNextSlot = composerImpl3.nextSlot();
                    if (zChanged || objNextSlot == artificialStackFrames2) {
                        objNextSlot = i18nImplM.RES.getString(R.string.i18n_settings_network_outbound_ipv6_summary_enable);
                        composerImpl3.updateValue(objNextSlot);
                    }
                    composerImpl3.end(false);
                    str2 = (String) objNextSlot;
                    composerImpl3.end(false);
                } else {
                    I18nImpl i18nImplM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl3, -1458662308, composerImpl3, 342541304, 1157296644);
                    boolean zChanged2 = composerImpl3.changed(i18nImplM2);
                    Object objNextSlot2 = composerImpl3.nextSlot();
                    if (zChanged2 || objNextSlot2 == artificialStackFrames2) {
                        objNextSlot2 = i18nImplM2.RES.getString(R.string.i18n_settings_network_outbound_ipv6_summary_disable);
                        composerImpl3.updateValue(objNextSlot2);
                    }
                    composerImpl3.end(false);
                    str2 = (String) objNextSlot2;
                    composerImpl3.end(false);
                }
                TextKt.m161TextfLXpl1I(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl3, 0, 0, 65534);
                composerImpl3.end(false);
                return;
            case 10:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        return;
                    }
                }
                Modifier modifierM679paddingVpY3zN4$default = Sui.m679paddingVpY3zN4$default(SizeKt.FillWholeMaxWidth, 2, 0.0f, 2);
                Arrangement$Center$1 arrangement$Center$1 = Arrangement.SpaceBetween;
                BiasAlignment.Vertical vertical = Alignment.Companion.CenterVertically;
                Profiles.Profile.UserInfo userInfo = (Profiles.Profile.UserInfo) obj;
                ComposerImpl composerImpl5 = (ComposerImpl) composer;
                composerImpl5.startReplaceableGroup(693286680);
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement$Center$1, vertical, composerImpl5);
                composerImpl5.startReplaceableGroup(-1323940314);
                Density density = (Density) composerImpl5.consume(CompositionLocalsKt.LocalDensity);
                LayoutDirection layoutDirection = (LayoutDirection) composerImpl5.consume(CompositionLocalsKt.LocalLayoutDirection);
                ViewConfiguration viewConfiguration = (ViewConfiguration) composerImpl5.consume(CompositionLocalsKt.LocalViewConfiguration);
                ComposeUiNode.Companion.getClass();
                ShapesKt$LocalShapes$1 shapesKt$LocalShapes$1 = ComposeUiNode.Companion.Constructor;
                ComposableLambdaImpl composableLambdaImplMaterializerOf = LayoutKt.materializerOf(modifierM679paddingVpY3zN4$default);
                if (composerImpl5.applier instanceof Applier) {
                    composerImpl5.startReusableNode();
                    if (composerImpl5.inserting) {
                        composerImpl5.createNode(shapesKt$LocalShapes$1);
                    } else {
                        composerImpl5.useNode();
                    }
                    composerImpl5.reusing = false;
                    _UtilKt.m659setimpl(composerImpl5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                    _UtilKt.m659setimpl(composerImpl5, density, ComposeUiNode.Companion.SetDensity);
                    _UtilKt.m659setimpl(composerImpl5, layoutDirection, ComposeUiNode.Companion.SetLayoutDirection);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, viewConfiguration, ComposeUiNode.Companion.SetViewConfiguration, composerImpl5, composableLambdaImplMaterializerOf, composerImpl5, 0, 2058660585);
                    long j = userInfo.upload + userInfo.download;
                    NumberFormat numberFormat = com.github.kr328.clash.app.util.SizeKt.decimalFormatter;
                    composerImpl5.startReplaceableGroup(255355751);
                    I18nImpl i18nImpl = ((I18n) composerImpl5.consume(com.github.kr328.clash.app.text.TextKt.LocalI18n)).IMPL;
                    TextStyle textStyle = (TextStyle) composerImpl5.consume(TextKt.LocalTextStyle);
                    long j2 = userInfo.total;
                    Object[] objArr = {new ULong(j), new ULong(j2), textStyle, new I18n(i18nImpl)};
                    composerImpl5.startReplaceableGroup(-568225417);
                    int i3 = 0;
                    boolean zChanged3 = false;
                    for (int i4 = 4; i3 < i4; i4 = 4) {
                        zChanged3 |= composerImpl5.changed(objArr[i3]);
                        i3++;
                    }
                    Object objNextSlot3 = composerImpl5.nextSlot();
                    if (zChanged3 || objNextSlot3 == artificialStackFrames2) {
                        List list = UnitType.units;
                        UnitType unitTypeM509pickVKZWuLQ = MainApp.Companion.m509pickVKZWuLQ(j);
                        UnitType unitTypeM509pickVKZWuLQ2 = MainApp.Companion.m509pickVKZWuLQ(j2);
                        artificialStackFrames = artificialStackFrames2;
                        if (Long.compare(unitTypeM509pickVKZWuLQ.minBytes ^ Long.MIN_VALUE, unitTypeM509pickVKZWuLQ2.minBytes ^ Long.MIN_VALUE) <= 0) {
                            unitTypeM509pickVKZWuLQ = unitTypeM509pickVKZWuLQ2;
                        }
                        if (unitTypeM509pickVKZWuLQ == UnitType.Bytes) {
                            pair = new Pair(Integer.valueOf((int) j), Integer.valueOf((int) j2));
                        } else {
                            pair = new Pair(Double.valueOf(UnsignedKt.ulongToDouble(j) / UnsignedKt.ulongToDouble(unitTypeM509pickVKZWuLQ.minBytes)), Double.valueOf(UnsignedKt.ulongToDouble(j2) / UnsignedKt.ulongToDouble(unitTypeM509pickVKZWuLQ.minBytes)));
                        }
                        int iOrdinal = unitTypeM509pickVKZWuLQ.ordinal();
                        if (iOrdinal == 0) {
                            string = i18nImpl.RES.getString(R.string.i18n_unit_tib);
                        } else if (iOrdinal == 1) {
                            string = i18nImpl.RES.getString(R.string.i18n_unit_gib);
                        } else if (iOrdinal == 2) {
                            string = i18nImpl.RES.getString(R.string.i18n_unit_mib);
                        } else if (iOrdinal == 3) {
                            string = i18nImpl.RES.getString(R.string.i18n_unit_kib);
                        } else if (iOrdinal == 4) {
                            string = i18nImpl.RES.getString(R.string.i18n_unit_bytes);
                        } else {
                            throw new StartupException();
                        }
                        AnnotatedString.Builder builder = new AnnotatedString.Builder();
                        NumberFormat numberFormat2 = com.github.kr328.clash.app.util.SizeKt.decimalFormatter;
                        builder.append(numberFormat2.format(pair.first));
                        builder.append("/");
                        builder.append(numberFormat2.format(pair.second));
                        builder.append(" ");
                        long j3 = textStyle.spanStyle.fontSize;
                        _UtilKt.m655checkArithmeticR2X_6o(j3);
                        long jPack = _UtilKt.pack(TextUnit.m473getValueimpl(j3) / 4, TextUnit.m471getRawTypeimpl(j3));
                        _UtilKt.m655checkArithmeticR2X_6o(jPack);
                        int iPushStyle = builder.pushStyle(new SpanStyle(0L, _UtilKt.pack(TextUnit.m473getValueimpl(jPack) * 3, TextUnit.m471getRawTypeimpl(jPack)), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, 16381));
                        try {
                            builder.append(string);
                            builder.pop(iPushStyle);
                            objNextSlot3 = builder.toAnnotatedString();
                            composerImpl5.updateValue(objNextSlot3);
                        } catch (Throwable th) {
                            builder.pop(iPushStyle);
                            throw th;
                        }
                    } else {
                        artificialStackFrames = artificialStackFrames2;
                    }
                    composerImpl5.end(false);
                    composerImpl5.end(false);
                    TextKt.m160Text4IGK_g((AnnotatedString) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, null, composerImpl5, 0, 0, 131070);
                    composerImpl5.startReplaceableGroup(1157296644);
                    boolean zChanged4 = composerImpl5.changed(userInfo);
                    Object objNextSlot4 = composerImpl5.nextSlot();
                    if (zChanged4 || objNextSlot4 == artificialStackFrames) {
                        DateTimeFormatter dateTimeFormatterOfLocalizedDate = DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT);
                        TimeZone.Companion.getClass();
                        try {
                            objNextSlot4 = dateTimeFormatterOfLocalizedDate.format(LocalDateTime.ofInstant(userInfo.expireAt.value, TimeZone.Companion.ofZone$kotlinx_datetime(ZoneId.systemDefault()).zoneId));
                            composerImpl5.updateValue(objNextSlot4);
                        } catch (DateTimeException e) {
                            throw new StartupException(e, 5);
                        }
                    }
                    composerImpl5.end(false);
                    TextKt.m161TextfLXpl1I((String) objNextSlot4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl5, 0, 0, 65534);
                    _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl5, false, true, false, false);
                    return;
                }
                _UtilKt.invalidApplier();
                throw null;
            case 11:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl6 = (ComposerImpl) composer;
                    if (composerImpl6.getSkipping()) {
                        composerImpl6.skipToGroupEnd();
                        return;
                    }
                }
                ShellFile shellFile = (ShellFile) obj;
                Modifier.Companion companion = Modifier.Companion.$$INSTANCE;
                ComposerImpl composerImpl7 = (ComposerImpl) composer;
                if (shellFile != null) {
                    composerImpl7.startReplaceableGroup(429326160);
                    BiasAlignment.Horizontal horizontal = Alignment.Companion.CenterHorizontally;
                    composerImpl7.startReplaceableGroup(-483455358);
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.Top, horizontal, composerImpl7);
                    composerImpl7.startReplaceableGroup(-1323940314);
                    Density density2 = (Density) composerImpl7.consume(CompositionLocalsKt.LocalDensity);
                    LayoutDirection layoutDirection2 = (LayoutDirection) composerImpl7.consume(CompositionLocalsKt.LocalLayoutDirection);
                    ViewConfiguration viewConfiguration2 = (ViewConfiguration) composerImpl7.consume(CompositionLocalsKt.LocalViewConfiguration);
                    ComposeUiNode.Companion.getClass();
                    ShapesKt$LocalShapes$1 shapesKt$LocalShapes$12 = ComposeUiNode.Companion.Constructor;
                    ComposableLambdaImpl composableLambdaImplMaterializerOf2 = LayoutKt.materializerOf(companion);
                    if (composerImpl7.applier instanceof Applier) {
                        composerImpl7.startReusableNode();
                        if (composerImpl7.inserting) {
                            composerImpl7.createNode(shapesKt$LocalShapes$12);
                        } else {
                            composerImpl7.useNode();
                        }
                        composerImpl7.reusing = false;
                        _UtilKt.m659setimpl(composerImpl7, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.SetMeasurePolicy);
                        _UtilKt.m659setimpl(composerImpl7, density2, ComposeUiNode.Companion.SetDensity);
                        _UtilKt.m659setimpl(composerImpl7, layoutDirection2, ComposeUiNode.Companion.SetLayoutDirection);
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, viewConfiguration2, ComposeUiNode.Companion.SetViewConfiguration, composerImpl7, composableLambdaImplMaterializerOf2, composerImpl7, 0, 2058660585);
                        ImageVector imageVector2 = UnsignedKt._filePresent;
                        if (imageVector2 != null) {
                            imageVector = imageVector2;
                        } else {
                            ImageVector.Builder builder2 = new ImageVector.Builder("Outlined.FilePresent", 24.0f, 24.0f, 24.0f, 24.0f);
                            int i5 = VectorKt.$r8$clinit;
                            SolidColor solidColor = new SolidColor(Color.Black);
                            CertificatePinner.Builder builder3 = new CertificatePinner.Builder(0);
                            builder3.moveTo(14.0f, 2.0f);
                            builder3.horizontalLineTo(6.0f);
                            builder3.curveTo(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
                            builder3.verticalLineToRelative(16.0f);
                            builder3.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            builder3.horizontalLineToRelative(12.0f);
                            builder3.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            builder3.verticalLineTo(8.0f);
                            builder3.lineTo(14.0f, 2.0f);
                            builder3.close();
                            builder3.moveTo(18.0f, 20.0f);
                            builder3.horizontalLineTo(6.0f);
                            builder3.verticalLineTo(4.0f);
                            builder3.horizontalLineToRelative(8.0f);
                            builder3.verticalLineToRelative(4.0f);
                            builder3.horizontalLineToRelative(4.0f);
                            builder3.verticalLineTo(20.0f);
                            builder3.close();
                            builder3.moveTo(12.0f, 17.0f);
                            builder3.lineTo(12.0f, 17.0f);
                            builder3.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                            builder3.lineToRelative(0.0f, -5.5f);
                            builder3.curveTo(10.0f, 9.22f, 10.22f, 9.0f, 10.5f, 9.0f);
                            builder3.horizontalLineToRelative(0.0f);
                            builder3.curveTo(10.78f, 9.0f, 11.0f, 9.22f, 11.0f, 9.5f);
                            builder3.verticalLineTo(15.0f);
                            builder3.horizontalLineToRelative(2.0f);
                            builder3.verticalLineTo(9.5f);
                            builder3.curveTo(13.0f, 8.12f, 11.88f, 7.0f, 10.5f, 7.0f);
                            builder3.horizontalLineToRelative(0.0f);
                            builder3.curveTo(9.12f, 7.0f, 8.0f, 8.12f, 8.0f, 9.5f);
                            builder3.lineTo(8.0f, 15.0f);
                            builder3.curveToRelative(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
                            builder3.horizontalLineToRelative(0.0f);
                            builder3.curveToRelative(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
                            builder3.verticalLineToRelative(-4.0f);
                            builder3.horizontalLineToRelative(-2.0f);
                            builder3.verticalLineToRelative(4.0f);
                            builder3.curveTo(14.0f, 16.1f, 13.1f, 17.0f, 12.0f, 17.0f);
                            builder3.close();
                            ImageVector.Builder.m323addPathoIyEayM$default(builder2, builder3.pins, 0, solidColor, 1.0f, 2, 1.0f);
                            ImageVector imageVectorBuild = builder2.build();
                            UnsignedKt._filePresent = imageVectorBuild;
                            imageVector = imageVectorBuild;
                        }
                        I18nImpl i18nImplM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, -2024571973, 1157296644);
                        boolean zChanged5 = composerImpl7.changed(i18nImplM3);
                        Object objNextSlot5 = composerImpl7.nextSlot();
                        if (zChanged5 || objNextSlot5 == artificialStackFrames2) {
                            objNextSlot5 = i18nImplM3.RES.getString(R.string.i18n_profiles_create_profile_file);
                            composerImpl7.updateValue(objNextSlot5);
                        }
                        composerImpl7.end(false);
                        composerImpl7.end(false);
                        IconKt.m137Iconww6aTOc(imageVector, (String) objNextSlot5, SizeKt.m58size3ABfNKs(companion, 40), 0L, composerImpl7, 384, 8);
                        Sui.Spacer(SizeKt.m57height3ABfNKs(companion, 5), composerImpl7, 6);
                        String lastPathSegment = shellFile.uri.getLastPathSegment();
                        if (lastPathSegment == null) {
                            lastPathSegment = "unknown";
                        }
                        TextKt.m161TextfLXpl1I(lastPathSegment, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl7, 0, 0, 65534);
                        z = false;
                        _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, false, true, false, false);
                    } else {
                        _UtilKt.invalidApplier();
                        throw null;
                    }
                } else {
                    composerImpl7.startReplaceableGroup(429326634);
                    ImageVector add = _UtilKt.getAdd();
                    I18nImpl i18nImplM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl7, -1042037898, 1157296644);
                    boolean zChanged6 = composerImpl7.changed(i18nImplM4);
                    Object objNextSlot6 = composerImpl7.nextSlot();
                    if (zChanged6 || objNextSlot6 == artificialStackFrames2) {
                        objNextSlot6 = i18nImplM4.RES.getString(R.string.i18n_profiles_create_profile_pick);
                        composerImpl7.updateValue(objNextSlot6);
                    }
                    composerImpl7.end(false);
                    composerImpl7.end(false);
                    IconKt.m137Iconww6aTOc(add, (String) objNextSlot6, SizeKt.m58size3ABfNKs(companion, 40), ((ColorScheme) composerImpl7.consume(ColorSchemeKt.LocalColorScheme)).m117getOnPrimaryContainer0d7_KjU(), composerImpl7, 384, 0);
                    z = false;
                }
                composerImpl7.end(z);
                return;
            case 12:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl8 = (ComposerImpl) composer;
                    if (composerImpl8.getSkipping()) {
                        composerImpl8.skipToGroupEnd();
                        return;
                    }
                }
                int iOrdinal2 = ((ColorMode) obj).ordinal();
                ComposerImpl composerImpl9 = (ComposerImpl) composer;
                if (iOrdinal2 == 0) {
                    I18nImpl i18nImplM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, 2079933762, composerImpl9, -159729321, 1157296644);
                    boolean zChanged7 = composerImpl9.changed(i18nImplM5);
                    Object objNextSlot7 = composerImpl9.nextSlot();
                    if (zChanged7 || objNextSlot7 == artificialStackFrames2) {
                        objNextSlot7 = i18nImplM5.RES.getString(R.string.i18n_settings_app_ui_ui_mode_auto_name);
                        composerImpl9.updateValue(objNextSlot7);
                    }
                    composerImpl9.end(false);
                    str = (String) objNextSlot7;
                    composerImpl9.end(false);
                } else if (iOrdinal2 == 1) {
                    I18nImpl i18nImplM6 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, 2079933853, composerImpl9, 136178274, 1157296644);
                    boolean zChanged8 = composerImpl9.changed(i18nImplM6);
                    Object objNextSlot8 = composerImpl9.nextSlot();
                    if (zChanged8 || objNextSlot8 == artificialStackFrames2) {
                        objNextSlot8 = i18nImplM6.RES.getString(R.string.i18n_settings_app_ui_ui_mode_light_name);
                        composerImpl9.updateValue(objNextSlot8);
                    }
                    composerImpl9.end(false);
                    str = (String) objNextSlot8;
                    composerImpl9.end(false);
                } else if (iOrdinal2 == 2) {
                    I18nImpl i18nImplM7 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl9, 2079933944, composerImpl9, 150132528, 1157296644);
                    boolean zChanged9 = composerImpl9.changed(i18nImplM7);
                    Object objNextSlot9 = composerImpl9.nextSlot();
                    if (zChanged9 || objNextSlot9 == artificialStackFrames2) {
                        objNextSlot9 = i18nImplM7.RES.getString(R.string.i18n_settings_app_ui_ui_mode_dark_name);
                        composerImpl9.updateValue(objNextSlot9);
                    }
                    composerImpl9.end(false);
                    str = (String) objNextSlot9;
                    composerImpl9.end(false);
                } else {
                    composerImpl9.startReplaceableGroup(2079934013);
                    composerImpl9.end(false);
                    return;
                }
                TextKt.m161TextfLXpl1I(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composerImpl9, 0, 0, 65534);
                composerImpl9.end(false);
                return;
        }
    }
}
