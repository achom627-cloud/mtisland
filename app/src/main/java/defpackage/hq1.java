package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hq1 implements sn4 {
    public final /* synthetic */ hb4 a;
    public final /* synthetic */ rb7 b;
    public final /* synthetic */ dy7 c;
    public final /* synthetic */ gr1 d;
    public final /* synthetic */ z83 e;
    public final /* synthetic */ ac7 f;
    public final /* synthetic */ s95 g;
    public final /* synthetic */ dc2 h;
    public final /* synthetic */ g80 i;
    public final /* synthetic */ int j;

    public hq1(hb4 hb4Var, rb7 rb7Var, dy7 dy7Var, gr1 gr1Var, z83 z83Var, ac7 ac7Var, s95 s95Var, dc2 dc2Var, g80 g80Var, int i) {
        this.a = hb4Var;
        this.b = rb7Var;
        this.c = dy7Var;
        this.d = gr1Var;
        this.e = z83Var;
        this.f = ac7Var;
        this.g = s95Var;
        this.h = dc2Var;
        this.i = g80Var;
        this.j = i;
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        hb4 hb4Var = this.a;
        hb4Var.a.a(fz3Var.getLayoutDirection());
        kf1 kf1Var = hb4Var.a.j;
        if (kf1Var != null) {
            return i9a.b(kf1Var.i());
        }
        ev2.r("layoutIntrinsics must be called first");
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0254  */
    /* JADX WARN: Code duplicated, block: B:105:0x025e  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:96:0x0225  */
    /* JADX WARN: Code duplicated, block: B:99:0x0230  */
    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        sc7 sc7Var;
        d64 d64Var;
        sc7 sc7Var2;
        vv4 vv4Var;
        sc7 sc7Var3;
        hq1 hq1Var;
        int iB;
        c64 c64Var;
        rb7 rb7Var;
        nm nmVar;
        rc7 rc7Var;
        hb4 hb4Var = this.a;
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            tc7 tc7VarD = hb4Var.d();
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            sc7 sc7Var4 = tc7VarD != null ? tc7VarD.a : null;
            ia7 ia7Var = hb4Var.a;
            d64 layoutDirection = vn4Var.getLayoutDirection();
            int i = ia7Var.f;
            boolean z = ia7Var.e;
            int i2 = ia7Var.c;
            if (sc7Var4 != null) {
                vv4 vv4Var2 = sc7Var4.b;
                rc7 rc7Var2 = sc7Var4.a;
                nm nmVar2 = ia7Var.a;
                hd7 hd7Var = ia7Var.b;
                List list2 = ia7Var.i;
                dc2 dc2Var = ia7Var.g;
                m53 m53Var = ia7Var.h;
                sc7 sc7Var5 = sc7Var4;
                if (!vv4Var2.a.c()) {
                    nm nmVar3 = rc7Var2.a;
                    long j2 = rc7Var2.j;
                    if (oz3.d(nmVar3, nmVar2) && rc7Var2.b.c(hd7Var) && oz3.d(rc7Var2.c, list2) && rc7Var2.d == i2 && rc7Var2.e == z && rc7Var2.f == i && oz3.d(rc7Var2.g, dc2Var)) {
                        d64Var = layoutDirection;
                        if (rc7Var2.h == d64Var && oz3.d(rc7Var2.i, m53Var) && in1.j(j) == in1.j(j2) && ((!z && i != 2) || (in1.h(j) == in1.h(j2) && in1.g(j) == in1.g(j2)))) {
                            sc7Var = sc7Var5;
                            sc7Var2 = new sc7(new rc7(rc7Var2.a, ia7Var.b, rc7Var2.c, rc7Var2.d, rc7Var2.e, rc7Var2.f, rc7Var2.g, rc7Var2.h, rc7Var2.i, j), vv4Var2, jn1.d(j, (((long) i9a.b(vv4Var2.e)) & 4294967295L) | (((long) i9a.b(vv4Var2.d)) << 32)));
                        }
                    } else {
                        j = j;
                        sc7Var = sc7Var5;
                        d64Var = layoutDirection;
                    }
                    long j3 = sc7Var2.c;
                    Integer numValueOf = Integer.valueOf((int) (j3 >> 32));
                    Integer numValueOf2 = Integer.valueOf((int) (j3 & 4294967295L));
                    int iIntValue = numValueOf.intValue();
                    int iIntValue2 = numValueOf2.intValue();
                    vv4Var = sc7Var2.b;
                    vv4Var.a.c();
                    sc7Var3 = sc7Var;
                    if (oz3.d(sc7Var3, sc7Var2)) {
                        hq1Var = this;
                    } else {
                        if (tc7VarD != null) {
                            c64Var = tc7VarD.c;
                        } else {
                            c64Var = null;
                        }
                        hb4Var.i.setValue(new tc7(sc7Var2, c64Var));
                        hb4Var.p = false;
                        hq1Var = this;
                        rb7Var = hq1Var.b;
                        if (rb7Var.k() && rb7Var.j() && ((ab4) hq1Var.c).b() && ad7.c(((ad7) hb4Var.A.getValue()).a) && ad7.c(((ad7) hb4Var.B.getValue()).a) && hb4Var.b()) {
                            if (sc7Var3 != null || (rc7Var = sc7Var3.a) == null) {
                                nmVar = null;
                            } else {
                                nmVar = rc7Var.a;
                            }
                            if (!oz3.d(nmVar, sc7Var2.a.a)) {
                                t7a.e(hq1Var.d, null, null, new ou0(rb7Var, hq1Var.i, (rp1) null, 17), 3);
                            }
                        }
                        hq1Var.e.n(sc7Var2);
                        u59.i(hb4Var, hq1Var.f, hq1Var.g);
                    }
                    if (hq1Var.j == 1) {
                        iB = i9a.b(vv4Var.b(0));
                    } else {
                        iB = 0;
                    }
                    hb4Var.g.setValue(new ch2(hq1Var.h.A0(iB)));
                    return vn4Var.p0(iIntValue, iIntValue2, xl4.e(new ch5(s9.a, Integer.valueOf(Math.round(sc7Var2.d))), new ch5(s9.b, Integer.valueOf(Math.round(sc7Var2.e)))), new an3(14));
                }
                d64Var = layoutDirection;
                sc7Var = sc7Var5;
            } else {
                j = j;
                sc7Var = sc7Var4;
                d64Var = layoutDirection;
            }
            ia7Var.a(d64Var);
            int iJ = in1.j(j);
            int iH = ((z || i == 2) && in1.d(j)) ? in1.h(j) : Integer.MAX_VALUE;
            int i3 = (z || i != 2) ? i2 : 1;
            if (iJ != iH) {
                kf1 kf1Var = ia7Var.j;
                if (kf1Var == null) {
                    ev2.r("layoutIntrinsics must be called first");
                    return null;
                }
                iH = xu9.c(i9a.b(kf1Var.i()), iJ, iH);
            }
            kf1 kf1Var2 = ia7Var.j;
            if (kf1Var2 == null) {
                ev2.r("layoutIntrinsics must be called first");
                return null;
            }
            vv4 vv4Var3 = new vv4(kf1Var2, x39.e(0, iH, 0, in1.g(j)), i3, ia7Var.f);
            sc7Var2 = new sc7(new rc7(ia7Var.a, ia7Var.b, ia7Var.i, ia7Var.c, ia7Var.e, ia7Var.f, ia7Var.g, d64Var, ia7Var.h, j), vv4Var3, jn1.d(j, (((long) i9a.b(vv4Var3.d)) << 32) | (((long) i9a.b(vv4Var3.e)) & 4294967295L)));
            long j4 = sc7Var2.c;
            Integer numValueOf3 = Integer.valueOf((int) (j4 >> 32));
            Integer numValueOf4 = Integer.valueOf((int) (j4 & 4294967295L));
            int iIntValue3 = numValueOf3.intValue();
            int iIntValue4 = numValueOf4.intValue();
            vv4Var = sc7Var2.b;
            vv4Var.a.c();
            sc7Var3 = sc7Var;
            if (oz3.d(sc7Var3, sc7Var2)) {
                if (tc7VarD != null) {
                    c64Var = tc7VarD.c;
                } else {
                    c64Var = null;
                }
                hb4Var.i.setValue(new tc7(sc7Var2, c64Var));
                hb4Var.p = false;
                hq1Var = this;
                rb7Var = hq1Var.b;
                if (rb7Var.k()) {
                    if (sc7Var3 != null) {
                        nmVar = null;
                    } else {
                        nmVar = null;
                    }
                    if (!oz3.d(nmVar, sc7Var2.a.a)) {
                        t7a.e(hq1Var.d, null, null, new ou0(rb7Var, hq1Var.i, (rp1) null, 17), 3);
                    }
                }
                hq1Var.e.n(sc7Var2);
                u59.i(hb4Var, hq1Var.f, hq1Var.g);
            } else {
                hq1Var = this;
            }
            if (hq1Var.j == 1) {
                iB = i9a.b(vv4Var.b(0));
            } else {
                iB = 0;
            }
            hb4Var.g.setValue(new ch2(hq1Var.h.A0(iB)));
            return vn4Var.p0(iIntValue3, iIntValue4, xl4.e(new ch5(s9.a, Integer.valueOf(Math.round(sc7Var2.d))), new ch5(s9.b, Integer.valueOf(Math.round(sc7Var2.e)))), new an3(14));
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }
}
