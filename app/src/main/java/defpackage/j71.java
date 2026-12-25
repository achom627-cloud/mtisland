package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j71 implements o93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    public /* synthetic */ j71(gi5 gi5Var, k81 k81Var, gp0 gp0Var, gp0 gp0Var2, boolean z, pg1 pg1Var, oy4 oy4Var, boolean z2, qz6 qz6Var) {
        this.X = gi5Var;
        this.Y = k81Var;
        this.Z = gp0Var;
        this.a0 = gp0Var2;
        this.V = z;
        this.b0 = pg1Var;
        this.c0 = oy4Var;
        this.W = z2;
        this.d0 = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        Object obj6 = this.b0;
        Object obj7 = this.a0;
        Object obj8 = this.Z;
        Object obj9 = this.Y;
        Object obj10 = this.X;
        switch (i) {
            case 0:
                gi5 gi5Var = (gi5) obj10;
                final k81 k81Var = (k81) obj9;
                final gp0 gp0Var = (gp0) obj8;
                final gp0 gp0Var2 = (gp0) obj7;
                final pg1 pg1Var = (pg1) obj6;
                final oy4 oy4Var = (oy4) obj5;
                final qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    Integer numValueOf = Integer.valueOf(gi5Var.a());
                    lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                    g1 g1Var = new g1(27);
                    final boolean z = this.V;
                    final boolean z2 = this.W;
                    ln4.b(numValueOf, lu4VarC, g1Var, null, "colorTab", null, i29.c(-1032807835, new p93() { // from class: k71
                        @Override // defpackage.p93
                        public final Object s(Object obj11, Object obj12, Object obj13, Object obj14) {
                            int iIntValue2 = ((Integer) obj12).intValue();
                            ra3 ra3Var2 = (ra3) obj13;
                            int iIntValue3 = ((Integer) obj14).intValue();
                            ((lk) obj11).getClass();
                            if ((iIntValue3 & 48) == 0) {
                                iIntValue3 |= ra3Var2.d(iIntValue2) ? 32 : 16;
                            }
                            if (ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                lu4 lu4VarC2 = nt6.c(iu4.b, 1.0f);
                                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, lu4VarC2);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(u64.M0);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(m7a.a0, ra3Var2, hh1VarA);
                                t58.e(m7a.Z, ra3Var2, qk5VarL);
                                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                                t58.d(ra3Var2);
                                t58.e(m7a.Y, ra3Var2, lu4VarD);
                                k81 k81Var2 = k81Var;
                                gp0 gp0Var3 = gp0Var;
                                gp0 gp0Var4 = gp0Var2;
                                boolean z3 = z;
                                pg1 pg1Var2 = pg1Var;
                                oy4 oy4Var2 = oy4Var;
                                if (iIntValue2 == 0) {
                                    ra3Var2.a0(-278516087);
                                    int iIntValue4 = ((Number) oy4Var2.getValue()).intValue();
                                    boolean zBooleanValue = ((Boolean) qz6Var.getValue()).booleanValue();
                                    fp0 fp0Var = gp0.Companion;
                                    w48.a(k81Var2, gp0Var3, gp0Var4, z3, pg1Var2, iIntValue4, z2, zBooleanValue, ra3Var2, 12582982);
                                    ra3Var2 = ra3Var2;
                                    ra3Var2.p(false);
                                } else if (iIntValue2 == 1) {
                                    ra3Var2.a0(-278506903);
                                    int iIntValue5 = ((Number) oy4Var2.getValue()).intValue();
                                    fp0 fp0Var2 = gp0.Companion;
                                    w48.g(k81Var2, gp0Var3, gp0Var4, z3, pg1Var2, iIntValue5, ra3Var2, 70);
                                    ra3Var2.p(false);
                                } else if (iIntValue2 != 2) {
                                    ra3Var2.a0(-43546713);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(-278502744);
                                    int iIntValue6 = ((Number) oy4Var2.getValue()).intValue();
                                    fp0 fp0Var3 = gp0.Companion;
                                    w48.i(k81Var2, gp0Var3, gp0Var4, z3, pg1Var2, iIntValue6, ra3Var2, 70);
                                    ra3Var2.p(false);
                                }
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1597488, 40);
                }
                break;
            default:
                String str = (String) obj10;
                b66 b66Var = (b66) obj9;
                nx4 nx4Var = (nx4) obj8;
                n93 n93Var = (n93) obj7;
                n93 n93Var2 = (n93) obj6;
                mo6 mo6Var = (mo6) obj5;
                ma7 ma7Var = (ma7) obj4;
                n93 n93Var3 = (n93) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.h(n93Var3) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    cn2.d0.g(str, n93Var3, this.V, this.W, b66Var, nx4Var, n93Var, n93Var2, mo6Var, ma7Var, null, null, ra3Var2, (iIntValue2 << 3) & 112, 100663296, 196608);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ j71(String str, boolean z, boolean z2, b66 b66Var, nx4 nx4Var, n93 n93Var, n93 n93Var2, mo6 mo6Var, ma7 ma7Var) {
        this.X = str;
        this.V = z;
        this.W = z2;
        this.Y = b66Var;
        this.Z = nx4Var;
        this.a0 = n93Var;
        this.b0 = n93Var2;
        this.c0 = mo6Var;
        this.d0 = ma7Var;
    }
}
