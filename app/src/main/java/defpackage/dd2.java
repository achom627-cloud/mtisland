package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd2 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ ij1 a0;

    public /* synthetic */ dd2(boolean z, x83 x83Var, boolean z2, boolean z3, float f, ij1 ij1Var, int i) {
        this.U = i;
        this.V = z;
        this.W = x83Var;
        this.X = z2;
        this.Y = z3;
        this.Z = f;
        this.a0 = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    final boolean z = this.X;
                    final boolean z2 = this.Y;
                    final float f = this.Z;
                    final boolean z3 = this.V;
                    final ij1 ij1Var = this.a0;
                    ij1 ij1VarC = i29.c(-1530649121, new o93() { // from class: ed2
                        @Override // defpackage.o93
                        public final Object h(Object obj3, Object obj4, Object obj5) {
                            w50 w50Var;
                            lu4 lu4Var = (lu4) obj3;
                            ra3 ra3Var2 = (ra3) obj4;
                            int iIntValue2 = ((Integer) obj5).intValue();
                            lu4Var.getClass();
                            if ((iIntValue2 & 6) == 0) {
                                iIntValue2 |= ra3Var2.f(lu4Var) ? 4 : 2;
                            }
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                lu4 lu4VarO = iu4.b;
                                boolean z4 = z;
                                boolean z5 = z2;
                                float f2 = f;
                                lu4 lu4VarC = lu4Var.c((!z4 || z5) ? lu4VarO : nt6.o(lu4VarO, 0.0f, f2, 1));
                                if (z3 && z5) {
                                    lu4VarO = nt6.o(lu4VarO, 0.0f, f2, 1);
                                }
                                lu4 lu4VarP = nt6.p(nt6.c(lu4VarC.c(lu4VarO), 1.0f), 3);
                                s86 s86Var = et1.a;
                                lu4 lu4VarI = ze9.i(ln8.e(lu4VarP, s86Var), et1.b);
                                i07 i07Var = jn4.a;
                                long j = ((hn4) ra3Var2.j(i07Var)).a.F;
                                long jB = hg1.b(j, ra3Var2);
                                long j2 = ef1.j;
                                long jB2 = ef1.b(0.38f, jB);
                                u11 u11VarC = hd.c(((hn4) ra3Var2.j(i07Var)).a);
                                if (j == 16) {
                                    j = u11VarC.a;
                                }
                                long j3 = j;
                                if (jB == 16) {
                                    jB = u11VarC.b;
                                }
                                long j4 = jB;
                                if (j2 == 16) {
                                    j2 = u11VarC.c;
                                }
                                u11 u11Var = new u11(j3, j4, j2, jB2 != 16 ? jB2 : u11VarC.d);
                                if (((Boolean) ra3Var2.j(xq7.h)).booleanValue()) {
                                    ra3Var2.a0(-2074965029);
                                    w50Var = new w50(1.0f, new ex6(((hn4) ra3Var2.j(i07Var)).a.B));
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(100657278);
                                    ra3Var2.p(false);
                                    w50Var = null;
                                }
                                cu1.b(lu4VarI, s86Var, u11Var, null, w50Var, i29.c(-225293267, new kn6(ij1Var, 2), ra3Var2), ra3Var2, 196608);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var);
                    iu4 iu4Var = iu4.b;
                    if (!z3) {
                        ra3Var.a0(-1481073588);
                        ij1VarC.h(iu4Var, ra3Var, 54);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1330749136);
                        lu4 lu4VarF = iw9.f(iw9.f(u58.a(nt6.c, null, null, false, null, this.W, 28), iw9.a), iw9.c);
                        sn4 sn4VarD = o70.d(ro3.Z, false);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4VarF);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4VarD);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        Object objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new gg1(2);
                            ra3Var.k0(objO);
                        }
                        ij1VarC.h(u58.a(iu4Var, null, null, false, null, (x83) objO, 28), ra3Var, 48);
                        ra3Var.p(true);
                        ra3Var.p(false);
                    }
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    i07 i07Var = ol1.h;
                    dc2 dc2Var = (dc2) ra3Var2.j(i07Var);
                    float fB = dc2Var.b();
                    float fO = dc2Var.o();
                    if (fO > 1.3f) {
                        fO = 1.3f;
                    }
                    e39.a(i07Var.a(new fc2(fB, fO)), i29.c(1254323294, new dd2(this.V, this.W, this.X, this.Y, this.Z, this.a0, 0), ra3Var2), ra3Var2, 56);
                }
                break;
        }
        return mm7Var;
    }
}
