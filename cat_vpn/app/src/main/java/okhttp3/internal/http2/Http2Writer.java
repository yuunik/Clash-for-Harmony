package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UnsignedKt;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Writer implements Closeable {
    public static final Logger logger = Logger.getLogger(Http2.class.getName());
    public final boolean client;
    public boolean closed;
    public final Buffer hpackBuffer;
    public final Hpack.Writer hpackWriter;
    public int maxFrameSize;
    public final BufferedSink sink;

    public Http2Writer(BufferedSink bufferedSink, boolean z) {
        this.sink = bufferedSink;
        this.client = z;
        Buffer buffer = new Buffer();
        this.hpackBuffer = buffer;
        this.maxFrameSize = 16384;
        this.hpackWriter = new Hpack.Writer(buffer);
    }

    public final synchronized void applyAndAckSettings(Settings settings) {
        if (this.closed) {
            throw new IOException("closed");
        }
        int i = this.maxFrameSize;
        int i2 = settings.set;
        if ((i2 & 32) != 0) {
            i = settings.values[5];
        }
        this.maxFrameSize = i;
        if (((i2 & 2) != 0 ? settings.values[1] : -1) != -1) {
            Hpack.Writer writer = this.hpackWriter;
            int i3 = (i2 & 2) != 0 ? settings.values[1] : -1;
            writer.getClass();
            int iMin = Math.min(i3, 16384);
            int i4 = writer.maxDynamicTableByteCount;
            if (i4 != iMin) {
                if (iMin < i4) {
                    writer.smallestHeaderTableSizeSetting = Math.min(writer.smallestHeaderTableSizeSetting, iMin);
                }
                writer.emitDynamicTableSizeUpdate = true;
                writer.maxDynamicTableByteCount = iMin;
                int i5 = writer.dynamicTableByteCount;
                if (iMin < i5) {
                    if (iMin == 0) {
                        Header[] headerArr = writer.dynamicTable;
                        Arrays.fill(headerArr, 0, headerArr.length, (Object) null);
                        writer.nextHeaderIndex = writer.dynamicTable.length - 1;
                        writer.headerCount = 0;
                        writer.dynamicTableByteCount = 0;
                    } else {
                        writer.evictToRecoverBytes(i5 - iMin);
                    }
                }
            }
        }
        frameHeader(0, 0, 4, 1);
        this.sink.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void data(boolean z, int i, Buffer buffer, int i2) {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            this.sink.write(buffer, i2);
        }
    }

    public final void frameHeader(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger2 = logger;
        if (logger2.isLoggable(level)) {
            logger2.fine(Http2.frameLog(false, i, i2, i3, i4));
        }
        if (!(i2 <= this.maxFrameSize)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i2).toString());
        }
        if (!((Integer.MIN_VALUE & i) == 0)) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus(Integer.valueOf(i), "reserved bit set: ").toString());
        }
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        BufferedSink bufferedSink = this.sink;
        bufferedSink.writeByte((i2 >>> 16) & 255);
        bufferedSink.writeByte((i2 >>> 8) & 255);
        bufferedSink.writeByte(i2 & 255);
        bufferedSink.writeByte(i3 & 255);
        bufferedSink.writeByte(i4 & 255);
        bufferedSink.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void goAway(int i, ErrorCode errorCode, byte[] bArr) {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (!(errorCode.httpCode != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        frameHeader(0, bArr.length + 8, 7, 0);
        this.sink.writeInt(i);
        this.sink.writeInt(errorCode.httpCode);
        if (!(bArr.length == 0)) {
            this.sink.write(bArr);
        }
        this.sink.flush();
    }

    public final synchronized void ping(int i, int i2, boolean z) {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, 6, z ? 1 : 0);
        this.sink.writeInt(i);
        this.sink.writeInt(i2);
        this.sink.flush();
    }

    public final synchronized void rstStream(int i, ErrorCode errorCode) {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (!(errorCode.httpCode != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        frameHeader(i, 4, 3, 0);
        this.sink.writeInt(errorCode.httpCode);
        this.sink.flush();
    }

    public final synchronized void windowUpdate(long j, int i) {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(UnsignedKt.stringPlus(Long.valueOf(j), "windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ").toString());
        }
        frameHeader(i, 4, 8, 0);
        this.sink.writeInt((int) j);
        this.sink.flush();
    }

    public final void writeContinuationFrames(long j, int i) {
        while (j > 0) {
            long jMin = Math.min(this.maxFrameSize, j);
            j -= jMin;
            frameHeader(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.sink.write(this.hpackBuffer, jMin);
        }
    }
}
