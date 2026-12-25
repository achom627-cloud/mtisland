package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nu2 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ nu2(boolean z, ne7 ne7Var, oy4 oy4Var, boolean z2, q05 q05Var) {
        this.U = 2;
        this.V = z;
        this.X = ne7Var;
        this.Y = oy4Var;
        this.W = z2;
        this.Z = q05Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        int i2 = 13;
        int i3 = 6;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        int i4 = 1;
        switch (i) {
            case 0:
                pg1 pg1Var = (pg1) obj6;
                nv2 nv2Var = (nv2) obj5;
                av2 av2Var = (av2) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    boolean z = this.W;
                    long j = z ? nv2Var.x : nv2Var.w;
                    boolean z2 = z ? nv2Var.z : nv2Var.y;
                    boolean zH = ra3Var.h(av2Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new cu2(av2Var, i4);
                        ra3Var.k0(objO);
                    }
                    n93 n93Var = (n93) objO;
                    boolean zH2 = ra3Var.h(av2Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new eu2(av2Var, i3);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH3 = ra3Var.h(av2Var);
                    Object objO3 = ra3Var.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new fu2(av2Var, 12);
                        ra3Var.k0(objO3);
                    }
                    f1a.a(this.V, z, pg1Var, j, z2, 1L, n93Var, x83Var, (z83) objO3, false, ra3Var, 1572864, 1024);
                }
                break;
            case 1:
                er3 er3Var = (er3) obj6;
                z83 z83Var = (z83) obj5;
                er3 er3Var2 = (er3) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    Boolean boolValueOf = Boolean.valueOf(this.V);
                    Object objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new an3(13);
                        ra3Var2.k0(objO4);
                    }
                    ln4.b(boolValueOf, null, (z83) objO4, null, "shapeKind", null, i29.c(-94019279, new gd3(1, er3Var, z83Var, er3Var2, this.W), ra3Var2), ra3Var2, 1597824, 42);
                }
                break;
            default:
                ne7 ne7Var = (ne7) obj6;
                oy4 oy4Var = (oy4) obj5;
                q05 q05Var = (q05) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    boolean zH4 = ra3Var3.h(ne7Var);
                    boolean z3 = this.V;
                    boolean zG = zH4 | ra3Var3.g(z3);
                    Object objO5 = ra3Var3.O();
                    if (zG || objO5 == lo8Var) {
                        objO5 = new jy(ne7Var, z3, 5);
                        ra3Var3.k0(objO5);
                    }
                    nz3.a(z3, (z83) objO5, ra3Var3, 0);
                    qz6 qz6VarB = at6.b(((me7) oy4Var.getValue()).a.c(z3), null, "threeTitle", ra3Var3, 384, 10);
                    qz6 qz6VarB2 = at6.b(((me7) oy4Var.getValue()).a.d(z3), null, "threeMain", ra3Var3, 384, 10);
                    qz6 qz6VarB3 = at6.b(((me7) oy4Var.getValue()).a.b(z3), null, "threeOnButton", ra3Var3, 384, 10);
                    ij1 ij1VarC = i29.c(-874406522, new vu6(this.W, z3, qz6VarB, qz6VarB2, qz6VarB3, 3), ra3Var3);
                    ij1 ij1VarC2 = i29.c(-765765351, new c7(oy4Var, ne7Var, qz6VarB, qz6VarB2, qz6VarB3), ra3Var3);
                    ij1 ij1VarC3 = i29.c(1139866477, new n55(i2, q05Var, ne7Var, oy4Var), ra3Var3);
                    if (!y6a.e(ra3Var3)) {
                        ra3Var3.a0(744342942);
                        ij1VarC.k(ra3Var3, 6);
                        ij1VarC2.k(ra3Var3, 6);
                        ij1VarC3.k(ra3Var3, 6);
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(744145255);
                        y6a.b(i29.c(-1418276754, new g60(ij1VarC2, 20), ra3Var3), ij1VarC, ij1VarC3, ra3Var3, 438);
                        ra3Var3.p(false);
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ nu2(boolean z, boolean z2, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.V = z;
        this.W = z2;
        this.X = obj;
        this.Y = obj2;
        this.Z = obj3;
    }
}
