package com.github.kr328.clash.app.util;

import androidx.compose.ui.text.AnnotatedString;
import java.io.IOException;
import java.util.Formattable;
import java.util.Formatter;

/* JADX INFO: loaded from: classes.dex */
public final class FormattableAnnotatedString implements Formattable {
    public final AnnotatedString string;

    public FormattableAnnotatedString(AnnotatedString annotatedString) {
        this.string = annotatedString;
    }

    @Override // java.util.Formattable
    public final void formatTo(Formatter formatter, int i, int i2, int i3) throws IOException {
        formatter.flush();
        Appendable appendableOut = formatter.out();
        boolean z = appendableOut instanceof AnnotatedString.Builder;
        AnnotatedString annotatedString = this.string;
        if (z) {
            ((AnnotatedString.Builder) appendableOut).append(annotatedString);
        } else {
            appendableOut.append(annotatedString.text);
        }
    }
}
