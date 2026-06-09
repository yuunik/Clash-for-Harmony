package okio;

import java.util.zip.Deflater;
import okhttp3.internal.Util;
import okhttp3.internal.http1.Http1ExchangeCodec;

/* JADX INFO: loaded from: classes.dex */
public final class DeflaterSink implements Sink {
    public final /* synthetic */ int $r8$classId = 1;
    public boolean closed;
    public final Object deflater;
    public final Object sink;

    public DeflaterSink(Http1ExchangeCodec http1ExchangeCodec) {
        this.deflater = http1ExchangeCodec;
        this.sink = new ForwardingTimeout(http1ExchangeCodec.sink.timeout());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.$r8$classId;
        Object obj = this.sink;
        Object obj2 = this.deflater;
        switch (i) {
            case 0:
                if (this.closed) {
                    return;
                }
                try {
                    ((Deflater) obj2).finish();
                    deflate(false);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ((Deflater) obj2).end();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((BufferedSink) obj).close();
                    break;
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.closed = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                if (this.closed) {
                    return;
                }
                this.closed = true;
                Http1ExchangeCodec http1ExchangeCodec = (Http1ExchangeCodec) obj2;
                ForwardingTimeout forwardingTimeout = (ForwardingTimeout) obj;
                http1ExchangeCodec.getClass();
                Timeout timeout = forwardingTimeout.delegate;
                forwardingTimeout.delegate = Timeout.NONE;
                timeout.clearDeadline();
                timeout.clearTimeout();
                http1ExchangeCodec.state = 3;
                return;
        }
    }

    public final void deflate(boolean z) {
        Segment segmentWritableSegment$okio;
        Object obj = this.sink;
        Buffer buffer = ((BufferedSink) obj).getBuffer();
        while (true) {
            segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            Object obj2 = this.deflater;
            byte[] bArr = segmentWritableSegment$okio.data;
            Deflater deflater = (Deflater) obj2;
            int i = segmentWritableSegment$okio.limit;
            int i2 = 8192 - i;
            int iDeflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (iDeflate > 0) {
                segmentWritableSegment$okio.limit += iDeflate;
                buffer.size += (long) iDeflate;
                ((BufferedSink) obj).emitCompleteSegments();
            } else if (((Deflater) obj2).needsInput()) {
                break;
            }
        }
        if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
            buffer.head = segmentWritableSegment$okio.pop();
            SegmentPool.recycle(segmentWritableSegment$okio);
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
        switch (this.$r8$classId) {
            case 0:
                deflate(true);
                ((BufferedSink) this.sink).flush();
                break;
            default:
                if (!this.closed) {
                    ((Http1ExchangeCodec) this.deflater).sink.flush();
                    break;
                }
                break;
        }
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        int i = this.$r8$classId;
        Object obj = this.sink;
        switch (i) {
            case 0:
                return ((BufferedSink) obj).timeout();
            default:
                return (ForwardingTimeout) obj;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "DeflaterSink(" + ((BufferedSink) this.sink) + ')';
            default:
                return super.toString();
        }
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) {
        int i = this.$r8$classId;
        Object obj = this.deflater;
        switch (i) {
            case 0:
                _UtilKt.checkOffsetAndCount(buffer.size, 0L, j);
                while (j > 0) {
                    Segment segment = buffer.head;
                    int iMin = (int) Math.min(j, segment.limit - segment.pos);
                    ((Deflater) obj).setInput(segment.data, segment.pos, iMin);
                    deflate(false);
                    long j2 = iMin;
                    buffer.size -= j2;
                    int i2 = segment.pos + iMin;
                    segment.pos = i2;
                    if (i2 == segment.limit) {
                        buffer.head = segment.pop();
                        SegmentPool.recycle(segment);
                    }
                    j -= j2;
                }
                return;
            default:
                if (!(!this.closed)) {
                    throw new IllegalStateException("closed".toString());
                }
                Util.checkOffsetAndCount(buffer.size, 0L, j);
                ((Http1ExchangeCodec) obj).sink.write(buffer, j);
                return;
        }
    }

    public DeflaterSink(Buffer buffer, Deflater deflater) {
        this(new RealBufferedSink(buffer), deflater);
    }

    public DeflaterSink(RealBufferedSink realBufferedSink, Deflater deflater) {
        this.sink = realBufferedSink;
        this.deflater = deflater;
    }
}
