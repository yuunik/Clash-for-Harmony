package com.github.robtimus.net.ip;

import java.io.IOException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public abstract class IPAddressFormatter$FormatStyle {
    public static final /* synthetic */ IPAddressFormatter$FormatStyle[] $VALUES;
    public static final AnonymousClass3 LONG;
    public static final AnonymousClass1 SHORT;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle$3] */
    static {
        ?? r0 = new IPAddressFormatter$FormatStyle() { // from class: com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle
            public final boolean append(long j, long j2, boolean z, int i, Appendable appendable) throws IOException {
                int i2;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    i2 = 1;
                    if (i3 >= i) {
                        break;
                    }
                    if (IPAddressFormatter$FormatStyle.hextet(i3, j, j2) == 0) {
                        int i7 = 0;
                        int i8 = i3;
                        while (i8 < i && IPAddressFormatter$FormatStyle.hextet(i8, j, j2) == 0) {
                            i8++;
                            i7++;
                        }
                        if (i7 > i6) {
                            i5 = i3 + i7;
                            i6 = i7;
                        } else {
                            i3 = i4;
                        }
                        i4 = i3;
                        i3 = i8;
                    }
                    i3++;
                }
                int i9 = (i4 << 8) | i5;
                if (i9 == 0) {
                    IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(0, j, j2), appendable, z);
                    while (i2 < i) {
                        appendable.append(':');
                        IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(i2, j, j2), appendable, z);
                        i2++;
                    }
                    return false;
                }
                int i10 = (i9 >> 8) & 255;
                int i11 = i9 & 255;
                if (i10 == 0) {
                    appendable.append(':');
                    if (i11 != i) {
                        while (i11 < i) {
                            appendable.append(':');
                            IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(i11, j, j2), appendable, z);
                            i11++;
                            i2 = 0;
                        }
                    }
                    return i2;
                }
                int i12 = 0;
                boolean z2 = false;
                while (i12 < i10) {
                    IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(i12, j, j2), appendable, z);
                    appendable.append(':');
                    i12++;
                    z2 = true;
                }
                if (i11 != i) {
                    while (i11 < i) {
                        appendable.append(':');
                        IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(i11, j, j2), appendable, z);
                        i11++;
                        z2 = false;
                    }
                    return z2;
                }
                appendable.append(':');
                return i2;
            }
        };
        SHORT = r0;
        IPAddressFormatter$FormatStyle iPAddressFormatter$FormatStyle = new IPAddressFormatter$FormatStyle() { // from class: com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle.2
            @Override // com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle
            public final boolean append(long j, long j2, boolean z, int i, Appendable appendable) throws IOException {
                IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(0, j, j2), appendable, z);
                for (int i2 = 1; i2 < i; i2++) {
                    appendable.append(':');
                    IPAddressFormatter$FormatStyle.appendMediumHextet(IPAddressFormatter$FormatStyle.hextet(i2, j, j2), appendable, z);
                }
                return false;
            }
        };
        ?? r2 = new IPAddressFormatter$FormatStyle() { // from class: com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle.3
            @Override // com.github.robtimus.net.ip.IPAddressFormatter$FormatStyle
            public final boolean append(long j, long j2, boolean z, int i, Appendable appendable) throws IOException {
                int iHextet = IPAddressFormatter$FormatStyle.hextet(0, j, j2);
                IPAddressFormatter$FormatStyle.appendChar((iHextet >> 12) & 15, z, appendable, true);
                IPAddressFormatter$FormatStyle.appendChar((iHextet >> 8) & 15, z, appendable, true);
                IPAddressFormatter$FormatStyle.appendChar((iHextet >> 4) & 15, z, appendable, true);
                IPAddressFormatter$FormatStyle.appendChar(iHextet & 15, z, appendable, true);
                for (int i2 = 1; i2 < i; i2++) {
                    appendable.append(':');
                    int iHextet2 = IPAddressFormatter$FormatStyle.hextet(i2, j, j2);
                    IPAddressFormatter$FormatStyle.appendChar((iHextet2 >> 12) & 15, z, appendable, true);
                    IPAddressFormatter$FormatStyle.appendChar((iHextet2 >> 8) & 15, z, appendable, true);
                    IPAddressFormatter$FormatStyle.appendChar((iHextet2 >> 4) & 15, z, appendable, true);
                    IPAddressFormatter$FormatStyle.appendChar(iHextet2 & 15, z, appendable, true);
                }
                return false;
            }
        };
        LONG = r2;
        $VALUES = new IPAddressFormatter$FormatStyle[]{r0, iPAddressFormatter$FormatStyle, r2};
    }

    public IPAddressFormatter$FormatStyle(String str, int i) {
    }

    public static boolean appendChar(int i, boolean z, Appendable appendable, boolean z2) throws IOException {
        if (i == 0 && !z2) {
            return false;
        }
        char cForDigit = Character.forDigit(i, 16);
        appendable.append(z ? Character.toUpperCase(cForDigit) : Character.toLowerCase(cForDigit));
        return true;
    }

    public static void appendMediumHextet(int i, Appendable appendable, boolean z) throws IOException {
        appendChar((i >> 4) & 15, z, appendable, appendChar((i >> 8) & 15, z, appendable, appendChar((i >> 12) & 15, z, appendable, false)));
        appendChar(i & 15, z, appendable, true);
    }

    public static int hextet(int i, long j, long j2) {
        return (int) ((i < 4 ? j >> ((int) (((long) (3 - i)) * 16)) : j2 >> ((int) (((long) (7 - i)) * 16))) & 65535);
    }

    public static IPAddressFormatter$FormatStyle valueOf(String str) {
        return (IPAddressFormatter$FormatStyle) Enum.valueOf(IPAddressFormatter$FormatStyle.class, str);
    }

    public static IPAddressFormatter$FormatStyle[] values() {
        return (IPAddressFormatter$FormatStyle[]) $VALUES.clone();
    }

    public abstract boolean append(long j, long j2, boolean z, int i, Appendable appendable);
}
