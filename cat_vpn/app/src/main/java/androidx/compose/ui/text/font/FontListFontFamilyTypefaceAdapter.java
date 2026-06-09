package androidx.compose.ui.text.font;

import kotlin.UnsignedKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.SupervisorJobImpl;

/* JADX INFO: loaded from: classes.dex */
public final class FontListFontFamilyTypefaceAdapter {
    public static final FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 DropExceptionHandler = new FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1();

    public FontListFontFamilyTypefaceAdapter(AsyncTypefaceCache asyncTypefaceCache) {
        UnsignedKt.CoroutineScope(DropExceptionHandler.plus(EmptyCoroutineContext.INSTANCE).plus(new SupervisorJobImpl(null)));
    }
}
