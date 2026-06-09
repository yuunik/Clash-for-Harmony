package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements n {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ o(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // j$.time.temporal.n
    public final m d(m mVar) {
        int i = this.a;
        int i2 = this.b;
        switch (i) {
            case 0:
                int iK = mVar.k(a.DAY_OF_WEEK);
                if (iK == i2) {
                    return mVar;
                }
                return mVar.f(iK - i2 >= 0 ? 7 - r0 : -r0, b.DAYS);
            default:
                int iK2 = mVar.k(a.DAY_OF_WEEK);
                if (iK2 == i2) {
                    return mVar;
                }
                return mVar.a(i2 - iK2 >= 0 ? 7 - r1 : -r1, b.DAYS);
        }
    }
}
