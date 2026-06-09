package net.lingala.zip4j.exception;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class ZipException extends IOException {
    public ZipException(Exception exc) {
        super(exc);
    }

    public ZipException(String str) {
        super(str);
    }
}
