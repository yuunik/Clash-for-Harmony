package net.lingala.zip4j.util;

import java.io.File;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class InternalZipConstants {
    public static final Charset CHARSET_UTF_8;
    public static final Charset ZIP4J_DEFAULT_CHARSET;

    static {
        String str = File.separator;
        Charset charsetForName = Charset.forName("UTF-8");
        CHARSET_UTF_8 = charsetForName;
        ZIP4J_DEFAULT_CHARSET = charsetForName;
    }
}
