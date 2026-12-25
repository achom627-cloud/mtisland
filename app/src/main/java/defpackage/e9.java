package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e9 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n93 V;
    public final /* synthetic */ n93 W;

    public /* synthetic */ e9(n93 n93Var, n93 n93Var2, int i) {
        this.U = i;
        this.V = n93Var;
        this.W = n93Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.W;
        n93 n93Var2 = this.V;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarD = hi0.d(n93Var2 == null ? ro3.h0 : ro3.i0, ze9.h(iu4Var, n9.b));
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    n93Var.k(ra3Var, 0);
                    ra3Var.p(true);
                }
                break;
            case 1:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    if (n93Var2 == null) {
                        ra3Var.a0(1779413852);
                    } else {
                        ra3Var.a0(-1882262203);
                        n93Var2.k(ra3Var, 0);
                    }
                    ra3Var.p(false);
                    if (n93Var == null) {
                        ra3Var.a0(1779456508);
                    } else {
                        ra3Var.a0(-1882260827);
                        n93Var.k(ra3Var, 0);
                    }
                    ra3Var.p(false);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL2);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD3);
                    if (n93Var2 == null) {
                        ra3Var.a0(985176235);
                    } else {
                        ra3Var.a0(-522409450);
                        n93Var2.k(ra3Var, 0);
                    }
                    ra3Var.p(false);
                    n93Var.k(ra3Var, 0);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
