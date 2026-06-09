package kotlin.text;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class Charsets {
    public static final Charset UTF_8 = Charset.forName("UTF-8");
    public static volatile Charset utf_32be;
    public static volatile Charset utf_32le;

    static {
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
    }
}
