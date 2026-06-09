package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import okio.Utf8;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {
    public final AnnotatedString annotatedString;
    public final ArrayList infoList;
    public final Lazy maxIntrinsicWidth$delegate;
    public final Lazy minIntrinsicWidth$delegate;
    public final List placeholders;

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List list, Density density, FontFamily.Resolver resolver) {
        ParagraphStyle paragraphStyle;
        int i;
        int i2;
        EmptyList emptyList;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3;
        AnnotatedString annotatedString2 = annotatedString;
        this.annotatedString = annotatedString2;
        this.placeholders = list;
        final int i4 = 1;
        this.minIntrinsicWidth$delegate = Utf8.lazy(3, new Function0(this) { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            public final /* synthetic */ MultiParagraphIntrinsics this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                switch (i4) {
                }
                return invoke$1();
            }

            public final Float invoke$1() {
                ParagraphIntrinsics paragraphIntrinsics;
                ParagraphIntrinsics paragraphIntrinsics2;
                int i5 = i4;
                float minIntrinsicWidth = 0.0f;
                Object obj = null;
                MultiParagraphIntrinsics multiParagraphIntrinsics = this.this$0;
                int i6 = 1;
                switch (i5) {
                    case 0:
                        ArrayList arrayList3 = multiParagraphIntrinsics.infoList;
                        if (!arrayList3.isEmpty()) {
                            obj = arrayList3.get(0);
                            float maxIntrinsicWidth = ((ParagraphIntrinsicInfo) obj).intrinsics.getMaxIntrinsicWidth();
                            int lastIndex = Sui.getLastIndex(arrayList3);
                            if (1 <= lastIndex) {
                                while (true) {
                                    Object obj2 = arrayList3.get(i6);
                                    float maxIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj2).intrinsics.getMaxIntrinsicWidth();
                                    if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                                        obj = obj2;
                                        maxIntrinsicWidth = maxIntrinsicWidth2;
                                    }
                                    if (i6 != lastIndex) {
                                        i6++;
                                    }
                                }
                            }
                        }
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                        if (paragraphIntrinsicInfo != null && (paragraphIntrinsics2 = paragraphIntrinsicInfo.intrinsics) != null) {
                            minIntrinsicWidth = paragraphIntrinsics2.getMaxIntrinsicWidth();
                        }
                        return Float.valueOf(minIntrinsicWidth);
                    default:
                        ArrayList arrayList4 = multiParagraphIntrinsics.infoList;
                        if (!arrayList4.isEmpty()) {
                            obj = arrayList4.get(0);
                            float minIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj).intrinsics.getMinIntrinsicWidth();
                            int lastIndex2 = Sui.getLastIndex(arrayList4);
                            if (1 <= lastIndex2) {
                                while (true) {
                                    Object obj3 = arrayList4.get(i6);
                                    float minIntrinsicWidth3 = ((ParagraphIntrinsicInfo) obj3).intrinsics.getMinIntrinsicWidth();
                                    if (Float.compare(minIntrinsicWidth2, minIntrinsicWidth3) < 0) {
                                        obj = obj3;
                                        minIntrinsicWidth2 = minIntrinsicWidth3;
                                    }
                                    if (i6 != lastIndex2) {
                                        i6++;
                                    }
                                }
                            }
                        }
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = (ParagraphIntrinsicInfo) obj;
                        if (paragraphIntrinsicInfo2 != null && (paragraphIntrinsics = paragraphIntrinsicInfo2.intrinsics) != null) {
                            minIntrinsicWidth = paragraphIntrinsics.getMinIntrinsicWidth();
                        }
                        return Float.valueOf(minIntrinsicWidth);
                }
            }
        });
        final int i5 = 0;
        this.maxIntrinsicWidth$delegate = Utf8.lazy(3, new Function0(this) { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            public final /* synthetic */ MultiParagraphIntrinsics this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                switch (i5) {
                }
                return invoke$1();
            }

            public final Float invoke$1() {
                ParagraphIntrinsics paragraphIntrinsics;
                ParagraphIntrinsics paragraphIntrinsics2;
                int i52 = i5;
                float minIntrinsicWidth = 0.0f;
                Object obj = null;
                MultiParagraphIntrinsics multiParagraphIntrinsics = this.this$0;
                int i6 = 1;
                switch (i52) {
                    case 0:
                        ArrayList arrayList3 = multiParagraphIntrinsics.infoList;
                        if (!arrayList3.isEmpty()) {
                            obj = arrayList3.get(0);
                            float maxIntrinsicWidth = ((ParagraphIntrinsicInfo) obj).intrinsics.getMaxIntrinsicWidth();
                            int lastIndex = Sui.getLastIndex(arrayList3);
                            if (1 <= lastIndex) {
                                while (true) {
                                    Object obj2 = arrayList3.get(i6);
                                    float maxIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj2).intrinsics.getMaxIntrinsicWidth();
                                    if (Float.compare(maxIntrinsicWidth, maxIntrinsicWidth2) < 0) {
                                        obj = obj2;
                                        maxIntrinsicWidth = maxIntrinsicWidth2;
                                    }
                                    if (i6 != lastIndex) {
                                        i6++;
                                    }
                                }
                            }
                        }
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo = (ParagraphIntrinsicInfo) obj;
                        if (paragraphIntrinsicInfo != null && (paragraphIntrinsics2 = paragraphIntrinsicInfo.intrinsics) != null) {
                            minIntrinsicWidth = paragraphIntrinsics2.getMaxIntrinsicWidth();
                        }
                        return Float.valueOf(minIntrinsicWidth);
                    default:
                        ArrayList arrayList4 = multiParagraphIntrinsics.infoList;
                        if (!arrayList4.isEmpty()) {
                            obj = arrayList4.get(0);
                            float minIntrinsicWidth2 = ((ParagraphIntrinsicInfo) obj).intrinsics.getMinIntrinsicWidth();
                            int lastIndex2 = Sui.getLastIndex(arrayList4);
                            if (1 <= lastIndex2) {
                                while (true) {
                                    Object obj3 = arrayList4.get(i6);
                                    float minIntrinsicWidth3 = ((ParagraphIntrinsicInfo) obj3).intrinsics.getMinIntrinsicWidth();
                                    if (Float.compare(minIntrinsicWidth2, minIntrinsicWidth3) < 0) {
                                        obj = obj3;
                                        minIntrinsicWidth2 = minIntrinsicWidth3;
                                    }
                                    if (i6 != lastIndex2) {
                                        i6++;
                                    }
                                }
                            }
                        }
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = (ParagraphIntrinsicInfo) obj;
                        if (paragraphIntrinsicInfo2 != null && (paragraphIntrinsics = paragraphIntrinsicInfo2.intrinsics) != null) {
                            minIntrinsicWidth = paragraphIntrinsics.getMinIntrinsicWidth();
                        }
                        return Float.valueOf(minIntrinsicWidth);
                }
            }
        });
        AnnotatedString annotatedString3 = AnnotatedStringKt.EmptyAnnotatedString;
        int length = annotatedString2.text.length();
        EmptyList emptyList2 = EmptyList.INSTANCE;
        List list2 = annotatedString2.paragraphStylesOrNull;
        list2 = list2 == null ? emptyList2 : list2;
        ArrayList arrayList3 = new ArrayList();
        int size = list2.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            paragraphStyle = textStyle.paragraphStyle;
            if (i6 >= size) {
                break;
            }
            AnnotatedString.Range range = (AnnotatedString.Range) list2.get(i6);
            ParagraphStyle paragraphStyle2 = (ParagraphStyle) range.item;
            int i8 = range.start;
            if (i8 != i7) {
                arrayList3.add(new AnnotatedString.Range(i7, i8, paragraphStyle));
            }
            ParagraphStyle paragraphStyleMerge = paragraphStyle.merge(paragraphStyle2);
            int i9 = range.end;
            arrayList3.add(new AnnotatedString.Range(i8, i9, paragraphStyleMerge));
            i6++;
            i7 = i9;
        }
        if (i7 != length) {
            arrayList3.add(new AnnotatedString.Range(i7, length, paragraphStyle));
        }
        if (arrayList3.isEmpty()) {
            arrayList3.add(new AnnotatedString.Range(0, 0, paragraphStyle));
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        int i10 = 0;
        while (i10 < size2) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList3.get(i10);
            int i11 = range2.start;
            int i12 = range2.end;
            String strSubstring = i11 != i12 ? annotatedString2.text.substring(i11, i12) : "";
            List localSpanStyles = AnnotatedStringKt.getLocalSpanStyles(annotatedString2, i11, i12);
            ParagraphStyle paragraphStyle3 = (ParagraphStyle) range2.item;
            if (paragraphStyle3.textDirection != null) {
                arrayList2 = arrayList4;
                i2 = size2;
                emptyList = emptyList2;
                i = i10;
                arrayList = arrayList3;
            } else {
                i = i10;
                i2 = size2;
                emptyList = emptyList2;
                arrayList = arrayList3;
                arrayList2 = arrayList4;
                paragraphStyle3 = new ParagraphStyle(paragraphStyle3.textAlign, paragraphStyle.textDirection, paragraphStyle3.lineHeight, paragraphStyle3.textIndent, paragraphStyle3.platformStyle, paragraphStyle3.lineHeightStyle, paragraphStyle3.lineBreak, paragraphStyle3.hyphens, paragraphStyle3.textMotion);
            }
            TextStyle textStyle2 = new TextStyle(textStyle.spanStyle, paragraphStyle.merge(paragraphStyle3));
            List list3 = localSpanStyles == null ? emptyList : localSpanStyles;
            List list4 = this.placeholders;
            ArrayList arrayList5 = new ArrayList(list4.size());
            int size3 = list4.size();
            int i13 = 0;
            while (true) {
                i3 = range2.start;
                if (i13 >= size3) {
                    break;
                }
                Object obj = list4.get(i13);
                AnnotatedString.Range range3 = (AnnotatedString.Range) obj;
                if (AnnotatedStringKt.intersect(i3, i12, range3.start, range3.end)) {
                    arrayList5.add(obj);
                }
                i13++;
            }
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size4 = arrayList5.size();
            for (int i14 = 0; i14 < size4; i14++) {
                AnnotatedString.Range range4 = (AnnotatedString.Range) arrayList5.get(i14);
                int i15 = range4.start;
                int i16 = range4.end;
                if (!(i3 <= i15 && i16 <= i12)) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
                arrayList6.add(new AnnotatedString.Range(i15 - i3, i16 - i3, range4.item));
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = new ParagraphIntrinsicInfo(new AndroidParagraphIntrinsics(textStyle2, resolver, density, strSubstring, list3, arrayList6), i3, i12);
            arrayList4 = arrayList2;
            arrayList4.add(paragraphIntrinsicInfo);
            i10 = i + 1;
            annotatedString2 = annotatedString;
            size2 = i2;
            emptyList2 = emptyList;
            arrayList3 = arrayList;
        }
        this.infoList = arrayList4;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean getHasStaleResolvedFonts() {
        ArrayList arrayList = this.infoList;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((ParagraphIntrinsicInfo) arrayList.get(i)).intrinsics.getHasStaleResolvedFonts()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMaxIntrinsicWidth() {
        return ((Number) this.maxIntrinsicWidth$delegate.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float getMinIntrinsicWidth() {
        return ((Number) this.minIntrinsicWidth$delegate.getValue()).floatValue();
    }
}
