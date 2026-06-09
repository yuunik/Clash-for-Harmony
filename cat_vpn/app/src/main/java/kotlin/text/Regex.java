package kotlin.text;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class Regex implements Serializable {
    public final Pattern nativePattern;

    public Regex(String str) {
        this.nativePattern = Pattern.compile(str);
    }

    public final String toString() {
        return this.nativePattern.toString();
    }
}
