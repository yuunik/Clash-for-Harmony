package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.UnsignedKt;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.Huffman;
import okio.Buffer;
import okio.ByteString;
import okio.RealBufferedSource;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hpack {
    public static final Map NAME_TO_FIRST_INDEX;
    public static final Header[] STATIC_HEADER_TABLE;

    public final class Reader {
        public int dynamicTableByteCount;
        public int headerCount;
        public final RealBufferedSource source;
        public int maxDynamicTableByteCount = 4096;
        public final ArrayList headerList = new ArrayList();
        public Header[] dynamicTable = new Header[8];
        public int nextHeaderIndex = 7;

        public Reader(Http2Reader.ContinuationSource continuationSource) {
            this.source = new RealBufferedSource(continuationSource);
        }

        public final int evictToRecoverBytes(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.dynamicTable[length].hpackSize;
                    i -= i4;
                    this.dynamicTableByteCount -= i4;
                    this.headerCount--;
                    i3++;
                }
                Header[] headerArr = this.dynamicTable;
                System.arraycopy(headerArr, i2 + 1, headerArr, i2 + 1 + i3, this.headerCount);
                this.nextHeaderIndex += i3;
            }
            return i3;
        }

        public final ByteString getName(int i) throws IOException {
            Header header;
            if (!(i >= 0 && i <= Hpack.STATIC_HEADER_TABLE.length - 1)) {
                int length = this.nextHeaderIndex + 1 + (i - Hpack.STATIC_HEADER_TABLE.length);
                if (length >= 0) {
                    Header[] headerArr = this.dynamicTable;
                    if (length < headerArr.length) {
                        header = headerArr[length];
                    }
                }
                throw new IOException(UnsignedKt.stringPlus(Integer.valueOf(i + 1), "Header index too large "));
            }
            header = Hpack.STATIC_HEADER_TABLE[i];
            return header.name;
        }

        public final void insertIntoDynamicTable(Header header) {
            this.headerList.add(header);
            int i = this.maxDynamicTableByteCount;
            int i2 = header.hpackSize;
            if (i2 > i) {
                Header[] headerArr = this.dynamicTable;
                Arrays.fill(headerArr, 0, headerArr.length, (Object) null);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.headerCount = 0;
                this.dynamicTableByteCount = 0;
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i2) - i);
            int i3 = this.headerCount + 1;
            Header[] headerArr2 = this.dynamicTable;
            if (i3 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr3;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            this.dynamicTable[i4] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i2;
        }

        public final ByteString readByteString() throws EOFException {
            int i;
            RealBufferedSource realBufferedSource = this.source;
            byte b = realBufferedSource.readByte();
            byte[] bArr = Util.EMPTY_BYTE_ARRAY;
            int i2 = b & 255;
            int i3 = 0;
            boolean z = (i2 & 128) == 128;
            long j = readInt(i2, 127);
            if (!z) {
                return realBufferedSource.readByteString(j);
            }
            Buffer buffer = new Buffer();
            Huffman.Node node = Huffman.root;
            long j2 = 0;
            Huffman.Node node2 = node;
            int i4 = 0;
            while (j2 < j) {
                j2++;
                byte b2 = realBufferedSource.readByte();
                byte[] bArr2 = Util.EMPTY_BYTE_ARRAY;
                i3 = (i3 << 8) | (b2 & 255);
                i4 += 8;
                while (i4 >= 8) {
                    int i5 = i4 - 8;
                    node2 = node2.children[(i3 >>> i5) & 255];
                    if (node2.children == null) {
                        buffer.m598writeByte(node2.symbol);
                        i4 -= node2.terminalBitCount;
                        node2 = node;
                    } else {
                        i4 = i5;
                    }
                }
            }
            while (i4 > 0) {
                Huffman.Node node3 = node2.children[(i3 << (8 - i4)) & 255];
                if (node3.children != null || (i = node3.terminalBitCount) > i4) {
                    break;
                }
                buffer.m598writeByte(node3.symbol);
                i4 -= i;
                node2 = node;
            }
            return buffer.readByteString();
        }

        public final int readInt(int i, int i2) throws EOFException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                byte b = this.source.readByte();
                byte[] bArr = Util.EMPTY_BYTE_ARRAY;
                int i5 = b & 255;
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }
    }

    public final class Writer {
        public int dynamicTableByteCount;
        public boolean emitDynamicTableSizeUpdate;
        public int headerCount;
        public final Buffer out;
        public final boolean useCompression = true;
        public int smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
        public int maxDynamicTableByteCount = 4096;
        public Header[] dynamicTable = new Header[8];
        public int nextHeaderIndex = 7;

        public Writer(Buffer buffer) {
            this.out = buffer;
        }

        public final void evictToRecoverBytes(int i) {
            int i2;
            if (i > 0) {
                int length = this.dynamicTable.length - 1;
                int i3 = 0;
                while (true) {
                    i2 = this.nextHeaderIndex;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    int i4 = this.dynamicTable[length].hpackSize;
                    i -= i4;
                    this.dynamicTableByteCount -= i4;
                    this.headerCount--;
                    i3++;
                    length--;
                }
                Header[] headerArr = this.dynamicTable;
                int i5 = i2 + 1;
                System.arraycopy(headerArr, i5, headerArr, i5 + i3, this.headerCount);
                Header[] headerArr2 = this.dynamicTable;
                int i6 = this.nextHeaderIndex + 1;
                Arrays.fill(headerArr2, i6, i6 + i3, (Object) null);
                this.nextHeaderIndex += i3;
            }
        }

        public final void insertIntoDynamicTable(Header header) {
            int i = this.maxDynamicTableByteCount;
            int i2 = header.hpackSize;
            if (i2 > i) {
                Header[] headerArr = this.dynamicTable;
                Arrays.fill(headerArr, 0, headerArr.length, (Object) null);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.headerCount = 0;
                this.dynamicTableByteCount = 0;
                return;
            }
            evictToRecoverBytes((this.dynamicTableByteCount + i2) - i);
            int i3 = this.headerCount + 1;
            Header[] headerArr2 = this.dynamicTable;
            if (i3 > headerArr2.length) {
                Header[] headerArr3 = new Header[headerArr2.length * 2];
                System.arraycopy(headerArr2, 0, headerArr3, headerArr2.length, headerArr2.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = headerArr3;
            }
            int i4 = this.nextHeaderIndex;
            this.nextHeaderIndex = i4 - 1;
            this.dynamicTable[i4] = header;
            this.headerCount++;
            this.dynamicTableByteCount += i2;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void writeByteString(okio.ByteString r11) {
            /*
                r10 = this;
                boolean r0 = r10.useCompression
                r1 = 0
                if (r0 == 0) goto L7e
                int[] r0 = okhttp3.internal.http2.Huffman.CODES
                int r0 = r11.getSize$okio()
                r2 = 0
                r4 = r1
                r5 = r2
            Lf:
                if (r4 >= r0) goto L23
                int r7 = r4 + 1
                byte r4 = r11.internalGet$okio(r4)
                byte[] r8 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
                r4 = r4 & 255(0xff, float:3.57E-43)
                byte[] r8 = okhttp3.internal.http2.Huffman.CODE_BIT_COUNTS
                r4 = r8[r4]
                long r8 = (long) r4
                long r5 = r5 + r8
                r4 = r7
                goto Lf
            L23:
                r0 = 7
                long r7 = (long) r0
                long r5 = r5 + r7
                r0 = 3
                long r4 = r5 >> r0
                int r0 = (int) r4
                int r4 = r11.getSize$okio()
                if (r0 >= r4) goto L7e
                okio.Buffer r0 = new okio.Buffer
                r0.<init>()
                int[] r4 = okhttp3.internal.http2.Huffman.CODES
                int r4 = r11.getSize$okio()
                r5 = r2
                r2 = r1
            L3d:
                if (r1 >= r4) goto L64
                int r3 = r1 + 1
                byte r1 = r11.internalGet$okio(r1)
                byte[] r7 = okhttp3.internal.Util.EMPTY_BYTE_ARRAY
                r1 = r1 & 255(0xff, float:3.57E-43)
                int[] r7 = okhttp3.internal.http2.Huffman.CODES
                r7 = r7[r1]
                byte[] r8 = okhttp3.internal.http2.Huffman.CODE_BIT_COUNTS
                r1 = r8[r1]
                long r5 = r5 << r1
                long r7 = (long) r7
                long r5 = r5 | r7
                int r2 = r2 + r1
            L55:
                r1 = 8
                if (r2 < r1) goto L62
                int r2 = r2 + (-8)
                long r7 = r5 >> r2
                int r1 = (int) r7
                r0.m598writeByte(r1)
                goto L55
            L62:
                r1 = r3
                goto L3d
            L64:
                if (r2 <= 0) goto L73
                int r11 = 8 - r2
                long r3 = r5 << r11
                r5 = 255(0xff, double:1.26E-321)
                long r1 = r5 >>> r2
                long r1 = r1 | r3
                int r11 = (int) r1
                r0.m598writeByte(r11)
            L73:
                okio.ByteString r11 = r0.readByteString()
                int r0 = r11.getSize$okio()
                r1 = 128(0x80, float:1.8E-43)
                goto L82
            L7e:
                int r0 = r11.getSize$okio()
            L82:
                r2 = 127(0x7f, float:1.78E-43)
                r10.writeInt(r0, r2, r1)
                okio.Buffer r0 = r10.out
                r0.getClass()
                int r1 = r11.getSize$okio()
                r11.write$okio(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Hpack.Writer.writeByteString(okio.ByteString):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void writeHeaders(java.util.ArrayList r14) {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Hpack.Writer.writeHeaders(java.util.ArrayList):void");
        }

        public final void writeInt(int i, int i2, int i3) {
            Buffer buffer = this.out;
            if (i < i2) {
                buffer.m598writeByte(i | i3);
                return;
            }
            buffer.m598writeByte(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                buffer.m598writeByte(128 | (i4 & 127));
                i4 >>>= 7;
            }
            buffer.m598writeByte(i4);
        }
    }

    static {
        Header header = new Header(Header.TARGET_AUTHORITY, "");
        int i = 0;
        ByteString byteString = Header.TARGET_METHOD;
        ByteString byteString2 = Header.TARGET_PATH;
        ByteString byteString3 = Header.TARGET_SCHEME;
        ByteString byteString4 = Header.RESPONSE_STATUS;
        Header[] headerArr = {header, new Header(byteString, "GET"), new Header(byteString, "POST"), new Header(byteString2, "/"), new Header(byteString2, "/index.html"), new Header(byteString3, "http"), new Header(byteString3, "https"), new Header(byteString4, "200"), new Header(byteString4, "204"), new Header(byteString4, "206"), new Header(byteString4, "304"), new Header(byteString4, "400"), new Header(byteString4, "404"), new Header(byteString4, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header("age", ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header("date", ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header("host", ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header("location", ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header("server", ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        STATIC_HEADER_TABLE = headerArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        while (i < 61) {
            int i2 = i + 1;
            if (!linkedHashMap.containsKey(headerArr[i].name)) {
                linkedHashMap.put(headerArr[i].name, Integer.valueOf(i));
            }
            i = i2;
        }
        NAME_TO_FIRST_INDEX = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void checkLowercase(ByteString byteString) throws IOException {
        int size$okio = byteString.getSize$okio();
        int i = 0;
        while (i < size$okio) {
            int i2 = i + 1;
            byte bInternalGet$okio = byteString.internalGet$okio(i);
            if (65 <= bInternalGet$okio && bInternalGet$okio <= 90) {
                throw new IOException(UnsignedKt.stringPlus(byteString.utf8(), "PROTOCOL_ERROR response malformed: mixed case name: "));
            }
            i = i2;
        }
    }
}
