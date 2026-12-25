package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j9 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ij1 V;
    public final /* synthetic */ n93 W;

    public /* synthetic */ j9(n93 n93Var, ij1 ij1Var) {
        this.U = 2;
        this.W = n93Var;
        this.V = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        n93 n93Var = this.W;
        ij1 ij1Var = this.V;
        int i2 = 1;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    float f = ((ch2) ra3Var.j(ty3.c)).U;
                    if (Float.isNaN(f)) {
                        f = 0.0f;
                    }
                    wf5 wf5Var = ga0.a;
                    n9.b(((ch2) xu9.e(new ch2(8.0f - (f - (((Boolean) sr5.a.getValue()).booleanValue() ? 36.0f : 40.0f))), new ch2(0.0f), new ch2(8.0f))).U, i29.c(-459506658, new j9(ij1Var, n93Var, i2), ra3Var), ra3Var, 384);
                }
                break;
            case 1:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ij1Var.k(ra3Var, 0);
                    if (n93Var == null) {
                        ra3Var.a0(-1102003461);
                    } else {
                        ra3Var.a0(795735494);
                        n93Var.k(ra3Var, 0);
                    }
                    ra3Var.p(false);
                }
                break;
            case 2:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    n93Var.k(ra3Var, 0);
                    ij1Var.k(ra3Var, 0);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, iu4.b);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    ij1Var.k(ra3Var, 0);
                    if (n93Var == null) {
                        ra3Var.a0(1914362122);
                    } else {
                        ra3Var.a0(-1877909033);
                        n93Var.k(ra3Var, 0);
                    }
                    ra3Var.p(false);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ j9(ij1 ij1Var, n93 n93Var, int i) {
        this.U = i;
        this.V = ij1Var;
        this.W = n93Var;
    }
}
