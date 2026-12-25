package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class md8 extends jd8 {
    public final nd8 e;

    public /* synthetic */ md8(String str, boolean z, nd8 nd8Var) {
        super(nd8Var, str, z);
        c89.i(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        this.e = nd8Var;
    }

    @Override // defpackage.jd8
    public final byte[] a(Object obj) {
        byte[] bArrA = this.e.a(obj);
        c89.n(bArrA, "null marshaller.toAsciiString()");
        return bArrA;
    }
}
