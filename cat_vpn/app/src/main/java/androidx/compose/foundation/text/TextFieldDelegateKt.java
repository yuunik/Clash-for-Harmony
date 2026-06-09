package androidx.compose.foundation.text;

import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraphIntrinsics;
import androidx.compose.ui.unit.Density;
import kotlin.UnsignedKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt__StringsKt;
import okio.Okio;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldDelegateKt {
    public static final String EmptyTextReplacement = StringsKt__StringsKt.repeat("H", 10);

    public static final long computeSizeForDefaultText(TextStyle textStyle, Density density, FontFamily.Resolver resolver, String str, int i) {
        EmptyList emptyList = EmptyList.INSTANCE;
        long jConstraints$default = Utf8.Constraints$default(0, 0, 15);
        AndroidParagraphIntrinsics androidParagraphIntrinsics = new AndroidParagraphIntrinsics(textStyle, resolver, density, str, emptyList, emptyList);
        return UnsignedKt.IntSize(Okio.ceilToIntPx(androidParagraphIntrinsics.getMinIntrinsicWidth()), Okio.ceilToIntPx(new AndroidParagraph(androidParagraphIntrinsics, i, false, jConstraints$default).getHeight()));
    }
}
