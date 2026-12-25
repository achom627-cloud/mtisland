package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u71 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ gi5 X;
    public final /* synthetic */ k81 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ q05 d0;
    public final /* synthetic */ Object e0;

    public /* synthetic */ u71(gp0 gp0Var, qz6 qz6Var, qz6 qz6Var2, gi5 gi5Var, k81 k81Var, qz6 qz6Var3, boolean z, oy4 oy4Var, boolean z2, q05 q05Var) {
        this.e0 = gp0Var;
        this.V = qz6Var;
        this.W = qz6Var2;
        this.X = gi5Var;
        this.Y = k81Var;
        this.Z = qz6Var3;
        this.a0 = z;
        this.b0 = oy4Var;
        this.c0 = z2;
        this.d0 = q05Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.V;
        Object obj3 = this.e0;
        switch (i) {
            case 0:
                qz6 qz6Var2 = (qz6) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    gp0 gp0Var = (gp0) qz6Var.getValue();
                    i69.a(gp0Var != null, 0, i29.c(-1530720071, new u71(gp0Var, this.W, this.Z, this.X, this.Y, qz6Var2, this.a0, this.b0, this.c0, this.d0), ra3Var), ra3Var, 384);
                }
                break;
            default:
                final gp0 gp0Var2 = (gp0) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else if (gp0Var2 != null) {
                    final boolean zBooleanValue = ((Boolean) qz6Var.getValue()).booleanValue();
                    final pg1 pg1Var = (pg1) this.W.getValue();
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        gp0 gp0Var3 = new gp0(0L, false, 0.0f, false, false, false, 262143);
                        ra3Var2.k0(gp0Var3);
                        objO = gp0Var3;
                    }
                    final gp0 gp0Var4 = (gp0) objO;
                    float f = gn1.a;
                    final k81 k81Var = this.Y;
                    ij1 ij1VarC = i29.c(1880142246, new f71(zBooleanValue, k81Var, this.a0), ra3Var2);
                    final oy4 oy4Var = this.b0;
                    ij1 ij1VarC2 = i29.c(2030283589, new g71(zBooleanValue, gp0Var2, pg1Var, oy4Var), ra3Var2);
                    final gi5 gi5Var = this.X;
                    boolean zF = ra3Var2.f(gi5Var) | ra3Var2.h(k81Var) | ra3Var2.h(gp0Var2) | ra3Var2.h(gp0Var4) | ra3Var2.g(zBooleanValue) | ra3Var2.h(pg1Var);
                    final qz6 qz6Var3 = this.Z;
                    boolean zF2 = zF | ra3Var2.f(qz6Var3);
                    Object objO2 = ra3Var2.O();
                    if (zF2 || objO2 == lo8Var) {
                        final boolean z = this.c0;
                        z83 z83Var = new z83() { // from class: h71
                            @Override // defpackage.z83
                            public final Object n(Object obj4) {
                                j94 j94Var = (j94) obj4;
                                j94Var.getClass();
                                j94.g(j94Var, "tab_content", new ij1(1894669295, true, new j71(gi5Var, k81Var, gp0Var2, gp0Var4, zBooleanValue, pg1Var, oy4Var, z, qz6Var3)), 2);
                                return mm7.a;
                            }
                        };
                        ra3Var2.k0(z83Var);
                        objO2 = z83Var;
                    }
                    gf5.a(iu4.b, ij1VarC, ij1VarC2, (z83) objO2, false, null, i29.c(1741430218, new tx0(this.d0, 1), ra3Var2), 0.0f, i29.c(-1363835649, new f31(gi5Var, 1), ra3Var2), null, ra3Var2, 817892742, 0, 1376);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ u71(qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3, gi5 gi5Var, k81 k81Var, qz6 qz6Var4, boolean z, oy4 oy4Var, boolean z2, q05 q05Var) {
        this.V = qz6Var;
        this.W = qz6Var2;
        this.Z = qz6Var3;
        this.X = gi5Var;
        this.Y = k81Var;
        this.e0 = qz6Var4;
        this.a0 = z;
        this.b0 = oy4Var;
        this.c0 = z2;
        this.d0 = q05Var;
    }
}
