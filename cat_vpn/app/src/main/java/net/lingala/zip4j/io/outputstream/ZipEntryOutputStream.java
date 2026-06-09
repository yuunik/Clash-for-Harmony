package net.lingala.zip4j.io.outputstream;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ZipEntryOutputStream extends OutputStream {
    public final OutputStream outputStream;
    public long numberOfBytesWrittenForThisEntry = 0;
    public boolean entryClosed = false;

    public ZipEntryOutputStream(CountingOutputStream countingOutputStream) {
        this.outputStream = countingOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.entryClosed) {
            throw new IllegalStateException("ZipEntryOutputStream is closed");
        }
        this.outputStream.write(bArr, i, i2);
        this.numberOfBytesWrittenForThisEntry += (long) i2;
    }
}
