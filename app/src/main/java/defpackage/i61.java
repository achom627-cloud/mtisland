package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i61 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ i61(long j, long j2, x83 x83Var, lu4 lu4Var, int i) {
        this.V = j;
        this.W = j2;
        this.X = x83Var;
        this.Y = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        e04 e04Var = u64.M0;
        mm7 mm7Var = mm7.a;
        final int i2 = 1;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                final p61 p61Var = (p61) obj4;
                oy4 oy4Var = (oy4) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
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
                    String strC = p6a.c(R.string.add_card_colors, ra3Var);
                    lu4 lu4VarR = nt6.r(ze9.m(iu4Var, 20.0f, 0.0f, 0.0f, 0.0f, 14));
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarR, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 24576, 114680);
                    boolean z = ((l61) oy4Var.getValue()).c;
                    h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
                    do4.e(z, nt6.q(iu4Var, 3), mn1.s, mn1.t, null, i29.c(1718123153, new g8(6, p61Var), ra3Var), ra3Var, 1573254, 16);
                    ra3Var.p(true);
                    lu4 lu4VarL = ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f);
                    float f = st6.c;
                    lu4 lu4VarF = nt6.f(lu4VarL, f, Float.NaN);
                    sq1 sq1Var = sq1.V;
                    lu4 lu4VarD2 = r48.d(ln8.e(lu4VarF, sq1Var.U), ((hn4) ra3Var.j(i07Var)).a.D, sq1Var.U);
                    boolean zH = ra3Var.h(p61Var);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zH || objO == lo8Var) {
                        objO = new z83() { // from class: e61
                            @Override // defpackage.z83
                            public final Object n(Object obj5) {
                                int i3 = i2;
                                mm7 mm7Var2 = mm7.a;
                                p61 p61Var2 = p61Var;
                                ((Integer) obj5).getClass();
                                switch (i3) {
                                    case 0:
                                        xq7.I(p61Var2, new n61(p61Var2, false, (rp1) null));
                                        break;
                                    default:
                                        xq7.I(p61Var2, new n61(p61Var2, true, (rp1) null));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO);
                    }
                    d86.a(lu4VarD2, R.string.add_color_palette_foreground_color, this.V, (z83) objO, ra3Var, 0);
                    lu4 lu4VarF2 = nt6.f(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 2.0f, 16.0f, 0.0f), f, Float.NaN);
                    sq1 sq1Var2 = sq1.X;
                    lu4 lu4VarD3 = r48.d(ln8.e(lu4VarF2, sq1Var2.U), ((hn4) ra3Var.j(i07Var)).a.D, sq1Var2.U);
                    boolean zH2 = ra3Var.h(p61Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        final int i3 = 0;
                        objO2 = new z83() { // from class: e61
                            @Override // defpackage.z83
                            public final Object n(Object obj5) {
                                int i4 = i3;
                                mm7 mm7Var2 = mm7.a;
                                p61 p61Var2 = p61Var;
                                ((Integer) obj5).getClass();
                                switch (i4) {
                                    case 0:
                                        xq7.I(p61Var2, new n61(p61Var2, false, (rp1) null));
                                        break;
                                    default:
                                        xq7.I(p61Var2, new n61(p61Var2, true, (rp1) null));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO2);
                    }
                    d86.a(lu4VarD3, R.string.add_color_palette_background_color, this.W, (z83) objO2, ra3Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                d19.a(this.V, this.W, (x83) obj4, (lu4) obj3, (ra3) obj, hv9.j(7));
                break;
            default:
                gp5 gp5Var = (gp5) obj4;
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    gp5 gp5Var2 = gp5.X;
                    long j = this.W;
                    if (gp5Var == gp5Var2) {
                        ra3Var2.a0(-1803545744);
                        iu4 iu4Var2 = iu4.b;
                        lu4 lu4VarE = nt6.e(iu4Var2, 16.0f);
                        sn4 sn4VarD = o70.d(ro3.Z, false);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarE);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, sn4VarD);
                        t58.e(m7a.Z, ra3Var2, qk5VarL2);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD4);
                        o70.a(r48.d(nt6.i(iu4Var2, ((ch2) qz6Var.getValue()).U), j, t86.a), ra3Var2, 0);
                        ra3Var2.p(true);
                        ra3Var2.p(false);
                    } else if (gp5Var != gp5.Y) {
                        ra3Var2.a0(-1802896418);
                        long j2 = this.V;
                        cba.a(j2, i29.c(1729108555, new ju1(j, j2, 1, (byte) 0), ra3Var2), i29.a, ra3Var2, 432);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(-1802954481);
                        ra3Var2.p(false);
                    }
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ i61(long j, p61 p61Var, long j2, oy4 oy4Var) {
        this.V = j;
        this.X = p61Var;
        this.W = j2;
        this.Y = oy4Var;
    }

    public /* synthetic */ i61(gp5 gp5Var, long j, long j2, qz6 qz6Var) {
        this.X = gp5Var;
        this.V = j;
        this.W = j2;
        this.Y = qz6Var;
    }
}
