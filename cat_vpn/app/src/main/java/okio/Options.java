package okio;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.RandomAccess;
import kotlin.ResultKt;
import kotlin.collections.AbstractList;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter$Companion$factory$1;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class Options extends AbstractList implements RandomAccess {
    public final ByteString[] byteStrings;
    public final int[] trie;

    public final class Companion {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ Companion(int i) {
            this.$r8$classId = i;
        }

        public static final String access$binarySearch(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int i3;
            int i4;
            byte[] bArr3 = PublicSuffixDatabase.WILDCARD_LABEL;
            int length = bArr.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = (i5 + length) / 2;
                while (i6 > -1 && bArr[i6] != 10) {
                    i6--;
                }
                int i7 = i6 + 1;
                int i8 = 1;
                while (true) {
                    i2 = i7 + i8;
                    if (bArr[i2] == 10) {
                        break;
                    }
                    i8++;
                }
                int i9 = i2 - i7;
                int i10 = i;
                boolean z2 = false;
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    if (z2) {
                        i3 = 46;
                        z = false;
                    } else {
                        byte b = bArr2[i10][i11];
                        byte[] bArr4 = Util.EMPTY_BYTE_ARRAY;
                        int i13 = b & 255;
                        z = z2;
                        i3 = i13;
                    }
                    byte b2 = bArr[i7 + i12];
                    byte[] bArr5 = Util.EMPTY_BYTE_ARRAY;
                    i4 = i3 - (b2 & 255);
                    if (i4 != 0) {
                        break;
                    }
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    }
                    if (bArr2[i10].length != i11) {
                        z2 = z;
                    } else {
                        if (i10 == bArr2.length - 1) {
                            break;
                        }
                        i10++;
                        i11 = -1;
                        z2 = true;
                    }
                }
                if (i4 >= 0) {
                    if (i4 <= 0) {
                        int i14 = i9 - i12;
                        int length2 = bArr2[i10].length - i11;
                        int length3 = bArr2.length;
                        for (int i15 = i10 + 1; i15 < length3; i15++) {
                            length2 += bArr2[i15].length;
                        }
                        if (length2 >= i14) {
                            if (length2 <= i14) {
                                return new String(bArr, i7, i9, StandardCharsets.UTF_8);
                            }
                        }
                    }
                    i5 = i2 + 1;
                }
                length = i7 - 1;
            }
            return null;
        }

        public static AsyncTimeout awaitTimeout$okio() throws InterruptedException {
            AsyncTimeout asyncTimeout = AsyncTimeout.head.next;
            long jNanoTime = System.nanoTime();
            if (asyncTimeout == null) {
                AsyncTimeout.class.wait(AsyncTimeout.IDLE_TIMEOUT_MILLIS);
                if (AsyncTimeout.head.next != null || System.nanoTime() - jNanoTime < AsyncTimeout.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return AsyncTimeout.head;
            }
            long j = asyncTimeout.timeoutAt - jNanoTime;
            if (j > 0) {
                long j2 = j / 1000000;
                AsyncTimeout.class.wait(j2, (int) (j - (1000000 * j2)));
                return null;
            }
            AsyncTimeout.head.next = asyncTimeout.next;
            asyncTimeout.next = null;
            return asyncTimeout;
        }

        public static void buildTrieRecursive(long j, Buffer buffer, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
            int i4;
            int i5;
            Buffer buffer2;
            int i6;
            int i7;
            Buffer buffer3;
            long j2;
            int i8 = i;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i9 = i2; i9 < i3; i9++) {
                if (!(((ByteString) arrayList.get(i9)).getSize$okio() >= i8)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = (ByteString) arrayList.get(i2);
            ByteString byteString2 = (ByteString) arrayList.get(i3 - 1);
            int i10 = -1;
            if (i8 == byteString.getSize$okio()) {
                int iIntValue = ((Number) arrayList2.get(i2)).intValue();
                int i11 = i2 + 1;
                ByteString byteString3 = (ByteString) arrayList.get(i11);
                i4 = i11;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.internalGet$okio(i8) != byteString2.internalGet$okio(i8)) {
                int i12 = 1;
                for (int i13 = i4 + 1; i13 < i3; i13++) {
                    if (((ByteString) arrayList.get(i13 - 1)).internalGet$okio(i8) != ((ByteString) arrayList.get(i13)).internalGet$okio(i8)) {
                        i12++;
                    }
                }
                long j3 = 4;
                long j4 = ((long) (i12 * 2)) + (buffer.size / j3) + j + ((long) 2);
                buffer.m599writeInt(i12);
                buffer.m599writeInt(i5);
                for (int i14 = i4; i14 < i3; i14++) {
                    int iInternalGet$okio = ((ByteString) arrayList.get(i14)).internalGet$okio(i8);
                    if (i14 == i4 || iInternalGet$okio != ((ByteString) arrayList.get(i14 - 1)).internalGet$okio(i8)) {
                        buffer.m599writeInt(iInternalGet$okio & 255);
                    }
                }
                Buffer buffer4 = new Buffer();
                while (i4 < i3) {
                    byte bInternalGet$okio = ((ByteString) arrayList.get(i4)).internalGet$okio(i8);
                    int i15 = i4 + 1;
                    int i16 = i15;
                    while (true) {
                        if (i16 >= i3) {
                            i6 = i3;
                            break;
                        } else {
                            if (bInternalGet$okio != ((ByteString) arrayList.get(i16)).internalGet$okio(i8)) {
                                i6 = i16;
                                break;
                            }
                            i16++;
                        }
                    }
                    if (i15 == i6 && i8 + 1 == ((ByteString) arrayList.get(i4)).getSize$okio()) {
                        buffer.m599writeInt(((Number) arrayList2.get(i4)).intValue());
                        i7 = i6;
                        buffer3 = buffer4;
                        j2 = j3;
                    } else {
                        buffer.m599writeInt(((int) ((buffer4.size / j3) + j4)) * i10);
                        i7 = i6;
                        buffer3 = buffer4;
                        j2 = j3;
                        buildTrieRecursive(j4, buffer4, i8 + 1, arrayList, i4, i7, arrayList2);
                    }
                    buffer4 = buffer3;
                    i4 = i7;
                    j3 = j2;
                    i10 = -1;
                }
                buffer2 = buffer4;
            } else {
                int iMin = Math.min(byteString.getSize$okio(), byteString2.getSize$okio());
                int i17 = 0;
                for (int i18 = i8; i18 < iMin && byteString.internalGet$okio(i18) == byteString2.internalGet$okio(i18); i18++) {
                    i17++;
                }
                long j5 = 4;
                long j6 = (buffer.size / j5) + j + ((long) 2) + ((long) i17) + 1;
                buffer.m599writeInt(-i17);
                buffer.m599writeInt(i5);
                int i19 = i8 + i17;
                while (i8 < i19) {
                    buffer.m599writeInt(byteString.internalGet$okio(i8) & 255);
                    i8++;
                }
                if (i4 + 1 == i3) {
                    if (!(i19 == ((ByteString) arrayList.get(i4)).getSize$okio())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    buffer.m599writeInt(((Number) arrayList2.get(i4)).intValue());
                    return;
                } else {
                    buffer2 = new Buffer();
                    buffer.m599writeInt(((int) ((buffer2.size / j5) + j6)) * (-1));
                    buildTrieRecursive(j6, buffer2, i19, arrayList, i4, i3, arrayList2);
                }
            }
            buffer.writeAll(buffer2);
        }

        public static ByteString decodeHex(String str) {
            if (!(str.length() % 2 == 0)) {
                throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) (ResultKt.access$decodeHexDigit(str.charAt(i2 + 1)) + (ResultKt.access$decodeHexDigit(str.charAt(i2)) << 4));
            }
            return new ByteString(bArr);
        }

        public static ByteString encodeUtf8(String str) {
            ByteString byteString = new ByteString(str.getBytes(Charsets.UTF_8));
            byteString.utf8 = str;
            return byteString;
        }

        public static ByteString of$default(byte[] bArr) {
            ByteString byteString = ByteString.EMPTY;
            int length = bArr.length;
            _UtilKt.checkOffsetAndCount(bArr.length, 0, length);
            int i = length + 0;
            Utf8.copyOfRangeToIndexCheck(i, bArr.length);
            return new ByteString(Arrays.copyOfRange(bArr, 0, i));
        }

        public final ConscryptSocketAdapter$Companion$factory$1 getFactory() {
            switch (this.$r8$classId) {
                case 1:
                    return BouncyCastleSocketAdapter.factory;
                default:
                    return ConscryptSocketAdapter.factory;
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Companion(int i, int i2) {
            this(13);
            this.$r8$classId = i;
            switch (i) {
                case 1:
                    this(1);
                    break;
                case 2:
                    this(2);
                    break;
                case 3:
                    this(3);
                    break;
                case 4:
                    this(4);
                    break;
                case 5:
                    this(5);
                    break;
                case 6:
                    this(6);
                    break;
                case 7:
                    this(7);
                    break;
                case 8:
                    this(8);
                    break;
                case 9:
                    this(9);
                    break;
                case 10:
                    this(10);
                    break;
                case 11:
                    this(11);
                    break;
                case 12:
                    this(12);
                    break;
                case 13:
                    break;
                default:
                    this(0);
                    break;
            }
        }
    }

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return super.contains((ByteString) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.byteStrings[i];
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.byteStrings.length;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return super.lastIndexOf((ByteString) obj);
        }
        return -1;
    }
}
