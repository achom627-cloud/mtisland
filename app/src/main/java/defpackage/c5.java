package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c5 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ q05 W;
    public final /* synthetic */ bx6 X;
    public final /* synthetic */ r43 Y;
    public final /* synthetic */ cu7 Z;

    public /* synthetic */ c5(oy4 oy4Var, cu7 cu7Var, q05 q05Var, bx6 bx6Var, r43 r43Var, int i) {
        this.U = i;
        this.V = oy4Var;
        this.Z = cu7Var;
        this.W = q05Var;
        this.X = bx6Var;
        this.Y = r43Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        mm7 mm7Var;
        boolean z;
        int i3 = this.U;
        e04 e04Var = u64.M0;
        is isVar = i18.a;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var2 = mm7.a;
        r43 r43Var = this.Y;
        bx6 bx6Var = this.X;
        q05 q05Var = this.W;
        cu7 cu7Var = this.Z;
        oy4 oy4Var = this.V;
        switch (i3) {
            case 0:
                r5 r5Var = (r5) cu7Var;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ra3Var.g(zBooleanValue) ? 32 : 16;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    long j = ef1.i;
                    ma7 ma7VarN = cn2.n(p58.f(ra3Var).q, p58.f(ra3Var).q, j, j, j, j, j, ra3Var, 2147469260);
                    xz2 xz2Var = nt6.c;
                    f96 f96VarA = e96.a(isVar, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, f96VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zF = ra3Var.f(oy4Var) | ra3Var.h(r5Var) | ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        i = 0;
                        objO = new e5(0, (Object) oy4Var, (Object) r5Var, (Object) q05Var);
                        ra3Var.k0(objO);
                    } else {
                        i = 0;
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var, i);
                    if (zBooleanValue) {
                        ra3Var.a0(-507390204);
                        boolean zF2 = ra3Var.f(bx6Var);
                        Object objO2 = ra3Var.O();
                        if (zF2 || objO2 == lo8Var) {
                            objO2 = new f5(r43Var, bx6Var, null, 0);
                            ra3Var.k0(objO2);
                        }
                        f79.c((n93) objO2, ra3Var, mm7Var2);
                        lu4 lu4VarD2 = a89.d(g96.b(ze9.k(iu4Var, 0.0f, 0.0f, 2), 1.0f), r43Var);
                        String str = ((l5) oy4Var.getValue()).b;
                        hd7 hd7VarA = hd7.a(p58.g(ra3Var).g, p58.f(ra3Var).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                        boolean zH = ra3Var.h(r5Var);
                        Object objO3 = ra3Var.O();
                        if (zH || objO3 == lo8Var) {
                            objO3 = new x(2, r5Var);
                            ra3Var.k0(objO3);
                        }
                        n9a.b(str, (z83) objO3, lu4VarD2, false, hd7VarA, lf8.a, null, null, null, null, true, 0, 0, null, ma7VarN, ra3Var, 12582912, 12582912, 4063064);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-506024158);
                        nc7.b(p6a.c(R.string.choose_application, ra3Var), nt6.p(ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2), p58.f(ra3Var).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).g, ra3Var, 1572864, 0, 131000);
                        lq3 lq3Var = new lq3(p58.f(ra3Var).H, p58.f(ra3Var).s, p58.f(ra3Var).F, p58.f(ra3Var).s);
                        s86 s86Var = t86.a;
                        lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                        int i4 = st6.a;
                        lu4 lu4VarE = ln8.e(nt6.i(lu4VarM, 40.0f), s86Var);
                        boolean zH2 = ra3Var.h(r5Var);
                        Object objO4 = ra3Var.O();
                        if (zH2 || objO4 == lo8Var) {
                            objO4 = new y4(r5Var, 1);
                            ra3Var.k0(objO4);
                        }
                        r4a.b((x83) objO4, lu4VarE, false, lq3Var, null, s86Var, i29.c(-1308039914, new z4(0), ra3Var), ra3Var, 1572864, 20);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var2;
            case 1:
                ya1 ya1Var = (ya1) cu7Var;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ra3Var2.g(zBooleanValue2) ? 32 : 16;
                }
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    long j2 = ef1.i;
                    ma7 ma7VarN2 = cn2.n(p58.f(ra3Var2).q, p58.f(ra3Var2).q, j2, j2, j2, j2, j2, ra3Var2, 2147469260);
                    xz2 xz2Var2 = nt6.c;
                    f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var2, 48);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD3 = x29.d(ra3Var2, xz2Var2);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, f96VarA2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD3);
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarF2 = j33.f(ze9.m(iu4Var2, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zF3 = ra3Var2.f(oy4Var) | ra3Var2.h(ya1Var) | ra3Var2.h(q05Var);
                    Object objO5 = ra3Var2.O();
                    if (zF3 || objO5 == lo8Var) {
                        objO5 = new e5(10, (Object) oy4Var, (Object) ya1Var, (Object) q05Var);
                        ra3Var2.k0(objO5);
                    }
                    kk8.a(lu4VarF2, R.drawable.ic_arrow_back, (x83) objO5, ra3Var2, 0);
                    if (zBooleanValue2) {
                        ra3Var2.a0(-897758391);
                        boolean zF4 = ra3Var2.f(bx6Var);
                        Object objO6 = ra3Var2.O();
                        if (zF4 || objO6 == lo8Var) {
                            objO6 = new f5(r43Var, bx6Var, null, 1);
                            ra3Var2.k0(objO6);
                        }
                        f79.c((n93) objO6, ra3Var2, mm7Var2);
                        lu4 lu4VarD4 = a89.d(g96.b(ze9.k(iu4Var2, 0.0f, 0.0f, 2), 1.0f), r43Var);
                        String str2 = ((xa1) oy4Var.getValue()).b;
                        hd7 hd7VarA2 = hd7.a(p58.g(ra3Var2).g, p58.f(ra3Var2).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                        boolean zH3 = ra3Var2.h(ya1Var);
                        Object objO7 = ra3Var2.O();
                        if (zH3 || objO7 == lo8Var) {
                            objO7 = new x(25, ya1Var);
                            ra3Var2.k0(objO7);
                        }
                        n9a.b(str2, (z83) objO7, lu4VarD4, false, hd7VarA2, gp8.a, null, null, null, null, true, 0, 0, null, ma7VarN2, ra3Var2, 12582912, 12582912, 4063064);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-896376504);
                        nc7.b(p6a.c(R.string.choose_application, ra3Var2), nt6.p(ze9.m(nt6.p(g96.b(iu4Var2, 1.0f), 3), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2), p58.f(ra3Var2).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).g, ra3Var2, 1572864, 0, 131000);
                        lq3 lq3Var2 = new lq3(p58.f(ra3Var2).H, p58.f(ra3Var2).s, p58.f(ra3Var2).F, p58.f(ra3Var2).s);
                        s86 s86Var2 = t86.a;
                        lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                        int i5 = st6.a;
                        lu4 lu4VarE2 = ln8.e(nt6.i(lu4VarM2, 40.0f), s86Var2);
                        boolean zH4 = ra3Var2.h(ya1Var);
                        Object objO8 = ra3Var2.O();
                        if (zH4 || objO8 == lo8Var) {
                            objO8 = new wa1(ya1Var, 1);
                            ra3Var2.k0(objO8);
                        }
                        r4a.b((x83) objO8, lu4VarE2, false, lq3Var2, null, s86Var2, i29.c(1532482261, new z4(22), ra3Var2), ra3Var2, 1572864, 20);
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var2;
            case 2:
                cb1 cb1Var = (cb1) cu7Var;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= ra3Var3.g(zBooleanValue3) ? 32 : 16;
                }
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    long j3 = ef1.i;
                    ma7 ma7VarN3 = cn2.n(p58.f(ra3Var3).q, p58.f(ra3Var3).q, j3, j3, j3, j3, j3, ra3Var3, 2147469260);
                    xz2 xz2Var3 = nt6.c;
                    f96 f96VarA3 = e96.a(isVar, ro3.f0, ra3Var3, 48);
                    int iHashCode3 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL3 = ra3Var3.l();
                    lu4 lu4VarD5 = x29.d(ra3Var3, xz2Var3);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, f96VarA3);
                    t58.e(m7a.Z, ra3Var3, qk5VarL3);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD5);
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarF3 = j33.f(ze9.m(iu4Var3, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zF5 = ra3Var3.f(oy4Var) | ra3Var3.h(cb1Var) | ra3Var3.h(q05Var);
                    Object objO9 = ra3Var3.O();
                    if (zF5 || objO9 == lo8Var) {
                        objO9 = new e5(11, (Object) oy4Var, (Object) cb1Var, (Object) q05Var);
                        ra3Var3.k0(objO9);
                    }
                    kk8.a(lu4VarF3, R.drawable.ic_arrow_back, (x83) objO9, ra3Var3, 0);
                    if (zBooleanValue3) {
                        ra3Var3.a0(1458211336);
                        boolean zF6 = ra3Var3.f(bx6Var);
                        Object objO10 = ra3Var3.O();
                        if (zF6 || objO10 == lo8Var) {
                            i2 = 2;
                            objO10 = new f5(r43Var, bx6Var, null, 2);
                            ra3Var3.k0(objO10);
                        } else {
                            i2 = 2;
                        }
                        f79.c((n93) objO10, ra3Var3, mm7Var2);
                        lu4 lu4VarD6 = a89.d(g96.b(ze9.k(iu4Var3, 0.0f, 0.0f, i2), 1.0f), r43Var);
                        String str3 = ((ab1) oy4Var.getValue()).b;
                        hd7 hd7VarA3 = hd7.a(p58.g(ra3Var3).g, p58.f(ra3Var3).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                        boolean zH5 = ra3Var3.h(cb1Var);
                        Object objO11 = ra3Var3.O();
                        if (zH5 || objO11 == lo8Var) {
                            objO11 = new x(26, cb1Var);
                            ra3Var3.k0(objO11);
                        }
                        n9a.b(str3, (z83) objO11, lu4VarD6, false, hd7VarA3, ip8.a, null, null, null, null, true, 0, 0, null, ma7VarN3, ra3Var3, 12582912, 12582912, 4063064);
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(1459593223);
                        nc7.b(p6a.c(R.string.choose_application, ra3Var3), nt6.p(ze9.m(nt6.p(g96.b(iu4Var3, 1.0f), 3), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2), p58.f(ra3Var3).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var3).g, ra3Var3, 1572864, 0, 131000);
                        lq3 lq3Var3 = new lq3(p58.f(ra3Var3).H, p58.f(ra3Var3).s, p58.f(ra3Var3).F, p58.f(ra3Var3).s);
                        s86 s86Var3 = t86.a;
                        lu4 lu4VarM3 = ze9.m(iu4Var3, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                        int i6 = st6.a;
                        lu4 lu4VarE3 = ln8.e(nt6.i(lu4VarM3, 40.0f), s86Var3);
                        boolean zH6 = ra3Var3.h(cb1Var);
                        Object objO12 = ra3Var3.O();
                        if (zH6 || objO12 == lo8Var) {
                            objO12 = new za1(cb1Var, 1);
                            ra3Var3.k0(objO12);
                        }
                        r4a.b((x83) objO12, lu4VarE3, false, lq3Var3, null, s86Var3, i29.c(-1358968782, new z4(24), ra3Var3), ra3Var3, 1572864, 20);
                        ra3Var3.p(false);
                    }
                    ra3Var3.p(true);
                } else {
                    ra3Var3.U();
                }
                return mm7Var2;
            default:
                wg6 wg6Var = (wg6) cu7Var;
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var4 = (ra3) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((lk) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ra3Var4.g(zBooleanValue4) ? 32 : 16;
                }
                int i7 = iIntValue4;
                if (!ra3Var4.R(i7 & 1, (i7 & 145) != 144)) {
                    ra3Var4.U();
                    return mm7Var2;
                }
                long j4 = ef1.i;
                ma7 ma7VarN4 = cn2.n(p58.f(ra3Var4).q, p58.f(ra3Var4).q, j4, j4, j4, j4, j4, ra3Var4, 2147469260);
                xz2 xz2Var4 = nt6.c;
                f96 f96VarA4 = e96.a(isVar, ro3.f0, ra3Var4, 48);
                int iHashCode4 = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL4 = ra3Var4.l();
                lu4 lu4VarD7 = x29.d(ra3Var4, xz2Var4);
                qk1.h.getClass();
                ra3Var4.e0();
                if (ra3Var4.S) {
                    ra3Var4.k(e04Var);
                } else {
                    ra3Var4.n0();
                }
                t58.e(m7a.a0, ra3Var4, f96VarA4);
                t58.e(m7a.Z, ra3Var4, qk5VarL4);
                t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode4));
                t58.d(ra3Var4);
                t58.e(m7a.Y, ra3Var4, lu4VarD7);
                iu4 iu4Var4 = iu4.b;
                lu4 lu4VarF4 = j33.f(ze9.m(iu4Var4, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                boolean zF7 = ra3Var4.f(oy4Var) | ra3Var4.h(wg6Var) | ra3Var4.h(q05Var);
                Object objO13 = ra3Var4.O();
                if (zF7 || objO13 == lo8Var) {
                    objO13 = new sm5(3, oy4Var, wg6Var, q05Var);
                    ra3Var4.k0(objO13);
                }
                kk8.a(lu4VarF4, R.drawable.ic_arrow_back, (x83) objO13, ra3Var4, 0);
                if (zBooleanValue4) {
                    ra3Var4.a0(1551300581);
                    boolean zF8 = ra3Var4.f(bx6Var);
                    Object objO14 = ra3Var4.O();
                    if (zF8 || objO14 == lo8Var) {
                        objO14 = new f5(r43Var, bx6Var, null, 3);
                        ra3Var4.k0(objO14);
                    }
                    mm7Var = mm7Var2;
                    f79.c((n93) objO14, ra3Var4, mm7Var);
                    lu4 lu4VarD8 = a89.d(g96.b(ze9.k(iu4Var4, 0.0f, 0.0f, 2), 1.0f), r43Var);
                    String str4 = ((vg6) oy4Var.getValue()).b;
                    hd7 hd7VarA4 = hd7.a(p58.g(ra3Var4).g, p58.f(ra3Var4).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                    boolean zH7 = ra3Var4.h(wg6Var);
                    Object objO15 = ra3Var4.O();
                    if (zH7 || objO15 == lo8Var) {
                        objO15 = new wv5(17, wg6Var);
                        ra3Var4.k0(objO15);
                    }
                    n9a.b(str4, (z83) objO15, lu4VarD8, false, hd7VarA4, j49.a, null, null, null, null, true, 0, 0, null, ma7VarN4, ra3Var4, 12582912, 12582912, 4063064);
                    ra3Var4.p(false);
                    z = true;
                } else {
                    mm7Var = mm7Var2;
                    ra3Var4.a0(1552675090);
                    nc7.b(p6a.c(R.string.add_card_set_up_apps, ra3Var4), nt6.p(ze9.m(nt6.p(g96.b(iu4Var4, 1.0f), 3), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2), p58.f(ra3Var4).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var4).g, ra3Var4, 1572864, 0, 131000);
                    String strC = p6a.c(R.string.accessibility_search, ra3Var4);
                    lq3 lq3Var4 = new lq3(p58.f(ra3Var4).H, p58.f(ra3Var4).s, p58.f(ra3Var4).F, p58.f(ra3Var4).s);
                    s86 s86Var4 = t86.a;
                    lu4 lu4VarM4 = ze9.m(iu4Var4, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                    int i8 = st6.a;
                    lu4 lu4VarE4 = ln8.e(nt6.i(lu4VarM4, 40.0f), s86Var4);
                    boolean zF9 = ra3Var4.f(strC);
                    Object objO16 = ra3Var4.O();
                    if (zF9 || objO16 == lo8Var) {
                        objO16 = new bq5(strC, 1);
                        ra3Var4.k0(objO16);
                    }
                    lu4 lu4VarB = pk6.b(lu4VarE4, false, (z83) objO16);
                    boolean zH8 = ra3Var4.h(wg6Var);
                    Object objO17 = ra3Var4.O();
                    if (zH8 || objO17 == lo8Var) {
                        objO17 = new tg6(wg6Var, 1);
                        ra3Var4.k0(objO17);
                    }
                    r4a.b((x83) objO17, lu4VarB, false, lq3Var4, null, s86Var4, i29.c(-486145323, new fb6(20, (byte) 0), ra3Var4), ra3Var4, 1572864, 20);
                    ra3Var4.p(false);
                    z = true;
                }
                ra3Var4.p(z);
                return mm7Var;
        }
    }
}
