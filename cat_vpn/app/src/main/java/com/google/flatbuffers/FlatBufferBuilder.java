package com.google.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.UInt;
import kotlinx.datetime.DateTimeFormatException;
import okio._UtilKt;

/* JADX INFO: loaded from: classes.dex */
public final class FlatBufferBuilder {
    public ByteBuffer bb;
    public final _UtilKt bb_factory;
    public boolean finished;
    public int minalign;
    public boolean nested;
    public int num_vtables;
    public int object_start;
    public int space;
    public final UInt.Companion utf8;
    public int vector_num_elems;
    public int[] vtable;
    public int vtable_in_use;
    public int[] vtables;

    public final class HeapByteBufferFactory extends _UtilKt {
        public static final HeapByteBufferFactory INSTANCE = new HeapByteBufferFactory();
    }

    public FlatBufferBuilder(int i) {
        HeapByteBufferFactory heapByteBufferFactory = HeapByteBufferFactory.INSTANCE;
        if (UInt.Companion.DEFAULT == null) {
            UInt.Companion.DEFAULT = new UInt.Companion();
        }
        UInt.Companion companion = UInt.Companion.DEFAULT;
        this.minalign = 1;
        this.vtable = null;
        this.vtable_in_use = 0;
        this.nested = false;
        this.finished = false;
        this.vtables = new int[16];
        this.num_vtables = 0;
        this.vector_num_elems = 0;
        i = i <= 0 ? 1024 : i;
        this.bb_factory = heapByteBufferFactory;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
        this.bb = byteBufferOrder;
        this.utf8 = companion;
        this.space = byteBufferOrder.capacity();
    }

    public final void addBoolean(int i, boolean z) {
        if (z) {
            prep(1, 0);
            ByteBuffer byteBuffer = this.bb;
            int i2 = this.space - 1;
            this.space = i2;
            byteBuffer.put(i2, z ? (byte) 1 : (byte) 0);
            this.vtable[i] = offset();
        }
    }

    public final void addOffset(int i, int i2) {
        if (i2 != 0) {
            prep(4, 0);
            int iOffset = (offset() - i2) + 4;
            ByteBuffer byteBuffer = this.bb;
            int i3 = this.space - 4;
            this.space = i3;
            byteBuffer.putInt(i3, iOffset);
            this.vtable[i] = offset();
        }
    }

    public final void addShort(short s) {
        prep(2, 0);
        ByteBuffer byteBuffer = this.bb;
        int i = this.space - 2;
        this.space = i;
        byteBuffer.putShort(i, s);
    }

    public final int createString(CharSequence charSequence) {
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        this.utf8.getClass();
        int length = charSequence.length();
        int i5 = 0;
        int i6 = 0;
        while (i6 < length && charSequence.charAt(i6) < 128) {
            i6++;
        }
        int i7 = length;
        while (true) {
            c = 2048;
            if (i6 >= length) {
                break;
            }
            char cCharAt2 = charSequence.charAt(i6);
            if (cCharAt2 < 2048) {
                i7 += (127 - cCharAt2) >>> 31;
                i6++;
            } else {
                int length2 = charSequence.length();
                int i8 = 0;
                while (i6 < length2) {
                    char cCharAt3 = charSequence.charAt(i6);
                    if (cCharAt3 < 2048) {
                        i8 += (127 - cCharAt3) >>> 31;
                    } else {
                        i8 += 2;
                        if (55296 <= cCharAt3 && cCharAt3 <= 57343) {
                            if (Character.codePointAt(charSequence, i6) < 65536) {
                                throw new DateTimeFormatException(i6, length2);
                            }
                            i6++;
                        }
                    }
                    i6++;
                }
                i7 += i8;
            }
        }
        if (i7 < length) {
            throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i7) + 4294967296L));
        }
        prep(1, 0);
        ByteBuffer byteBuffer = this.bb;
        int i9 = this.space - 1;
        this.space = i9;
        byteBuffer.put(i9, (byte) 0);
        if (this.nested) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        this.vector_num_elems = i7;
        int i10 = 1 * i7;
        prep(4, i10);
        prep(1, i10);
        this.nested = true;
        ByteBuffer byteBuffer2 = this.bb;
        int i11 = this.space - i7;
        this.space = i11;
        byteBuffer2.position(i11);
        ByteBuffer byteBuffer3 = this.bb;
        if (byteBuffer3.hasArray()) {
            int iArrayOffset = byteBuffer3.arrayOffset();
            byte[] bArrArray = byteBuffer3.array();
            int iPosition = byteBuffer3.position() + iArrayOffset;
            int iRemaining = byteBuffer3.remaining();
            int length3 = charSequence.length();
            int i12 = iRemaining + iPosition;
            while (i5 < length3) {
                int i13 = i5 + iPosition;
                if (i13 >= i12 || (cCharAt = charSequence.charAt(i5)) >= 128) {
                    break;
                }
                bArrArray[i13] = (byte) cCharAt;
                i5++;
            }
            if (i5 == length3) {
                i2 = iPosition + length3;
            } else {
                i2 = iPosition + i5;
                while (i5 < length3) {
                    char cCharAt4 = charSequence.charAt(i5);
                    if (cCharAt4 < 128 && i2 < i12) {
                        i3 = i2 + 1;
                        bArrArray[i2] = (byte) cCharAt4;
                    } else if (cCharAt4 < c && i2 <= i12 - 2) {
                        int i14 = i2 + 1;
                        bArrArray[i2] = (byte) ((cCharAt4 >>> 6) | 960);
                        bArrArray[i14] = (byte) ((cCharAt4 & '?') | 128);
                        i2 = i14 + 1;
                        i5++;
                        c = 2048;
                    } else {
                        if ((cCharAt4 >= 55296 && 57343 >= cCharAt4) || i2 > i12 - 3) {
                            if (i2 > i12 - 4) {
                                if (55296 <= cCharAt4 && cCharAt4 <= 57343 && ((i4 = i5 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt4, charSequence.charAt(i4)))) {
                                    throw new DateTimeFormatException(i5, length3);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt4 + " at index " + i2);
                            }
                            int i15 = i5 + 1;
                            if (i15 != charSequence.length()) {
                                char cCharAt5 = charSequence.charAt(i15);
                                if (Character.isSurrogatePair(cCharAt4, cCharAt5)) {
                                    int codePoint = Character.toCodePoint(cCharAt4, cCharAt5);
                                    int i16 = i2 + 1;
                                    bArrArray[i2] = (byte) ((codePoint >>> 18) | 240);
                                    int i17 = i16 + 1;
                                    bArrArray[i16] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i18 = i17 + 1;
                                    bArrArray[i17] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i3 = i18 + 1;
                                    bArrArray[i18] = (byte) ((codePoint & 63) | 128);
                                    i5 = i15;
                                } else {
                                    i5 = i15;
                                }
                            }
                            throw new DateTimeFormatException(i5 - 1, length3);
                        }
                        int i19 = i2 + 1;
                        bArrArray[i2] = (byte) ((cCharAt4 >>> '\f') | 480);
                        int i20 = i19 + 1;
                        bArrArray[i19] = (byte) (((cCharAt4 >>> 6) & 63) | 128);
                        bArrArray[i20] = (byte) ((cCharAt4 & '?') | 128);
                        i3 = i20 + 1;
                    }
                    i2 = i3;
                    i5++;
                    c = 2048;
                }
            }
            byteBuffer3.position(i2 - iArrayOffset);
        } else {
            int length4 = charSequence.length();
            int iPosition2 = byteBuffer3.position();
            int i21 = 0;
            while (i21 < length4) {
                try {
                    char cCharAt6 = charSequence.charAt(i21);
                    if (cCharAt6 >= 128) {
                        break;
                    }
                    byteBuffer3.put(iPosition2 + i21, (byte) cCharAt6);
                    i21++;
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (i21 == length4) {
                byteBuffer3.position(iPosition2 + i21);
            } else {
                iPosition2 += i21;
                while (i21 < length4) {
                    char cCharAt7 = charSequence.charAt(i21);
                    if (cCharAt7 >= 128) {
                        if (cCharAt7 < 2048) {
                            int i22 = iPosition2 + 1;
                            try {
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 >>> 6) | 192));
                                byteBuffer3.put(i22, (byte) ((cCharAt7 & '?') | 128));
                                iPosition2 = i22;
                            } catch (IndexOutOfBoundsException unused2) {
                                iPosition2 = i22;
                            }
                        } else {
                            if (cCharAt7 >= 55296 && 57343 >= cCharAt7) {
                                int i23 = i21 + 1;
                                if (i23 != length4) {
                                    try {
                                        char cCharAt8 = charSequence.charAt(i23);
                                        if (Character.isSurrogatePair(cCharAt7, cCharAt8)) {
                                            int codePoint2 = Character.toCodePoint(cCharAt7, cCharAt8);
                                            int i24 = iPosition2 + 1;
                                            try {
                                                byteBuffer3.put(iPosition2, (byte) ((codePoint2 >>> 18) | 240));
                                                int i25 = i24 + 1;
                                                byteBuffer3.put(i24, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                                int i26 = i25 + 1;
                                                byteBuffer3.put(i25, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                                byteBuffer3.put(i26, (byte) ((codePoint2 & 63) | 128));
                                                iPosition2 = i26;
                                                i21 = i23;
                                                i = 1;
                                            } catch (IndexOutOfBoundsException unused3) {
                                                iPosition2 = i24;
                                                i21 = i23;
                                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i21) + " at index " + (Math.max(i21, (iPosition2 - byteBuffer3.position()) + 1) + byteBuffer3.position()));
                                            }
                                        } else {
                                            i21 = i23;
                                        }
                                    } catch (IndexOutOfBoundsException unused4) {
                                    }
                                }
                                throw new DateTimeFormatException(i21, length4);
                            }
                            int i27 = iPosition2 + 1;
                            try {
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 >>> '\f') | 224));
                                iPosition2 = i27 + 1;
                                byteBuffer3.put(i27, (byte) (((cCharAt7 >>> 6) & 63) | 128));
                                byteBuffer3.put(iPosition2, (byte) ((cCharAt7 & '?') | 128));
                                i = 1;
                            } catch (IndexOutOfBoundsException unused5) {
                                iPosition2 = i27;
                            }
                            i21 += i;
                            iPosition2 += i;
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i21) + " at index " + (Math.max(i21, (iPosition2 - byteBuffer3.position()) + 1) + byteBuffer3.position()));
                    }
                    byteBuffer3.put(iPosition2, (byte) cCharAt7);
                    i = 1;
                    i21 += i;
                    iPosition2 += i;
                }
                byteBuffer3.position(iPosition2);
            }
        }
        if (!this.nested) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.nested = false;
        int i28 = this.vector_num_elems;
        ByteBuffer byteBuffer4 = this.bb;
        int i29 = this.space - 4;
        this.space = i29;
        byteBuffer4.putInt(i29, i28);
        return offset();
    }

    public final ByteBuffer dataBuffer() {
        if (this.finished) {
            return this.bb;
        }
        throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
    }

    public final int endTable() {
        int i;
        if (this.vtable == null || !this.nested) {
            throw new AssertionError("FlatBuffers: endTable called without startTable");
        }
        prep(4, 0);
        ByteBuffer byteBuffer = this.bb;
        int i2 = this.space - 4;
        this.space = i2;
        byteBuffer.putInt(i2, 0);
        int iOffset = offset();
        int i3 = this.vtable_in_use;
        do {
            i3--;
            if (i3 < 0) {
                break;
            }
        } while (this.vtable[i3] == 0);
        int i4 = i3 + 1;
        while (i3 >= 0) {
            int i5 = this.vtable[i3];
            addShort((short) (i5 != 0 ? iOffset - i5 : 0));
            i3--;
        }
        addShort((short) (iOffset - this.object_start));
        addShort((short) ((i4 + 2) * 2));
        int i6 = 0;
        loop2: while (true) {
            if (i6 >= this.num_vtables) {
                i = 0;
                break;
            }
            int iCapacity = this.bb.capacity() - this.vtables[i6];
            int i7 = this.space;
            short s = this.bb.getShort(iCapacity);
            if (s == this.bb.getShort(i7)) {
                for (int i8 = 2; i8 < s; i8 += 2) {
                    if (this.bb.getShort(iCapacity + i8) != this.bb.getShort(i7 + i8)) {
                        break;
                    }
                }
                i = this.vtables[i6];
                break loop2;
            }
            i6++;
        }
        if (i != 0) {
            int iCapacity2 = this.bb.capacity() - iOffset;
            this.space = iCapacity2;
            this.bb.putInt(iCapacity2, i - iOffset);
        } else {
            int i9 = this.num_vtables;
            int[] iArr = this.vtables;
            if (i9 == iArr.length) {
                this.vtables = Arrays.copyOf(iArr, i9 * 2);
            }
            int[] iArr2 = this.vtables;
            int i10 = this.num_vtables;
            this.num_vtables = i10 + 1;
            iArr2[i10] = offset();
            ByteBuffer byteBuffer2 = this.bb;
            byteBuffer2.putInt(byteBuffer2.capacity() - iOffset, offset() - iOffset);
        }
        this.nested = false;
        return iOffset;
    }

    public final void finish(int i) {
        prep(this.minalign, 4);
        prep(4, 0);
        int iOffset = (offset() - i) + 4;
        ByteBuffer byteBuffer = this.bb;
        int i2 = this.space - 4;
        this.space = i2;
        byteBuffer.putInt(i2, iOffset);
        this.bb.position(this.space);
        this.finished = true;
    }

    public final int offset() {
        return this.bb.capacity() - this.space;
    }

    public final void prep(int i, int i2) {
        int i3;
        if (i > this.minalign) {
            this.minalign = i;
        }
        int i4 = ((~((this.bb.capacity() - this.space) + i2)) + 1) & (i - 1);
        while (this.space < i4 + i + i2) {
            int iCapacity = this.bb.capacity();
            ByteBuffer byteBuffer = this.bb;
            int iCapacity2 = byteBuffer.capacity();
            if (iCapacity2 == 0) {
                i3 = 1024;
            } else {
                i3 = 2147483639;
                if (iCapacity2 == 2147483639) {
                    throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
                }
                if (((-1073741824) & iCapacity2) == 0) {
                    i3 = iCapacity2 << 1;
                }
            }
            byteBuffer.position(0);
            ((HeapByteBufferFactory) this.bb_factory).getClass();
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(i3).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.position(byteBufferOrder.clear().capacity() - iCapacity2);
            byteBufferOrder.put(byteBuffer);
            this.bb = byteBufferOrder;
            this.space = (byteBufferOrder.capacity() - iCapacity) + this.space;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            ByteBuffer byteBuffer2 = this.bb;
            int i6 = this.space - 1;
            this.space = i6;
            byteBuffer2.put(i6, (byte) 0);
        }
    }

    public final void startTable(int i) {
        if (this.nested) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        int[] iArr = this.vtable;
        if (iArr == null || iArr.length < i) {
            this.vtable = new int[i];
        }
        this.vtable_in_use = i;
        Arrays.fill(this.vtable, 0, i, 0);
        this.nested = true;
        this.object_start = offset();
    }
}
