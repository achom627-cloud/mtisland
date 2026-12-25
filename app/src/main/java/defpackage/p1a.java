package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1a {
    public static kt3 a;

    public static final void a(qc3 qc3Var, final q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        final qc3 qc3Var2;
        int i2;
        ra3Var.c0(1345889837);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    qc3Var2 = (qc3) fz8.c(m26.a(qc3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                qc3Var2 = qc3Var;
            }
            ra3Var.q();
            final Context context = (Context) ra3Var.j(id.b);
            final oy4 oy4VarC = a5a.c(qc3Var2.o, ra3Var);
            oy4 oy4VarC2 = a5a.c(qc3Var2.i, ra3Var);
            final xc3 xc3Var = (xc3) oy4VarC2.getValue();
            final oy4 oy4VarC3 = a5a.c(qc3Var2.j, ra3Var);
            Boolean bool = (Boolean) oy4VarC.getValue();
            final boolean z = !(bool != null ? bool.booleanValue() : false) && i70.c(xc3Var.b);
            j21 j21Var = (j21) oy4VarC3.getValue();
            boolean zD = ra3Var.d(j21Var == null ? -1 : j21Var.ordinal());
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                objO = Boolean.valueOf(xc3Var.b == oy4VarC3.getValue());
                ra3Var.k0(objO);
            }
            final boolean zBooleanValue = ((Boolean) objO).booleanValue();
            final boolean z2 = ((xc3) oy4VarC2.getValue()).a;
            final int i4 = xc3Var.c;
            j21 j21Var2 = xc3Var.b;
            xl4.b(qc3Var2.l, q05Var, ra3Var, i2 & 112);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            final oy4 oy4Var = (oy4) objO2;
            boolean zH = ra3Var.h(context);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new td0(oy4Var, context, 3);
                ra3Var.k0(objO3);
            }
            xq7.c((x83) objO3, ra3Var, 0);
            if (((dc3) a5a.c(qc3Var2.n, ra3Var).getValue()).a) {
                ra3Var.a0(615009739);
                boolean zH2 = ra3Var.h(q05Var) | ra3Var.h(qc3Var2);
                Object objO4 = ra3Var.O();
                if (zH2 || objO4 == lo8Var) {
                    objO4 = new vb3(q05Var, qc3Var2, 0);
                    ra3Var.k0(objO4);
                }
                x83 x83Var = (x83) objO4;
                boolean zH3 = ra3Var.h(q05Var) | ra3Var.h(qc3Var2);
                Object objO5 = ra3Var.O();
                if (zH3 || objO5 == lo8Var) {
                    objO5 = new vb3(q05Var, qc3Var2, 1);
                    ra3Var.k0(objO5);
                }
                x83 x83Var2 = (x83) objO5;
                boolean zH4 = ra3Var.h(q05Var) | ra3Var.h(qc3Var2);
                Object objO6 = ra3Var.O();
                if (zH4 || objO6 == lo8Var) {
                    objO6 = new vb3(q05Var, qc3Var2, 2);
                    ra3Var.k0(objO6);
                }
                n04 n04VarB = lb9.b(x83Var, x83Var2, (x83) objO6);
                boolean zH5 = ra3Var.h(qc3Var2);
                Object objO7 = ra3Var.O();
                if (zH5 || objO7 == lo8Var) {
                    objO7 = new qr(qc3Var2, 6);
                    ra3Var.k0(objO7);
                }
                s6a.b(n04VarB, (x83) objO7, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1885769077);
                ra3Var.p(false);
            }
            final boolean zC = o69.c(ra3Var);
            final oy4 oy4VarC4 = a5a.c(qc3Var2.p, ra3Var);
            final oy4 oy4VarC5 = a5a.c(qc3Var2.g, ra3Var);
            final int iF = i70.f(j21Var2);
            final int iB = i70.b(j21Var2);
            final String strE = i70.e(j21Var2);
            o93 o93Var = new o93() { // from class: wb3
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    final q05 q05Var2;
                    ih1 ih1Var = (ih1) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ih1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var3.f(ih1Var) ? 4 : 2;
                    }
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        final int i5 = iF;
                        final int i6 = iB;
                        final q05 q05Var3 = q05Var;
                        final Context context2 = context;
                        final String str = strE;
                        final xc3 xc3Var2 = xc3Var;
                        final boolean z3 = z;
                        final qc3 qc3Var3 = qc3Var2;
                        final ij1 ij1VarC = i29.c(-339850045, new o93() { // from class: xb3
                            @Override // defpackage.o93
                            public final Object h(Object obj4, Object obj5, Object obj6) {
                                ij1 ij1VarC2;
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                ra3 ra3Var4 = (ra3) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ra3Var4.g(zBooleanValue2) ? 4 : 2;
                                }
                                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    q05 q05Var4 = q05Var3;
                                    boolean zH6 = ra3Var4.h(q05Var4);
                                    Object objO8 = ra3Var4.O();
                                    lo8 lo8Var2 = wk1.a;
                                    if (zH6 || objO8 == lo8Var2) {
                                        objO8 = new u5(q05Var4, 23);
                                        ra3Var4.k0(objO8);
                                    }
                                    x83 x83Var3 = (x83) objO8;
                                    Context context3 = context2;
                                    boolean zH7 = ra3Var4.h(context3);
                                    String str2 = str;
                                    boolean zF = zH7 | ra3Var4.f(str2);
                                    Object objO9 = ra3Var4.O();
                                    if (zF || objO9 == lo8Var2) {
                                        objO9 = new uq(2, context3, str2);
                                        ra3Var4.k0(objO9);
                                    }
                                    x83 x83Var4 = (x83) objO9;
                                    if (zBooleanValue2) {
                                        ra3Var4.a0(-1234458496);
                                        ij1VarC2 = i29.c(694696140, new j8(xc3Var2, z3, qc3Var3), ra3Var4);
                                        ra3Var4.p(false);
                                    } else {
                                        ra3Var4.a0(-1233899846);
                                        ra3Var4.p(false);
                                        ij1VarC2 = null;
                                    }
                                    w1a.a(i5, i6, x83Var3, x83Var4, ij1VarC2, ra3Var4, 48);
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3);
                        final boolean z4 = zBooleanValue;
                        final ij1 ij1VarC2 = i29.c(940325726, new o93() { // from class: yb3
                            @Override // defpackage.o93
                            public final Object h(Object obj4, Object obj5, Object obj6) {
                                z20 z20Var;
                                boolean z5;
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                ra3 ra3Var4 = (ra3) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                z20 z20Var2 = ro3.i0;
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= ra3Var4.g(zBooleanValue2) ? 4 : 2;
                                }
                                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
                                    int iHashCode = Long.hashCode(ra3Var4.T);
                                    qk5 qk5VarL = ra3Var4.l();
                                    iu4 iu4Var = iu4.b;
                                    lu4 lu4VarD = x29.d(ra3Var4, iu4Var);
                                    qk1.h.getClass();
                                    ra3Var4.e0();
                                    if (ra3Var4.S) {
                                        ra3Var4.k(u64.M0);
                                    } else {
                                        ra3Var4.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var4, hh1VarA);
                                    t58.e(m7a.Z, ra3Var4, qk5VarL);
                                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode));
                                    t58.d(ra3Var4);
                                    t58.e(m7a.Y, ra3Var4, lu4VarD);
                                    qc3 qc3Var4 = qc3Var3;
                                    if (zBooleanValue2) {
                                        ra3Var4.a0(-43576434);
                                        ra3Var4.p(false);
                                    } else {
                                        ra3Var4.a0(-555603173);
                                        boolean z6 = xc3Var2.a;
                                        boolean z7 = z6 || !z3;
                                        boolean zH6 = ra3Var4.h(qc3Var4);
                                        Object objO8 = ra3Var4.O();
                                        if (zH6 || objO8 == wk1.a) {
                                            objO8 = new p1(qc3Var4, 3);
                                            ra3Var4.k0(objO8);
                                        }
                                        v1a.a(i5, z7, z6, (z83) objO8, ra3Var4, 0);
                                        ra3Var4.p(false);
                                    }
                                    if (qc3Var4.h == j21.W) {
                                        ra3Var4.a0(-43475560);
                                        lu4 lu4VarD2 = hi0.d(z20Var2, nt6.p(nt6.r(ze9.m(iu4Var, 0.0f, 8.0f, 0.0f, 0.0f, 5)), 2));
                                        String strC = p6a.c(R.string.double_tap_warning, ra3Var4);
                                        i07 i07Var = jn4.a;
                                        z20Var = z20Var2;
                                        z5 = false;
                                        nc7.b(strC, lu4VarD2, ((hn4) ra3Var4.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var)).b.o, ra3Var4, 0, 0, 131064);
                                        ra3Var4 = ra3Var4;
                                        ra3Var4.p(false);
                                    } else {
                                        z20Var = z20Var2;
                                        z5 = false;
                                        ra3Var4.a0(-42931634);
                                        ra3Var4.p(false);
                                    }
                                    if (!z4 || zBooleanValue2) {
                                        ra3Var4.a0(-42072562);
                                        ra3Var4.p(z5);
                                    } else {
                                        ra3Var4.a0(-42631461);
                                        lu4 lu4VarD3 = hi0.d(z20Var, nt6.p(nt6.r(ze9.m(iu4Var, 0.0f, 8.0f, 0.0f, 0.0f, 5)), 2));
                                        String strC2 = p6a.c(R.string.gesture_warning, ra3Var4);
                                        i07 i07Var2 = jn4.a;
                                        ra3 ra3Var5 = ra3Var4;
                                        nc7.b(strC2, lu4VarD3, ((hn4) ra3Var4.j(i07Var2)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var2)).b.o, ra3Var5, 0, 0, 131064);
                                        ra3Var4 = ra3Var5;
                                        ra3Var4.p(z5);
                                    }
                                    ra3Var4.p(true);
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3);
                        final oy4 oy4Var2 = oy4VarC;
                        boolean zF = ra3Var3.f((Boolean) oy4Var2.getValue());
                        Object objO8 = ra3Var3.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zF || objO8 == lo8Var2) {
                            Boolean bool2 = (Boolean) oy4Var2.getValue();
                            objO8 = ro3.h(bool2 != null ? bool2.booleanValue() : true);
                            ra3Var3.k0(objO8);
                        }
                        final eh6 eh6Var = (eh6) objO8;
                        final int i7 = i4;
                        final ij1 ij1VarC3 = i29.c(-2077208845, new yd(oy4Var2, i7, ih1Var, qc3Var3), ra3Var3);
                        boolean zD2 = ra3Var3.d(i7) | ra3Var3.h(qc3Var3) | ra3Var3.h(xc3Var2);
                        final qz6 qz6Var = oy4VarC5;
                        boolean zF2 = zD2 | ra3Var3.f(qz6Var) | ra3Var3.h(q05Var3) | ra3Var3.f(oy4Var2);
                        final qz6 qz6Var2 = oy4VarC4;
                        boolean zF3 = zF2 | ra3Var3.f(qz6Var2);
                        final oy4 oy4Var3 = oy4VarC3;
                        boolean zF4 = zF3 | ra3Var3.f(oy4Var3);
                        Object objO9 = ra3Var3.O();
                        if (zF4 || objO9 == lo8Var2) {
                            q05Var2 = q05Var3;
                            z83 z83Var = new z83() { // from class: sb3
                                @Override // defpackage.z83
                                public final Object n(Object obj4) {
                                    j94 j94Var = (j94) obj4;
                                    j94Var.getClass();
                                    int i8 = 3;
                                    int i9 = i7;
                                    final qc3 qc3Var4 = qc3Var3;
                                    final int i10 = 1;
                                    if (i9 == 0) {
                                        j94.g(j94Var, null, e49.a, 3);
                                        j94.g(j94Var, null, new ij1(-332368637, true, new o1(qc3Var4, 10)), 3);
                                        j94.g(j94Var, null, e49.b, 3);
                                        j94.g(j94Var, null, new ij1(1996611905, true, new o1(qc3Var4, 11)), 3);
                                    } else if (i9 == 1) {
                                        j94.g(j94Var, null, oz8.a, 3);
                                    } else if (i9 == 2) {
                                        j94.g(j94Var, null, oz8.b, 3);
                                    } else if (i9 != 4) {
                                        int i11 = 6;
                                        int i12 = 5;
                                        if (i9 != 13) {
                                            int i13 = 7;
                                            final xc3 xc3Var3 = xc3Var2;
                                            q05 q05Var4 = q05Var2;
                                            boolean z5 = false;
                                            switch (i9) {
                                                case 15:
                                                    j94.g(j94Var, null, u19.a, 3);
                                                    j94.g(j94Var, null, u19.b, 3);
                                                    j94.g(j94Var, null, new ij1(926496302, true, new o1(qc3Var4, 8)), 3);
                                                    break;
                                                case 16:
                                                    final ex7 ex7Var = (ex7) qz6Var.getValue();
                                                    j94.g(j94Var, null, new ij1(185327730, true, new dw5(6, qc3Var4, ex7Var)), 3);
                                                    boolean z6 = (ex7Var == null || !ex7Var.i || ex7Var.e == ex7Var.g) ? false : true;
                                                    iu4 iu4Var = iu4.b;
                                                    lu4 lu4VarF = x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14);
                                                    final int i14 = z5 ? 1 : 0;
                                                    q6a.c(j94Var, z6, lu4VarF, new ij1(965224342, true, new n93() { // from class: hx7
                                                        @Override // defpackage.n93
                                                        public final Object k(Object obj5, Object obj6) {
                                                            int i15 = i14;
                                                            mm7 mm7Var = mm7.a;
                                                            lo8 lo8Var3 = wk1.a;
                                                            final qc3 qc3Var5 = qc3Var4;
                                                            xc3 xc3Var4 = xc3Var3;
                                                            final ex7 ex7Var2 = ex7Var;
                                                            final int i16 = 0;
                                                            final int i17 = 1;
                                                            switch (i15) {
                                                                case 0:
                                                                    ra3 ra3Var4 = (ra3) obj5;
                                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                                    if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                        ra3Var4.U();
                                                                    } else {
                                                                        final dt7 dt7Var = (dt7) ra3Var4.j(xq7.f);
                                                                        int i18 = ex7Var2 != null ? ex7Var2.c : 2;
                                                                        int i19 = xc3Var4.j;
                                                                        int i20 = ex7Var2 != null ? ex7Var2.e : 0;
                                                                        int i21 = ex7Var2 != null ? ex7Var2.g : 0;
                                                                        boolean zH6 = ra3Var4.h(dt7Var) | ra3Var4.h(qc3Var5);
                                                                        Object objO10 = ra3Var4.O();
                                                                        if (zH6 || objO10 == lo8Var3) {
                                                                            objO10 = new ry5(dt7Var, qc3Var5, 1);
                                                                            ra3Var4.k0(objO10);
                                                                        }
                                                                        z83 z83Var2 = (z83) objO10;
                                                                        boolean zH7 = ra3Var4.h(dt7Var) | ra3Var4.h(qc3Var5) | ra3Var4.h(ex7Var2);
                                                                        Object objO11 = ra3Var4.O();
                                                                        if (zH7 || objO11 == lo8Var3) {
                                                                            objO11 = new x83() { // from class: gx7
                                                                                @Override // defpackage.x83
                                                                                public final Object c() {
                                                                                    int i22 = i16;
                                                                                    mm7 mm7Var2 = mm7.a;
                                                                                    ex7 ex7Var3 = ex7Var2;
                                                                                    qc3 qc3Var6 = qc3Var5;
                                                                                    dt7 dt7Var2 = dt7Var;
                                                                                    switch (i22) {
                                                                                        case 0:
                                                                                            dt7Var2.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.c : 2, null, 8));
                                                                                            break;
                                                                                        default:
                                                                                            dt7Var2.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.d : 1, null, 7));
                                                                                            break;
                                                                                    }
                                                                                    return mm7Var2;
                                                                                }
                                                                            };
                                                                            ra3Var4.k0(objO11);
                                                                        }
                                                                        y0a.a(R.string.edit_screen_width, i18, i19, i20, i21, z83Var2, (x83) objO11, ra3Var4, 6);
                                                                    }
                                                                    break;
                                                                default:
                                                                    ra3 ra3Var5 = (ra3) obj5;
                                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                                    if (!ra3Var5.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                        ra3Var5.U();
                                                                    } else {
                                                                        final dt7 dt7Var2 = (dt7) ra3Var5.j(xq7.f);
                                                                        int i22 = ex7Var2 != null ? ex7Var2.d : 1;
                                                                        int i23 = xc3Var4.k;
                                                                        int i24 = ex7Var2 != null ? ex7Var2.f : 0;
                                                                        int i25 = ex7Var2 != null ? ex7Var2.h : 0;
                                                                        boolean zH8 = ra3Var5.h(dt7Var2) | ra3Var5.h(qc3Var5);
                                                                        Object objO12 = ra3Var5.O();
                                                                        if (zH8 || objO12 == lo8Var3) {
                                                                            objO12 = new ry5(dt7Var2, qc3Var5, 2);
                                                                            ra3Var5.k0(objO12);
                                                                        }
                                                                        z83 z83Var3 = (z83) objO12;
                                                                        boolean zH9 = ra3Var5.h(dt7Var2) | ra3Var5.h(qc3Var5) | ra3Var5.h(ex7Var2);
                                                                        Object objO13 = ra3Var5.O();
                                                                        if (zH9 || objO13 == lo8Var3) {
                                                                            objO13 = new x83() { // from class: gx7
                                                                                @Override // defpackage.x83
                                                                                public final Object c() {
                                                                                    int i26 = i17;
                                                                                    mm7 mm7Var2 = mm7.a;
                                                                                    ex7 ex7Var3 = ex7Var2;
                                                                                    qc3 qc3Var6 = qc3Var5;
                                                                                    dt7 dt7Var3 = dt7Var2;
                                                                                    switch (i26) {
                                                                                        case 0:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.c : 2, null, 8));
                                                                                            break;
                                                                                        default:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.d : 1, null, 7));
                                                                                            break;
                                                                                    }
                                                                                    return mm7Var2;
                                                                                }
                                                                            };
                                                                            ra3Var5.k0(objO13);
                                                                        }
                                                                        y0a.a(R.string.edit_screen_height, i22, i23, i24, i25, z83Var3, (x83) objO13, ra3Var5, 6);
                                                                    }
                                                                    break;
                                                            }
                                                            return mm7Var;
                                                        }
                                                    }));
                                                    q6a.c(j94Var, ex7Var != null && ex7Var.j, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(-226732275, true, new n93() { // from class: hx7
                                                        @Override // defpackage.n93
                                                        public final Object k(Object obj5, Object obj6) {
                                                            int i15 = i10;
                                                            mm7 mm7Var = mm7.a;
                                                            lo8 lo8Var3 = wk1.a;
                                                            final qc3 qc3Var5 = qc3Var4;
                                                            xc3 xc3Var4 = xc3Var3;
                                                            final ex7 ex7Var2 = ex7Var;
                                                            final int i16 = 0;
                                                            final int i17 = 1;
                                                            switch (i15) {
                                                                case 0:
                                                                    ra3 ra3Var4 = (ra3) obj5;
                                                                    int iIntValue2 = ((Integer) obj6).intValue();
                                                                    if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                                        ra3Var4.U();
                                                                    } else {
                                                                        final dt7 dt7Var = (dt7) ra3Var4.j(xq7.f);
                                                                        int i18 = ex7Var2 != null ? ex7Var2.c : 2;
                                                                        int i19 = xc3Var4.j;
                                                                        int i20 = ex7Var2 != null ? ex7Var2.e : 0;
                                                                        int i21 = ex7Var2 != null ? ex7Var2.g : 0;
                                                                        boolean zH6 = ra3Var4.h(dt7Var) | ra3Var4.h(qc3Var5);
                                                                        Object objO10 = ra3Var4.O();
                                                                        if (zH6 || objO10 == lo8Var3) {
                                                                            objO10 = new ry5(dt7Var, qc3Var5, 1);
                                                                            ra3Var4.k0(objO10);
                                                                        }
                                                                        z83 z83Var2 = (z83) objO10;
                                                                        boolean zH7 = ra3Var4.h(dt7Var) | ra3Var4.h(qc3Var5) | ra3Var4.h(ex7Var2);
                                                                        Object objO11 = ra3Var4.O();
                                                                        if (zH7 || objO11 == lo8Var3) {
                                                                            objO11 = new x83() { // from class: gx7
                                                                                @Override // defpackage.x83
                                                                                public final Object c() {
                                                                                    int i26 = i16;
                                                                                    mm7 mm7Var2 = mm7.a;
                                                                                    ex7 ex7Var3 = ex7Var2;
                                                                                    qc3 qc3Var6 = qc3Var5;
                                                                                    dt7 dt7Var3 = dt7Var;
                                                                                    switch (i26) {
                                                                                        case 0:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.c : 2, null, 8));
                                                                                            break;
                                                                                        default:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.d : 1, null, 7));
                                                                                            break;
                                                                                    }
                                                                                    return mm7Var2;
                                                                                }
                                                                            };
                                                                            ra3Var4.k0(objO11);
                                                                        }
                                                                        y0a.a(R.string.edit_screen_width, i18, i19, i20, i21, z83Var2, (x83) objO11, ra3Var4, 6);
                                                                    }
                                                                    break;
                                                                default:
                                                                    ra3 ra3Var5 = (ra3) obj5;
                                                                    int iIntValue3 = ((Integer) obj6).intValue();
                                                                    if (!ra3Var5.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                                        ra3Var5.U();
                                                                    } else {
                                                                        final dt7 dt7Var2 = (dt7) ra3Var5.j(xq7.f);
                                                                        int i22 = ex7Var2 != null ? ex7Var2.d : 1;
                                                                        int i23 = xc3Var4.k;
                                                                        int i24 = ex7Var2 != null ? ex7Var2.f : 0;
                                                                        int i25 = ex7Var2 != null ? ex7Var2.h : 0;
                                                                        boolean zH8 = ra3Var5.h(dt7Var2) | ra3Var5.h(qc3Var5);
                                                                        Object objO12 = ra3Var5.O();
                                                                        if (zH8 || objO12 == lo8Var3) {
                                                                            objO12 = new ry5(dt7Var2, qc3Var5, 2);
                                                                            ra3Var5.k0(objO12);
                                                                        }
                                                                        z83 z83Var3 = (z83) objO12;
                                                                        boolean zH9 = ra3Var5.h(dt7Var2) | ra3Var5.h(qc3Var5) | ra3Var5.h(ex7Var2);
                                                                        Object objO13 = ra3Var5.O();
                                                                        if (zH9 || objO13 == lo8Var3) {
                                                                            objO13 = new x83() { // from class: gx7
                                                                                @Override // defpackage.x83
                                                                                public final Object c() {
                                                                                    int i26 = i17;
                                                                                    mm7 mm7Var2 = mm7.a;
                                                                                    ex7 ex7Var3 = ex7Var2;
                                                                                    qc3 qc3Var6 = qc3Var5;
                                                                                    dt7 dt7Var3 = dt7Var2;
                                                                                    switch (i26) {
                                                                                        case 0:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.c : 2, null, 8));
                                                                                            break;
                                                                                        default:
                                                                                            dt7Var3.d();
                                                                                            xq7.I(qc3Var6, new gc3(qc3Var6, ex7Var3 != null ? ex7Var3.d : 1, null, 7));
                                                                                            break;
                                                                                    }
                                                                                    return mm7Var2;
                                                                                }
                                                                            };
                                                                            ra3Var5.k0(objO13);
                                                                        }
                                                                        y0a.a(R.string.edit_screen_height, i22, i23, i24, i25, z83Var3, (x83) objO13, ra3Var5, 6);
                                                                    }
                                                                    break;
                                                            }
                                                            return mm7Var;
                                                        }
                                                    }));
                                                    q6a.c(j94Var, ex7Var != null, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(-1922755634, true, new ds6(15, xc3Var3, qc3Var4)));
                                                    break;
                                                case 17:
                                                    q05Var4.getClass();
                                                    j94.g(j94Var, null, new ij1(1310137033, true, new v21(10, q05Var4, qc3Var4, xc3Var3)), 3);
                                                    j94.g(j94Var, null, new ij1(2058569586, true, new pr(xc3Var3, qc3Var4, i11)), 3);
                                                    break;
                                                case 18:
                                                    j94.g(j94Var, null, new ij1(1613615898, true, new o1(qc3Var4, 0)), 3);
                                                    break;
                                                case 19:
                                                    j94.g(j94Var, null, new ij1(1361741466, true, new pr(xc3Var3, qc3Var4, i13)), 3);
                                                    break;
                                                case 20:
                                                    Boolean bool3 = (Boolean) oy4Var2.getValue();
                                                    boolean zBooleanValue2 = bool3 != null ? bool3.booleanValue() : false;
                                                    List list = (List) qz6Var2.getValue();
                                                    q05Var4.getClass();
                                                    j94.g(j94Var, null, new ij1(-193491571, true, new o1(qc3Var4, 1)), 3);
                                                    if (list != null) {
                                                        j94Var.h(list.size(), new i5(9, new z4(16), list), new j5(4, list), new ij1(2039820996, true, new vx0(list, qc3Var4, q05Var4, list, 1)));
                                                    }
                                                    j94.g(j94Var, null, new ij1(1185461316, true, new kr0(zBooleanValue2, list, qc3Var4, 2)), 3);
                                                    break;
                                                case 21:
                                                    j94.g(j94Var, null, new ij1(718822906, true, new pr(xc3Var3, qc3Var4, z5 ? 1 : 0)), 3);
                                                    j94.g(j94Var, null, new ij1(1467255459, true, new pr(xc3Var3, qc3Var4, i10)), 3);
                                                    break;
                                                case 22:
                                                    j94.g(j94Var, null, new ij1(-658510516, true, new o1(qc3Var4, 7)), 3);
                                                    break;
                                                case 23:
                                                    j94.g(j94Var, null, new ij1(-456908718, true, new a6(xc3Var3.b == oy4Var3.getValue(), new u5(q05Var4, 21), 5)), 3);
                                                    j94.g(j94Var, null, h29.a, 3);
                                                    j94.g(j94Var, null, new ij1(62900762, true, new pr(xc3Var3, qc3Var4, i8)), 3);
                                                    j94.g(j94Var, null, h29.b, 3);
                                                    break;
                                                case 24:
                                                    boolean z7 = xc3Var3.y == a55.VOICE;
                                                    j94.g(j94Var, "notes_mic_permission", new ij1(-1772142342, true, new ch3(1, z7)), 2);
                                                    j94.g(j94Var, "notes_notification_permission", new ij1(2105747107, true, new ch3(2, z7)), 2);
                                                    j94.g(j94Var, "notes_action", new ij1(1122753730, true, new pr(xc3Var3, qc3Var4, i12)), 2);
                                                    break;
                                            }
                                        } else {
                                            j94.g(j94Var, null, new ij1(566047340, true, new o1(qc3Var4, 4)), 3);
                                            j94.g(j94Var, null, h19.a, 3);
                                            j94.g(j94Var, null, new ij1(-860976076, true, new o1(qc3Var4, 5)), 3);
                                            j94.g(j94Var, null, new ij1(-1723280237, true, new o1(qc3Var4, 6)), 3);
                                        }
                                    } else {
                                        j94.g(j94Var, null, uo8.a, 3);
                                        j94.g(j94Var, null, new ij1(791073379, true, new o1(qc3Var4, 2)), 3);
                                    }
                                    return mm7.a;
                                }
                            };
                            ra3Var3.k0(z83Var);
                            objO9 = z83Var;
                        } else {
                            q05Var2 = q05Var3;
                        }
                        final z83 z83Var2 = (z83) objO9;
                        boolean zH6 = ra3Var3.h(r13);
                        Object objO10 = ra3Var3.O();
                        if (zH6 || objO10 == lo8Var2) {
                            objO10 = new qr(r13, 4);
                            ra3Var3.k0(objO10);
                        }
                        final x83 x83Var3 = (x83) objO10;
                        final ij1 ij1VarC4 = i29.c(-1149871380, new z65(xc3Var2, oy4Var, context2, str, q05Var2), ra3Var3);
                        xz2 xz2Var = nt6.c;
                        final boolean z5 = z2;
                        final boolean z6 = zC;
                        rk3.b(xz2Var, i29.c(450642617, new n93() { // from class: tb3
                            @Override // defpackage.n93
                            public final Object k(Object obj4, Object obj5) {
                                ra3 ra3Var4 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    xz2 xz2Var2 = nt6.c;
                                    final eh6 eh6Var2 = eh6Var;
                                    final int i8 = i7;
                                    final boolean z7 = z5;
                                    final x83 x83Var4 = x83Var3;
                                    final qc3 qc3Var4 = qc3Var3;
                                    final ij1 ij1Var = ij1VarC3;
                                    final z83 z83Var3 = z83Var2;
                                    final ij1 ij1Var2 = ij1VarC4;
                                    final ij1 ij1Var3 = ij1VarC;
                                    final ij1 ij1Var4 = ij1VarC2;
                                    final boolean z8 = z6;
                                    b7a.a(xz2Var2, null, i29.c(1083793295, new o93() { // from class: ub3
                                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                         */
                                        @Override // defpackage.o93
                                        public final Object h(Object obj6, Object obj7, Object obj8) {
                                            u70 u70Var = (u70) obj6;
                                            ra3 ra3Var5 = (ra3) obj7;
                                            int iIntValue3 = ((Integer) obj8).intValue();
                                            u70Var.getClass();
                                            if ((iIntValue3 & 6) == 0) {
                                                iIntValue3 |= ra3Var5.f(u70Var) ? 4 : 2;
                                            }
                                            if (ra3Var5.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                                boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                                eh6 eh6Var3 = eh6Var2;
                                                int i9 = i8;
                                                boolean z9 = z7;
                                                x83 x83Var5 = x83Var4;
                                                qc3 qc3Var5 = qc3Var4;
                                                ij1 ij1Var5 = ij1Var;
                                                z83 z83Var4 = z83Var3;
                                                ij1 ij1Var6 = ij1Var2;
                                                ij1 ij1Var7 = ij1Var3;
                                                ij1 ij1Var8 = ij1Var4;
                                                if (zI) {
                                                    ra3Var5.a0(2016954275);
                                                    boolean zH7 = ra3Var5.h(qc3Var5);
                                                    Object objO11 = ra3Var5.O();
                                                    if (zH7 || objO11 == wk1.a) {
                                                        objO11 = new p1(qc3Var5, 4);
                                                        ra3Var5.k0(objO11);
                                                    }
                                                    g89.c(eh6Var3, i9, z9, x83Var5, (z83) objO11, i29.c(862593629, new g60(ij1Var7, 9), ra3Var5), i29.c(-374264418, new g60(ij1Var8, 10), ra3Var5), ij1Var5, z83Var4, ij1Var6, ra3Var5, 819658760);
                                                    ra3Var5.p(false);
                                                } else {
                                                    ra3Var5.a0(2143287349);
                                                    xz2 xz2Var3 = nt6.c;
                                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var5, 0);
                                                    int iHashCode = Long.hashCode(ra3Var5.T);
                                                    qk5 qk5VarL = ra3Var5.l();
                                                    lu4 lu4VarD = x29.d(ra3Var5, xz2Var3);
                                                    qk1.h.getClass();
                                                    ra3Var5.e0();
                                                    if (ra3Var5.S) {
                                                        ra3Var5.k(u64.M0);
                                                    } else {
                                                        ra3Var5.n0();
                                                    }
                                                    t58.e(m7a.a0, ra3Var5, hh1VarA);
                                                    t58.e(m7a.Z, ra3Var5, qk5VarL);
                                                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                                                    t58.d(ra3Var5);
                                                    t58.e(m7a.Y, ra3Var5, lu4VarD);
                                                    ij1Var7.h(Boolean.FALSE, ra3Var5, 54);
                                                    float f = gn1.a;
                                                    gf5.d(xz2Var3, i29.c(1486345964, new g60(ij1Var8, 11), ra3Var5), i29.c(-89878773, new xz(z8, ij1Var5, eh6Var3, i9, qc3Var5), ra3Var5), z83Var4, z9, x83Var5, ij1Var6, null, ra3Var5, 12586374, 256);
                                                    ra3Var5.p(true);
                                                    ra3Var5.p(false);
                                                }
                                            } else {
                                                ra3Var5.U();
                                            }
                                            return mm7.a;
                                        }
                                    }, ra3Var4), ra3Var4, 3078, 6);
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3), ra3Var3, 54);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            ra3Var2 = ra3Var;
            g69.b(i29.c(-465937691, o93Var, ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            qc3Var2 = qc3Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, qc3Var2, q05Var, 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final sk6 b(u64 u64Var, boolean z) {
        ku4 ku4Var = (ku4) u64Var.z0.g;
        Object obj = null;
        if ((ku4Var.X & 8) != 0) {
            loop0: while (ku4Var != null) {
                if ((ku4Var.W & 8) == 0) {
                    if ((ku4Var.X & 8) != 0) {
                        break;
                        break;
                    }
                    ku4Var = ku4Var.Z;
                } else {
                    ku4 ku4VarB = ku4Var;
                    ty4 ty4Var = null;
                    while (ku4VarB != null) {
                        if (ku4VarB instanceof qk6) {
                            obj = ku4VarB;
                            break loop0;
                        }
                        if ((ku4VarB.W & 8) != 0 && (ku4VarB instanceof qb2)) {
                            int i = 0;
                            for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                if ((ku4Var2.W & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        ku4VarB = ku4Var2;
                                    } else {
                                        if (ty4Var == null) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (ku4VarB != null) {
                                            ty4Var.c(ku4VarB);
                                            ku4VarB = null;
                                        }
                                        ty4Var.c(ku4Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        ku4VarB = x99.b(ty4Var);
                    }
                    if ((ku4Var.X & 8) != 0) {
                        break;
                    }
                    ku4Var = ku4Var.Z;
                }
            }
        }
        obj.getClass();
        ku4 ku4Var3 = ((ku4) ((qk6) obj)).U;
        nk6 nk6VarW = u64Var.w();
        if (nk6VarW == null) {
            nk6VarW = new nk6();
        }
        return new sk6(ku4Var3, z, u64Var, nk6VarW);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.AirplanemodeActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(22.0f, 16.0f);
        bj5Var.o(-2.0f);
        bj5Var.i(-8.5f, -5.0f);
        bj5Var.n(3.5f);
        bj5Var.d(13.5f, 2.67f, 12.83f, 2.0f, 12.0f, 2.0f);
        bj5Var.m(-1.5f, 0.67f, -1.5f, 1.5f);
        bj5Var.n(9.0f);
        bj5Var.h(2.0f, 14.0f);
        bj5Var.o(2.0f);
        bj5Var.i(8.5f, -2.5f);
        bj5Var.n(19.0f);
        bj5Var.h(8.0f, 20.5f);
        bj5Var.h(8.0f, 22.0f);
        bj5Var.i(4.0f, -1.0f);
        bj5Var.i(4.0f, 1.0f);
        bj5Var.i(0.0f, -1.5f);
        bj5Var.h(13.5f, 19.0f);
        bj5Var.o(-5.5f);
        bj5Var.h(22.0f, 16.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
