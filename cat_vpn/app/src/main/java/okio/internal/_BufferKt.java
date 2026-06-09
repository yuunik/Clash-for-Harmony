package okio.internal;

import java.io.EOFException;
import kotlin.text.Charsets;
import okio.Buffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class _BufferKt {
    public static final byte[] HEX_DIGIT_BYTES = "0123456789abcdef".getBytes(Charsets.UTF_8);

    public static final String readUtf8Line(Buffer buffer, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (buffer.getByte(j2) == ((byte) 13)) {
                String string = buffer.readString(j2, Charsets.UTF_8);
                buffer.skip(2L);
                return string;
            }
        }
        buffer.getClass();
        String string2 = buffer.readString(j, Charsets.UTF_8);
        buffer.skip(1L);
        return string2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        if (r19 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int selectPrefix(okio.Buffer r17, okio.Options r18, boolean r19) {
        /*
            r0 = r17
            okio.Segment r0 = r0.head
            r1 = -2
            r2 = -1
            if (r0 != 0) goto Ld
            if (r19 == 0) goto Lb
            goto Lc
        Lb:
            r1 = r2
        Lc:
            return r1
        Ld:
            int r3 = r0.pos
            int r4 = r0.limit
            r5 = 0
            byte[] r6 = r0.data
            r8 = r0
            r9 = r2
            r7 = r5
        L17:
            int r10 = r7 + 1
            r11 = r18
            int[] r12 = r11.trie
            r7 = r12[r7]
            int r13 = r10 + 1
            r10 = r12[r10]
            if (r10 == r2) goto L26
            r9 = r10
        L26:
            if (r8 != 0) goto L29
            goto L53
        L29:
            r10 = 0
            if (r7 >= 0) goto L70
            int r7 = r7 * (-1)
            int r14 = r7 + r13
        L30:
            int r7 = r3 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r15 = r13 + 1
            r13 = r12[r13]
            if (r3 == r13) goto L3d
            return r9
        L3d:
            if (r15 != r14) goto L41
            r3 = 1
            goto L42
        L41:
            r3 = r5
        L42:
            if (r7 != r4) goto L5d
            okio.Segment r4 = r8.next
            int r6 = r4.pos
            int r7 = r4.limit
            byte[] r8 = r4.data
            if (r4 != r0) goto L57
            if (r3 == 0) goto L53
            r4 = r7
            r7 = r10
            goto L63
        L53:
            if (r19 == 0) goto L56
            return r1
        L56:
            return r9
        L57:
            r16 = r7
            r7 = r4
            r4 = r16
            goto L63
        L5d:
            r16 = r8
            r8 = r6
            r6 = r7
            r7 = r16
        L63:
            if (r3 == 0) goto L6b
            r3 = r12[r15]
            r1 = r6
            r6 = r8
            r8 = r7
            goto L91
        L6b:
            r3 = r6
            r6 = r8
            r13 = r15
            r8 = r7
            goto L30
        L70:
            int r14 = r3 + 1
            r3 = r6[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r15 = r13 + r7
        L78:
            if (r13 != r15) goto L7b
            return r9
        L7b:
            r1 = r12[r13]
            if (r3 != r1) goto L99
            int r13 = r13 + r7
            r3 = r12[r13]
            if (r14 != r4) goto L90
            okio.Segment r8 = r8.next
            int r1 = r8.pos
            int r4 = r8.limit
            byte[] r6 = r8.data
            if (r8 != r0) goto L91
            r8 = r10
            goto L91
        L90:
            r1 = r14
        L91:
            if (r3 < 0) goto L94
            return r3
        L94:
            int r7 = -r3
            r3 = r1
            r1 = -2
            goto L17
        L99:
            int r13 = r13 + 1
            r1 = -2
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._BufferKt.selectPrefix(okio.Buffer, okio.Options, boolean):int");
    }
}
