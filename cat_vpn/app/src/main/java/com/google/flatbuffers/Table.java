package com.google.flatbuffers;

import java.nio.ByteBuffer;
import kotlin.UInt;
import okhttp3.TlsVersion;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public abstract class Table {
    public final /* synthetic */ int $r8$classId;
    public ByteBuffer bb;
    public int bb_pos;
    public final Object utf8;
    public int vtable_size;
    public int vtable_start;

    public Table(int i) {
        this.$r8$classId = i;
        if (i != 1) {
            if (UInt.Companion.DEFAULT == null) {
                UInt.Companion.DEFAULT = new UInt.Companion();
            }
            this.utf8 = UInt.Companion.DEFAULT;
        } else {
            if (TlsVersion.Companion.DEFAULT == null) {
                TlsVersion.Companion.DEFAULT = new TlsVersion.Companion();
            }
            this.utf8 = TlsVersion.Companion.DEFAULT;
        }
    }

    public final int __indirect(int i) {
        int i2;
        switch (this.$r8$classId) {
            case 0:
                i2 = this.bb.getInt(i);
                break;
            default:
                i2 = this.bb.getInt(i);
                break;
        }
        return i2 + i;
    }

    public final int __offset(int i) {
        switch (this.$r8$classId) {
            case 0:
                if (i < this.vtable_size) {
                }
                break;
            default:
                if (i < this.vtable_size) {
                }
                break;
        }
        return this.bb.getShort(this.vtable_start + i);
    }

    public final void __reset(int i, ByteBuffer byteBuffer) {
        short s = 0;
        switch (this.$r8$classId) {
            case 0:
                this.bb = byteBuffer;
                if (byteBuffer != null) {
                    this.bb_pos = i;
                    int i2 = i - byteBuffer.getInt(i);
                    this.vtable_start = i2;
                    s = this.bb.getShort(i2);
                } else {
                    this.bb_pos = 0;
                    this.vtable_start = 0;
                }
                this.vtable_size = s;
                break;
            default:
                this.bb = byteBuffer;
                if (byteBuffer != null) {
                    this.bb_pos = i;
                    int i3 = i - byteBuffer.getInt(i);
                    this.vtable_start = i3;
                    s = this.bb.getShort(i3);
                } else {
                    this.bb_pos = 0;
                    this.vtable_start = 0;
                }
                this.vtable_size = s;
                break;
        }
    }

    public final String __string(int i) {
        ByteBuffer byteBuffer = this.bb;
        UInt.Companion companion = (UInt.Companion) this.utf8;
        int i2 = byteBuffer.getInt(i) + i;
        int i3 = byteBuffer.getInt(i2);
        int i4 = i2 + 4;
        companion.getClass();
        if (!byteBuffer.hasArray()) {
            if ((i4 | i3 | ((byteBuffer.limit() - i4) - i3)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i3)));
            }
            int i5 = i4 + i3;
            char[] cArr = new char[i3];
            int i6 = 0;
            while (i4 < i5) {
                byte b = byteBuffer.get(i4);
                if (!(b >= 0)) {
                    break;
                }
                i4++;
                cArr[i6] = (char) b;
                i6++;
            }
            while (i4 < i5) {
                int i7 = i4 + 1;
                byte b2 = byteBuffer.get(i4);
                if (b2 >= 0) {
                    cArr[i6] = (char) b2;
                    i6++;
                    i4 = i7;
                    while (i4 < i5) {
                        byte b3 = byteBuffer.get(i4);
                        if (!(b3 >= 0)) {
                            break;
                        }
                        i4++;
                        cArr[i6] = (char) b3;
                        i6++;
                    }
                } else {
                    if (!(b2 < -32)) {
                        if (b2 < -16) {
                            if (i7 >= i5 - 1) {
                                throw new IllegalArgumentException("Invalid UTF-8");
                            }
                            int i8 = i7 + 1;
                            Sui.handleThreeBytes(b2, byteBuffer.get(i7), byteBuffer.get(i8), cArr, i6);
                            i4 = i8 + 1;
                            i6++;
                        } else {
                            if (i7 >= i5 - 2) {
                                throw new IllegalArgumentException("Invalid UTF-8");
                            }
                            int i9 = i7 + 1;
                            byte b4 = byteBuffer.get(i7);
                            int i10 = i9 + 1;
                            byte b5 = byteBuffer.get(i9);
                            i4 = i10 + 1;
                            Sui.handleFourBytes(b2, b4, b5, byteBuffer.get(i10), cArr, i6);
                            i6 = i6 + 1 + 1;
                        }
                    } else {
                        if (i7 >= i5) {
                            throw new IllegalArgumentException("Invalid UTF-8");
                        }
                        i4 = i7 + 1;
                        Sui.handleTwoBytes(b2, byteBuffer.get(i7), cArr, i6);
                        i6++;
                    }
                }
            }
            return new String(cArr, 0, i6);
        }
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset() + i4;
        if ((iArrayOffset | i3 | ((bArrArray.length - iArrayOffset) - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArrArray.length), Integer.valueOf(iArrayOffset), Integer.valueOf(i3)));
        }
        int i11 = iArrayOffset + i3;
        char[] cArr2 = new char[i3];
        int i12 = 0;
        while (iArrayOffset < i11) {
            byte b6 = bArrArray[iArrayOffset];
            if (!(b6 >= 0)) {
                break;
            }
            iArrayOffset++;
            cArr2[i12] = (char) b6;
            i12++;
        }
        while (iArrayOffset < i11) {
            int i13 = iArrayOffset + 1;
            byte b7 = bArrArray[iArrayOffset];
            if (b7 >= 0) {
                cArr2[i12] = (char) b7;
                i12++;
                iArrayOffset = i13;
                while (iArrayOffset < i11) {
                    byte b8 = bArrArray[iArrayOffset];
                    if (!(b8 >= 0)) {
                        break;
                    }
                    iArrayOffset++;
                    cArr2[i12] = (char) b8;
                    i12++;
                }
            } else {
                if (!(b7 < -32)) {
                    if (b7 < -16) {
                        if (i13 >= i11 - 1) {
                            throw new IllegalArgumentException("Invalid UTF-8");
                        }
                        int i14 = i13 + 1;
                        Sui.handleThreeBytes(b7, bArrArray[i13], bArrArray[i14], cArr2, i12);
                        iArrayOffset = i14 + 1;
                        i12++;
                    } else {
                        if (i13 >= i11 - 2) {
                            throw new IllegalArgumentException("Invalid UTF-8");
                        }
                        int i15 = i13 + 1;
                        byte b9 = bArrArray[i13];
                        int i16 = i15 + 1;
                        byte b10 = bArrArray[i15];
                        iArrayOffset = i16 + 1;
                        Sui.handleFourBytes(b7, b9, b10, bArrArray[i16], cArr2, i12);
                        i12 = i12 + 1 + 1;
                    }
                } else {
                    if (i13 >= i11) {
                        throw new IllegalArgumentException("Invalid UTF-8");
                    }
                    iArrayOffset = i13 + 1;
                    Sui.handleTwoBytes(b7, bArrArray[i13], cArr2, i12);
                    i12++;
                }
            }
        }
        return new String(cArr2, 0, i12);
    }

    public final int __vector(int i) {
        int i2;
        int i3;
        switch (this.$r8$classId) {
            case 0:
                i2 = i + this.bb_pos;
                i3 = this.bb.getInt(i2);
                break;
            default:
                i2 = i + this.bb_pos;
                i3 = this.bb.getInt(i2);
                break;
        }
        return i3 + i2 + 4;
    }

    public final int __vector_len(int i) {
        switch (this.$r8$classId) {
            case 0:
                int i2 = i + this.bb_pos;
                return this.bb.getInt(this.bb.getInt(i2) + i2);
            default:
                int i3 = i + this.bb_pos;
                return this.bb.getInt(this.bb.getInt(i3) + i3);
        }
    }
}
