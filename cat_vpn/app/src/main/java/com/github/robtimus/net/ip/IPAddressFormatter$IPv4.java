package com.github.robtimus.net.ip;

import java.io.IOException;
import java.util.Optional;
import rikka.sui.Sui;

/* JADX INFO: loaded from: classes.dex */
public final class IPAddressFormatter$IPv4 extends Sui {
    public static final IPAddressFormatter$IPv4 INSTANCE = new IPAddressFormatter$IPv4();

    public final class Parser {
        public final int end;
        public final boolean parseAll;
        public final CharSequence source;
        public int address = 0;
        public int index = 0;
        public int errorIndex = -1;

        public Parser(CharSequence charSequence, int i, boolean z) {
            this.source = charSequence;
            this.end = i;
            this.parseAll = z;
        }

        public static boolean access$600(Parser parser) {
            boolean z;
            int i;
            if (!parser.parseOctet() || !parser.parseDot() || !parser.parseOctet() || !parser.parseDot() || !parser.parseOctet() || !parser.parseDot() || !parser.parseOctet()) {
                return false;
            }
            if (!parser.parseAll || (i = parser.index) == parser.end) {
                z = true;
            } else {
                parser.errorIndex = i;
                z = false;
            }
            return z;
        }

        public final boolean parseDot() {
            int i = this.index;
            if (i >= this.end || this.source.charAt(i) != '.') {
                this.errorIndex = this.index;
                return false;
            }
            this.index++;
            return true;
        }

        public final boolean parseOctet() {
            int i;
            int iDigit;
            int i2;
            int i3 = 0;
            int i4 = 0;
            while (i3 < 3 && (i = this.index) < this.end && (iDigit = Character.digit(this.source.charAt(i), 10)) != -1 && (i2 = (i4 * 10) + iDigit) <= 255) {
                i3++;
                this.index++;
                i4 = i2;
            }
            if (i3 == 0) {
                this.errorIndex = this.index;
                return false;
            }
            this.address = (this.address << 8) | i4;
            return true;
        }
    }

    public IPAddressFormatter$IPv4() {
        super((Object) null);
    }

    public static void append(int i, Appendable appendable) throws IOException {
        appendOctet((i >> 24) & 255, appendable);
        appendable.append('.');
        appendOctet((i >> 16) & 255, appendable);
        appendable.append('.');
        appendOctet((i >> 8) & 255, appendable);
        appendable.append('.');
        appendOctet((i >> 0) & 255, appendable);
    }

    public static boolean appendChar(int i, Appendable appendable, boolean z) throws IOException {
        if (i == 0 && !z) {
            return false;
        }
        appendable.append(Character.forDigit(i, 16));
        return true;
    }

    public static void appendOctet(int i, Appendable appendable) throws IOException {
        appendChar((i % 100) / 10, appendable, appendChar(i / 100, appendable, false));
        appendChar(i % 10, appendable, true);
    }

    @Override // rikka.sui.Sui
    public final boolean isValid(CharSequence charSequence, int i) {
        if (charSequence == null) {
            return false;
        }
        Sui.checkBounds(charSequence, i);
        return Parser.access$600(new Parser(charSequence, i, true));
    }

    public final String toString() {
        return Sui.class.getName().concat("#IPv4");
    }

    @Override // rikka.sui.Sui
    public final Optional tryParse(CharSequence charSequence, int i) {
        IPv4Address iPv4Address;
        if (charSequence == null) {
            return Optional.empty();
        }
        Sui.checkBounds(charSequence, i);
        Parser parser = new Parser(charSequence, i, true);
        if (!Parser.access$600(parser)) {
            return Optional.empty();
        }
        int i2 = parser.address;
        if (i2 == -1) {
            iPv4Address = IPv4Address.MAX_VALUE;
        } else if (i2 == 0) {
            iPv4Address = IPv4Address.MIN_VALUE;
        } else if (i2 != 2130706433) {
            IPv4Address[] iPv4AddressArr = IPv4Address.NETMASKS;
            int i3 = 0;
            while (true) {
                if (i3 >= 33) {
                    iPv4Address = new IPv4Address(i2);
                    break;
                }
                iPv4Address = iPv4AddressArr[i3];
                if (iPv4Address.address == i2) {
                    break;
                }
                i3++;
            }
        } else {
            iPv4Address = IPv4Address.LOCALHOST;
        }
        return Optional.of(iPv4Address);
    }
}
