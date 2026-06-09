package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class InputStreamSource implements Source {
    public final /* synthetic */ int $r8$classId = 0;
    public final Object input;
    public final Object timeout;

    public InputStreamSource(InputStream inputStream, Timeout timeout) {
        this.input = inputStream;
        this.timeout = timeout;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.$r8$classId;
        Object obj = this.input;
        switch (i) {
            case 0:
                ((InputStream) obj).close();
                return;
            default:
                AsyncTimeout asyncTimeout = (AsyncTimeout) obj;
                Source source = (Source) this.timeout;
                asyncTimeout.enter();
                try {
                    source.close();
                    if (asyncTimeout.exit()) {
                        throw asyncTimeout.newTimeoutException(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!asyncTimeout.exit()) {
                        throw e;
                    }
                    throw asyncTimeout.newTimeoutException(e);
                } finally {
                    asyncTimeout.exit();
                }
        }
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        int i = this.$r8$classId;
        Object obj = this.input;
        Object obj2 = this.timeout;
        switch (i) {
            case 0:
                if (j == 0) {
                    return 0L;
                }
                if (!(j >= 0)) {
                    throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
                }
                try {
                    ((Timeout) obj2).throwIfReached();
                    Segment segmentWritableSegment$okio = buffer.writableSegment$okio(1);
                    int i2 = ((InputStream) obj).read(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, (int) Math.min(j, 8192 - segmentWritableSegment$okio.limit));
                    if (i2 == -1) {
                        if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                            buffer.head = segmentWritableSegment$okio.pop();
                            SegmentPool.recycle(segmentWritableSegment$okio);
                        }
                        return -1L;
                    }
                    segmentWritableSegment$okio.limit += i2;
                    long j2 = i2;
                    buffer.size += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (Okio.isAndroidGetsocknameError(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            default:
                AsyncTimeout asyncTimeout = (AsyncTimeout) obj;
                Source source = (Source) obj2;
                asyncTimeout.enter();
                try {
                    long j3 = source.read(buffer, j);
                    if (asyncTimeout.exit()) {
                        throw asyncTimeout.newTimeoutException(null);
                    }
                    return j3;
                } catch (IOException e2) {
                    if (asyncTimeout.exit()) {
                        throw asyncTimeout.newTimeoutException(e2);
                    }
                    throw e2;
                } finally {
                    asyncTimeout.exit();
                }
        }
    }

    @Override // okio.Source
    public final Timeout timeout() {
        switch (this.$r8$classId) {
            case 0:
                return (Timeout) this.timeout;
            default:
                return (AsyncTimeout) this.input;
        }
    }

    public final String toString() {
        switch (this.$r8$classId) {
            case 0:
                return "source(" + ((InputStream) this.input) + ')';
            default:
                return "AsyncTimeout.source(" + ((Source) this.timeout) + ')';
        }
    }

    public InputStreamSource(SocketAsyncTimeout socketAsyncTimeout, InputStreamSource inputStreamSource) {
        this.input = socketAsyncTimeout;
        this.timeout = inputStreamSource;
    }
}
