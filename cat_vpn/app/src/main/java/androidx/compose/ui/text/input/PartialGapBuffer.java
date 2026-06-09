package androidx.compose.ui.text.input;

import _COROUTINE._BOUNDARY$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes.dex */
public final class PartialGapBuffer {
    public GapBuffer buffer;
    public String text;
    public int bufStart = -1;
    public int bufEnd = -1;

    public PartialGapBuffer(String str) {
        this.text = str;
    }

    public final int getLength() {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer == null) {
            return this.text.length();
        }
        return (gapBuffer.capacity - (gapBuffer.gapEnd - gapBuffer.gapStart)) + (this.text.length() - (this.bufEnd - this.bufStart));
    }

    public final void replace(int i, int i2, String str) {
        int i3;
        if (!(i <= i2)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("start index must be less than or equal to end index: ", i, " > ", i2).toString());
        }
        if (!(i >= 0)) {
            throw new IllegalArgumentException(_BOUNDARY$$ExternalSyntheticOutline0.m("start must be non-negative, but was ", i).toString());
        }
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(this.text.length() - i2, 64);
            int i4 = i - iMin;
            this.text.getChars(i4, i, cArr, 0);
            int i5 = iMax - iMin2;
            int i6 = iMin2 + i2;
            this.text.getChars(i2, i6, cArr, i5);
            str.getChars(0, str.length(), cArr, iMin);
            this.buffer = new GapBuffer(cArr, str.length() + iMin, i5);
            this.bufStart = i4;
            this.bufEnd = i6;
            return;
        }
        int i7 = this.bufStart;
        int i8 = i - i7;
        int i9 = i2 - i7;
        if (i8 < 0 || i9 > gapBuffer.capacity - (gapBuffer.gapEnd - gapBuffer.gapStart)) {
            this.text = toString();
            this.buffer = null;
            this.bufStart = -1;
            this.bufEnd = -1;
            replace(i, i2, str);
            return;
        }
        int length = str.length() - (i9 - i8);
        int i10 = gapBuffer.gapEnd - gapBuffer.gapStart;
        if (length > i10) {
            int i11 = length - i10;
            int i12 = gapBuffer.capacity;
            do {
                i12 *= 2;
            } while (i12 - gapBuffer.capacity < i11);
            char[] cArr2 = new char[i12];
            System.arraycopy(gapBuffer.buffer, 0, cArr2, 0, gapBuffer.gapStart - 0);
            int i13 = gapBuffer.capacity;
            int i14 = gapBuffer.gapEnd;
            int i15 = i13 - i14;
            int i16 = i12 - i15;
            System.arraycopy(gapBuffer.buffer, i14, cArr2, i16, (i15 + i14) - i14);
            gapBuffer.buffer = cArr2;
            gapBuffer.capacity = i12;
            gapBuffer.gapEnd = i16;
        }
        int i17 = gapBuffer.gapStart;
        if (i8 < i17 && i9 <= i17) {
            int i18 = i17 - i9;
            char[] cArr3 = gapBuffer.buffer;
            System.arraycopy(cArr3, i9, cArr3, gapBuffer.gapEnd - i18, i18);
            gapBuffer.gapStart = i8;
            i3 = gapBuffer.gapEnd - i18;
        } else {
            if (i8 < i17 && i9 >= i17) {
                gapBuffer.gapEnd = (gapBuffer.gapEnd - i17) + i9;
                gapBuffer.gapStart = i8;
                str.getChars(0, str.length(), gapBuffer.buffer, gapBuffer.gapStart);
                gapBuffer.gapStart = str.length() + gapBuffer.gapStart;
            }
            int i19 = gapBuffer.gapEnd;
            int i20 = i19 - i17;
            int i21 = i9 + i20;
            int i22 = (i8 + i20) - i19;
            char[] cArr4 = gapBuffer.buffer;
            System.arraycopy(cArr4, i19, cArr4, i17, i22);
            gapBuffer.gapStart += i22;
            i3 = i21;
        }
        gapBuffer.gapEnd = i3;
        str.getChars(0, str.length(), gapBuffer.buffer, gapBuffer.gapStart);
        gapBuffer.gapStart = str.length() + gapBuffer.gapStart;
    }

    public final String toString() {
        GapBuffer gapBuffer = this.buffer;
        if (gapBuffer == null) {
            return this.text;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) this.text, 0, this.bufStart);
        sb.append(gapBuffer.buffer, 0, gapBuffer.gapStart);
        char[] cArr = gapBuffer.buffer;
        int i = gapBuffer.gapEnd;
        sb.append(cArr, i, gapBuffer.capacity - i);
        String str = this.text;
        sb.append((CharSequence) str, this.bufEnd, str.length());
        return sb.toString();
    }
}
