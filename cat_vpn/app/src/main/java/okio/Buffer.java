package okio;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.text.Charsets;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public final class Buffer implements BufferedSource, BufferedSink, Cloneable, ByteChannel {
    public Segment head;
    public long size;

    public final class UnsafeCursor implements Closeable {
        public Buffer buffer;
        public byte[] data;
        public boolean readWrite;
        public Segment segment;
        public long offset = -1;
        public int start = -1;
        public int end = -1;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (!(this.buffer != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.buffer = null;
            this.segment = null;
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        public final void resizeBuffer(long j) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            long j2 = buffer.size;
            int i = 1;
            if (j <= j2) {
                if (!(j >= 0)) {
                    throw new IllegalArgumentException(("newSize < 0: " + j).toString());
                }
                long j3 = j2 - j;
                while (true) {
                    if (j3 <= 0) {
                        break;
                    }
                    Segment segment = buffer.head.prev;
                    int i2 = segment.limit;
                    long j4 = i2 - segment.pos;
                    if (j4 > j3) {
                        segment.limit = i2 - ((int) j3);
                        break;
                    } else {
                        buffer.head = segment.pop();
                        SegmentPool.recycle(segment);
                        j3 -= j4;
                    }
                }
                this.segment = null;
                this.offset = j;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    Segment segmentWritableSegment$okio = buffer.writableSegment$okio(i);
                    int iMin = (int) Math.min(j5, 8192 - segmentWritableSegment$okio.limit);
                    int i3 = segmentWritableSegment$okio.limit + iMin;
                    segmentWritableSegment$okio.limit = i3;
                    j5 -= (long) iMin;
                    if (z) {
                        this.segment = segmentWritableSegment$okio;
                        this.offset = j2;
                        this.data = segmentWritableSegment$okio.data;
                        this.start = i3 - iMin;
                        this.end = i3;
                        z = false;
                    }
                    i = 1;
                }
            }
            buffer.size = j;
        }

        public final int seek(long j) {
            Buffer buffer = this.buffer;
            if (buffer == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j >= -1) {
                long j2 = buffer.size;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.segment = null;
                        this.offset = j;
                        this.data = null;
                        this.start = -1;
                        this.end = -1;
                        return -1;
                    }
                    Segment segment = buffer.head;
                    Segment segment2 = this.segment;
                    long j3 = 0;
                    if (segment2 != null) {
                        long j4 = this.offset - ((long) (this.start - segment2.pos));
                        if (j4 > j) {
                            j2 = j4;
                        } else {
                            j3 = j4;
                            segment2 = segment;
                            segment = segment2;
                        }
                    } else {
                        segment2 = segment;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            long j5 = ((long) (segment.limit - segment.pos)) + j3;
                            if (j < j5) {
                                break;
                            }
                            segment = segment.next;
                            j3 = j5;
                        }
                    } else {
                        while (j2 > j) {
                            segment2 = segment2.prev;
                            j2 -= (long) (segment2.limit - segment2.pos);
                        }
                        j3 = j2;
                        segment = segment2;
                    }
                    if (this.readWrite && segment.shared) {
                        byte[] bArr = segment.data;
                        Segment segment3 = new Segment(Arrays.copyOf(bArr, bArr.length), segment.pos, segment.limit, false, true);
                        if (buffer.head == segment) {
                            buffer.head = segment3;
                        }
                        segment.push(segment3);
                        segment3.prev.pop();
                        segment = segment3;
                    }
                    this.segment = segment;
                    this.offset = j;
                    this.data = segment.data;
                    int i = segment.pos + ((int) (j - j3));
                    this.start = i;
                    int i2 = segment.limit;
                    this.end = i2;
                    return i2 - i;
                }
            }
            throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + buffer.size);
        }
    }

    public final Object clone() {
        Buffer buffer = new Buffer();
        if (this.size != 0) {
            Segment segment = this.head;
            Segment segmentSharedCopy = segment.sharedCopy();
            buffer.head = segmentSharedCopy;
            segmentSharedCopy.prev = segmentSharedCopy;
            segmentSharedCopy.next = segmentSharedCopy;
            for (Segment segment2 = segment.next; segment2 != segment; segment2 = segment2.next) {
                segmentSharedCopy.prev.push(segment2.sharedCopy());
            }
            buffer.size = this.size;
        }
        return buffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.Sink
    public final void close() {
    }

    public final void copyTo(Buffer buffer, long j, long j2) {
        _UtilKt.checkOffsetAndCount(this.size, j, j2);
        if (j2 == 0) {
            return;
        }
        buffer.size += j2;
        Segment segment = this.head;
        while (true) {
            long j3 = segment.limit - segment.pos;
            if (j < j3) {
                break;
            }
            j -= j3;
            segment = segment.next;
        }
        while (j2 > 0) {
            Segment segmentSharedCopy = segment.sharedCopy();
            int i = segmentSharedCopy.pos + ((int) j);
            segmentSharedCopy.pos = i;
            segmentSharedCopy.limit = Math.min(i + ((int) j2), segmentSharedCopy.limit);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segmentSharedCopy.prev = segmentSharedCopy;
                segmentSharedCopy.next = segmentSharedCopy;
                buffer.head = segmentSharedCopy;
            } else {
                segment2.prev.push(segmentSharedCopy);
            }
            j2 -= (long) (segmentSharedCopy.limit - segmentSharedCopy.pos);
            segment = segment.next;
            j = 0;
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink emit() {
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink emitCompleteSegments() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Buffer) {
                long j = this.size;
                Buffer buffer = (Buffer) obj;
                if (j == buffer.size) {
                    if (j != 0) {
                        Segment segment = this.head;
                        Segment segment2 = buffer.head;
                        int i = segment.pos;
                        int i2 = segment2.pos;
                        long j2 = 0;
                        while (j2 < this.size) {
                            long jMin = Math.min(segment.limit - i, segment2.limit - i2);
                            long j3 = 0;
                            while (j3 < jMin) {
                                int i3 = i + 1;
                                byte b = segment.data[i];
                                int i4 = i2 + 1;
                                if (b == segment2.data[i2]) {
                                    j3++;
                                    i2 = i4;
                                    i = i3;
                                }
                            }
                            if (i == segment.limit) {
                                Segment segment3 = segment.next;
                                i = segment3.pos;
                                segment = segment3;
                            }
                            if (i2 == segment2.limit) {
                                segment2 = segment2.next;
                                i2 = segment2.pos;
                            }
                            j2 += jMin;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final boolean exhausted() {
        return this.size == 0;
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public final Buffer getBuffer() {
        return this;
    }

    public final byte getByte(long j) {
        _UtilKt.checkOffsetAndCount(this.size, j, 1L);
        Segment segment = this.head;
        segment.getClass();
        long j2 = this.size;
        if (j2 - j < j) {
            while (j2 > j) {
                segment = segment.prev;
                j2 -= (long) (segment.limit - segment.pos);
            }
            return segment.data[(int) ((((long) segment.pos) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = segment.limit;
            int i2 = segment.pos;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return segment.data[(int) ((((long) i2) + j) - j3)];
            }
            segment = segment.next;
            j3 = j4;
        }
    }

    public final int hashCode() {
        Segment segment = this.head;
        if (segment == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = segment.limit;
            for (int i3 = segment.pos; i3 < i2; i3++) {
                i = (i * 31) + segment.data[i3];
            }
            segment = segment.next;
        } while (segment != this.head);
        return i;
    }

    public final long indexOf(byte b, long j, long j2) {
        Segment segment;
        long j3 = 0;
        boolean z = false;
        if (0 <= j && j <= j2) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(("size=" + this.size + " fromIndex=" + j + " toIndex=" + j2).toString());
        }
        long j4 = this.size;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (segment = this.head) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                segment = segment.prev;
                j4 -= (long) (segment.limit - segment.pos);
            }
            while (j4 < j2) {
                int iMin = (int) Math.min(segment.limit, (((long) segment.pos) + j2) - j4);
                for (int i = (int) ((((long) segment.pos) + j) - j4); i < iMin; i++) {
                    if (segment.data[i] == b) {
                        return ((long) (i - segment.pos)) + j4;
                    }
                }
                j4 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (segment.limit - segment.pos)) + j3;
            if (j5 > j) {
                break;
            }
            segment = segment.next;
            j3 = j5;
        }
        while (j3 < j2) {
            int iMin2 = (int) Math.min(segment.limit, (((long) segment.pos) + j2) - j3);
            for (int i2 = (int) ((((long) segment.pos) + j) - j3); i2 < iMin2; i2++) {
                if (segment.data[i2] == b) {
                    return ((long) (i2 - segment.pos)) + j3;
                }
            }
            j3 += (long) (segment.limit - segment.pos);
            segment = segment.next;
            j = j3;
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), segment.limit - segment.pos);
        byteBuffer.put(segment.data, segment.pos, iMin);
        int i = segment.pos + iMin;
        segment.pos = i;
        this.size -= (long) iMin;
        if (i == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    public final UnsafeCursor readAndWriteUnsafe(UnsafeCursor unsafeCursor) {
        byte[] bArr = _BufferKt.HEX_DIGIT_BYTES;
        if (unsafeCursor == _UtilKt.DEFAULT__new_UnsafeCursor) {
            unsafeCursor = new UnsafeCursor();
        }
        if (!(unsafeCursor.buffer == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        unsafeCursor.buffer = this;
        unsafeCursor.readWrite = true;
        return unsafeCursor;
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        long j = this.size;
        if (j == 0) {
            throw new EOFException();
        }
        Segment segment = this.head;
        int i = segment.pos;
        int i2 = segment.limit;
        int i3 = i + 1;
        byte b = segment.data[i];
        this.size = j - 1;
        if (i3 == i2) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i3;
        }
        return b;
    }

    @Override // okio.BufferedSource
    public final byte[] readByteArray() {
        return readByteArray(this.size);
    }

    public final ByteString readByteString() {
        return readByteString(this.size);
    }

    @Override // okio.BufferedSource
    public final void readFully(Buffer buffer, long j) throws EOFException {
        long j2 = this.size;
        if (j2 >= j) {
            buffer.write(this, j);
        } else {
            buffer.write(this, j2);
            throw new EOFException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a5 A[EDGE_INSN: B:44:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long readHexadecimalUnsignedLong() throws java.io.EOFException {
        /*
            r14 = this;
            long r0 = r14.size
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lac
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            okio.Segment r7 = r14.head
            int r8 = r7.pos
            int r9 = r7.limit
        L12:
            if (r8 >= r9) goto L91
            byte[] r10 = r7.data
            r10 = r10[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L25
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L25
            int r11 = r10 - r11
            goto L3e
        L25:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L30
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L30
            goto L3a
        L30:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L69
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L69
        L3a:
            int r11 = r10 - r11
            int r11 = r11 + 10
        L3e:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L4e
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L12
        L4e:
            okio.Buffer r0 = new okio.Buffer
            r0.<init>()
            r0.writeHexadecimalUnsignedLong(r4)
            r0.m598writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.readUtf8()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L69:
            r6 = 1
            if (r1 == 0) goto L6d
            goto L91
        L6d:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 2
            char[] r2 = new char[r2]
            char[] r3 = kotlin.ResultKt.HEX_DIGIT_CHARS
            int r4 = r10 >> 4
            r4 = r4 & 15
            char r4 = r3[r4]
            r2[r0] = r4
            r0 = r10 & 15
            char r0 = r3[r0]
            r2[r6] = r0
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L91:
            if (r8 != r9) goto L9d
            okio.Segment r8 = r7.pop()
            r14.head = r8
            okio.SegmentPool.recycle(r7)
            goto L9f
        L9d:
            r7.pos = r8
        L9f:
            if (r6 != 0) goto La5
            okio.Segment r7 = r14.head
            if (r7 != 0) goto Lc
        La5:
            long r2 = r14.size
            long r0 = (long) r1
            long r2 = r2 - r0
            r14.size = r2
            return r4
        Lac:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Buffer.readHexadecimalUnsignedLong():long");
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        long j = this.size;
        if (j < 4) {
            throw new EOFException();
        }
        Segment segment = this.head;
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        int i3 = i + 1;
        byte[] bArr = segment.data;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.size = j - 4;
        if (i8 == i2) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i8;
        }
        return i9;
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        long j = this.size;
        if (j < 8) {
            throw new EOFException();
        }
        Segment segment = this.head;
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        int i3 = i + 1;
        byte[] bArr = segment.data;
        long j2 = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j3 = ((((long) bArr[i3]) & 255) << 48) | j2;
        int i5 = i4 + 1;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i6 + 1;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j9 = j8 | (((long) bArr[i9]) & 255);
        this.size = j - 8;
        if (i10 == i2) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i10;
        }
        return j9;
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        long j = this.size;
        if (j < 2) {
            throw new EOFException();
        }
        Segment segment = this.head;
        int i = segment.pos;
        int i2 = segment.limit;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        int i3 = i + 1;
        byte[] bArr = segment.data;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.size = j - 2;
        if (i4 == i2) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = i4;
        }
        return (short) i5;
    }

    public final String readString(long j, Charset charset) throws EOFException {
        if (!(j >= 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.size < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        Segment segment = this.head;
        int i = segment.pos;
        if (((long) i) + j > segment.limit) {
            return new String(readByteArray(j), charset);
        }
        int i2 = (int) j;
        String str = new String(segment.data, i, i2, charset);
        int i3 = segment.pos + i2;
        segment.pos = i3;
        this.size -= j;
        if (i3 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return str;
    }

    public final String readUtf8() {
        return readString(this.size, Charsets.UTF_8);
    }

    @Override // okio.BufferedSource
    public final String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final void require(long j) throws EOFException {
        if (this.size < j) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public final int select(Options options) throws EOFException {
        int iSelectPrefix = _BufferKt.selectPrefix(this, options, false);
        if (iSelectPrefix == -1) {
            return -1;
        }
        skip(options.byteStrings[iSelectPrefix].getSize$okio());
        return iSelectPrefix;
    }

    @Override // okio.BufferedSource
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            Segment segment = this.head;
            if (segment == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            long j2 = iMin;
            this.size -= j2;
            j -= j2;
            int i = segment.pos + iMin;
            segment.pos = i;
            if (i == segment.limit) {
                this.head = segment.pop();
                SegmentPool.recycle(segment);
            }
        }
    }

    public final ByteString snapshot(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        _UtilKt.checkOffsetAndCount(this.size, 0L, i);
        Segment segment = this.head;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = segment.limit;
            int i6 = segment.pos;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            segment = segment.next;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        Segment segment2 = this.head;
        int i7 = 0;
        while (i2 < i) {
            bArr[i7] = segment2.data;
            i2 += segment2.limit - segment2.pos;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = segment2.pos;
            segment2.shared = true;
            i7++;
            segment2 = segment2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.Source
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public final String toString() {
        long j = this.size;
        if (j <= 2147483647L) {
            return snapshot((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.size).toString());
    }

    public final Segment writableSegment$okio(int i) {
        if (!(i >= 1 && i <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        Segment segment = this.head;
        if (segment == null) {
            Segment segmentTake = SegmentPool.take();
            this.head = segmentTake;
            segmentTake.prev = segmentTake;
            segmentTake.next = segmentTake;
            return segmentTake;
        }
        Segment segment2 = segment.prev;
        if (segment2.limit + i <= 8192 && segment2.owner) {
            return segment2;
        }
        Segment segmentTake2 = SegmentPool.take();
        segment2.push(segmentTake2);
        return segmentTake2;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i, 8192 - segmentWritableSegment$okio.limit);
            byteBuffer.get(segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, iMin);
            i -= iMin;
            segmentWritableSegment$okio.limit += iMin;
        }
        this.size += (long) iRemaining;
        return iRemaining;
    }

    public final void writeAll(Source source) {
        while (source.read(this, 8192L) != -1) {
        }
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeByte(int i) {
        m598writeByte(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final Buffer writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            m598writeByte(48);
        } else {
            long j2 = (j >>> 1) | j;
            long j3 = j2 | (j2 >>> 2);
            long j4 = j3 | (j3 >>> 4);
            long j5 = j4 | (j4 >>> 8);
            long j6 = j5 | (j5 >>> 16);
            long j7 = j6 | (j6 >>> 32);
            long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
            long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
            long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
            long j11 = j10 + (j10 >>> 8);
            long j12 = j11 + (j11 >>> 16);
            int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
            Segment segmentWritableSegment$okio = writableSegment$okio(i);
            int i2 = segmentWritableSegment$okio.limit;
            for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
                segmentWritableSegment$okio.data[i3] = _BufferKt.HEX_DIGIT_BYTES[(int) (15 & j)];
                j >>>= 4;
            }
            segmentWritableSegment$okio.limit += i;
            this.size += (long) i;
        }
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeInt(int i) {
        m599writeInt(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeShort(int i) {
        m600writeShort(i);
        return this;
    }

    @Override // okio.BufferedSink
    public final BufferedSink writeUtf8(String str) {
        writeUtf8(0, str.length(), str);
        return this;
    }

    public final void writeUtf8CodePoint(int i) {
        String str;
        long j;
        long j2;
        if (i < 128) {
            m598writeByte(i);
            return;
        }
        if (i < 2048) {
            Segment segmentWritableSegment$okio = writableSegment$okio(2);
            int i2 = segmentWritableSegment$okio.limit;
            byte[] bArr = segmentWritableSegment$okio.data;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            segmentWritableSegment$okio.limit = i2 + 2;
            j = this.size;
            j2 = 2;
        } else {
            int i3 = 0;
            if (55296 <= i && i < 57344) {
                m598writeByte(63);
                return;
            }
            if (i < 65536) {
                Segment segmentWritableSegment$okio2 = writableSegment$okio(3);
                int i4 = segmentWritableSegment$okio2.limit;
                byte[] bArr2 = segmentWritableSegment$okio2.data;
                bArr2[i4] = (byte) ((i >> 12) | 224);
                bArr2[i4 + 1] = (byte) (((i >> 6) & 63) | 128);
                bArr2[i4 + 2] = (byte) ((i & 63) | 128);
                segmentWritableSegment$okio2.limit = i4 + 3;
                j = this.size;
                j2 = 3;
            } else {
                if (i > 1114111) {
                    StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
                    if (i != 0) {
                        char[] cArr = ResultKt.HEX_DIGIT_CHARS;
                        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
                        while (i3 < 8 && cArr2[i3] == '0') {
                            i3++;
                        }
                        if (i3 < 0) {
                            throw new IndexOutOfBoundsException(_BOUNDARY$$ExternalSyntheticOutline0.m("startIndex: ", i3, ", endIndex: 8, size: 8"));
                        }
                        if (i3 > 8) {
                            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("startIndex: ", i3, " > endIndex: 8"));
                        }
                        str = new String(cArr2, i3, 8 - i3);
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    throw new IllegalArgumentException(sb.toString());
                }
                Segment segmentWritableSegment$okio3 = writableSegment$okio(4);
                int i5 = segmentWritableSegment$okio3.limit;
                byte[] bArr3 = segmentWritableSegment$okio3.data;
                bArr3[i5] = (byte) ((i >> 18) | 240);
                bArr3[i5 + 1] = (byte) (((i >> 12) & 63) | 128);
                bArr3[i5 + 2] = (byte) (((i >> 6) & 63) | 128);
                bArr3[i5 + 3] = (byte) ((i & 63) | 128);
                segmentWritableSegment$okio3.limit = i5 + 4;
                j = this.size;
                j2 = 4;
            }
        }
        this.size = j + j2;
    }

    public final int read(byte[] bArr, int i, int i2) {
        _UtilKt.checkOffsetAndCount(bArr.length, i, i2);
        Segment segment = this.head;
        if (segment == null) {
            return -1;
        }
        int iMin = Math.min(i2, segment.limit - segment.pos);
        int i3 = segment.pos;
        System.arraycopy(segment.data, i3, bArr, i, (i3 + iMin) - i3);
        int i4 = segment.pos + iMin;
        segment.pos = i4;
        this.size -= (long) iMin;
        if (i4 == segment.limit) {
            this.head = segment.pop();
            SegmentPool.recycle(segment);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public final String readString(Charset charset) {
        return readString(this.size, charset);
    }

    @Override // okio.BufferedSource
    public final String readUtf8LineStrict(long j) throws EOFException {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j).toString());
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        byte b = (byte) 10;
        long jIndexOf = indexOf(b, 0L, j2);
        if (jIndexOf != -1) {
            return _BufferKt.readUtf8Line(this, jIndexOf);
        }
        if (j2 < this.size && getByte(j2 - 1) == ((byte) 13) && getByte(j2) == b) {
            return _BufferKt.readUtf8Line(this, j2);
        }
        Buffer buffer = new Buffer();
        copyTo(buffer, 0L, Math.min(32, this.size));
        throw new EOFException("\\n not found: limit=" + Math.min(this.size, j) + " content=" + buffer.readByteString().hex() + (char) 8230);
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink write(ByteString byteString) {
        m597write(byteString);
        return this;
    }

    /* JADX INFO: renamed from: writeByte, reason: collision with other method in class */
    public final void m598writeByte(int i) {
        Segment segmentWritableSegment$okio = writableSegment$okio(1);
        int i2 = segmentWritableSegment$okio.limit;
        segmentWritableSegment$okio.limit = i2 + 1;
        segmentWritableSegment$okio.data[i2] = (byte) i;
        this.size++;
    }

    /* JADX INFO: renamed from: writeInt, reason: collision with other method in class */
    public final void m599writeInt(int i) {
        Segment segmentWritableSegment$okio = writableSegment$okio(4);
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        byte[] bArr = segmentWritableSegment$okio.data;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i5 + 1;
        this.size += 4;
    }

    /* JADX INFO: renamed from: writeShort, reason: collision with other method in class */
    public final void m600writeShort(int i) {
        Segment segmentWritableSegment$okio = writableSegment$okio(2);
        int i2 = segmentWritableSegment$okio.limit;
        int i3 = i2 + 1;
        byte[] bArr = segmentWritableSegment$okio.data;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        segmentWritableSegment$okio.limit = i3 + 1;
        this.size += 2;
    }

    public final void writeUtf8(int i, int i2, String str) {
        char cCharAt;
        long j;
        long j2;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("beginIndex < 0: ", i).toString());
        }
        if (!(i2 >= i)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("endIndex < beginIndex: ", i2, " < ", i).toString());
        }
        if (!(i2 <= str.length())) {
            StringBuilder sbM1m = _BOUNDARY$$ExternalSyntheticOutline0.m1m("endIndex > string.length: ", i2, " > ");
            sbM1m.append(str.length());
            throw new IllegalArgumentException(sbM1m.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                Segment segmentWritableSegment$okio = writableSegment$okio(1);
                int i3 = segmentWritableSegment$okio.limit - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                byte[] bArr = segmentWritableSegment$okio.data;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = segmentWritableSegment$okio.limit;
                int i6 = (i3 + i) - i5;
                segmentWritableSegment$okio.limit = i5 + i6;
                this.size += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    Segment segmentWritableSegment$okio2 = writableSegment$okio(2);
                    int i7 = segmentWritableSegment$okio2.limit;
                    byte[] bArr2 = segmentWritableSegment$okio2.data;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio2.limit = i7 + 2;
                    j = this.size;
                    j2 = 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    Segment segmentWritableSegment$okio3 = writableSegment$okio(3);
                    int i8 = segmentWritableSegment$okio3.limit;
                    byte[] bArr3 = segmentWritableSegment$okio3.data;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    segmentWritableSegment$okio3.limit = i8 + 3;
                    j = this.size;
                    j2 = 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 <= 56319) {
                        if (56320 <= cCharAt3 && cCharAt3 < 57344) {
                            int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                            Segment segmentWritableSegment$okio4 = writableSegment$okio(4);
                            int i11 = segmentWritableSegment$okio4.limit;
                            byte[] bArr4 = segmentWritableSegment$okio4.data;
                            bArr4[i11] = (byte) ((i10 >> 18) | 240);
                            bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                            bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                            bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                            segmentWritableSegment$okio4.limit = i11 + 4;
                            this.size += 4;
                            i += 2;
                        }
                    }
                    m598writeByte(63);
                    i = i9;
                }
                this.size = j + j2;
                i++;
            }
        }
    }

    public final byte[] readByteArray(long j) throws EOFException {
        if (!(j >= 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.size < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // okio.BufferedSource
    public final ByteString readByteString(long j) throws EOFException {
        if (!(j >= 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("byteCount: " + j).toString());
        }
        if (this.size < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ByteString(readByteArray(j));
        }
        ByteString byteStringSnapshot = snapshot((int) j);
        skip(j);
        return byteStringSnapshot;
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // okio.BufferedSink
    public final BufferedSink write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) {
        Segment segmentTake;
        if (buffer != this) {
            _UtilKt.checkOffsetAndCount(buffer.size, 0L, j);
            while (j > 0) {
                Segment segment = buffer.head;
                int i = segment.limit - segment.pos;
                if (j < i) {
                    Segment segment2 = this.head;
                    Segment segment3 = segment2 != null ? segment2.prev : null;
                    if (segment3 != null && segment3.owner) {
                        if ((((long) segment3.limit) + j) - ((long) (segment3.shared ? 0 : segment3.pos)) <= 8192) {
                            segment.writeTo(segment3, (int) j);
                            buffer.size -= j;
                            this.size += j;
                            return;
                        }
                    }
                    int i2 = (int) j;
                    if (i2 > 0 && i2 <= i) {
                        if (i2 >= 1024) {
                            segmentTake = segment.sharedCopy();
                        } else {
                            segmentTake = SegmentPool.take();
                            int i3 = segment.pos;
                            System.arraycopy(segment.data, i3, segmentTake.data, 0, (i3 + i2) - i3);
                        }
                        segmentTake.limit = segmentTake.pos + i2;
                        segment.pos += i2;
                        segment.prev.push(segmentTake);
                        buffer.head = segmentTake;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range".toString());
                    }
                }
                Segment segment4 = buffer.head;
                long j2 = segment4.limit - segment4.pos;
                buffer.head = segment4.pop();
                Segment segment5 = this.head;
                if (segment5 == null) {
                    this.head = segment4;
                    segment4.prev = segment4;
                    segment4.next = segment4;
                } else {
                    segment5.prev.push(segment4);
                    Segment segment6 = segment4.prev;
                    if (!(segment6 != segment4)) {
                        throw new IllegalStateException("cannot compact".toString());
                    }
                    if (segment6.owner) {
                        int i4 = segment4.limit - segment4.pos;
                        if (i4 <= (8192 - segment6.limit) + (segment6.shared ? 0 : segment6.pos)) {
                            segment4.writeTo(segment6, i4);
                            segment4.pop();
                            SegmentPool.recycle(segment4);
                        }
                    }
                }
                buffer.size -= j2;
                this.size += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // okio.BufferedSink
    public final /* bridge */ /* synthetic */ BufferedSink writeHexadecimalUnsignedLong(long j) {
        writeHexadecimalUnsignedLong(j);
        return this;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        long j2 = this.size;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        buffer.write(this, j);
        return j;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m597write(ByteString byteString) {
        byteString.write$okio(this, byteString.getSize$okio());
    }

    public final void write(byte[] bArr, int i, int i2) {
        long j = i2;
        _UtilKt.checkOffsetAndCount(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            Segment segmentWritableSegment$okio = writableSegment$okio(1);
            int iMin = Math.min(i3 - i, 8192 - segmentWritableSegment$okio.limit);
            int i4 = i + iMin;
            System.arraycopy(bArr, i, segmentWritableSegment$okio.data, segmentWritableSegment$okio.limit, i4 - i);
            segmentWritableSegment$okio.limit += iMin;
            i = i4;
        }
        this.size += j;
    }
}
