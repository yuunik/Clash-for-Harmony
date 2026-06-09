package j$.time.format;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: j$.time.format.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0059f implements InterfaceC0060g {
    private final InterfaceC0060g[] a;
    private final boolean b;

    /* JADX WARN: Illegal instructions before constructor call */
    C0059f(List list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        this((InterfaceC0060g[]) arrayList.toArray(new InterfaceC0060g[arrayList.size()]), z);
    }

    C0059f(InterfaceC0060g[] interfaceC0060gArr, boolean z) {
        this.a = interfaceC0060gArr;
        this.b = z;
    }

    public final C0059f a() {
        return !this.b ? this : new C0059f(this.a, false);
    }

    @Override // j$.time.format.InterfaceC0060g
    public final boolean o(A a, StringBuilder sb) {
        int length = sb.length();
        boolean z = this.b;
        if (z) {
            a.g();
        }
        try {
            for (InterfaceC0060g interfaceC0060g : this.a) {
                if (!interfaceC0060g.o(a, sb)) {
                    sb.setLength(length);
                    return true;
                }
            }
            if (z) {
                a.a();
            }
            return true;
        } finally {
            if (z) {
                a.a();
            }
        }
    }

    @Override // j$.time.format.InterfaceC0060g
    public final int p(y yVar, CharSequence charSequence, int i) {
        boolean z = this.b;
        InterfaceC0060g[] interfaceC0060gArr = this.a;
        if (!z) {
            for (InterfaceC0060g interfaceC0060g : interfaceC0060gArr) {
                i = interfaceC0060g.p(yVar, charSequence, i);
                if (i < 0) {
                    break;
                }
            }
            return i;
        }
        yVar.r();
        int iP = i;
        for (InterfaceC0060g interfaceC0060g2 : interfaceC0060gArr) {
            iP = interfaceC0060g2.p(yVar, charSequence, iP);
            if (iP < 0) {
                yVar.f(false);
                return i;
            }
        }
        yVar.f(true);
        return iP;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        InterfaceC0060g[] interfaceC0060gArr = this.a;
        if (interfaceC0060gArr != null) {
            boolean z = this.b;
            sb.append(z ? "[" : "(");
            for (InterfaceC0060g interfaceC0060g : interfaceC0060gArr) {
                sb.append(interfaceC0060g);
            }
            sb.append(z ? "]" : ")");
        }
        return sb.toString();
    }
}
