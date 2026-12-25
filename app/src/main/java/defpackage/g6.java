package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g6 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ g6(lu4 lu4Var, boolean z, x83 x83Var, k21 k21Var, pg1 pg1Var, int i) {
        this.U = 1;
        this.X = lu4Var;
        this.V = z;
        this.Y = x83Var;
        this.W = k21Var;
        this.Z = pg1Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x016b  */
    /* JADX WARN: Code duplicated, block: B:37:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0286  */
    /* JADX WARN: Code duplicated, block: B:45:0x02c8  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        boolean z;
        lo8 lo8Var;
        nv2 nv2Var;
        int iD;
        Object objO;
        boolean zH;
        Object objO2;
        boolean zH2;
        Object objO3;
        rv2 rv2Var;
        int i = this.U;
        e04 e04Var = u64.M0;
        lo8 lo8Var2 = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj6;
                String str = (String) obj5;
                String str2 = (String) obj4;
                String str3 = (String) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    jd0 jd0Var = new jd0(str, 136235L, "", null, qz8.l(new a75(str2, null, null), new a75(str3, null, null)), true);
                    Object objO4 = ra3Var.O();
                    if (objO4 == lo8Var2) {
                        objO4 = new gg1(2);
                        ra3Var.k0(objO4);
                    }
                    x83 x83Var = (x83) objO4;
                    Object objO5 = ra3Var.O();
                    if (objO5 == lo8Var2) {
                        objO5 = new g1(8);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var = (z83) objO5;
                    Object objO6 = ra3Var.O();
                    if (objO6 == lo8Var2) {
                        objO6 = new gg1(2);
                        ra3Var.k0(objO6);
                    }
                    x83 x83Var2 = (x83) objO6;
                    g77 g77Var = k21.h1;
                    d9a.a(this.V, 20.0f, 20.0f, k21Var, jd0Var, x83Var, z83Var, x83Var2, ra3Var, 14389680);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                d5a.a((lu4) obj5, this.V, (x83) obj4, (k21) obj6, (pg1) obj3, (ra3) obj, hv9.j(4103));
                break;
            case 2:
                w7 w7Var = (w7) obj6;
                pg1 pg1Var = (pg1) obj5;
                qz6 qz6Var = (qz6) obj4;
                oy4 oy4Var = (oy4) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, iu4.b);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    boolean z2 = ((n31) qz6Var.getValue()).b;
                    boolean zH3 = ra3Var2.h(w7Var);
                    Object objO7 = ra3Var2.O();
                    if (zH3 || objO7 == lo8Var2) {
                        objO7 = new k7(w7Var, 15);
                        ra3Var2.k0(objO7);
                    }
                    k21 k21Var2 = ((y31) oy4Var.getValue()).a;
                    g77 g77Var2 = k21.h1;
                    ms9.c(z2, (x83) objO7, k21Var2, pg1Var, ra3Var2, 512);
                    do4.d(((y31) oy4Var.getValue()).a.e == dv6.V, null, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, no8.b, ra3Var2, 200064, 18);
                    do4.d(((y31) oy4Var.getValue()).a.f == cv6.W && !this.V, null, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, no8.c, ra3Var2, 200064, 18);
                    ra3Var2.p(true);
                }
                break;
            case 3:
                zo2 zo2Var = (zo2) obj6;
                oy4 oy4Var2 = (oy4) obj5;
                pg1 pg1Var2 = (pg1) obj4;
                qz6 qz6Var2 = (qz6) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    ra3Var3.U();
                } else {
                    int i2 = ((ru2) oy4Var2.getValue()).b;
                    boolean zH4 = ra3Var3.h(zo2Var);
                    Object objO8 = ra3Var3.O();
                    if (zH4 || objO8 == lo8Var2) {
                        z = true;
                        objO8 = new no2(zo2Var, 1 == true ? 1 : 0);
                        ra3Var3.k0(objO8);
                    } else {
                        z = true;
                    }
                    k21 k21Var3 = (k21) qz6Var2.getValue();
                    boolean z3 = this.V;
                    oj9.a(z3, i2, (z83) objO8, R.drawable.ic_test_dot_8, R.drawable.ic_test_dot_8, uo2.c(k21Var3, pg1Var2, z, z3), uo2.c((k21) qz6Var2.getValue(), pg1Var2, false, z3), ((k21) qz6Var2.getValue()).F0, ((k21) qz6Var2.getValue()).G0, ((k21) qz6Var2.getValue()).H0, ((k21) qz6Var2.getValue()).I0, ((k21) qz6Var2.getValue()).U0, ((k21) qz6Var2.getValue()).V0, null, null, null, null, false, ra3Var3, 0, 0, 253952);
                }
                break;
            case 4:
                q05 q05Var = (q05) obj6;
                oy4 oy4Var3 = (oy4) obj5;
                av2 av2Var = (av2) obj4;
                qz6 qz6Var3 = (qz6) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ra3Var4.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    int i3 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var4, 48);
                    int iHashCode2 = Long.hashCode(ra3Var4.T);
                    qk5 qk5VarL2 = ra3Var4.l();
                    lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarE);
                    qk1.h.getClass();
                    ra3Var4.e0();
                    if (ra3Var4.S) {
                        ra3Var4.k(e04Var);
                    } else {
                        ra3Var4.n0();
                    }
                    t58.e(m7a.a0, ra3Var4, f96VarA);
                    t58.e(m7a.Z, ra3Var4, qk5VarL2);
                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var4);
                    t58.e(m7a.Y, ra3Var4, lu4VarD2);
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zH5 = ra3Var4.h(q05Var);
                    Object objO9 = ra3Var4.O();
                    if (!zH5) {
                        lo8Var = lo8Var2;
                        if (objO9 == lo8Var) {
                        }
                        kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO9, ra3Var4, 0);
                        nv2Var = (nv2) oy4Var3.getValue();
                        if (nv2Var != null || (rv2Var = nv2Var.b) == null) {
                            iD = R.string.notification_charging_title;
                        } else {
                            iD = sv2.d(rv2Var);
                        }
                        nc7.b(p6a.c(iD, ra3Var4), nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var4).q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, p58.g(ra3Var4).g, ra3Var4, 1572864, 24960, 110520);
                        objO = ra3Var4.O();
                        if (objO == lo8Var) {
                            Integer numValueOf = Integer.valueOf(R.drawable.ic_sun_scaled);
                            r67 r67Var = r67.V;
                            objO = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                            ra3Var4.k0(objO);
                        }
                        List list = (List) objO;
                        lu4 lu4VarE2 = nt6.e(nt6.n(ze9.l(iu4Var, 8.0f, 0.0f, 8.0f, 0.0f), 80.0f), 40.0f);
                        lo8 lo8Var3 = lo8Var;
                        ra4 ra4Var = new ra4(new ef1(p58.f(ra3Var4).b), new ef1(p58.f(ra3Var4).q), new ef1(p58.f(ra3Var4).a), new ef1(p58.f(ra3Var4).H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                        zH = ra3Var4.h(av2Var);
                        objO2 = ra3Var4.O();
                        if (zH || objO2 == lo8Var3) {
                            objO2 = new fu2(av2Var, 13);
                            ra3Var4.k0(objO2);
                        }
                        gt9.b(lu4VarE2, list, this.V ? 1 : 0, ra4Var, false, false, false, (z83) objO2, ra3Var4, 6, 112);
                        lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                        boolean zBooleanValue = ((Boolean) qz6Var3.getValue()).booleanValue();
                        zH2 = ra3Var4.h(av2Var);
                        objO3 = ra3Var4.O();
                        if (zH2 || objO3 == lo8Var3) {
                            objO3 = new eu2(av2Var, 7);
                            ra3Var4.k0(objO3);
                        }
                        is9.a(0, (x83) objO3, ra3Var4, lu4VarM, zBooleanValue);
                        ra3Var4.p(true);
                    } else {
                        lo8Var = lo8Var2;
                    }
                    objO9 = new u5(q05Var, 19);
                    ra3Var4.k0(objO9);
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO9, ra3Var4, 0);
                    nv2Var = (nv2) oy4Var3.getValue();
                    if (nv2Var != null) {
                        iD = R.string.notification_charging_title;
                    } else {
                        iD = R.string.notification_charging_title;
                    }
                    nc7.b(p6a.c(iD, ra3Var4), nt6.p(ze9.m(nt6.b(nt6.c(iu4Var, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var4).q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, p58.g(ra3Var4).g, ra3Var4, 1572864, 24960, 110520);
                    objO = ra3Var4.O();
                    if (objO == lo8Var) {
                        Integer numValueOf2 = Integer.valueOf(R.drawable.ic_sun_scaled);
                        r67 r67Var2 = r67.V;
                        objO = qz8.l(new p67(numValueOf2, null, null, r67Var2, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var2, null, null, null, 502));
                        ra3Var4.k0(objO);
                    }
                    List list2 = (List) objO;
                    lu4 lu4VarE3 = nt6.e(nt6.n(ze9.l(iu4Var, 8.0f, 0.0f, 8.0f, 0.0f), 80.0f), 40.0f);
                    lo8 lo8Var4 = lo8Var;
                    ra4 ra4Var2 = new ra4(new ef1(p58.f(ra3Var4).b), new ef1(p58.f(ra3Var4).q), new ef1(p58.f(ra3Var4).a), new ef1(p58.f(ra3Var4).H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                    zH = ra3Var4.h(av2Var);
                    objO2 = ra3Var4.O();
                    if (zH) {
                        objO2 = new fu2(av2Var, 13);
                        ra3Var4.k0(objO2);
                    } else {
                        objO2 = new fu2(av2Var, 13);
                        ra3Var4.k0(objO2);
                    }
                    gt9.b(lu4VarE3, list2, this.V ? 1 : 0, ra4Var2, false, false, false, (z83) objO2, ra3Var4, 6, 112);
                    lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                    boolean zBooleanValue2 = ((Boolean) qz6Var3.getValue()).booleanValue();
                    zH2 = ra3Var4.h(av2Var);
                    objO3 = ra3Var4.O();
                    if (zH2) {
                        objO3 = new eu2(av2Var, 7);
                        ra3Var4.k0(objO3);
                    } else {
                        objO3 = new eu2(av2Var, 7);
                        ra3Var4.k0(objO3);
                    }
                    is9.a(0, (x83) objO3, ra3Var4, lu4VarM2, zBooleanValue2);
                    ra3Var4.p(true);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                r4a.a((x83) obj6, (lu4) obj5, this.V, (mo6) obj4, (lq3) obj3, (ra3) obj, hv9.j(1572919));
                break;
            case 6:
                ((Integer) obj2).getClass();
                rc9.e((String) obj5, (z83) obj6, (hd7) obj4, (lu4) obj3, this.V, (ra3) obj, hv9.j(196657));
                break;
            case 7:
                ((Integer) obj2).getClass();
                n0a.a((lu4) obj6, this.V, (vd6) obj5, (x83) obj4, (z83) obj3, (ra3) obj, hv9.j(513));
                break;
            default:
                ((Integer) obj2).getClass();
                e1a.a((lu4) obj6, (rv2) obj5, this.V, (sq1) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ g6(lu4 lu4Var, boolean z, vd6 vd6Var, x83 x83Var, z83 z83Var, int i) {
        this.U = 7;
        this.W = lu4Var;
        this.V = z;
        this.X = vd6Var;
        this.Y = x83Var;
        this.Z = z83Var;
    }

    public /* synthetic */ g6(Object obj, Object obj2, boolean z, Object obj3, qz6 qz6Var, int i) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.V = z;
        this.Y = obj3;
        this.Z = qz6Var;
    }

    public /* synthetic */ g6(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.X = obj2;
        this.V = z;
        this.Y = obj3;
        this.Z = obj4;
    }

    public /* synthetic */ g6(String str, z83 z83Var, hd7 hd7Var, lu4 lu4Var, boolean z, int i) {
        this.U = 6;
        this.X = str;
        this.W = z83Var;
        this.Y = hd7Var;
        this.Z = lu4Var;
        this.V = z;
    }

    public /* synthetic */ g6(boolean z, Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.U = i;
        this.V = z;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.Z = obj4;
    }
}
