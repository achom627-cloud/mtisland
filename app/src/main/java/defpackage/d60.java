package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d60 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;

    public /* synthetic */ d60(int i, int i2, ij1 ij1Var) {
        this.V = i;
        this.X = ij1Var;
        this.W = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        String strC;
        int i;
        Object objValueOf;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        int i3 = this.W;
        int i4 = this.V;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                x6a.b(i4, (ij1) obj3, (ra3) obj, hv9.j(i3 | 1));
                break;
            case 1:
                sh3 sh3Var = (sh3) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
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
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    lu4 lu4VarJ = ze9.j(nt6.p(nt6.f(iu4Var, et1.d, Float.NaN), 2), et1.c + 4.0f, 20.0f);
                    rh3 rh3Var = sh3Var.d;
                    if (rh3Var == rh3.Z) {
                        ra3Var.a0(75142127);
                        strC = p6a.c(i4, ra3Var) + " (209)";
                    } else {
                        ra3Var.a0(75144492);
                        strC = p6a.c(i4, ra3Var);
                    }
                    ra3Var.p(false);
                    hd7 hd7VarA = et1.a(ra3Var);
                    i07 i07Var = jn4.a;
                    nc7.b(strC, lu4VarJ, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 2, false, 2, 0, hd7VarA, ra3Var, 0, 24960, 109560);
                    rh3 rh3Var2 = rh3.U;
                    lo8 lo8Var = wk1.a;
                    if (rh3Var == rh3Var2 || rh3Var == rh3.V || rh3Var == rh3.W || rh3Var == rh3.Y || rh3Var == rh3.e0 || rh3Var == rh3.g0) {
                        ra3Var.a0(-1964757744);
                        boolean zD = ra3Var.d(rh3Var.ordinal());
                        Object objO = ra3Var.O();
                        if (zD || objO == lo8Var) {
                            int iOrdinal = rh3Var.ordinal();
                            int iIntValue2 = R.raw.guide_events;
                            if (iOrdinal == 0) {
                                i = 2;
                            } else if (iOrdinal != 1) {
                                i = 2;
                                if (iOrdinal == 2) {
                                    iIntValue2 = ((Number) df1.W(qz8.l(Integer.valueOf(R.raw.swipes_taps), Integer.valueOf(R.raw.swipes_swipes)), rz5.U)).intValue();
                                } else if (iOrdinal == 4) {
                                    iIntValue2 = R.raw.guide_gestures;
                                } else if (iOrdinal == 10) {
                                    iIntValue2 = ((Number) df1.W(qz8.k(Integer.valueOf(R.raw.guide_notifications)), rz5.U)).intValue();
                                } else if (iOrdinal == 12) {
                                    iIntValue2 = R.raw.guide_capsule_notes;
                                }
                            } else {
                                i = 2;
                                iIntValue2 = R.raw.guide_dynamic_cards;
                            }
                            objValueOf = Integer.valueOf(iIntValue2);
                            ra3Var.k0(objValueOf);
                        } else {
                            objValueOf = objO;
                            i = 2;
                        }
                        qj7.a(((Number) objValueOf).intValue(), ra3Var, 0);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-1963581480);
                        ra3Var.p(false);
                        i = 2;
                    }
                    k74 k74Var = new k74(1.0f, false);
                    float f = et1.b;
                    lu4 lu4VarE = ln8.e(ze9.k(k74Var, f, 0.0f, i), sq1.Y.U);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new kc(i3, 8);
                        ra3Var.k0(objO2);
                    }
                    s8a.a(lu4VarE, null, null, null, null, null, false, null, (z83) objO2, ra3Var, 0, 510);
                    lu4 lu4VarD2 = r48.d(ln8.e(nt6.f(nt6.c(ze9.i(iu4Var, f), 1.0f), st6.E, Float.NaN), t86.a(100)), ((hn4) ra3Var.j(i07Var)).a.a, ej9.a);
                    boolean zH = ra3Var.h(sh3Var);
                    Object objO3 = ra3Var.O();
                    if (zH || objO3 == lo8Var) {
                        objO3 = new lh3(sh3Var, 1);
                        ra3Var.k0(objO3);
                    }
                    lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO3, 15);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD3);
                    nc7.b(p6a.c(R.string.dialog_guide_close_button, ra3Var), t70.a.a(iu4Var, ro3.Z), ((hn4) ra3Var.j(i07Var)).a.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 130040);
                    ra3Var.p(true);
                    ra3Var.p(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                yg7.c(i4, i3, (x83) obj3, (ra3) obj, hv9.j(7));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ d60(int i, int i2, x83 x83Var, int i3) {
        this.V = i;
        this.W = i2;
        this.X = x83Var;
    }

    public /* synthetic */ d60(sh3 sh3Var, int i, int i2) {
        this.X = sh3Var;
        this.V = i;
        this.W = i2;
    }
}
