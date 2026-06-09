package androidx.compose.ui.text;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.ActualKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.intl.AndroidLocale;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.intl.PlatformLocaleKt;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.lifecycle.SavedStateHandlesVM;
import androidx.startup.StartupException;
import java.util.ArrayList;
import java.util.List;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import okio.Okio;
import okio.Utf8;
import okio._UtilKt;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class SaversKt$ColorSaver$2 extends Lambda implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public static final SaversKt$ColorSaver$2 INSTANCE$1 = new SaversKt$ColorSaver$2(1);
    public static final SaversKt$ColorSaver$2 INSTANCE$2 = new SaversKt$ColorSaver$2(2);
    public static final SaversKt$ColorSaver$2 INSTANCE$3 = new SaversKt$ColorSaver$2(3);
    public static final SaversKt$ColorSaver$2 INSTANCE$4 = new SaversKt$ColorSaver$2(4);
    public static final SaversKt$ColorSaver$2 INSTANCE$5 = new SaversKt$ColorSaver$2(5);
    public static final SaversKt$ColorSaver$2 INSTANCE$6 = new SaversKt$ColorSaver$2(6);
    public static final SaversKt$ColorSaver$2 INSTANCE$7 = new SaversKt$ColorSaver$2(7);
    public static final SaversKt$ColorSaver$2 INSTANCE$8 = new SaversKt$ColorSaver$2(8);
    public static final SaversKt$ColorSaver$2 INSTANCE$9 = new SaversKt$ColorSaver$2(9);
    public static final SaversKt$ColorSaver$2 INSTANCE = new SaversKt$ColorSaver$2(0);
    public static final SaversKt$ColorSaver$2 INSTANCE$10 = new SaversKt$ColorSaver$2(10);
    public static final SaversKt$ColorSaver$2 INSTANCE$11 = new SaversKt$ColorSaver$2(11);
    public static final SaversKt$ColorSaver$2 INSTANCE$12 = new SaversKt$ColorSaver$2(12);
    public static final SaversKt$ColorSaver$2 INSTANCE$13 = new SaversKt$ColorSaver$2(13);
    public static final SaversKt$ColorSaver$2 INSTANCE$14 = new SaversKt$ColorSaver$2(14);
    public static final SaversKt$ColorSaver$2 INSTANCE$15 = new SaversKt$ColorSaver$2(15);
    public static final SaversKt$ColorSaver$2 INSTANCE$16 = new SaversKt$ColorSaver$2(16);
    public static final SaversKt$ColorSaver$2 INSTANCE$17 = new SaversKt$ColorSaver$2(17);
    public static final SaversKt$ColorSaver$2 INSTANCE$18 = new SaversKt$ColorSaver$2(18);
    public static final SaversKt$ColorSaver$2 INSTANCE$19 = new SaversKt$ColorSaver$2(19);
    public static final SaversKt$ColorSaver$2 INSTANCE$20 = new SaversKt$ColorSaver$2(20);
    public static final SaversKt$ColorSaver$2 INSTANCE$21 = new SaversKt$ColorSaver$2(21);
    public static final SaversKt$ColorSaver$2 INSTANCE$22 = new SaversKt$ColorSaver$2(22);
    public static final SaversKt$ColorSaver$2 INSTANCE$23 = new SaversKt$ColorSaver$2(23);
    public static final SaversKt$ColorSaver$2 INSTANCE$25 = new SaversKt$ColorSaver$2(25);
    public static final SaversKt$ColorSaver$2 INSTANCE$26 = new SaversKt$ColorSaver$2(26);
    public static final SaversKt$ColorSaver$2 INSTANCE$27 = new SaversKt$ColorSaver$2(27);
    public static final SaversKt$ColorSaver$2 INSTANCE$28 = new SaversKt$ColorSaver$2(28);
    public static final SaversKt$ColorSaver$2 INSTANCE$29 = new SaversKt$ColorSaver$2(29);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SaversKt$ColorSaver$2(int i) {
        super(1);
        this.$r8$classId = i;
    }

    public final Boolean invoke(LayoutNode layoutNode) {
        SemanticsConfiguration semanticsConfigurationCollapsedSemanticsConfiguration;
        switch (this.$r8$classId) {
            case 4:
                SemanticsModifierNode outerSemantics = Utf8.getOuterSemantics(layoutNode);
                return Boolean.valueOf((outerSemantics == null || (semanticsConfigurationCollapsedSemanticsConfiguration = Sui.collapsedSemanticsConfiguration(outerSemantics)) == null || !semanticsConfigurationCollapsedSemanticsConfiguration.isMergingSemanticsOfDescendants) ? false : true);
            default:
                return Boolean.valueOf(Utf8.getOuterSemantics(layoutNode) != null);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit = Unit.INSTANCE;
        List list = null;
        textUnit = null;
        TextUnit textUnit = null;
        shadow = null;
        Shadow shadow = null;
        textIndent = null;
        TextIndent textIndent = null;
        urlAnnotation = null;
        UrlAnnotation urlAnnotation = null;
        verbatimTtsAnnotation = null;
        VerbatimTtsAnnotation verbatimTtsAnnotation = null;
        spanStyle = null;
        SpanStyle spanStyle = null;
        paragraphStyle = null;
        ParagraphStyle paragraphStyle = null;
        list = null;
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                return new Color(((ULong) obj).data);
            case 1:
                return new TextInputService((PlatformTextInputService) obj);
            case 2:
                return Boolean.valueOf(Okio.canBeSavedToBundle(obj));
            case 3:
                _BOUNDARY$$ExternalSyntheticOutline0.m(obj);
                return unit;
            case 4:
                return invoke((LayoutNode) obj);
            case 5:
                return invoke((LayoutNode) obj);
            case 6:
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                SaverKt$Saver$1 saverKt$Saver$1 = SaversKt.AnnotationRangeListSaver;
                Boolean bool = Boolean.FALSE;
                List list3 = (UnsignedKt.areEqual(obj2, bool) || obj2 == null) ? null : (List) saverKt$Saver$1.restore(obj2);
                Object obj3 = list2.get(2);
                List list4 = (UnsignedKt.areEqual(obj3, bool) || obj3 == null) ? null : (List) saverKt$Saver$1.restore(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!UnsignedKt.areEqual(obj5, bool) && obj5 != null) {
                    list = (List) saverKt$Saver$1.restore(obj5);
                }
                return new AnnotatedString(str, list3, list4, list);
            case 7:
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i < size) {
                    Object obj6 = list5.get(i);
                    arrayList.add((UnsignedKt.areEqual(obj6, Boolean.FALSE) || obj6 == null) ? null : (AnnotatedString.Range) SaversKt.AnnotationRangeSaver.restore(obj6));
                    i++;
                }
                return arrayList;
            case 8:
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                AnnotationType annotationType = obj7 != null ? (AnnotationType) obj7 : null;
                Object obj8 = list6.get(2);
                int iIntValue = (obj8 != null ? (Integer) obj8 : null).intValue();
                Object obj9 = list6.get(3);
                int iIntValue2 = (obj9 != null ? (Integer) obj9 : null).intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                int iOrdinal = annotationType.ordinal();
                if (iOrdinal == 0) {
                    Object obj11 = list6.get(1);
                    SaverKt$Saver$1 saverKt$Saver$12 = SaversKt.ParagraphStyleSaver;
                    if (!UnsignedKt.areEqual(obj11, Boolean.FALSE) && obj11 != null) {
                        paragraphStyle = (ParagraphStyle) saverKt$Saver$12.restore(obj11);
                    }
                    return new AnnotatedString.Range(paragraphStyle, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal == 1) {
                    Object obj12 = list6.get(1);
                    SaverKt$Saver$1 saverKt$Saver$13 = SaversKt.SpanStyleSaver;
                    if (!UnsignedKt.areEqual(obj12, Boolean.FALSE) && obj12 != null) {
                        spanStyle = (SpanStyle) saverKt$Saver$13.restore(obj12);
                    }
                    return new AnnotatedString.Range(spanStyle, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal == 2) {
                    Object obj13 = list6.get(1);
                    SaverKt$Saver$1 saverKt$Saver$14 = SaversKt.VerbatimTtsAnnotationSaver;
                    if (!UnsignedKt.areEqual(obj13, Boolean.FALSE) && obj13 != null) {
                        verbatimTtsAnnotation = (VerbatimTtsAnnotation) saverKt$Saver$14.restore(obj13);
                    }
                    return new AnnotatedString.Range(verbatimTtsAnnotation, iIntValue, iIntValue2, str2);
                }
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new StartupException();
                    }
                    Object obj14 = list6.get(1);
                    return new AnnotatedString.Range(obj14 != null ? (String) obj14 : null, iIntValue, iIntValue2, str2);
                }
                Object obj15 = list6.get(1);
                SaverKt$Saver$1 saverKt$Saver$15 = SaversKt.UrlAnnotationSaver;
                if (!UnsignedKt.areEqual(obj15, Boolean.FALSE) && obj15 != null) {
                    urlAnnotation = (UrlAnnotation) saverKt$Saver$15.restore(obj15);
                }
                return new AnnotatedString.Range(urlAnnotation, iIntValue, iIntValue2, str2);
            case 9:
                return new BaselineShift(((Float) obj).floatValue());
            case 10:
                return new FontWeight(((Integer) obj).intValue());
            case 11:
                List list7 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list7.size());
                int size2 = list7.size();
                while (i < size2) {
                    Object obj16 = list7.get(i);
                    arrayList2.add((UnsignedKt.areEqual(obj16, Boolean.FALSE) || obj16 == null) ? null : (Locale) SaversKt.LocaleSaver.restore(obj16));
                    i++;
                }
                return new LocaleList(arrayList2);
            case 12:
                PlatformLocaleKt.platformLocaleDelegate.getClass();
                return new Locale(new AndroidLocale(java.util.Locale.forLanguageTag((String) obj)));
            case 13:
                if (UnsignedKt.areEqual(obj, Boolean.FALSE)) {
                    return new Offset(Offset.Unspecified);
                }
                List list8 = (List) obj;
                Object obj17 = list8.get(0);
                float fFloatValue = (obj17 != null ? (Float) obj17 : null).floatValue();
                Object obj18 = list8.get(1);
                return new Offset(ActualKt.Offset(fFloatValue, (obj18 != null ? (Float) obj18 : null).floatValue()));
            case 14:
                List list9 = (List) obj;
                Object obj19 = list9.get(0);
                TextAlign textAlign = obj19 != null ? (TextAlign) obj19 : null;
                Object obj20 = list9.get(1);
                TextDirection textDirection = obj20 != null ? (TextDirection) obj20 : null;
                Object obj21 = list9.get(2);
                TextUnitType[] textUnitTypeArr = TextUnit.TextUnitTypes;
                SaverKt$Saver$1 saverKt$Saver$16 = SaversKt.TextUnitSaver;
                Boolean bool2 = Boolean.FALSE;
                long j = ((UnsignedKt.areEqual(obj21, bool2) || obj21 == null) ? null : (TextUnit) saverKt$Saver$16.restore(obj21)).packedValue;
                Object obj22 = list9.get(3);
                TextIndent textIndent2 = TextIndent.None;
                SaverKt$Saver$1 saverKt$Saver$17 = SaversKt.TextIndentSaver;
                if (!UnsignedKt.areEqual(obj22, bool2) && obj22 != null) {
                    textIndent = (TextIndent) saverKt$Saver$17.restore(obj22);
                }
                return new ParagraphStyle(textAlign, textDirection, j, textIndent, null, null, null, null);
            case 15:
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                int i2 = Color.$r8$clinit;
                SaverKt$Saver$1 saverKt$Saver$18 = SaversKt.ColorSaver;
                Boolean bool3 = Boolean.FALSE;
                long j2 = ((UnsignedKt.areEqual(obj23, bool3) || obj23 == null) ? null : (Color) saverKt$Saver$18.restore(obj23)).value;
                Object obj24 = list10.get(1);
                int i3 = Offset.$r8$clinit;
                long j3 = ((UnsignedKt.areEqual(obj24, bool3) || obj24 == null) ? null : (Offset) SaversKt.OffsetSaver.restore(obj24)).packedValue;
                Object obj25 = list10.get(2);
                return new Shadow(j2, j3, (obj25 != null ? (Float) obj25 : null).floatValue());
            case 16:
                List list11 = (List) obj;
                Object obj26 = list11.get(0);
                int i4 = Color.$r8$clinit;
                SaverKt$Saver$1 saverKt$Saver$19 = SaversKt.ColorSaver;
                Boolean bool4 = Boolean.FALSE;
                long j4 = ((UnsignedKt.areEqual(obj26, bool4) || obj26 == null) ? null : (Color) saverKt$Saver$19.restore(obj26)).value;
                Object obj27 = list11.get(1);
                TextUnitType[] textUnitTypeArr2 = TextUnit.TextUnitTypes;
                SaverKt$Saver$1 saverKt$Saver$110 = SaversKt.TextUnitSaver;
                long j5 = ((UnsignedKt.areEqual(obj27, bool4) || obj27 == null) ? null : (TextUnit) saverKt$Saver$110.restore(obj27)).packedValue;
                Object obj28 = list11.get(2);
                FontWeight fontWeight = FontWeight.W600;
                FontWeight fontWeight2 = (UnsignedKt.areEqual(obj28, bool4) || obj28 == null) ? null : (FontWeight) SaversKt.FontWeightSaver.restore(obj28);
                Object obj29 = list11.get(3);
                FontStyle fontStyle = obj29 != null ? (FontStyle) obj29 : null;
                Object obj30 = list11.get(4);
                FontSynthesis fontSynthesis = obj30 != null ? (FontSynthesis) obj30 : null;
                Object obj31 = list11.get(6);
                String str3 = obj31 != null ? (String) obj31 : null;
                Object obj32 = list11.get(7);
                long j6 = ((UnsignedKt.areEqual(obj32, bool4) || obj32 == null) ? null : (TextUnit) saverKt$Saver$110.restore(obj32)).packedValue;
                Object obj33 = list11.get(8);
                BaselineShift baselineShift = (UnsignedKt.areEqual(obj33, bool4) || obj33 == null) ? null : (BaselineShift) SaversKt.BaselineShiftSaver.restore(obj33);
                Object obj34 = list11.get(9);
                TextGeometricTransform textGeometricTransform = (UnsignedKt.areEqual(obj34, bool4) || obj34 == null) ? null : (TextGeometricTransform) SaversKt.TextGeometricTransformSaver.restore(obj34);
                Object obj35 = list11.get(10);
                LocaleList localeList = (UnsignedKt.areEqual(obj35, bool4) || obj35 == null) ? null : (LocaleList) SaversKt.LocaleListSaver.restore(obj35);
                Object obj36 = list11.get(11);
                long j7 = ((UnsignedKt.areEqual(obj36, bool4) || obj36 == null) ? null : (Color) saverKt$Saver$19.restore(obj36)).value;
                Object obj37 = list11.get(12);
                TextDecoration textDecoration = (UnsignedKt.areEqual(obj37, bool4) || obj37 == null) ? null : (TextDecoration) SaversKt.TextDecorationSaver.restore(obj37);
                Object obj38 = list11.get(13);
                Shadow shadow2 = Shadow.None;
                SaverKt$Saver$1 saverKt$Saver$111 = SaversKt.ShadowSaver;
                if (!UnsignedKt.areEqual(obj38, bool4) && obj38 != null) {
                    shadow = (Shadow) saverKt$Saver$111.restore(obj38);
                }
                return new SpanStyle(j4, j5, fontWeight2, fontStyle, fontSynthesis, (FontFamily) null, str3, j6, baselineShift, textGeometricTransform, localeList, j7, textDecoration, shadow, 32);
            case 17:
                return new TextDecoration(((Integer) obj).intValue());
            case 18:
                List list12 = (List) obj;
                return new TextGeometricTransform(((Number) list12.get(0)).floatValue(), ((Number) list12.get(1)).floatValue());
            case 19:
                List list13 = (List) obj;
                Object obj39 = list13.get(0);
                TextUnitType[] textUnitTypeArr3 = TextUnit.TextUnitTypes;
                SaverKt$Saver$1 saverKt$Saver$112 = SaversKt.TextUnitSaver;
                Boolean bool5 = Boolean.FALSE;
                long j8 = ((UnsignedKt.areEqual(obj39, bool5) || obj39 == null) ? null : (TextUnit) saverKt$Saver$112.restore(obj39)).packedValue;
                Object obj40 = list13.get(1);
                if (!UnsignedKt.areEqual(obj40, bool5) && obj40 != null) {
                    textUnit = (TextUnit) saverKt$Saver$112.restore(obj40);
                }
                return new TextIndent(j8, textUnit.packedValue);
            case 20:
                List list14 = (List) obj;
                Object obj41 = list14.get(0);
                int iIntValue3 = (obj41 != null ? (Integer) obj41 : null).intValue();
                Object obj42 = list14.get(1);
                return new TextRange(UnsignedKt.TextRange(iIntValue3, (obj42 != null ? (Integer) obj42 : null).intValue()));
            case 21:
                List list15 = (List) obj;
                Object obj43 = list15.get(0);
                float fFloatValue2 = (obj43 != null ? (Float) obj43 : null).floatValue();
                Object obj44 = list15.get(1);
                return new TextUnit(_UtilKt.pack(fFloatValue2, (obj44 != null ? (TextUnitType) obj44 : null).type));
            case 22:
                return new UrlAnnotation((String) obj);
            case 23:
                return new VerbatimTtsAnnotation((String) obj);
            case 24:
                List list16 = (List) obj;
                Object obj45 = list16.get(0);
                SaverKt$Saver$1 saverKt$Saver$113 = SaversKt.AnnotatedStringSaver;
                Boolean bool6 = Boolean.FALSE;
                AnnotatedString annotatedString = (UnsignedKt.areEqual(obj45, bool6) || obj45 == null) ? null : (AnnotatedString) saverKt$Saver$113.restore(obj45);
                Object obj46 = list16.get(1);
                int i5 = TextRange.$r8$clinit;
                return new TextFieldValue(annotatedString, ((UnsignedKt.areEqual(obj46, bool6) || obj46 == null) ? null : (TextRange) SaversKt.TextRangeSaver.restore(obj46)).packedValue, (TextRange) null);
            case 25:
                return unit;
            case 26:
                int i6 = ((ImeAction) obj).value;
                return unit;
            case 27:
                return unit;
            case 28:
                int i7 = ((ImeAction) obj).value;
                return unit;
            default:
                return new SavedStateHandlesVM();
        }
    }
}
