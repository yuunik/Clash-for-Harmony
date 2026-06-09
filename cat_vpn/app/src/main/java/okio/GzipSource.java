package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class GzipSource implements Source {
    public final CRC32 crc;
    public final Inflater inflater;
    public final InflaterSource inflaterSource;
    public byte section;
    public final RealBufferedSource source;

    public GzipSource(Source source) {
        RealBufferedSource realBufferedSource = new RealBufferedSource(source);
        this.source = realBufferedSource;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new InflaterSource(realBufferedSource, inflater);
        this.crc = new CRC32();
    }

    public static void checkEqual(int i, int i2, String str) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.inflaterSource.close();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        RealBufferedSource realBufferedSource;
        Buffer buffer2;
        long j2;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        byte b = this.section;
        CRC32 crc32 = this.crc;
        RealBufferedSource realBufferedSource2 = this.source;
        if (b == 0) {
            realBufferedSource2.require(10L);
            Buffer buffer3 = realBufferedSource2.bufferField;
            byte b2 = buffer3.getByte(3L);
            boolean z = ((b2 >> 1) & 1) == 1;
            if (z) {
                buffer2 = buffer3;
                updateCrc(realBufferedSource2.bufferField, 0L, 10L);
            } else {
                buffer2 = buffer3;
            }
            checkEqual(8075, realBufferedSource2.readShort(), "ID1ID2");
            realBufferedSource2.skip(8L);
            if (((b2 >> 2) & 1) == 1) {
                realBufferedSource2.require(2L);
                if (z) {
                    updateCrc(realBufferedSource2.bufferField, 0L, 2L);
                }
                int i = buffer2.readShort() & 65535;
                long j3 = (short) (((i & 255) << 8) | ((i & 65280) >>> 8));
                realBufferedSource2.require(j3);
                if (z) {
                    updateCrc(realBufferedSource2.bufferField, 0L, j3);
                    j2 = j3;
                } else {
                    j2 = j3;
                }
                realBufferedSource2.skip(j2);
            }
            if (((b2 >> 3) & 1) == 1) {
                long jIndexOf = realBufferedSource2.indexOf((byte) 0, 0L, Long.MAX_VALUE);
                if (jIndexOf == -1) {
                    throw new EOFException();
                }
                if (z) {
                    realBufferedSource = realBufferedSource2;
                    updateCrc(realBufferedSource2.bufferField, 0L, jIndexOf + 1);
                } else {
                    realBufferedSource = realBufferedSource2;
                }
                realBufferedSource.skip(jIndexOf + 1);
            } else {
                realBufferedSource = realBufferedSource2;
            }
            if (((b2 >> 4) & 1) == 1) {
                long jIndexOf2 = realBufferedSource.indexOf((byte) 0, 0L, Long.MAX_VALUE);
                if (jIndexOf2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    updateCrc(realBufferedSource.bufferField, 0L, jIndexOf2 + 1);
                }
                realBufferedSource.skip(jIndexOf2 + 1);
            }
            if (z) {
                realBufferedSource.require(2L);
                int i2 = buffer2.readShort() & 65535;
                checkEqual((short) (((i2 & 255) << 8) | ((i2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            this.section = (byte) 1;
        } else {
            realBufferedSource = realBufferedSource2;
        }
        if (this.section == 1) {
            long j4 = buffer.size;
            long j5 = this.inflaterSource.read(buffer, j);
            if (j5 != -1) {
                updateCrc(buffer, j4, j5);
                return j5;
            }
            this.section = (byte) 2;
        }
        if (this.section == 2) {
            checkEqual(realBufferedSource.readIntLe(), (int) crc32.getValue(), "CRC");
            checkEqual(realBufferedSource.readIntLe(), (int) this.inflater.getBytesWritten(), "ISIZE");
            this.section = (byte) 3;
            if (!realBufferedSource.exhausted()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.source.timeout();
    }

    public final void updateCrc(Buffer buffer, long j, long j2) {
        Segment segment = buffer.head;
        while (true) {
            int i = segment.limit;
            int i2 = segment.pos;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            segment = segment.next;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) segment.pos) + j);
            int iMin = (int) Math.min(segment.limit - i3, j2);
            this.crc.update(segment.data, i3, iMin);
            j2 -= (long) iMin;
            segment = segment.next;
            j = 0;
        }
    }
}
