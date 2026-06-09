package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class InflaterSource implements Source {
    public int bufferBytesHeldByInflater;
    public boolean closed;
    public final Inflater inflater;
    public final BufferedSource source;

    public InflaterSource(RealBufferedSource realBufferedSource, Inflater inflater) {
        this.source = realBufferedSource;
        this.inflater = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.closed) {
            return;
        }
        this.inflater.end();
        this.closed = true;
        this.source.close();
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        do {
            long orInflate = readOrInflate(buffer, j);
            if (orInflate > 0) {
                return orInflate;
            }
            Inflater inflater = this.inflater;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.source.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    public final long readOrInflate(Buffer buffer, long j) throws IOException {
        Inflater inflater = this.inflater;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
            int iMin = (int) Math.min(j, 8192 - segmentWritableSegment$okio.limit);
            boolean zNeedsInput = inflater.needsInput();
            BufferedSource bufferedSource = this.source;
            if (zNeedsInput && !bufferedSource.exhausted()) {
                Segment segment = bufferedSource.getBuffer().head;
                int i = segment.limit;
                int i2 = segment.pos;
                int i3 = i - i2;
                this.bufferBytesHeldByInflater = i3;
                inflater.setInput(segment.data, i2, i3);
            }
            int iInflate = inflater.inflate(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, iMin);
            int i4 = this.bufferBytesHeldByInflater;
            if (i4 != 0) {
                int remaining = i4 - inflater.getRemaining();
                this.bufferBytesHeldByInflater -= remaining;
                bufferedSource.skip(remaining);
            }
            if (iInflate > 0) {
                segmentWritableSegment$okio.limit += iInflate;
                long j2 = iInflate;
                buffer.size += j2;
                return j2;
            }
            if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                buffer.head = segmentWritableSegment$okio.pop();
                SegmentPool.recycle(segmentWritableSegment$okio);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return this.source.timeout();
    }
}
