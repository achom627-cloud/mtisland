package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zs4 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ zs4(boolean z, zb5 zb5Var, boolean z2, qz6 qz6Var, oy4 oy4Var, q05 q05Var) {
        this.V = z;
        this.X = zb5Var;
        this.W = z2;
        this.Y = qz6Var;
        this.Z = oy4Var;
        this.a0 = q05Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.a0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        Object obj7 = this.X;
        switch (i) {
            case 0:
                pg1 pg1Var = (pg1) obj7;
                rt0 rt0Var = (rt0) obj6;
                m85 m85Var = (m85) obj5;
                ur0 ur0Var = (ur0) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    boolean z = this.W;
                    long j = z ? rt0Var.G : rt0Var.F;
                    boolean z2 = z ? rt0Var.I : rt0Var.H;
                    boolean zH = ra3Var.h(m85Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new r21(m85Var, 2);
                        ra3Var.k0(objO);
                    }
                    n93 n93Var = (n93) objO;
                    boolean zH2 = ra3Var.h(m85Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new t21(m85Var, 4);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH3 = ra3Var.h(m85Var);
                    Object objO3 = ra3Var.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new s21(m85Var, 12);
                        ra3Var.k0(objO3);
                    }
                    f1a.a(this.V, z, pg1Var, j, z2, 1L, n93Var, x83Var, (z83) objO3, ur0Var == ur0.X, ra3Var, 1572864, 0);
                }
                break;
            default:
                zb5 zb5Var = (zb5) obj7;
                qz6 qz6Var = (qz6) obj6;
                oy4 oy4Var = (oy4) obj5;
                q05 q05Var = (q05) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    boolean zH4 = ra3Var2.h(zb5Var);
                    boolean z3 = this.V;
                    boolean zG = zH4 | ra3Var2.g(z3);
                    Object objO4 = ra3Var2.O();
                    if (zG || objO4 == lo8Var) {
                        objO4 = new jy(zb5Var, z3, 2);
                        ra3Var2.k0(objO4);
                    }
                    nz3.a(z3, (z83) objO4, ra3Var2, 0);
                    ij1 ij1VarC = i29.c(953624031, new f71(this.W, z3, qz6Var), ra3Var2);
                    ij1 ij1VarC2 = i29.c(370832428, new n55(3, zb5Var, oy4Var, qz6Var), ra3Var2);
                    ij1 ij1VarC3 = i29.c(-1482731944, new n55(4, q05Var, zb5Var, oy4Var), ra3Var2);
                    if (!y6a.e(ra3Var2)) {
                        ra3Var2.a0(-144303867);
                        ij1VarC.k(ra3Var2, 6);
                        ij1VarC2.k(ra3Var2, 6);
                        ij1VarC3.k(ra3Var2, 6);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-144501554);
                        y6a.b(i29.c(1611027447, new g60(ij1VarC2, 15), ra3Var2), ij1VarC, ij1VarC3, ra3Var2, 438);
                        ra3Var2.p(false);
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ zs4(boolean z, boolean z2, pg1 pg1Var, rt0 rt0Var, m85 m85Var, ur0 ur0Var) {
        this.V = z;
        this.W = z2;
        this.X = pg1Var;
        this.Y = rt0Var;
        this.Z = m85Var;
        this.a0 = ur0Var;
    }
}
