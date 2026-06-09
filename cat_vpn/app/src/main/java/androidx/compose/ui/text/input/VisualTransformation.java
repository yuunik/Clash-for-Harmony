package androidx.compose.ui.text.input;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.text.AnnotatedString;

/* JADX INFO: loaded from: classes.dex */
public interface VisualTransformation {
    public static final Alignment.Companion Companion = Alignment.Companion.$$INSTANCE$4;

    TransformedText filter(AnnotatedString annotatedString);
}
