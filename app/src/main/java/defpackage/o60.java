package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o60 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ o60(oy4 oy4Var, zo2 zo2Var, boolean z, pg1 pg1Var, qz6 qz6Var, qz6 qz6Var2, qz6 qz6Var3) {
        this.W = oy4Var;
        this.X = zo2Var;
        this.V = z;
        this.Y = pg1Var;
        this.Z = qz6Var;
        this.a0 = qz6Var2;
        this.b0 = qz6Var3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        switch (i) {
            case 0:
                sq6 sq6Var = (sq6) obj7;
                String str = (String) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                x83 x83Var = (x83) obj3;
                gr1 gr1Var = (gr1) obj2;
                zk6 zk6Var = (zk6) obj;
                if (this.V) {
                    s1 s1Var = new s1(8, x83Var);
                    o34[] o34VarArr = xk6.a;
                    zk6Var.b(mk6.v, new l1(str, s1Var));
                    tq6 tq6VarC = sq6Var.c();
                    tq6 tq6Var = tq6.W;
                    if (tq6VarC == tq6Var) {
                        zk6Var.b(mk6.t, new l1(str2, new e5(4, sq6Var, gr1Var, sq6Var)));
                    } else if (sq6Var.e.g().c(tq6Var)) {
                        zk6Var.b(mk6.u, new l1(str3, new p3(16, sq6Var, gr1Var)));
                    }
                }
                break;
            default:
                final oy4 oy4Var = (oy4) obj7;
                final zo2 zo2Var = (zo2) obj6;
                final pg1 pg1Var = (pg1) obj5;
                final qz6 qz6Var = (qz6) obj4;
                final qz6 qz6Var2 = (qz6) obj3;
                final qz6 qz6Var3 = (qz6) obj2;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                final boolean z = this.V;
                j94.g(j94Var, null, new ij1(-815759956, true, new o93() { // from class: po2
                    @Override // defpackage.o93
                    public final Object h(Object obj8, Object obj9, Object obj10) {
                        ra3 ra3Var = (ra3) obj9;
                        int iIntValue = ((Integer) obj10).intValue();
                        ((q74) obj8).getClass();
                        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                            oy4 oy4Var2 = oy4Var;
                            Integer numValueOf = Integer.valueOf((((ru2) oy4Var2.getValue()).b * 10) + ((ru2) oy4Var2.getValue()).c);
                            lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                            g1 g1Var = new g1(27);
                            final zo2 zo2Var2 = zo2Var;
                            final boolean z2 = z;
                            final pg1 pg1Var2 = pg1Var;
                            final qz6 qz6Var4 = qz6Var;
                            final qz6 qz6Var5 = qz6Var2;
                            final qz6 qz6Var6 = qz6Var3;
                            ln4.b(numValueOf, lu4VarP, g1Var, null, null, null, i29.c(19111926, new p93() { // from class: qo2
                                @Override // defpackage.p93
                                public final Object s(Object obj11, Object obj12, Object obj13, Object obj14) {
                                    ra3 ra3Var2;
                                    boolean z3;
                                    long j;
                                    boolean z4;
                                    int iIntValue2 = ((Integer) obj12).intValue();
                                    ra3 ra3Var3 = (ra3) obj13;
                                    int iIntValue3 = ((Integer) obj14).intValue();
                                    ((lk) obj11).getClass();
                                    if ((iIntValue3 & 48) == 0) {
                                        iIntValue3 |= ra3Var3.d(iIntValue2) ? 32 : 16;
                                    }
                                    final int i2 = 1;
                                    final int i3 = 0;
                                    if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                        final int i4 = 3;
                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
                                        int iHashCode = Long.hashCode(ra3Var3.T);
                                        qk5 qk5VarL = ra3Var3.l();
                                        lu4 lu4VarD = x29.d(ra3Var3, lu4VarP2);
                                        qk1.h.getClass();
                                        ra3Var3.e0();
                                        if (ra3Var3.S) {
                                            ra3Var3.k(u64.M0);
                                        } else {
                                            ra3Var3.n0();
                                        }
                                        t58.e(m7a.a0, ra3Var3, hh1VarA);
                                        t58.e(m7a.Z, ra3Var3, qk5VarL);
                                        t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                        t58.d(ra3Var3);
                                        t58.e(m7a.Y, ra3Var3, lu4VarD);
                                        final boolean z5 = iIntValue2 / 10 == 0;
                                        int i5 = iIntValue2 % 10;
                                        final zo2 zo2Var3 = zo2Var2;
                                        lo8 lo8Var = wk1.a;
                                        if (i5 != 0) {
                                            final int i6 = 2;
                                            qz6 qz6Var7 = qz6Var6;
                                            if (i5 != 1) {
                                                ra3Var3.a0(87214678);
                                                boolean z6 = z2;
                                                if (z5 && z6) {
                                                    j = ((k21) qz6Var7.getValue()).z0;
                                                } else if (z5) {
                                                    j = ((k21) qz6Var7.getValue()).x0;
                                                } else {
                                                    j = z6 ? ((k21) qz6Var7.getValue()).D0 : ((k21) qz6Var7.getValue()).B0;
                                                }
                                                if (z5 && z6) {
                                                    z4 = ((k21) qz6Var7.getValue()).A0;
                                                } else if (z5) {
                                                    z4 = ((k21) qz6Var7.getValue()).y0;
                                                } else {
                                                    z4 = z6 ? ((k21) qz6Var7.getValue()).E0 : ((k21) qz6Var7.getValue()).C0;
                                                }
                                                boolean zH = ra3Var3.h(zo2Var3) | ra3Var3.g(z5);
                                                Object objO = ra3Var3.O();
                                                if (zH || objO == lo8Var) {
                                                    objO = new lo2(zo2Var3, z5);
                                                    ra3Var3.k0(objO);
                                                }
                                                n93 n93Var = (n93) objO;
                                                boolean zH2 = ra3Var3.h(zo2Var3);
                                                Object objO2 = ra3Var3.O();
                                                if (zH2 || objO2 == lo8Var) {
                                                    objO2 = new mo2(zo2Var3, 2);
                                                    ra3Var3.k0(objO2);
                                                }
                                                x83 x83Var2 = (x83) objO2;
                                                boolean zH3 = ra3Var3.h(zo2Var3);
                                                Object objO3 = ra3Var3.O();
                                                if (zH3 || objO3 == lo8Var) {
                                                    objO3 = new no2(zo2Var3, 4);
                                                    ra3Var3.k0(objO3);
                                                }
                                                z3 = true;
                                                f1a.a(true, z6, pg1Var2, j, z4, 1L, n93Var, x83Var2, (z83) objO3, false, ra3Var3, 1572870, 1024);
                                                ra3Var3.p(false);
                                                ra3Var2 = ra3Var3;
                                            } else {
                                                ra3Var3.a0(-1592400407);
                                                gr3 gr3Var = z5 ? ((k21) qz6Var7.getValue()).H0 : ((k21) qz6Var7.getValue()).I0;
                                                er3 er3Var = z5 ? ((k21) qz6Var7.getValue()).F0 : ((k21) qz6Var7.getValue()).G0;
                                                boolean zH4 = ra3Var3.h(zo2Var3) | ra3Var3.g(z5);
                                                Object objO4 = ra3Var3.O();
                                                if (zH4 || objO4 == lo8Var) {
                                                    objO4 = new z83() { // from class: ro2
                                                        @Override // defpackage.z83
                                                        public final Object n(Object obj15) {
                                                            Object value;
                                                            k21 k21VarA;
                                                            Object value2;
                                                            k21 k21VarA2;
                                                            Object value3;
                                                            k21 k21VarA3;
                                                            int i7 = i2;
                                                            mm7 mm7Var2 = mm7.a;
                                                            boolean z7 = z5;
                                                            zo2 zo2Var4 = zo2Var3;
                                                            switch (i7) {
                                                                case 0:
                                                                    xo1 xo1Var = (xo1) obj15;
                                                                    xo1Var.getClass();
                                                                    tz6 tz6Var = z7 ? zo2Var4.l : zo2Var4.n;
                                                                    tz6Var.getClass();
                                                                    tz6Var.l(null, xo1Var);
                                                                    break;
                                                                case 1:
                                                                    gr3 gr3Var2 = (gr3) obj15;
                                                                    gr3Var2.getClass();
                                                                    tz6 tz6Var2 = zo2Var4.j;
                                                                    do {
                                                                        value = tz6Var2.getValue();
                                                                        k21 k21Var = (k21) value;
                                                                        if (z7) {
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, gr3Var2, null, 0L, 0L, null, null, null, null, null, -1, -1, -2097153, 32767);
                                                                        } else {
                                                                            gr3 gr3Var3 = gr3Var2;
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, gr3Var3, 0L, 0L, null, null, null, null, null, -1, -1, -4194305, 32767);
                                                                            gr3Var2 = gr3Var3;
                                                                        }
                                                                    } while (!tz6Var2.j(value, k21VarA));
                                                                    break;
                                                                case 2:
                                                                    er3 er3Var2 = (er3) obj15;
                                                                    er3Var2.getClass();
                                                                    tz6 tz6Var3 = zo2Var4.j;
                                                                    do {
                                                                        value2 = tz6Var3.getValue();
                                                                        k21 k21Var2 = (k21) value2;
                                                                        if (z7) {
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, er3Var2, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -524289, 32767);
                                                                        } else {
                                                                            er3 er3Var3 = er3Var2;
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, er3Var3, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -1048577, 32767);
                                                                            er3Var2 = er3Var3;
                                                                        }
                                                                    } while (!tz6Var3.j(value2, k21VarA2));
                                                                    break;
                                                                default:
                                                                    pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj15).intValue());
                                                                    pq3Var.getClass();
                                                                    tz6 tz6Var4 = zo2Var4.j;
                                                                    do {
                                                                        value3 = tz6Var4.getValue();
                                                                        k21 k21Var3 = (k21) value3;
                                                                        if (z7) {
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, pq3Var, null, null, -1, -1, -1, 32763);
                                                                        } else {
                                                                            pq3 pq3Var2 = pq3Var;
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, pq3Var2, null, -1, -1, -1, 32759);
                                                                            pq3Var = pq3Var2;
                                                                        }
                                                                    } while (!tz6Var4.j(value3, k21VarA3));
                                                                    break;
                                                            }
                                                            return mm7Var2;
                                                        }
                                                    };
                                                    ra3Var3.k0(objO4);
                                                }
                                                z83 z83Var = (z83) objO4;
                                                boolean zH5 = ra3Var3.h(zo2Var3) | ra3Var3.g(z5);
                                                Object objO5 = ra3Var3.O();
                                                if (zH5 || objO5 == lo8Var) {
                                                    objO5 = new z83() { // from class: ro2
                                                        @Override // defpackage.z83
                                                        public final Object n(Object obj15) {
                                                            Object value;
                                                            k21 k21VarA;
                                                            Object value2;
                                                            k21 k21VarA2;
                                                            Object value3;
                                                            k21 k21VarA3;
                                                            int i7 = i6;
                                                            mm7 mm7Var2 = mm7.a;
                                                            boolean z7 = z5;
                                                            zo2 zo2Var4 = zo2Var3;
                                                            switch (i7) {
                                                                case 0:
                                                                    xo1 xo1Var = (xo1) obj15;
                                                                    xo1Var.getClass();
                                                                    tz6 tz6Var = z7 ? zo2Var4.l : zo2Var4.n;
                                                                    tz6Var.getClass();
                                                                    tz6Var.l(null, xo1Var);
                                                                    break;
                                                                case 1:
                                                                    gr3 gr3Var2 = (gr3) obj15;
                                                                    gr3Var2.getClass();
                                                                    tz6 tz6Var2 = zo2Var4.j;
                                                                    do {
                                                                        value = tz6Var2.getValue();
                                                                        k21 k21Var = (k21) value;
                                                                        if (z7) {
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, gr3Var2, null, 0L, 0L, null, null, null, null, null, -1, -1, -2097153, 32767);
                                                                        } else {
                                                                            gr3 gr3Var3 = gr3Var2;
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, gr3Var3, 0L, 0L, null, null, null, null, null, -1, -1, -4194305, 32767);
                                                                            gr3Var2 = gr3Var3;
                                                                        }
                                                                    } while (!tz6Var2.j(value, k21VarA));
                                                                    break;
                                                                case 2:
                                                                    er3 er3Var2 = (er3) obj15;
                                                                    er3Var2.getClass();
                                                                    tz6 tz6Var3 = zo2Var4.j;
                                                                    do {
                                                                        value2 = tz6Var3.getValue();
                                                                        k21 k21Var2 = (k21) value2;
                                                                        if (z7) {
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, er3Var2, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -524289, 32767);
                                                                        } else {
                                                                            er3 er3Var3 = er3Var2;
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, er3Var3, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -1048577, 32767);
                                                                            er3Var2 = er3Var3;
                                                                        }
                                                                    } while (!tz6Var3.j(value2, k21VarA2));
                                                                    break;
                                                                default:
                                                                    pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj15).intValue());
                                                                    pq3Var.getClass();
                                                                    tz6 tz6Var4 = zo2Var4.j;
                                                                    do {
                                                                        value3 = tz6Var4.getValue();
                                                                        k21 k21Var3 = (k21) value3;
                                                                        if (z7) {
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, pq3Var, null, null, -1, -1, -1, 32763);
                                                                        } else {
                                                                            pq3 pq3Var2 = pq3Var;
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, pq3Var2, null, -1, -1, -1, 32759);
                                                                            pq3Var = pq3Var2;
                                                                        }
                                                                    } while (!tz6Var4.j(value3, k21VarA3));
                                                                    break;
                                                            }
                                                            return mm7Var2;
                                                        }
                                                    };
                                                    ra3Var3.k0(objO5);
                                                }
                                                z83 z83Var2 = (z83) objO5;
                                                ra3Var2 = ra3Var3;
                                                x4a.a(gr3Var, er3Var, null, z83Var, z83Var2, false, false, ra3Var2, 384, 200);
                                                Object objO6 = ra3Var2.O();
                                                if (objO6 == lo8Var) {
                                                    objO6 = ro3.g(false);
                                                    ra3Var2.k0(objO6);
                                                }
                                                eh6 eh6Var = (eh6) objO6;
                                                int iOrdinal = (z5 ? ((k21) qz6Var7.getValue()).U0 : ((k21) qz6Var7.getValue()).V0).ordinal();
                                                boolean zH6 = ra3Var2.h(zo2Var3) | ra3Var2.g(z5);
                                                Object objO7 = ra3Var2.O();
                                                if (zH6 || objO7 == lo8Var) {
                                                    objO7 = new z83() { // from class: ro2
                                                        @Override // defpackage.z83
                                                        public final Object n(Object obj15) {
                                                            Object value;
                                                            k21 k21VarA;
                                                            Object value2;
                                                            k21 k21VarA2;
                                                            Object value3;
                                                            k21 k21VarA3;
                                                            int i7 = i4;
                                                            mm7 mm7Var2 = mm7.a;
                                                            boolean z7 = z5;
                                                            zo2 zo2Var4 = zo2Var3;
                                                            switch (i7) {
                                                                case 0:
                                                                    xo1 xo1Var = (xo1) obj15;
                                                                    xo1Var.getClass();
                                                                    tz6 tz6Var = z7 ? zo2Var4.l : zo2Var4.n;
                                                                    tz6Var.getClass();
                                                                    tz6Var.l(null, xo1Var);
                                                                    break;
                                                                case 1:
                                                                    gr3 gr3Var2 = (gr3) obj15;
                                                                    gr3Var2.getClass();
                                                                    tz6 tz6Var2 = zo2Var4.j;
                                                                    do {
                                                                        value = tz6Var2.getValue();
                                                                        k21 k21Var = (k21) value;
                                                                        if (z7) {
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, gr3Var2, null, 0L, 0L, null, null, null, null, null, -1, -1, -2097153, 32767);
                                                                        } else {
                                                                            gr3 gr3Var3 = gr3Var2;
                                                                            k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, gr3Var3, 0L, 0L, null, null, null, null, null, -1, -1, -4194305, 32767);
                                                                            gr3Var2 = gr3Var3;
                                                                        }
                                                                    } while (!tz6Var2.j(value, k21VarA));
                                                                    break;
                                                                case 2:
                                                                    er3 er3Var2 = (er3) obj15;
                                                                    er3Var2.getClass();
                                                                    tz6 tz6Var3 = zo2Var4.j;
                                                                    do {
                                                                        value2 = tz6Var3.getValue();
                                                                        k21 k21Var2 = (k21) value2;
                                                                        if (z7) {
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, er3Var2, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -524289, 32767);
                                                                        } else {
                                                                            er3 er3Var3 = er3Var2;
                                                                            k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, er3Var3, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -1048577, 32767);
                                                                            er3Var2 = er3Var3;
                                                                        }
                                                                    } while (!tz6Var3.j(value2, k21VarA2));
                                                                    break;
                                                                default:
                                                                    pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj15).intValue());
                                                                    pq3Var.getClass();
                                                                    tz6 tz6Var4 = zo2Var4.j;
                                                                    do {
                                                                        value3 = tz6Var4.getValue();
                                                                        k21 k21Var3 = (k21) value3;
                                                                        if (z7) {
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, pq3Var, null, null, -1, -1, -1, 32763);
                                                                        } else {
                                                                            pq3 pq3Var2 = pq3Var;
                                                                            k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, pq3Var2, null, -1, -1, -1, 32759);
                                                                            pq3Var = pq3Var2;
                                                                        }
                                                                    } while (!tz6Var4.j(value3, k21VarA3));
                                                                    break;
                                                            }
                                                            return mm7Var2;
                                                        }
                                                    };
                                                    ra3Var2.k0(objO7);
                                                }
                                                g58.b(eh6Var, iOrdinal, (z83) objO7, ra3Var2, 8);
                                                ra3Var2.p(false);
                                            }
                                            ra3Var2.p(z3);
                                        } else {
                                            ra3Var2 = ra3Var3;
                                            ra3Var2.a0(87171528);
                                            xo1 xo1Var = z5 ? (xo1) qz6Var4.getValue() : (xo1) qz6Var5.getValue();
                                            boolean zH7 = ra3Var2.h(zo2Var3) | ra3Var2.g(z5);
                                            Object objO8 = ra3Var2.O();
                                            if (zH7 || objO8 == lo8Var) {
                                                objO8 = new z83() { // from class: ro2
                                                    @Override // defpackage.z83
                                                    public final Object n(Object obj15) {
                                                        Object value;
                                                        k21 k21VarA;
                                                        Object value2;
                                                        k21 k21VarA2;
                                                        Object value3;
                                                        k21 k21VarA3;
                                                        int i7 = i3;
                                                        mm7 mm7Var2 = mm7.a;
                                                        boolean z7 = z5;
                                                        zo2 zo2Var4 = zo2Var3;
                                                        switch (i7) {
                                                            case 0:
                                                                xo1 xo1Var2 = (xo1) obj15;
                                                                xo1Var2.getClass();
                                                                tz6 tz6Var = z7 ? zo2Var4.l : zo2Var4.n;
                                                                tz6Var.getClass();
                                                                tz6Var.l(null, xo1Var2);
                                                                break;
                                                            case 1:
                                                                gr3 gr3Var2 = (gr3) obj15;
                                                                gr3Var2.getClass();
                                                                tz6 tz6Var2 = zo2Var4.j;
                                                                do {
                                                                    value = tz6Var2.getValue();
                                                                    k21 k21Var = (k21) value;
                                                                    if (z7) {
                                                                        k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, gr3Var2, null, 0L, 0L, null, null, null, null, null, -1, -1, -2097153, 32767);
                                                                    } else {
                                                                        gr3 gr3Var3 = gr3Var2;
                                                                        k21VarA = k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, gr3Var3, 0L, 0L, null, null, null, null, null, -1, -1, -4194305, 32767);
                                                                        gr3Var2 = gr3Var3;
                                                                    }
                                                                } while (!tz6Var2.j(value, k21VarA));
                                                                break;
                                                            case 2:
                                                                er3 er3Var2 = (er3) obj15;
                                                                er3Var2.getClass();
                                                                tz6 tz6Var3 = zo2Var4.j;
                                                                do {
                                                                    value2 = tz6Var3.getValue();
                                                                    k21 k21Var2 = (k21) value2;
                                                                    if (z7) {
                                                                        k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, er3Var2, null, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -524289, 32767);
                                                                    } else {
                                                                        er3 er3Var3 = er3Var2;
                                                                        k21VarA2 = k21.a(k21Var2, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, er3Var3, null, null, 0L, 0L, null, null, null, null, null, -1, -1, -1048577, 32767);
                                                                        er3Var2 = er3Var3;
                                                                    }
                                                                } while (!tz6Var3.j(value2, k21VarA2));
                                                                break;
                                                            default:
                                                                pq3 pq3Var = (pq3) pq3.f0.get(((Integer) obj15).intValue());
                                                                pq3Var.getClass();
                                                                tz6 tz6Var4 = zo2Var4.j;
                                                                do {
                                                                    value3 = tz6Var4.getValue();
                                                                    k21 k21Var3 = (k21) value3;
                                                                    if (z7) {
                                                                        k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, pq3Var, null, null, -1, -1, -1, 32763);
                                                                    } else {
                                                                        pq3 pq3Var2 = pq3Var;
                                                                        k21VarA3 = k21.a(k21Var3, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, pq3Var2, null, -1, -1, -1, 32759);
                                                                        pq3Var = pq3Var2;
                                                                    }
                                                                } while (!tz6Var4.j(value3, k21VarA3));
                                                                break;
                                                        }
                                                        return mm7Var2;
                                                    }
                                                };
                                                ra3Var2.k0(objO8);
                                            }
                                            uo2.a(xo1Var, (z83) objO8, ra3Var2, 0);
                                            ra3Var2.p(false);
                                        }
                                        z3 = true;
                                        ra3Var2.p(z3);
                                    } else {
                                        ra3Var3.U();
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var), ra3Var, 1572912, 56);
                        } else {
                            ra3Var.U();
                        }
                        return mm7.a;
                    }
                }), 3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ o60(boolean z, sq6 sq6Var, String str, String str2, String str3, x83 x83Var, gr1 gr1Var) {
        this.V = z;
        this.W = sq6Var;
        this.X = str;
        this.Y = str2;
        this.Z = str3;
        this.a0 = x83Var;
        this.b0 = gr1Var;
    }
}
