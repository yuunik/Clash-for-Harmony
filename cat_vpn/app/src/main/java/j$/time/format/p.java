package j$.time.format;

import java.text.ParsePosition;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class p {
    protected String a;
    protected String b;
    protected char c;
    protected p d;
    protected p e;

    private p(String str, String str2, p pVar) {
        this.a = str;
        this.b = str2;
        this.d = pVar;
        this.c = str.isEmpty() ? (char) 65535 : this.a.charAt(0);
    }

    /* synthetic */ p(String str, String str2, p pVar, int i) {
        this(str, str2, pVar);
    }

    private boolean b(String str, String str2) {
        int i = 0;
        while (i < str.length() && i < this.a.length() && c(str.charAt(i), this.a.charAt(i))) {
            i++;
        }
        if (i != this.a.length()) {
            p pVarE = e(this.a.substring(i), this.b, this.d);
            this.a = str.substring(0, i);
            this.d = pVarE;
            if (i < str.length()) {
                this.d.e = e(str.substring(i), str2, null);
                this.b = null;
            } else {
                this.b = str2;
            }
            return true;
        }
        if (i >= str.length()) {
            this.b = str2;
            return true;
        }
        String strSubstring = str.substring(i);
        for (p pVar = this.d; pVar != null; pVar = pVar.e) {
            if (c(pVar.c, strSubstring.charAt(0))) {
                return pVar.b(strSubstring, str2);
            }
        }
        p pVarE2 = e(strSubstring, str2, null);
        pVarE2.e = this.d;
        this.d = pVarE2;
        return true;
    }

    public static p f(y yVar) {
        return yVar.k() ? new p("", null, null) : new o();
    }

    public static p g(Set set, y yVar) {
        p pVarF = f(yVar);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            pVarF.b(str, str);
        }
        return pVarF;
    }

    public final void a(String str, String str2) {
        b(str, str2);
    }

    protected boolean c(char c, char c2) {
        return c == c2;
    }

    public final String d(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!h(charSequence, index, length)) {
            return null;
        }
        int length2 = this.a.length() + index;
        p pVar = this.d;
        if (pVar != null && length2 != length) {
            while (true) {
                if (c(pVar.c, charSequence.charAt(length2))) {
                    parsePosition.setIndex(length2);
                    String strD = pVar.d(charSequence, parsePosition);
                    if (strD != null) {
                        return strD;
                    }
                } else {
                    pVar = pVar.e;
                    if (pVar == null) {
                        break;
                    }
                }
            }
        }
        parsePosition.setIndex(length2);
        return this.b;
    }

    protected p e(String str, String str2, p pVar) {
        return new p(str, str2, pVar);
    }

    protected boolean h(CharSequence charSequence, int i, int i2) {
        if (charSequence instanceof String) {
            return ((String) charSequence).startsWith(this.a, i);
        }
        int length = this.a.length();
        if (length > i2 - i) {
            return false;
        }
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i5 = i3 + 1;
            int i6 = i + 1;
            if (!c(this.a.charAt(i3), charSequence.charAt(i))) {
                return false;
            }
            i = i6;
            length = i4;
            i3 = i5;
        }
    }
}
