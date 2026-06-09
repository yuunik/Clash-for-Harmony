package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UnsignedKt;
import okhttp3.TlsVersion;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.Hpack;
import okhttp3.internal.http2.Http2Connection;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Reader implements Closeable {
    public static final TlsVersion.Companion Companion = new TlsVersion.Companion(16, 0);
    public static final Logger logger = Logger.getLogger(Http2.class.getName());
    public final boolean client;
    public final ContinuationSource continuation;
    public final Hpack.Reader hpackReader;
    public final BufferedSource source;

    public final class ContinuationSource implements Source {
        public int flags;
        public int left;
        public int length;
        public int padding;
        public final BufferedSource source;
        public int streamId;

        public ContinuationSource(BufferedSource bufferedSource) {
            this.source = bufferedSource;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // okio.Source
        public final long read(Buffer buffer, long j) throws IOException {
            int i;
            int i2;
            do {
                int i3 = this.left;
                BufferedSource bufferedSource = this.source;
                if (i3 != 0) {
                    long j2 = bufferedSource.read(buffer, Math.min(j, i3));
                    if (j2 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j2;
                    return j2;
                }
                bufferedSource.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                i = this.streamId;
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                int i4 = ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8) | (bufferedSource.readByte() & 255);
                this.left = i4;
                this.length = i4;
                int i5 = bufferedSource.readByte() & 255;
                this.flags = bufferedSource.readByte() & 255;
                TlsVersion.Companion companion = Http2Reader.Companion;
                if (companion.getLogger().isLoggable(Level.FINE)) {
                    Logger logger = companion.getLogger();
                    ByteString byteString = Http2.CONNECTION_PREFACE;
                    logger.fine(Http2.frameLog(true, this.streamId, this.length, i5, this.flags));
                }
                i2 = bufferedSource.readInt() & Integer.MAX_VALUE;
                this.streamId = i2;
                if (i5 != 9) {
                    throw new IOException(i5 + " != TYPE_CONTINUATION");
                }
            } while (i2 == i);
            throw new IOException("TYPE_CONTINUATION streamId changed");
        }

        @Override // okio.Source
        public final Timeout timeout() {
            return this.source.timeout();
        }
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z) {
        this.source = bufferedSource;
        this.client = z;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.source.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:247:0x047e, code lost:
    
        if (r16 == false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0480, code lost:
    
        r9.receiveHeaders(okhttp3.internal.Util.EMPTY_HEADERS, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017e, code lost:
    
        throw new java.io.IOException(kotlin.UnsignedKt.stringPlus(java.lang.Integer.valueOf(r8), "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean nextFrame(boolean r23, final okhttp3.internal.http2.Http2Connection.ReaderRunnable r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.nextFrame(boolean, okhttp3.internal.http2.Http2Connection$ReaderRunnable):boolean");
    }

    public final void readConnectionPreface(Http2Connection.ReaderRunnable readerRunnable) throws IOException {
        if (this.client) {
            if (!nextFrame(true, readerRunnable)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = this.source.readByteString(byteString.data.length);
        Level level = Level.FINE;
        Logger logger2 = logger;
        if (logger2.isLoggable(level)) {
            logger2.fine(Util.format(UnsignedKt.stringPlus(byteString2.hex(), "<< CONNECTION "), new Object[0]));
        }
        if (!UnsignedKt.areEqual(byteString, byteString2)) {
            throw new IOException(UnsignedKt.stringPlus(byteString2.utf8(), "Expected a connection header but was "));
        }
    }

    public final void readGoAway(Http2Connection.ReaderRunnable readerRunnable, int i, int i2) throws IOException {
        ErrorCode errorCode;
        Object[] array;
        if (i < 8) {
            throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i), "TYPE_GOAWAY length < 8: "));
        }
        if (i2 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i3 = this.source.readInt();
        int i4 = this.source.readInt();
        int i5 = i - 8;
        ErrorCode[] errorCodeArrValues = ErrorCode.values();
        int length = errorCodeArrValues.length;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                errorCode = null;
                break;
            }
            errorCode = errorCodeArrValues[i7];
            if (errorCode.httpCode == i4) {
                break;
            } else {
                i7++;
            }
        }
        if (errorCode == null) {
            throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i4), "TYPE_GOAWAY unexpected error code: "));
        }
        ByteString byteString = ByteString.EMPTY;
        if (i5 > 0) {
            byteString = this.source.readByteString(i5);
        }
        readerRunnable.getClass();
        byteString.getSize$okio();
        Http2Connection http2Connection = Http2Connection.this;
        synchronized (http2Connection) {
            array = http2Connection.streams.values().toArray(new Http2Stream[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            http2Connection.isShutdown = true;
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) array;
        int length2 = http2StreamArr.length;
        while (i6 < length2) {
            Http2Stream http2Stream = http2StreamArr[i6];
            i6++;
            if (http2Stream.id > i3 && http2Stream.isLocallyInitiated()) {
                ErrorCode errorCode2 = ErrorCode.REFUSED_STREAM;
                synchronized (http2Stream) {
                    if (http2Stream.errorCode == null) {
                        http2Stream.errorCode = errorCode2;
                        http2Stream.notifyAll();
                    }
                }
                Http2Connection.this.removeStream$okhttp(http2Stream.id);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        throw new java.io.IOException(kotlin.UnsignedKt.stringPlus(java.lang.Integer.valueOf(r4 + 1), "Header index too large "));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List readHeaderBlock(int r3, int r4, int r5, int r6) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Reader.readHeaderBlock(int, int, int, int):java.util.List");
    }

    public final void readPing(Http2Connection.ReaderRunnable readerRunnable, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i), "TYPE_PING length != 8: "));
        }
        if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        final int i4 = this.source.readInt();
        final int i5 = this.source.readInt();
        if (!((i2 & 1) != 0)) {
            Http2Connection http2Connection = Http2Connection.this;
            TaskQueue taskQueue = http2Connection.writerQueue;
            final String strStringPlus = UnsignedKt.stringPlus(" ping", http2Connection.connectionName);
            final Http2Connection http2Connection2 = Http2Connection.this;
            taskQueue.schedule(new Task(strStringPlus) { // from class: okhttp3.internal.http2.Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1
                @Override // okhttp3.internal.concurrent.Task
                public final long runOnce() {
                    int i6 = i4;
                    int i7 = i5;
                    Http2Connection http2Connection3 = http2Connection2;
                    http2Connection3.getClass();
                    try {
                        http2Connection3.writer.ping(i6, i7, true);
                        return -1L;
                    } catch (IOException e) {
                        http2Connection3.failConnection(e);
                        return -1L;
                    }
                }
            }, 0L);
            return;
        }
        Http2Connection http2Connection3 = Http2Connection.this;
        synchronized (http2Connection3) {
            if (i4 == 1) {
                http2Connection3.intervalPongsReceived++;
            } else if (i4 == 2) {
                http2Connection3.degradedPongsReceived++;
            } else if (i4 == 3) {
                http2Connection3.notifyAll();
            }
        }
    }

    public final void readWindowUpdate(Http2Connection.ReaderRunnable readerRunnable, int i, int i2) throws IOException {
        Object obj;
        if (i != 4) {
            throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i), "TYPE_WINDOW_UPDATE length !=4: "));
        }
        int i3 = this.source.readInt();
        byte[] bArr = Util.EMPTY_BYTE_ARRAY;
        long j = ((long) i3) & 2147483647L;
        if (j == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        if (i2 == 0) {
            Http2Connection http2Connection = Http2Connection.this;
            synchronized (http2Connection) {
                http2Connection.writeBytesMaximum += j;
                http2Connection.notifyAll();
                obj = http2Connection;
            }
        } else {
            Http2Stream stream = Http2Connection.this.getStream(i2);
            if (stream == null) {
                return;
            }
            synchronized (stream) {
                stream.writeBytesMaximum += j;
                obj = stream;
                if (j > 0) {
                    stream.notifyAll();
                    obj = stream;
                }
            }
        }
    }
}
