package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w61 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ k21 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ w61(u20 u20Var, k21 k21Var, long j, long j2, lu4 lu4Var, int i) {
        this.Y = u20Var;
        this.V = k21Var;
        this.W = j;
        this.X = j2;
        this.Z = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                mo6 mo6Var = (mo6) obj4;
                mr6 mr6Var = (mr6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    b30 b30Var = ro3.V;
                    sn4 sn4VarD = o70.d(b30Var, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z = ra3Var.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    float f = st6.m;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD2 = r48.d(ln8.e(nt6.i(iu4Var, f).c(qq3.a(this.V.d1, iu4Var, 0)), mo6Var), this.W, ej9.a);
                    b30 b30Var2 = ro3.Z;
                    t70 t70Var = t70.a;
                    lu4 lu4VarA = t70Var.a(lu4VarD2, b30Var2);
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarA);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD2);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD3);
                    lu4 lu4VarQ = nt6.q(t70Var.a(iu4Var, b30Var2), 3);
                    String str = mr6Var.l;
                    if (str == null) {
                        str = "";
                    }
                    nc7.b(str, lu4VarQ, this.X, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(jn4.a)).b.h, ra3Var, 0, 24576, 114680);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                f58.l((u20) obj4, this.V, this.W, this.X, (lu4) obj3, (ra3) obj, hv9.j(65));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ w61(k21 k21Var, bu1 bu1Var, long j, mr6 mr6Var, long j2) {
        this.V = k21Var;
        this.Y = bu1Var;
        this.W = j;
        this.Z = mr6Var;
        this.X = j2;
    }
}
