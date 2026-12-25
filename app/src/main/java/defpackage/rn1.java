package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rn1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ rn1(uk3 uk3Var, ec5 ec5Var, boolean z, float f, x83 x83Var, int i) {
        this.Y = uk3Var;
        this.Z = ec5Var;
        this.V = z;
        this.W = f;
        this.X = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                lu4 lu4Var = (lu4) obj4;
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4Var);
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
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    ra3Var.a0(-867348307);
                    x83 x83Var = this.X;
                    boolean zF = ra3Var.f(x83Var);
                    Object objO = ra3Var.O();
                    if (zF || objO == wk1.a) {
                        objO = new s1(18, x83Var);
                        ra3Var.k0(objO);
                    }
                    vt5.b(this.V, (x83) objO, ra3Var, 0);
                    ra3Var.p(false);
                    mo6 mo6Var = sq1.b0.U;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarL = ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f);
                    float f = this.W;
                    lu4 lu4VarE = nt6.e(lu4VarL, f);
                    long j = ef1.b;
                    lu4 lu4VarE2 = ln8.e(r48.d(lu4VarE, j, mo6Var), mo6Var);
                    float f2 = st6.t;
                    i07 i07Var = jn4.a;
                    lu4 lu4VarD2 = ie6.e(ra3Var) ? s27.d(ln8.e(r48.d(nt6.e(ze9.l(nt6.c(nt6.o(iu4Var, 0.0f, 411.0f, 1), 1.0f), 16.0f, 14.0f, 16.0f, 0.0f), f), j, mo6Var), mo6Var), f2, ((hn4) ra3Var.j(i07Var)).a.B, mo6Var) : s27.d(lu4VarE2, f2, ((hn4) ra3Var.j(i07Var)).a.B, mo6Var);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD3);
                    ij1Var.k(ra3Var, 0);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                rk3.d((uk3) obj4, (ec5) obj3, this.V, this.W, this.X, (ra3) obj, hv9.j(7));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rn1(lu4 lu4Var, boolean z, x83 x83Var, float f, ij1 ij1Var) {
        this.Y = lu4Var;
        this.V = z;
        this.X = x83Var;
        this.W = f;
        this.Z = ij1Var;
    }
}
