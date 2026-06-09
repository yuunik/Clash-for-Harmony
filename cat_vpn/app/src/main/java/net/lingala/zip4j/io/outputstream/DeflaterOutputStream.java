package net.lingala.zip4j.io.outputstream;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
public final class DeflaterOutputStream extends CompressedOutputStream {
    public final byte[] buff;
    public final Deflater deflater;

    public DeflaterOutputStream(CipherOutputStream cipherOutputStream, int i, int i2) {
        super(cipherOutputStream);
        if (i == 0) {
            throw null;
        }
        this.deflater = new Deflater(i - 1, true);
        this.buff = new byte[i2];
    }

    @Override // net.lingala.zip4j.io.outputstream.CompressedOutputStream
    public final void closeEntry() throws IOException {
        Deflater deflater = this.deflater;
        if (!deflater.finished()) {
            deflater.finish();
            while (!deflater.finished()) {
                byte[] bArr = this.buff;
                int iDeflate = deflater.deflate(bArr, 0, bArr.length);
                if (iDeflate > 0) {
                    super.write(bArr, 0, iDeflate);
                }
            }
        }
        deflater.end();
        super.closeEntry();
    }

    @Override // net.lingala.zip4j.io.outputstream.CompressedOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // net.lingala.zip4j.io.outputstream.CompressedOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // net.lingala.zip4j.io.outputstream.CompressedOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        Deflater deflater = this.deflater;
        deflater.setInput(bArr, i, i2);
        while (!deflater.needsInput()) {
            byte[] bArr2 = this.buff;
            int iDeflate = deflater.deflate(bArr2, 0, bArr2.length);
            if (iDeflate > 0) {
                super.write(bArr2, 0, iDeflate);
            }
        }
    }
}
