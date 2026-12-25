package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f61 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long a0;

    public /* synthetic */ f61(k21 k21Var, bu1 bu1Var, long j, tm4 tm4Var, mr6 mr6Var, long j2) {
        this.X = k21Var;
        this.Y = bu1Var;
        this.Z = j;
        this.V = tm4Var;
        this.W = mr6Var;
        this.a0 = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        zg5 zg5VarB;
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        Object obj4 = this.V;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        switch (i) {
            case 0:
                qz6 qz6Var = (qz6) obj6;
                oy4 oy4Var = (oy4) obj4;
                qz6 qz6Var2 = (qz6) obj5;
                oy4 oy4Var2 = (oy4) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int iOrdinal = ((y31) qz6Var.getValue()).a.c.ordinal();
                    if (iOrdinal == 0) {
                        ra3Var.a0(463308700);
                        y31 y31Var = (y31) qz6Var.getValue();
                        boolean z = ((l61) oy4Var.getValue()).b;
                        pg1 pg1Var = (pg1) qz6Var2.getValue();
                        if1 if1Var = (if1) oy4Var2.getValue();
                        Object objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new gg1(2);
                            ra3Var.k0(objO);
                        }
                        x83 x83Var = (x83) objO;
                        Object objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = new z4(18);
                            ra3Var.k0(objO2);
                        }
                        n93 n93Var = (n93) objO2;
                        Object objO3 = ra3Var.O();
                        if (objO3 == lo8Var) {
                            objO3 = new gg1(2);
                            ra3Var.k0(objO3);
                        }
                        is9.b(true, y31Var, z, false, pg1Var, if1Var, x83Var, n93Var, (x83) objO3, ra3Var, (y31.c << 3) | 115084294);
                        ra3Var.p(false);
                    } else if (iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 4) {
                        ra3Var.a0(463325125);
                        k21 k21Var = ((y31) qz6Var.getValue()).a;
                        pg1 pg1Var2 = (pg1) qz6Var2.getValue();
                        boolean z2 = ((l61) oy4Var.getValue()).b;
                        if1 if1Var2 = (if1) oy4Var2.getValue();
                        g77 g77Var = k21.h1;
                        o4a.a(true, k21Var, pg1Var2, z2, if1Var2, 0.0f, null, ra3Var, 32838, 224);
                        ra3Var.p(false);
                    } else if (iOrdinal == 5) {
                        ra3Var.a0(463345374);
                        k21 k21Var2 = ((y31) qz6Var.getValue()).a;
                        boolean z3 = ((l61) oy4Var.getValue()).b;
                        g77 g77Var2 = k21.h1;
                        ti9.b(k21Var2, z3, ra3Var, 8);
                        ra3Var.p(false);
                    } else if (iOrdinal != 6) {
                        ra3Var.a0(463356870);
                        vu9.c(this.Z, this.a0, ra3Var, 0);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(463335591);
                        k21 k21Var3 = ((y31) qz6Var.getValue()).a;
                        pg1 pg1Var3 = (pg1) qz6Var2.getValue();
                        if1 if1Var3 = (if1) oy4Var2.getValue();
                        boolean z4 = ((l61) oy4Var.getValue()).b;
                        g77 g77Var3 = k21.h1;
                        u48.a(k21Var3, pg1Var3, if1Var3, z4, ra3Var, 520);
                        ra3Var.p(false);
                    }
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                oy4 oy4Var3 = (oy4) obj4;
                oy4 oy4Var4 = (oy4) obj3;
                qz6 qz6Var3 = (qz6) obj6;
                qz6 qz6Var4 = (qz6) obj5;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    if1 if1Var4 = (if1) oy4Var3.getValue();
                    b49.b((if1Var4.d == null || if1Var4.e == null) ? false : true, ((l61) oy4Var4.getValue()).b, i29.c(45174795, new f61(qz6Var3, oy4Var4, qz6Var4, oy4Var3, this.Z, this.a0), ra3Var2), ra3Var2, 384);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            default:
                k21 k21Var4 = (k21) obj6;
                mo6 mo6Var = (mo6) obj5;
                tm4 tm4Var = (tm4) obj4;
                mr6 mr6Var = (mr6) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    xz2 xz2Var = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD = x29.d(ra3Var3, xz2Var);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    boolean z5 = ra3Var3.S;
                    e04 e04Var = u64.M0;
                    if (z5) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var3, sn4VarD);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var3, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var3, numValueOf);
                    t58.d(ra3Var3);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var3, lu4VarD);
                    float f = st6.m;
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD2 = r48.d(ln8.e(nt6.i(iu4Var, f).c(qq3.a(k21Var4.d1, iu4Var, 0)), mo6Var), this.Z, ej9.a);
                    b30 b30Var = ro3.Z;
                    lu4 lu4VarA = t70.a.a(lu4VarD2, b30Var);
                    Object objO4 = ra3Var3.O();
                    if (objO4 == lo8Var) {
                        objO4 = new ta1(16);
                        ra3Var3.k0(objO4);
                    }
                    lu4 lu4VarA2 = pk6.a(lu4VarA, (z83) objO4);
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    int iHashCode2 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL2 = ra3Var3.l();
                    lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarA2);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var, ra3Var3, sn4VarD2);
                    t58.e(xj1Var2, ra3Var3, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var3, xj1Var3, ra3Var3);
                    t58.e(xj1Var4, ra3Var3, lu4VarD3);
                    boolean zF = ra3Var3.f(tm4Var.a);
                    Object objO5 = ra3Var3.O();
                    if (zF || objO5 == lo8Var) {
                        List list = xm4.a;
                        objO5 = xm4.a(tm4Var.a);
                        ra3Var3.k0(objO5);
                    }
                    wm4 wm4Var = (wm4) objO5;
                    if (wm4Var instanceof vm4) {
                        ra3Var3.a0(-1215714126);
                        vm4 vm4Var = (vm4) wm4Var;
                        zg5VarB = do8.d(mr6Var.t == 0 ? vm4Var.a : vm4Var.b, ra3Var3);
                        ra3Var3.p(false);
                    } else {
                        if (!(wm4Var instanceof um4)) {
                            throw j33.c(-1215716314, ra3Var3, false);
                        }
                        ra3Var3.a0(967728092);
                        zg5VarB = r89.b(mr6Var.t == 0 ? ((um4) wm4Var).a : ((um4) wm4Var).b, ra3Var3, 0);
                        ra3Var3.p(false);
                    }
                    uq3.b(zg5VarB, "", nt6.i(iu4Var, 24.0f), this.a0, ra3Var3, 440, 0);
                    ra3Var3.p(true);
                    ra3Var3.p(true);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ f61(oy4 oy4Var, oy4 oy4Var2, qz6 qz6Var, qz6 qz6Var2, long j, long j2) {
        this.V = oy4Var;
        this.W = oy4Var2;
        this.X = qz6Var;
        this.Y = qz6Var2;
        this.Z = j;
        this.a0 = j2;
    }

    public /* synthetic */ f61(qz6 qz6Var, oy4 oy4Var, qz6 qz6Var2, oy4 oy4Var2, long j, long j2) {
        this.X = qz6Var;
        this.V = oy4Var;
        this.Y = qz6Var2;
        this.W = oy4Var2;
        this.Z = j;
        this.a0 = j2;
    }
}
