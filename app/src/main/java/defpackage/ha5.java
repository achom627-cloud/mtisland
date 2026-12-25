package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ha5 implements n93 {
    public final /* synthetic */ boolean U;
    public final /* synthetic */ kf1 V;

    public ha5(boolean z, kf1 kf1Var) {
        this.U = z;
        this.V = kf1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        if (!this.U || !str.equals("Content-Length")) {
            oj ojVar = (oj) this.V.X;
            ojVar.getClass();
            a69.f(str);
            a69.g(str2, str);
            a69.c(ojVar, str, str2);
        }
        return mm7.a;
    }
}
