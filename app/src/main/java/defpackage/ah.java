package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ah(long j, boolean z, lu4 lu4Var, u95 u95Var) {
        this.X = j;
        this.W = z;
        this.V = lu4Var;
        this.Y = u95Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Y;
        final int i2 = 1;
        switch (i) {
            case 0:
                final u95 u95Var = (u95) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                final int i3 = 0;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    long j = this.X;
                    boolean z = this.W;
                    lu4 lu4Var = this.V;
                    lo8 lo8Var = wk1.a;
                    if (j == 9205357640488583168L) {
                        ra3Var.a0(4389176);
                        boolean zH = ra3Var.h(u95Var);
                        Object objO = ra3Var.O();
                        if (zH || objO == lo8Var) {
                            objO = new x83() { // from class: bh
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i4 = i2;
                                    u95 u95Var2 = u95Var;
                                    switch (i4) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & u95Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & u95Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            ra3Var.k0(objO);
                        }
                        l2a.c(0, (x83) objO, ra3Var, lu4Var, z);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(3458246);
                        is isVar = z ? qj7.b : qj7.a;
                        lu4 lu4VarH = nt6.h(lu4Var, fh2.b(j), fh2.a(j), 0.0f, 0.0f, 12);
                        f96 f96VarA = e96.a(isVar, ro3.e0, ra3Var, 0);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4VarH);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, f96VarA);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        boolean zH2 = ra3Var.h(u95Var);
                        Object objO2 = ra3Var.O();
                        if (zH2 || objO2 == lo8Var) {
                            objO2 = new x83() { // from class: bh
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i4 = i3;
                                    u95 u95Var2 = u95Var;
                                    switch (i4) {
                                        case 0:
                                            return Boolean.valueOf((9223372034707292159L & u95Var2.a()) != 9205357640488583168L);
                                        default:
                                            return Boolean.valueOf((9223372034707292159L & u95Var2.a()) != 9205357640488583168L);
                                    }
                                }
                            };
                            ra3Var.k0(objO2);
                        }
                        l2a.c(6, (x83) objO2, ra3Var, iu4.b, z);
                        ra3Var.p(true);
                        ra3Var.p(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                l79.a(this.V, this.W, (a01) obj3, this.X, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ah(lu4 lu4Var, boolean z, a01 a01Var, long j, int i) {
        this.V = lu4Var;
        this.W = z;
        this.Y = a01Var;
        this.X = j;
    }
}
