package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x07 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ rt5 W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ gi5 Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ x07(qz6 qz6Var, gi5 gi5Var, c17 c17Var, boolean z, rt5 rt5Var, qz6 qz6Var2, qz6 qz6Var3, q05 q05Var) {
        this.X = qz6Var;
        this.Z = gi5Var;
        this.b0 = c17Var;
        this.V = z;
        this.W = rt5Var;
        this.Y = qz6Var2;
        this.a0 = qz6Var3;
        this.c0 = q05Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        gi5 gi5Var = this.Z;
        qz6 qz6Var = this.X;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.c0;
        Object obj4 = this.a0;
        Object obj5 = this.b0;
        switch (i) {
            case 0:
                final a17 a17Var = (a17) obj4;
                c17 c17Var = (c17) obj5;
                q05 q05Var = (q05) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else if (a17Var != null) {
                    int iA = gi5Var.a();
                    ft2 ft2Var = l07.Y;
                    final l07 l07Var = (l07) ft2Var.get(xu9.c(iA, 0, qz8.i(ft2Var)));
                    xz2 xz2Var = nt6.c;
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    boolean z = ra3Var.S;
                    e04 e04Var = u64.M0;
                    if (z) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    lu4 lu4VarC = j33.e(ra3Var, lu4VarD, xj1Var4, 1.0f, true).c(xz2Var);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    float f = gn1.a;
                    ij1 ij1VarC = i29.c(-1091230928, new aw4(17, l07Var), ra3Var);
                    final boolean z2 = this.V;
                    final rt5 rt5Var = this.W;
                    final qz6 qz6Var2 = this.X;
                    final qz6 qz6Var3 = this.Y;
                    ij1 ij1VarC2 = i29.c(-2133472241, new n93() { // from class: s07
                        @Override // defpackage.n93
                        public final Object k(Object obj6, Object obj7) {
                            zz0 xz0Var;
                            ra3 ra3Var2 = (ra3) obj6;
                            int iIntValue2 = ((Integer) obj7).intValue();
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                ie3 ie3Var = (ie3) qz6Var2.getValue();
                                dp0 dp0Var = (dp0) qz6Var3.getValue();
                                l07 l07Var2 = l07Var;
                                int iOrdinal = l07Var2.ordinal();
                                if (iOrdinal == 0) {
                                    xz0Var = wz0.a;
                                } else if (iOrdinal == 1) {
                                    xz0Var = yz0.a;
                                } else {
                                    if (iOrdinal != 2) {
                                        ev2.m();
                                        return null;
                                    }
                                    xz0Var = new xz0(null, 7);
                                }
                                zz0 zz0Var = xz0Var;
                                p07 p07VarB = a17Var.b(l07Var2);
                                int i2 = dp0.c;
                                un0.a(ie3Var, dp0Var, z2, false, rt5Var, null, zz0Var, p07VarB, null, ra3Var2, 3080, 288);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var);
                    boolean zD = ra3Var.d(l07Var.ordinal()) | ra3Var.h(a17Var) | ra3Var.h(c17Var);
                    Object objO = ra3Var.O();
                    if (zD || objO == wk1.a) {
                        objO = new u45(10, l07Var, a17Var, c17Var);
                        ra3Var.k0(objO);
                    }
                    gf5.c(xz2Var, ij1VarC, ij1VarC2, (z83) objO, false, null, i29.c(-2007470197, new f31(gi5Var, 4), ra3Var), null, ra3Var, 12586374, 352);
                    cs9.a(t70.a, i29.c(557993512, new v21(14, a17Var, c17Var, q05Var), ra3Var), ra3Var, 54);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            case 1:
                ch5 ch5Var = (ch5) obj4;
                vd6 vd6Var = (vd6) obj5;
                qz6 qz6Var4 = (qz6) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else if (!((Boolean) qz6Var.getValue()).booleanValue()) {
                    ra3Var2.a0(-1320285980);
                    gs9.g(0, ra3Var2, vd6Var.c > vd6Var.d);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(-1320841903);
                    ie3 ie3Var = (ie3) this.Y.getValue();
                    dp0 dp0Var = (dp0) qz6Var4.getValue();
                    int iA2 = gi5Var.a();
                    zz0 xz0Var = iA2 != 1 ? iA2 != 2 ? wz0.a : new xz0(null, 7) : yz0.a;
                    int i2 = dp0.c;
                    un0.a(ie3Var, dp0Var, this.V, false, this.W, null, xz0Var, null, ch5Var, ra3Var2, 3080, 160);
                    ra3Var2.p(false);
                }
                break;
            default:
                c17 c17Var2 = (c17) obj5;
                qz6 qz6Var5 = (qz6) obj4;
                q05 q05Var2 = (q05) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    a17 a17Var2 = (a17) qz6Var.getValue();
                    i69.a(a17Var2 != null, 0, i29.c(235129337, new x07(a17Var2, this.Z, c17Var2, this.V, this.W, this.Y, qz6Var5, q05Var2), ra3Var3), ra3Var3, 384);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ x07(a17 a17Var, gi5 gi5Var, c17 c17Var, boolean z, rt5 rt5Var, qz6 qz6Var, qz6 qz6Var2, q05 q05Var) {
        this.a0 = a17Var;
        this.Z = gi5Var;
        this.b0 = c17Var;
        this.V = z;
        this.W = rt5Var;
        this.X = qz6Var;
        this.Y = qz6Var2;
        this.c0 = q05Var;
    }

    public /* synthetic */ x07(boolean z, rt5 rt5Var, ch5 ch5Var, vd6 vd6Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3, gi5 gi5Var) {
        this.V = z;
        this.W = rt5Var;
        this.a0 = ch5Var;
        this.b0 = vd6Var;
        this.X = qz6Var;
        this.Y = qz6Var2;
        this.c0 = qz6Var3;
        this.Z = gi5Var;
    }
}
