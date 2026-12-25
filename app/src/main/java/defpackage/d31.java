package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d31 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ pg1 W;
    public final /* synthetic */ x6 X;
    public final /* synthetic */ qz6 Y;

    public /* synthetic */ d31(oy4 oy4Var, oy4 oy4Var2, pg1 pg1Var, x6 x6Var) {
        this.V = oy4Var;
        this.Y = oy4Var2;
        this.W = pg1Var;
        this.X = x6Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        qz6 qz6Var = this.Y;
        x6 x6Var = this.X;
        pg1 pg1Var = this.W;
        qz6 qz6Var2 = this.V;
        int i2 = 0;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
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
                    int i3 = st6.a;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new c60(17);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarA = pk6.a(lu4VarC, (z83) objO);
                    boolean z = ((n31) qz6Var2.getValue()).b;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var.k0(objO2);
                    }
                    e49.b(lu4VarA, z, (x83) objO2, false, false, true, i29.c(-1717855890, new d31(qz6Var, pg1Var, x6Var, qz6Var2), ra3Var), ra3Var, 1772928, 16);
                    boolean z2 = ((y31) qz6Var.getValue()).a.O0 && ((y31) qz6Var.getValue()).a.S0 == xo5.U;
                    lu4 lu4VarE = x79.e(iu4Var, 8.0f, 0.0f, 0.0f, ra3Var, 14);
                    Object objO3 = ra3Var.O();
                    if (objO3 == lo8Var) {
                        objO3 = new c60(11);
                        ra3Var.k0(objO3);
                    }
                    do4.b(ih1.a, z2, pk6.a(lu4VarE, (z83) objO3), null, null, null, i29.c(990156784, new v21(i2, pg1Var, qz6Var, qz6Var2), ra3Var), ra3Var, 1572870, 28);
                    ra3Var.p(true);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    k21 k21Var = ((y31) qz6Var2.getValue()).a;
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new c60(12);
                        ra3Var2.k0(objO4);
                    }
                    z83 z83Var = (z83) objO4;
                    b30 b30Var = ro3.Z;
                    Object objO5 = ra3Var2.O();
                    if (objO5 == lo8Var) {
                        objO5 = new c60(13);
                        ra3Var2.k0(objO5);
                    }
                    z83 z83Var2 = (z83) objO5;
                    ij1 ij1VarC = i29.c(-1619946358, new x21(pg1Var, x6Var, qz6Var, i2), ra3Var2);
                    g77 g77Var = k21.h1;
                    ln4.b(k21Var, null, z83Var, b30Var, null, z83Var2, ij1VarC, ra3Var2, 1772936, 18);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ d31(qz6 qz6Var, pg1 pg1Var, x6 x6Var, qz6 qz6Var2) {
        this.V = qz6Var;
        this.W = pg1Var;
        this.X = x6Var;
        this.Y = qz6Var2;
    }
}
