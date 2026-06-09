package kotlinx.serialization.json.internal;

/* JADX INFO: loaded from: classes.dex */
public class Composer {
    public final JsonToStringWriter writer;
    public boolean writingFirst = true;

    public Composer(JsonToStringWriter jsonToStringWriter) {
        this.writer = jsonToStringWriter;
    }

    public void indent() {
        this.writingFirst = true;
    }

    public void nextItem() {
        this.writingFirst = false;
    }

    public void print(byte b) {
        long j = b;
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.getClass();
        jsonToStringWriter.write(String.valueOf(j));
    }

    public void printQuoted(String str) {
        byte b;
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.getClass();
        jsonToStringWriter.ensureTotalCapacity(jsonToStringWriter.size, str.length() + 2);
        char[] cArr = jsonToStringWriter.array;
        int i = jsonToStringWriter.size;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = StringOpsKt.ESCAPE_MARKERS;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    jsonToStringWriter.ensureTotalCapacity(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = StringOpsKt.ESCAPE_MARKERS;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        jsonToStringWriter.array[i4] = cCharAt;
                        i4 = i6;
                    } else {
                        if (b == 1) {
                            String str2 = StringOpsKt.ESCAPE_STRINGS[cCharAt];
                            jsonToStringWriter.ensureTotalCapacity(i4, str2.length());
                            str2.getChars(0, str2.length(), jsonToStringWriter.array, i4);
                            int length3 = str2.length() + i4;
                            jsonToStringWriter.size = length3;
                            i4 = length3;
                        } else {
                            char[] cArr2 = jsonToStringWriter.array;
                            cArr2[i4] = '\\';
                            cArr2[i4 + 1] = (char) b;
                            i4 += 2;
                            jsonToStringWriter.size = i4;
                        }
                    }
                }
                jsonToStringWriter.ensureTotalCapacity(i4, 1);
                jsonToStringWriter.array[i4] = '\"';
                jsonToStringWriter.size = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        jsonToStringWriter.size = i3 + 1;
    }

    public void space() {
    }

    public void unIndent() {
    }

    public final void print(char c) {
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.ensureTotalCapacity(jsonToStringWriter.size, 1);
        char[] cArr = jsonToStringWriter.array;
        int i = jsonToStringWriter.size;
        jsonToStringWriter.size = i + 1;
        cArr[i] = c;
    }

    public void print(int i) {
        long j = i;
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.getClass();
        jsonToStringWriter.write(String.valueOf(j));
    }

    public void print(long j) {
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.getClass();
        jsonToStringWriter.write(String.valueOf(j));
    }

    public final void print(String str) {
        this.writer.write(str);
    }

    public void print(short s) {
        long j = s;
        JsonToStringWriter jsonToStringWriter = this.writer;
        jsonToStringWriter.getClass();
        jsonToStringWriter.write(String.valueOf(j));
    }
}
