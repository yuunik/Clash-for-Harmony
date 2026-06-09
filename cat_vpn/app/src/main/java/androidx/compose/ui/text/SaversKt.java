package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.CombinedModifier;

/* JADX INFO: loaded from: classes.dex */
public abstract class SaversKt {
    public static final SaverKt$Saver$1 AnnotatedStringSaver;
    public static final SaverKt$Saver$1 AnnotationRangeListSaver;
    public static final SaverKt$Saver$1 AnnotationRangeSaver;
    public static final SaverKt$Saver$1 BaselineShiftSaver;
    public static final SaverKt$Saver$1 ColorSaver;
    public static final SaverKt$Saver$1 FontWeightSaver;
    public static final SaverKt$Saver$1 LocaleListSaver;
    public static final SaverKt$Saver$1 LocaleSaver;
    public static final SaverKt$Saver$1 OffsetSaver;
    public static final SaverKt$Saver$1 ParagraphStyleSaver;
    public static final SaverKt$Saver$1 ShadowSaver;
    public static final SaverKt$Saver$1 SpanStyleSaver;
    public static final SaverKt$Saver$1 TextDecorationSaver;
    public static final SaverKt$Saver$1 TextGeometricTransformSaver;
    public static final SaverKt$Saver$1 TextIndentSaver;
    public static final SaverKt$Saver$1 TextRangeSaver;
    public static final SaverKt$Saver$1 TextUnitSaver;
    public static final SaverKt$Saver$1 UrlAnnotationSaver;
    public static final SaverKt$Saver$1 VerbatimTtsAnnotationSaver;

    static {
        CombinedModifier.AnonymousClass1 anonymousClass1 = CombinedModifier.AnonymousClass1.INSTANCE$28;
        SaversKt$ColorSaver$2 saversKt$ColorSaver$2 = SaversKt$ColorSaver$2.INSTANCE$6;
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.AutoSaver;
        AnnotatedStringSaver = new SaverKt$Saver$1(anonymousClass1, saversKt$ColorSaver$2);
        AnnotationRangeListSaver = new SaverKt$Saver$1(CombinedModifier.AnonymousClass1.INSTANCE$29, SaversKt$ColorSaver$2.INSTANCE$7);
        AnnotationRangeSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$1, SaversKt$ColorSaver$2.INSTANCE$8);
        VerbatimTtsAnnotationSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$16, SaversKt$ColorSaver$2.INSTANCE$23);
        UrlAnnotationSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$15, SaversKt$ColorSaver$2.INSTANCE$22);
        ParagraphStyleSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$7, SaversKt$ColorSaver$2.INSTANCE$14);
        SpanStyleSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$9, SaversKt$ColorSaver$2.INSTANCE$16);
        TextDecorationSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$10, SaversKt$ColorSaver$2.INSTANCE$17);
        TextGeometricTransformSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$11, SaversKt$ColorSaver$2.INSTANCE$18);
        TextIndentSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$12, SaversKt$ColorSaver$2.INSTANCE$19);
        FontWeightSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$3, SaversKt$ColorSaver$2.INSTANCE$10);
        BaselineShiftSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$2, SaversKt$ColorSaver$2.INSTANCE$9);
        TextRangeSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$13, SaversKt$ColorSaver$2.INSTANCE$20);
        ShadowSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$8, SaversKt$ColorSaver$2.INSTANCE$15);
        ColorSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE, SaversKt$ColorSaver$2.INSTANCE);
        TextUnitSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$14, SaversKt$ColorSaver$2.INSTANCE$21);
        OffsetSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$6, SaversKt$ColorSaver$2.INSTANCE$13);
        LocaleListSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$4, SaversKt$ColorSaver$2.INSTANCE$11);
        LocaleSaver = new SaverKt$Saver$1(SaversKt$ColorSaver$1.INSTANCE$5, SaversKt$ColorSaver$2.INSTANCE$12);
    }

    public static final Object save(Object obj, SaverKt$Saver$1 saverKt$Saver$1, RememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1 rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1) {
        Object objSave;
        return (obj == null || (objSave = saverKt$Saver$1.save(rememberSaveableKt$rememberSaveable$1$valueProvider$1$1$1, obj)) == null) ? Boolean.FALSE : objSave;
    }
}
