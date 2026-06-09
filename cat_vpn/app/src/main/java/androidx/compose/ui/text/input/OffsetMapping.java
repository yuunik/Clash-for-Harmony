package androidx.compose.ui.text.input;

import androidx.compose.ui.Alignment;

/* JADX INFO: loaded from: classes.dex */
public interface OffsetMapping {

    public final class Companion {
        public static final Alignment.Companion Identity = new Alignment.Companion();
    }

    int originalToTransformed(int i);

    int transformedToOriginal(int i);
}
