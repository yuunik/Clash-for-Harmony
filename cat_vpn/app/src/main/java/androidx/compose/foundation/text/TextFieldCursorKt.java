package androidx.compose.foundation.text;

import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.foundation.MagnifierKt$magnifier$1;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextFieldCursorKt {
    public static final float DefaultCursorThickness;
    public static final InfiniteRepeatableSpec cursorAnimationSpec;

    static {
        MagnifierKt$magnifier$1 magnifierKt$magnifier$1 = MagnifierKt$magnifier$1.INSTANCE$21;
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = new KeyframesSpec.KeyframesSpecConfig();
        magnifierKt$magnifier$1.invoke(keyframesSpecConfig);
        cursorAnimationSpec = Okio.m617infiniteRepeatable9IiC70o$default(new KeyframesSpec(keyframesSpecConfig), 0, 6);
        DefaultCursorThickness = 2;
    }
}
