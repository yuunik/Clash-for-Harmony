package androidx.compose.ui.text;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.UnsignedKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.EmptyList;
import okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class AnnotatedString implements CharSequence {
    public final List annotations;
    public final List paragraphStylesOrNull;
    public final List spanStylesOrNull;
    public final String text;

    public final class Builder implements Appendable {
        public final ArrayList annotations;
        public final ArrayList paragraphStyles;
        public final ArrayList spanStyles;
        public final ArrayList styleStack;
        public final StringBuilder text;

        public final class MutableRange {
            public int end;
            public final Object item;
            public final int start;
            public final String tag;

            public /* synthetic */ MutableRange(Object obj, int i, int i2, int i3) {
                this(obj, i, (i3 & 4) != 0 ? Integer.MIN_VALUE : i2, (i3 & 8) != 0 ? "" : null);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) obj;
                return UnsignedKt.areEqual(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && UnsignedKt.areEqual(this.tag, mutableRange.tag);
            }

            public final int hashCode() {
                Object obj = this.item;
                return this.tag.hashCode() + _BOUNDARY$$ExternalSyntheticOutline0.m(this.end, _BOUNDARY$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
            }

            public final Range toRange(int i) {
                int i2 = this.end;
                if (i2 != Integer.MIN_VALUE) {
                    i = i2;
                }
                if (i != Integer.MIN_VALUE) {
                    return new Range(this.item, this.start, i, this.tag);
                }
                throw new IllegalStateException("Item.end should be set first".toString());
            }

            public final String toString() {
                return "MutableRange(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
            }

            public MutableRange(Object obj, int i, int i2, String str) {
                this.item = obj;
                this.start = i;
                this.end = i2;
                this.tag = str;
            }
        }

        public Builder() {
            this.text = new StringBuilder(16);
            this.spanStyles = new ArrayList();
            this.paragraphStyles = new ArrayList();
            this.annotations = new ArrayList();
            this.styleStack = new ArrayList();
        }

        public final void addStyle(SpanStyle spanStyle, int i, int i2) {
            this.spanStyles.add(new MutableRange(spanStyle, i, i2, 8));
        }

        @Override // java.lang.Appendable
        public final Appendable append(char c) {
            this.text.append(c);
            return this;
        }

        public final void pop(int i) {
            ArrayList arrayList = this.styleStack;
            if (i < arrayList.size()) {
                while (arrayList.size() - 1 >= i) {
                    if (!(!arrayList.isEmpty())) {
                        throw new IllegalStateException("Nothing to pop.".toString());
                    }
                    ((MutableRange) arrayList.remove(arrayList.size() - 1)).end = this.text.length();
                }
                return;
            }
            throw new IllegalStateException((i + " should be less than " + arrayList.size()).toString());
        }

        public final int pushStyle(SpanStyle spanStyle) {
            MutableRange mutableRange = new MutableRange(spanStyle, this.text.length(), 0, 12);
            this.styleStack.add(mutableRange);
            this.spanStyles.add(mutableRange);
            return r5.size() - 1;
        }

        public final AnnotatedString toAnnotatedString() {
            StringBuilder sb = this.text;
            String string = sb.toString();
            ArrayList arrayList = this.spanStyles;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.add(((MutableRange) arrayList.get(i)).toRange(sb.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            ArrayList arrayList3 = this.paragraphStyles;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size2 = arrayList3.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList4.add(((MutableRange) arrayList3.get(i2)).toRange(sb.length()));
            }
            if (arrayList4.isEmpty()) {
                arrayList4 = null;
            }
            ArrayList arrayList5 = this.annotations;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int size3 = arrayList5.size();
            for (int i3 = 0; i3 < size3; i3++) {
                arrayList6.add(((MutableRange) arrayList5.get(i3)).toRange(sb.length()));
            }
            return new AnnotatedString(string, arrayList2, arrayList4, arrayList6.isEmpty() ? null : arrayList6);
        }

        public Builder(AnnotatedString annotatedString) {
            this();
            append(annotatedString);
        }

        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence) {
            if (charSequence instanceof AnnotatedString) {
                append((AnnotatedString) charSequence);
            } else {
                this.text.append(charSequence);
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
        @Override // java.lang.Appendable
        public final Appendable append(CharSequence charSequence, int i, int i2) {
            ?? arrayList;
            ?? r5;
            ?? arrayList2;
            boolean z = charSequence instanceof AnnotatedString;
            StringBuilder sb = this.text;
            if (z) {
                AnnotatedString annotatedString = (AnnotatedString) charSequence;
                int length = sb.length();
                String str = annotatedString.text;
                sb.append((CharSequence) str, i, i2);
                List localSpanStyles = AnnotatedStringKt.getLocalSpanStyles(annotatedString, i, i2);
                if (localSpanStyles != null) {
                    int size = localSpanStyles.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        Range range = (Range) localSpanStyles.get(i3);
                        addStyle((SpanStyle) range.item, range.start + length, range.end + length);
                    }
                }
                if (i == i2 || (arrayList = annotatedString.paragraphStylesOrNull) == 0) {
                    arrayList = 0;
                } else if (i != 0 || i2 < str.length()) {
                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                    int size2 = arrayList.size();
                    for (int i4 = 0; i4 < size2; i4++) {
                        Object obj = arrayList.get(i4);
                        Range range2 = (Range) obj;
                        if (AnnotatedStringKt.intersect(i, i2, range2.start, range2.end)) {
                            arrayList3.add(obj);
                        }
                    }
                    arrayList = new ArrayList(arrayList3.size());
                    int size3 = arrayList3.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        Range range3 = (Range) arrayList3.get(i5);
                        arrayList.add(new Range(Utf8.coerceIn(range3.start, i, i2) - i, Utf8.coerceIn(range3.end, i, i2) - i, range3.item));
                    }
                }
                if (arrayList != 0) {
                    int size4 = arrayList.size();
                    for (int i6 = 0; i6 < size4; i6++) {
                        Range range4 = (Range) arrayList.get(i6);
                        this.paragraphStyles.add(new MutableRange((ParagraphStyle) range4.item, range4.start + length, range4.end + length, 8));
                    }
                }
                if (i == i2 || (arrayList2 = annotatedString.annotations) == 0) {
                    r5 = 0;
                } else {
                    if (i != 0 || i2 < str.length()) {
                        ArrayList arrayList4 = new ArrayList(arrayList2.size());
                        int size5 = arrayList2.size();
                        for (int i7 = 0; i7 < size5; i7++) {
                            Object obj2 = arrayList2.get(i7);
                            Range range5 = (Range) obj2;
                            if (AnnotatedStringKt.intersect(i, i2, range5.start, range5.end)) {
                                arrayList4.add(obj2);
                            }
                        }
                        arrayList2 = new ArrayList(arrayList4.size());
                        int size6 = arrayList4.size();
                        for (int i8 = 0; i8 < size6; i8++) {
                            Range range6 = (Range) arrayList4.get(i8);
                            arrayList2.add(new Range(range6.item, Utf8.coerceIn(range6.start, i, i2) - i, Utf8.coerceIn(range6.end, i, i2) - i, range6.tag));
                        }
                    }
                    r5 = arrayList2;
                }
                if (r5 != 0) {
                    int size7 = r5.size();
                    for (int i9 = 0; i9 < size7; i9++) {
                        Range range7 = (Range) r5.get(i9);
                        this.annotations.add(new MutableRange(range7.item, range7.start + length, range7.end + length, range7.tag));
                    }
                }
            } else {
                sb.append(charSequence, i, i2);
            }
            return this;
        }

        public final void append(AnnotatedString annotatedString) {
            StringBuilder sb = this.text;
            int length = sb.length();
            sb.append(annotatedString.text);
            List list = annotatedString.spanStylesOrNull;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Range range = (Range) list.get(i);
                    addStyle((SpanStyle) range.item, range.start + length, range.end + length);
                }
            }
            List list2 = annotatedString.paragraphStylesOrNull;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Range range2 = (Range) list2.get(i2);
                    this.paragraphStyles.add(new MutableRange((ParagraphStyle) range2.item, range2.start + length, range2.end + length, 8));
                }
            }
            List list3 = annotatedString.annotations;
            if (list3 != null) {
                int size3 = list3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    Range range3 = (Range) list3.get(i3);
                    this.annotations.add(new MutableRange(range3.item, range3.start + length, range3.end + length, range3.tag));
                }
            }
        }

        public final void append(String str) {
            this.text.append(str);
        }
    }

    public final class Range {
        public final int end;
        public final Object item;
        public final int start;
        public final String tag;

        public Range(int i, int i2, Object obj) {
            this(obj, i, i2, "");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Range)) {
                return false;
            }
            Range range = (Range) obj;
            return UnsignedKt.areEqual(this.item, range.item) && this.start == range.start && this.end == range.end && UnsignedKt.areEqual(this.tag, range.tag);
        }

        public final int hashCode() {
            Object obj = this.item;
            return this.tag.hashCode() + _BOUNDARY$$ExternalSyntheticOutline0.m(this.end, _BOUNDARY$$ExternalSyntheticOutline0.m(this.start, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
        }

        public final String toString() {
            return "Range(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
        }

        public Range(Object obj, int i, int i2, String str) {
            this.item = obj;
            this.start = i;
            this.end = i2;
            this.tag = str;
            if (!(i <= i2)) {
                throw new IllegalArgumentException("Reversed range is not supported".toString());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnnotatedString(String str, ArrayList arrayList, int i) {
        int i2 = i & 2;
        EmptyList emptyList = EmptyList.INSTANCE;
        this(str, i2 != 0 ? emptyList : arrayList, (i & 4) == 0 ? null : emptyList);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.text.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) obj;
        return UnsignedKt.areEqual(this.text, annotatedString.text) && UnsignedKt.areEqual(this.spanStylesOrNull, annotatedString.spanStylesOrNull) && UnsignedKt.areEqual(this.paragraphStylesOrNull, annotatedString.paragraphStylesOrNull) && UnsignedKt.areEqual(this.annotations, annotatedString.annotations);
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List list = this.spanStylesOrNull;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.paragraphStylesOrNull;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.annotations;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.text.length();
    }

    @Override // java.lang.CharSequence
    public final AnnotatedString subSequence(int i, int i2) {
        if (i <= i2) {
            String str = this.text;
            return (i == 0 && i2 == str.length()) ? this : new AnnotatedString(str.substring(i, i2), AnnotatedStringKt.access$filterRanges(i, i2, this.spanStylesOrNull), AnnotatedStringKt.access$filterRanges(i, i2, this.paragraphStylesOrNull), AnnotatedStringKt.access$filterRanges(i, i2, this.annotations));
        }
        throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.text;
    }

    public AnnotatedString(String str, List list, List list2) {
        this(str, list.isEmpty() ? null : list, list2.isEmpty() ? null : list2, null);
    }

    public AnnotatedString(String str, List list, List list2, List list3) {
        this.text = str;
        this.spanStylesOrNull = list;
        this.paragraphStylesOrNull = list2;
        this.annotations = list3;
        if (list2 != null) {
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list2, new CipherSuite$Companion$ORDER_BY_NAME$1(3));
            int size = listSortedWith.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                Range range = (Range) listSortedWith.get(i2);
                if (!(range.start >= i)) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.text.length();
                int i3 = range.end;
                if (!(i3 <= length)) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + range.start + ", " + i3 + ") is out of boundary").toString());
                }
                i2++;
                i = i3;
            }
        }
    }
}
