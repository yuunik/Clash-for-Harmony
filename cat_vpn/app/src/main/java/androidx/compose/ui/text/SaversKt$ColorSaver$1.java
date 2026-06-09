package androidx.compose.ui.text;

import _COROUTINE.ArtificialStackFrames;
import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.startup.StartupException;
import com.github.kr328.clash.R;
import com.github.kr328.clash.app.ComposableSingletons$AppKt;
import com.github.kr328.clash.app.component.ComposableSingletons$PopupsKt;
import com.github.kr328.clash.app.text.TextKt;
import com.github.kr328.clash.i18n.I18nImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import okhttp3.CertificatePinner;
import okio.Okio;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SaversKt$ColorSaver$1 extends Lambda implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final SaversKt$ColorSaver$1 INSTANCE$1 = new SaversKt$ColorSaver$1(1);
    public static final SaversKt$ColorSaver$1 INSTANCE$2 = new SaversKt$ColorSaver$1(2);
    public static final SaversKt$ColorSaver$1 INSTANCE = new SaversKt$ColorSaver$1(0);
    public static final SaversKt$ColorSaver$1 INSTANCE$3 = new SaversKt$ColorSaver$1(3);
    public static final SaversKt$ColorSaver$1 INSTANCE$4 = new SaversKt$ColorSaver$1(4);
    public static final SaversKt$ColorSaver$1 INSTANCE$5 = new SaversKt$ColorSaver$1(5);
    public static final SaversKt$ColorSaver$1 INSTANCE$6 = new SaversKt$ColorSaver$1(6);
    public static final SaversKt$ColorSaver$1 INSTANCE$7 = new SaversKt$ColorSaver$1(7);
    public static final SaversKt$ColorSaver$1 INSTANCE$8 = new SaversKt$ColorSaver$1(8);
    public static final SaversKt$ColorSaver$1 INSTANCE$9 = new SaversKt$ColorSaver$1(9);
    public static final SaversKt$ColorSaver$1 INSTANCE$10 = new SaversKt$ColorSaver$1(10);
    public static final SaversKt$ColorSaver$1 INSTANCE$11 = new SaversKt$ColorSaver$1(11);
    public static final SaversKt$ColorSaver$1 INSTANCE$12 = new SaversKt$ColorSaver$1(12);
    public static final SaversKt$ColorSaver$1 INSTANCE$13 = new SaversKt$ColorSaver$1(13);
    public static final SaversKt$ColorSaver$1 INSTANCE$14 = new SaversKt$ColorSaver$1(14);
    public static final SaversKt$ColorSaver$1 INSTANCE$15 = new SaversKt$ColorSaver$1(15);
    public static final SaversKt$ColorSaver$1 INSTANCE$16 = new SaversKt$ColorSaver$1(16);
    public static final SaversKt$ColorSaver$1 INSTANCE$18 = new SaversKt$ColorSaver$1(18);
    public static final SaversKt$ColorSaver$1 INSTANCE$19 = new SaversKt$ColorSaver$1(19);
    public static final SaversKt$ColorSaver$1 INSTANCE$20 = new SaversKt$ColorSaver$1(20);
    public static final SaversKt$ColorSaver$1 INSTANCE$21 = new SaversKt$ColorSaver$1(21);
    public static final SaversKt$ColorSaver$1 INSTANCE$22 = new SaversKt$ColorSaver$1(22);
    public static final SaversKt$ColorSaver$1 INSTANCE$23 = new SaversKt$ColorSaver$1(23);
    public static final SaversKt$ColorSaver$1 INSTANCE$24 = new SaversKt$ColorSaver$1(24);
    public static final SaversKt$ColorSaver$1 INSTANCE$25 = new SaversKt$ColorSaver$1(25);
    public static final SaversKt$ColorSaver$1 INSTANCE$26 = new SaversKt$ColorSaver$1(26);
    public static final SaversKt$ColorSaver$1 INSTANCE$27 = new SaversKt$ColorSaver$1(27);
    public static final SaversKt$ColorSaver$1 INSTANCE$28 = new SaversKt$ColorSaver$1(28);
    public static final SaversKt$ColorSaver$1 INSTANCE$29 = new SaversKt$ColorSaver$1(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SaversKt$ColorSaver$1(int i) {
        super(2);
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        SaverKt$Saver$1 saverKt$Saver$1;
        Unit unit = Unit.INSTANCE;
        switch (this.$r8$classId) {
            case 0:
                return new ULong(((Color) obj2).value);
            case 1:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                AnnotatedString.Range range = (AnnotatedString.Range) obj2;
                Object objSave = range.item;
                AnnotationType annotationType = objSave instanceof ParagraphStyle ? AnnotationType.Paragraph : objSave instanceof SpanStyle ? AnnotationType.Span : objSave instanceof VerbatimTtsAnnotation ? AnnotationType.VerbatimTts : objSave instanceof UrlAnnotation ? AnnotationType.Url : AnnotationType.String;
                int iOrdinal = annotationType.ordinal();
                if (iOrdinal == 0) {
                    obj3 = (ParagraphStyle) objSave;
                    saverKt$Saver$1 = SaversKt.ParagraphStyleSaver;
                } else if (iOrdinal == 1) {
                    obj3 = (SpanStyle) objSave;
                    saverKt$Saver$1 = SaversKt.SpanStyleSaver;
                } else if (iOrdinal == 2) {
                    obj3 = (VerbatimTtsAnnotation) objSave;
                    saverKt$Saver$1 = SaversKt.VerbatimTtsAnnotationSaver;
                } else {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            throw new StartupException();
                        }
                        SaverKt$Saver$1 saverKt$Saver$12 = SaversKt.AnnotatedStringSaver;
                        return Sui.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
                    }
                    obj3 = (UrlAnnotation) objSave;
                    saverKt$Saver$1 = SaversKt.UrlAnnotationSaver;
                }
                objSave = SaversKt.save(obj3, saverKt$Saver$1, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1);
                return Sui.arrayListOf(annotationType, objSave, Integer.valueOf(range.start), Integer.valueOf(range.end), range.tag);
            case 2:
                return Float.valueOf(((BaselineShift) obj2).multiplier);
            case 3:
                return Integer.valueOf(((FontWeight) obj2).weight);
            case 4:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$12 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                List list = ((LocaleList) obj2).localeList;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(SaversKt.save((Locale) list.get(i), SaversKt.LocaleSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$12));
                }
                return arrayList;
            case 5:
                return ((Locale) obj2).platformLocale.javaLocale.toLanguageTag();
            case 6:
                long j = ((Offset) obj2).packedValue;
                if (Offset.m201equalsimpl0(j, Offset.Unspecified)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(Offset.m203getXimpl(j));
                SaverKt$Saver$1 saverKt$Saver$13 = SaversKt.AnnotatedStringSaver;
                return Sui.arrayListOf(fValueOf, Float.valueOf(Offset.m204getYimpl(j)));
            case 7:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$13 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                ParagraphStyle paragraphStyle = (ParagraphStyle) obj2;
                SaverKt$Saver$1 saverKt$Saver$14 = SaversKt.AnnotatedStringSaver;
                TextIndent textIndent = TextIndent.None;
                return Sui.arrayListOf(paragraphStyle.textAlign, paragraphStyle.textDirection, SaversKt.save(new TextUnit(paragraphStyle.lineHeight), SaversKt.TextUnitSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$13), SaversKt.save(paragraphStyle.textIndent, SaversKt.TextIndentSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$13));
            case 8:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$14 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                Shadow shadow = (Shadow) obj2;
                return Sui.arrayListOf(SaversKt.save(new Color(shadow.color), SaversKt.ColorSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$14), SaversKt.save(new Offset(shadow.offset), SaversKt.OffsetSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$14), Float.valueOf(shadow.blurRadius));
            case 9:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                SpanStyle spanStyle = (SpanStyle) obj2;
                Color color = new Color(spanStyle.m421getColor0d7_KjU());
                SaverKt$Saver$1 saverKt$Saver$15 = SaversKt.ColorSaver;
                TextUnit textUnit = new TextUnit(spanStyle.fontSize);
                SaverKt$Saver$1 saverKt$Saver$16 = SaversKt.TextUnitSaver;
                FontWeight fontWeight = FontWeight.W600;
                SaverKt$Saver$1 saverKt$Saver$17 = SaversKt.FontWeightSaver;
                SaverKt$Saver$1 saverKt$Saver$18 = SaversKt.BaselineShiftSaver;
                SaverKt$Saver$1 saverKt$Saver$19 = SaversKt.TextGeometricTransformSaver;
                SaverKt$Saver$1 saverKt$Saver$110 = SaversKt.LocaleListSaver;
                SaverKt$Saver$1 saverKt$Saver$111 = SaversKt.TextDecorationSaver;
                Shadow shadow2 = Shadow.None;
                return Sui.arrayListOf(SaversKt.save(color, saverKt$Saver$15, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(textUnit, saverKt$Saver$16, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.fontWeight, saverKt$Saver$17, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), spanStyle.fontStyle, spanStyle.fontSynthesis, -1, spanStyle.fontFeatureSettings, SaversKt.save(new TextUnit(spanStyle.letterSpacing), saverKt$Saver$16, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.baselineShift, saverKt$Saver$18, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.textGeometricTransform, saverKt$Saver$19, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.localeList, saverKt$Saver$110, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(new Color(spanStyle.background), saverKt$Saver$15, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.textDecoration, saverKt$Saver$111, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15), SaversKt.save(spanStyle.shadow, SaversKt.ShadowSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$15));
            case 10:
                return Integer.valueOf(((TextDecoration) obj2).mask);
            case 11:
                TextGeometricTransform textGeometricTransform = (TextGeometricTransform) obj2;
                return Sui.arrayListOf(Float.valueOf(textGeometricTransform.scaleX), Float.valueOf(textGeometricTransform.skewX));
            case 12:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$16 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                TextIndent textIndent2 = (TextIndent) obj2;
                TextUnit textUnit2 = new TextUnit(textIndent2.firstLine);
                SaverKt$Saver$1 saverKt$Saver$112 = SaversKt.TextUnitSaver;
                return Sui.arrayListOf(SaversKt.save(textUnit2, saverKt$Saver$112, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$16), SaversKt.save(new TextUnit(textIndent2.restLine), saverKt$Saver$112, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$16));
            case 13:
                long j2 = ((TextRange) obj2).packedValue;
                int i2 = TextRange.$r8$clinit;
                Integer numValueOf = Integer.valueOf((int) (j2 >> 32));
                SaverKt$Saver$1 saverKt$Saver$113 = SaversKt.AnnotatedStringSaver;
                return Sui.arrayListOf(numValueOf, Integer.valueOf(TextRange.m427getEndimpl(j2)));
            case 14:
                long j3 = ((TextUnit) obj2).packedValue;
                Float fValueOf2 = Float.valueOf(TextUnit.m473getValueimpl(j3));
                SaverKt$Saver$1 saverKt$Saver$114 = SaversKt.AnnotatedStringSaver;
                return Sui.arrayListOf(fValueOf2, new TextUnitType(TextUnit.m472getTypeUIouoOA(j3)));
            case 15:
                SaverKt$Saver$1 saverKt$Saver$115 = SaversKt.AnnotatedStringSaver;
                return ((UrlAnnotation) obj2).url;
            case 16:
                SaverKt$Saver$1 saverKt$Saver$116 = SaversKt.AnnotatedStringSaver;
                return ((VerbatimTtsAnnotation) obj2).verbatim;
            case 17:
                RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$17 = (RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) obj;
                TextFieldValue textFieldValue = (TextFieldValue) obj2;
                return Sui.arrayListOf(SaversKt.save(textFieldValue.annotatedString, SaversKt.AnnotatedStringSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$17), SaversKt.save(new TextRange(textFieldValue.selection), SaversKt.TextRangeSaver, rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$17));
            case 18:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 19:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 20:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 21:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 22:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 23:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 24:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 25:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 26:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 27:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            case 28:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
            default:
                invoke((Composer) obj, ((Number) obj2).intValue());
                return unit;
        }
    }

    public final void invoke(Composer composer, int i) {
        ArtificialStackFrames artificialStackFrames = Alignment.Companion.Empty;
        switch (this.$r8$classId) {
            case 18:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl = (ComposerImpl) composer;
                    if (composerImpl.getSkipping()) {
                        composerImpl.skipToGroupEnd();
                        break;
                    }
                }
                break;
            case 19:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl2 = (ComposerImpl) composer;
                    if (composerImpl2.getSkipping()) {
                        composerImpl2.skipToGroupEnd();
                    }
                }
                UnsignedKt.App(composer, 0);
                break;
            case 20:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl3 = (ComposerImpl) composer;
                    if (composerImpl3.getSkipping()) {
                        composerImpl3.skipToGroupEnd();
                    }
                }
                Sui.BoxWithConstraints(SizeKt.FillWholeMaxSize, null, false, ComposableSingletons$AppKt.f10lambda1, composer, 3078, 6);
                break;
            case 21:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl4 = (ComposerImpl) composer;
                    if (composerImpl4.getSkipping()) {
                        composerImpl4.skipToGroupEnd();
                        break;
                    }
                }
                break;
            case 22:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl5 = (ComposerImpl) composer;
                    if (composerImpl5.getSkipping()) {
                        composerImpl5.skipToGroupEnd();
                    }
                }
                ImageVector imageVectorBuild = ActualKt._search;
                if (imageVectorBuild == null) {
                    ImageVector.Builder builder = new ImageVector.Builder("Outlined.Search", 24.0f, 24.0f, 24.0f, 24.0f);
                    int i2 = VectorKt.$r8$clinit;
                    SolidColor solidColor = new SolidColor(Color.Black);
                    CertificatePinner.Builder builder2 = new CertificatePinner.Builder(0);
                    builder2.moveTo(15.5f, 14.0f);
                    builder2.horizontalLineToRelative(-0.79f);
                    builder2.lineToRelative(-0.28f, -0.27f);
                    builder2.curveTo(15.41f, 12.59f, 16.0f, 11.11f, 16.0f, 9.5f);
                    builder2.curveTo(16.0f, 5.91f, 13.09f, 3.0f, 9.5f, 3.0f);
                    builder2.reflectiveCurveTo(3.0f, 5.91f, 3.0f, 9.5f);
                    builder2.reflectiveCurveTo(5.91f, 16.0f, 9.5f, 16.0f);
                    builder2.curveToRelative(1.61f, 0.0f, 3.09f, -0.59f, 4.23f, -1.57f);
                    builder2.lineToRelative(0.27f, 0.28f);
                    builder2.verticalLineToRelative(0.79f);
                    builder2.lineToRelative(5.0f, 4.99f);
                    builder2.lineTo(20.49f, 19.0f);
                    builder2.lineToRelative(-4.99f, -5.0f);
                    builder2.close();
                    builder2.moveTo(9.5f, 14.0f);
                    builder2.curveTo(7.01f, 14.0f, 5.0f, 11.99f, 5.0f, 9.5f);
                    builder2.reflectiveCurveTo(7.01f, 5.0f, 9.5f, 5.0f);
                    builder2.reflectiveCurveTo(14.0f, 7.01f, 14.0f, 9.5f);
                    builder2.reflectiveCurveTo(11.99f, 14.0f, 9.5f, 14.0f);
                    builder2.close();
                    ImageVector.Builder.m323addPathoIyEayM$default(builder, builder2.pins, 0, solidColor, 1.0f, 2, 1.0f);
                    imageVectorBuild = builder.build();
                    ActualKt._search = imageVectorBuild;
                }
                I18nImpl t = TextKt.getT(composer);
                ComposerImpl composerImpl6 = (ComposerImpl) composer;
                boolean zM = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl6, 1646470197, 1157296644, t);
                Object objNextSlot = composerImpl6.nextSlot();
                if (zM || objNextSlot == artificialStackFrames) {
                    objNextSlot = t.RES.getString(R.string.i18n_components_packages_picker_search);
                    composerImpl6.updateValue(objNextSlot);
                }
                composerImpl6.end(false);
                composerImpl6.end(false);
                IconKt.m137Iconww6aTOc(imageVectorBuild, (String) objNextSlot, (Modifier) null, 0L, composer, 0, 12);
                break;
            case 23:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl7 = (ComposerImpl) composer;
                    if (composerImpl7.getSkipping()) {
                        composerImpl7.skipToGroupEnd();
                    }
                }
                I18nImpl t2 = TextKt.getT(composer);
                ComposerImpl composerImpl8 = (ComposerImpl) composer;
                boolean zM2 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl8, -1376041933, 1157296644, t2);
                Object objNextSlot2 = composerImpl8.nextSlot();
                if (zM2 || objNextSlot2 == artificialStackFrames) {
                    objNextSlot2 = t2.RES.getString(R.string.i18n_components_packages_picker_system_apps);
                    composerImpl8.updateValue(objNextSlot2);
                }
                composerImpl8.end(false);
                composerImpl8.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 24:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl9 = (ComposerImpl) composer;
                    if (composerImpl9.getSkipping()) {
                        composerImpl9.skipToGroupEnd();
                    }
                }
                Okio.PopupLayout(24582, 14, composer, null, ComposableSingletons$PopupsKt.f22lambda4, null, null, ComposableSingletons$PopupsKt.f27lambda9);
                break;
            case 25:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl10 = (ComposerImpl) composer;
                    if (composerImpl10.getSkipping()) {
                        composerImpl10.skipToGroupEnd();
                    }
                }
                I18nImpl t3 = TextKt.getT(composer);
                ComposerImpl composerImpl11 = (ComposerImpl) composer;
                boolean zM3 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl11, -161736755, 1157296644, t3);
                Object objNextSlot3 = composerImpl11.nextSlot();
                if (zM3 || objNextSlot3 == artificialStackFrames) {
                    objNextSlot3 = t3.RES.getString(R.string.i18n_components_popups_error);
                    composerImpl11.updateValue(objNextSlot3);
                }
                composerImpl11.end(false);
                composerImpl11.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 26:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl12 = (ComposerImpl) composer;
                    if (composerImpl12.getSkipping()) {
                        composerImpl12.skipToGroupEnd();
                    }
                }
                I18nImpl t4 = TextKt.getT(composer);
                ComposerImpl composerImpl13 = (ComposerImpl) composer;
                boolean zM4 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl13, -1377506356, 1157296644, t4);
                Object objNextSlot4 = composerImpl13.nextSlot();
                if (zM4 || objNextSlot4 == artificialStackFrames) {
                    objNextSlot4 = t4.RES.getString(R.string.i18n_components_bug_report_title);
                    composerImpl13.updateValue(objNextSlot4);
                }
                composerImpl13.end(false);
                composerImpl13.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot4, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 27:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl14 = (ComposerImpl) composer;
                    if (composerImpl14.getSkipping()) {
                        composerImpl14.skipToGroupEnd();
                    }
                }
                I18nImpl t5 = TextKt.getT(composer);
                ComposerImpl composerImpl15 = (ComposerImpl) composer;
                boolean zM5 = _BOUNDARY$$ExternalSyntheticOutline0.m(composerImpl15, 634840078, 1157296644, t5);
                Object objNextSlot5 = composerImpl15.nextSlot();
                if (zM5 || objNextSlot5 == artificialStackFrames) {
                    objNextSlot5 = t5.RES.getString(R.string.i18n_components_bug_report_saving);
                    composerImpl15.updateValue(objNextSlot5);
                }
                composerImpl15.end(false);
                composerImpl15.end(false);
                androidx.compose.material3.TextKt.m161TextfLXpl1I((String) objNextSlot5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, composer, 0, 0, 65534);
                break;
            case 28:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl16 = (ComposerImpl) composer;
                    if (composerImpl16.getSkipping()) {
                        composerImpl16.skipToGroupEnd();
                    }
                }
                ProgressIndicatorKt.m142LinearProgressIndicatorRIQooxk(SizeKt.FillWholeMaxWidth, 0L, 0L, composer, 6, 6);
                break;
            default:
                if ((i & 11) == 2) {
                    ComposerImpl composerImpl17 = (ComposerImpl) composer;
                    if (composerImpl17.getSkipping()) {
                        composerImpl17.skipToGroupEnd();
                    }
                }
                Okio.OverviewBody(composer, 0);
                break;
        }
    }
}
