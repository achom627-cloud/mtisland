package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ nr5 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ gg(nr5 nr5Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = nr5Var;
        this.W = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        nr5 nr5Var = this.V;
        int i2 = 1;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    e39.a(pg.b.a(Boolean.TRUE), i29.c(1022273628, new gg(nr5Var, oy4Var, i2), ra3Var), ra3Var, 56);
                }
                break;
            default:
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = new g1(20);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarB = pk6.b(iu4.b, false, (z83) objO);
                    boolean zH = ra3Var.h(nr5Var);
                    Object objO2 = ra3Var.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new ig(nr5Var, 1);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarA = s1a.a(ld9.c(lu4VarB, (z83) objO2), nr5Var.getCanCalculatePosition() ? 1.0f : 0.0f);
                    n93 n93Var = (n93) oy4Var.getValue();
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = be.c;
                        ra3Var.k0(objO3);
                    }
                    sn4 sn4Var = (sn4) objO3;
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4Var);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    n93Var.k(ra3Var, 0);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
