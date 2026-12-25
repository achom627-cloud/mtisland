package defpackage;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import com.pryshedko.mtisland.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e8 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ e8(lu4 lu4Var, k21 k21Var, z83 z83Var, int i) {
        this.U = 3;
        this.V = lu4Var;
        this.X = k21Var;
        this.W = z83Var;
    }

    private final Object a(Object obj, Object obj2) {
        b8 b8Var = (b8) this.W;
        oy4 oy4Var = (oy4) this.V;
        qz6 qz6Var = (qz6) this.X;
        ra3 ra3Var = (ra3) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean z = ((y31) oy4Var.getValue()).a.w0;
            boolean zBooleanValue = z ? true : ((Boolean) qz6Var.getValue()).booleanValue();
            boolean zH = ra3Var.h(b8Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new u31(b8Var, 7);
                ra3Var.k0(objO);
            }
            v1a.a(R.string.use_custom_settings, zBooleanValue, z, (z83) objO, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        xj1 xj1Var;
        xj1 xj1Var2;
        Object obj3;
        boolean z;
        int i = this.U;
        iu4 iu4Var = iu4.b;
        js jsVar = i18.c;
        int i2 = 14;
        int i3 = 8;
        is isVar = i18.a;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        int i4 = 2;
        int i5 = 3;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.X;
        Object obj5 = this.W;
        Object obj6 = this.V;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj6;
                l8 l8Var = (l8) obj5;
                k21 k21Var = (k21) obj4;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean z2 = ((n31) oy4Var.getValue()).b;
                    boolean zH = ra3Var.h(l8Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new d8(l8Var, i5);
                        ra3Var.k0(objO);
                    }
                    g77 g77Var = k21.h1;
                    cu1.j(512, k21Var, (x83) objO, ra3Var, z2);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                lu4 lu4Var = (lu4) obj5;
                oy4 oy4Var2 = (oy4) obj6;
                ij1 ij1Var = (ij1) obj4;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new sh(oy4Var2, 0);
                        ra3Var2.k0(objO2);
                    }
                    lu4 lu4VarC = ed9.c(lu4Var, (z83) objO2);
                    sn4 sn4VarD = o70.d(ro3.V, true);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    j33.r(0, ij1Var, ra3Var2, true);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                ((Integer) obj2).getClass();
                or.c((qx0) obj6, (lu4) obj5, (r43) obj4, (ra3) obj, hv9.j(393));
                return mm7Var;
            case 3:
                ((Integer) obj2).getClass();
                e5a.a((lu4) obj6, (k21) obj4, (z83) obj5, (ra3) obj, hv9.j(71));
                return mm7Var;
            case 4:
                ((Integer) obj2).getClass();
                y6a.b((ij1) obj6, (ij1) obj5, (ij1) obj4, (ra3) obj, hv9.j(439));
                return mm7Var;
            case 5:
                j6 j6Var = (j6) obj5;
                oy4 oy4Var3 = (oy4) obj6;
                qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean z3 = ((y31) oy4Var3.getValue()).a.w0;
                    boolean zBooleanValue = z3 ? true : ((Boolean) qz6Var.getValue()).booleanValue();
                    boolean zH2 = ra3Var3.h(j6Var);
                    Object objO3 = ra3Var3.O();
                    if (zH2 || objO3 == lo8Var) {
                        objO3 = new zd0(j6Var, 0);
                        ra3Var3.k0(objO3);
                    }
                    v1a.a(R.string.use_custom_settings, zBooleanValue, z3, (z83) objO3, ra3Var3, 0);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 6:
                j6 j6Var2 = (j6) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                qz6 qz6Var3 = (qz6) obj4;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean z4 = ((n31) qz6Var2.getValue()).b;
                    boolean zH3 = ra3Var4.h(j6Var2);
                    Object objO4 = ra3Var4.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new yd0(j6Var2, 1);
                        ra3Var4.k0(objO4);
                    }
                    k21 k21Var2 = ((y31) qz6Var3.getValue()).a;
                    g77 g77Var2 = k21.h1;
                    h0a.b(4102, k21Var2, (x83) objO4, ra3Var4, z4);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 7:
                ((Integer) obj2).getClass();
                f58.p((ug5) obj6, (ly4) obj5, (z83) obj4, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 8:
                ((Integer) obj2).getClass();
                f58.n((AppWidgetHostView) obj6, (lu4) obj5, (AppWidgetManager) obj4, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 9:
                er0 er0Var = (er0) obj6;
                hs4 hs4Var = (hs4) obj5;
                ht0 ht0Var = (ht0) obj4;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    ra3Var5.U();
                } else if (er0Var instanceof fr0) {
                    ra3Var5.a0(375663034);
                    f58.k(64, (fr0) er0Var, ht0Var, ra3Var5, hs4Var);
                    ra3Var5.p(false);
                } else if (er0Var instanceof gr0) {
                    ra3Var5.a0(375666453);
                    ju9.a(hs4Var, (gr0) er0Var, ht0Var, ra3Var5, 64);
                    ra3Var5.p(false);
                } else if (er0Var instanceof hr0) {
                    ra3Var5.a0(375669935);
                    a69.b((hr0) er0Var, ht0Var, ra3Var5, 8);
                    ra3Var5.p(false);
                } else {
                    ra3Var5.a0(-1239057734);
                    ra3Var5.p(false);
                }
                return mm7Var;
            case 10:
                oy4 oy4Var4 = (oy4) obj6;
                n6 n6Var = (n6) obj5;
                qz6 qz6Var4 = (qz6) obj4;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    boolean z5 = ((n31) oy4Var4.getValue()).b;
                    boolean zH4 = ra3Var6.h(n6Var);
                    Object objO5 = ra3Var6.O();
                    if (zH4 || objO5 == lo8Var) {
                        objO5 = new q11(n6Var, i5);
                        ra3Var6.k0(objO5);
                    }
                    k21 k21Var3 = ((y31) qz6Var4.getValue()).a;
                    g77 g77Var3 = k21.h1;
                    l58.b(512, k21Var3, (x83) objO5, ra3Var6, z5);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 11:
                oy4 oy4Var5 = (oy4) obj6;
                q6 q6Var = (q6) obj5;
                k21 k21Var4 = (k21) obj4;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    boolean z6 = ((n31) oy4Var5.getValue()).b;
                    boolean zH5 = ra3Var7.h(q6Var);
                    Object objO6 = ra3Var7.O();
                    if (zH5 || objO6 == lo8Var) {
                        objO6 = new n21(q6Var, i5);
                        ra3Var7.k0(objO6);
                    }
                    g77 g77Var4 = k21.h1;
                    b49.a(512, k21Var4, (x83) objO6, ra3Var7, z6);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 12:
                z6 z6Var = (z6) obj6;
                qz6 qz6Var5 = (qz6) obj5;
                qz6 qz6Var6 = (qz6) obj4;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean z7 = ((n31) qz6Var5.getValue()).b;
                    boolean zH6 = ra3Var8.h(z6Var);
                    Object objO7 = ra3Var8.O();
                    if (zH6 || objO7 == lo8Var) {
                        objO7 = new i31(z6Var, 0);
                        ra3Var8.k0(objO7);
                    }
                    k21 k21Var5 = ((y31) qz6Var6.getValue()).a;
                    g77 g77Var5 = k21.h1;
                    qs9.a(4102, k21Var5, (x83) objO7, ra3Var8, z7);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 13:
                b8 b8Var = (b8) obj6;
                qz6 qz6Var7 = (qz6) obj5;
                qz6 qz6Var8 = (qz6) obj4;
                ra3 ra3Var9 = (ra3) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var9, 0);
                    int iHashCode2 = Long.hashCode(ra3Var9.T);
                    qk5 qk5VarL2 = ra3Var9.l();
                    lu4 lu4VarD2 = x29.d(ra3Var9, iu4Var);
                    qk1.h.getClass();
                    ra3Var9.e0();
                    if (ra3Var9.S) {
                        ra3Var9.k(e04Var);
                    } else {
                        ra3Var9.n0();
                    }
                    t58.e(m7a.a0, ra3Var9, hh1VarA);
                    t58.e(m7a.Z, ra3Var9, qk5VarL2);
                    t58.e(m7a.b0, ra3Var9, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var9);
                    t58.e(m7a.Y, ra3Var9, lu4VarD2);
                    boolean z8 = ((n31) qz6Var7.getValue()).b;
                    boolean zH7 = ra3Var9.h(b8Var);
                    Object objO8 = ra3Var9.O();
                    if (zH7 || objO8 == lo8Var) {
                        objO8 = new t31(b8Var, i4);
                        ra3Var9.k0(objO8);
                    }
                    k21 k21Var6 = ((y31) qz6Var8.getValue()).a;
                    g77 g77Var6 = k21.h1;
                    ap8.a(4102, k21Var6, (x83) objO8, ra3Var9, z8);
                    e3a.a(((Boolean) a5a.c(b8Var.b.l, ra3Var9).getValue()).booleanValue(), R.string.card_type_timer_warning, "https://play.google.com/store/apps/details?id=com.google.android.deskclock&hl=en", ra3Var9, 3072);
                    ra3Var9.p(true);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 14:
                ((Integer) obj2).getClass();
                w48.h((w76) obj6, (w76) obj5, (z83) obj4, (ra3) obj, hv9.j(7));
                return mm7Var;
            case 15:
                q05 q05Var = (q05) obj6;
                qz6 qz6Var9 = (qz6) obj5;
                k81 k81Var = (k81) obj4;
                ra3 ra3Var10 = (ra3) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarC2 = nt6.c(iu4Var2, 1.0f);
                    int i6 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
                    f96 f96VarA = e96.a(isVar, ro3.f0, ra3Var10, 48);
                    int iHashCode3 = Long.hashCode(ra3Var10.T);
                    qk5 qk5VarL3 = ra3Var10.l();
                    lu4 lu4VarD3 = x29.d(ra3Var10, lu4VarE);
                    qk1.h.getClass();
                    ra3Var10.e0();
                    if (ra3Var10.S) {
                        ra3Var10.k(e04Var);
                    } else {
                        ra3Var10.n0();
                    }
                    t58.e(m7a.a0, ra3Var10, f96VarA);
                    t58.e(m7a.Z, ra3Var10, qk5VarL3);
                    t58.e(m7a.b0, ra3Var10, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var10);
                    t58.e(m7a.Y, ra3Var10, lu4VarD3);
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var2, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zH8 = ra3Var10.h(q05Var);
                    Object objO9 = ra3Var10.O();
                    if (zH8 || objO9 == lo8Var) {
                        objO9 = new u5(q05Var, 12);
                        ra3Var10.k0(objO9);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO9, ra3Var10, 0);
                    nc7.b(p6a.c(R.string.change_capsule_color_title, ra3Var10), nt6.p(ze9.m(nt6.b(nt6.c(iu4Var2, 1.0f).c(new k74(1.0f, true)), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var10).q, null, 0L, n63.d0, null, 0L, null, 0L, 2, false, 2, 0, p58.g(ra3Var10).g, ra3Var10, 1572864, 24960, 110520);
                    Object objO10 = ra3Var10.O();
                    if (objO10 == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_sun_scaled);
                        r67 r67Var = r67.V;
                        objO10 = qz8.l(new p67(numValueOf, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                        ra3Var10.k0(objO10);
                    }
                    List list = (List) objO10;
                    lu4 lu4VarE2 = nt6.e(nt6.n(ze9.l(iu4Var2, 8.0f, 0.0f, 24.0f, 0.0f), 80.0f), 40.0f);
                    boolean zBooleanValue2 = ((Boolean) qz6Var9.getValue()).booleanValue();
                    ra4 ra4Var = new ra4(new ef1(p58.f(ra3Var10).b), new ef1(p58.f(ra3Var10).q), new ef1(p58.f(ra3Var10).a), new ef1(p58.f(ra3Var10).H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                    boolean zH9 = ra3Var10.h(k81Var) | ra3Var10.f(qz6Var9);
                    Object objO11 = ra3Var10.O();
                    if (zH9 || objO11 == lo8Var) {
                        objO11 = new s61(4, k81Var, qz6Var9);
                        ra3Var10.k0(objO11);
                    }
                    gt9.b(lu4VarE2, list, zBooleanValue2 ? 1 : 0, ra4Var, false, false, false, (z83) objO11, ra3Var10, 0, 112);
                    ra3Var10.p(true);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 16:
                ((Integer) obj2).getClass();
                aj8.a((ex7) obj6, (x83) obj5, (x83) obj4, (ra3) obj, hv9.j(9));
                return mm7Var;
            case 17:
                ((Integer) obj2).getClass();
                ol1.a((of5) obj6, (gi) obj5, (ij1) obj4, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 18:
                ((Integer) obj2).getClass();
                u59.b((lu4) obj6, (rb7) obj5, (ij1) obj4, (ra3) obj, hv9.j(385));
                return mm7Var;
            case 19:
                qz6 qz6Var10 = (qz6) obj6;
                q05 q05Var2 = (q05) obj5;
                xr1 xr1Var = (xr1) obj4;
                ra3 ra3Var11 = (ra3) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    lu4 lu4VarE3 = nt6.e(ze9.k(iu4Var, et1.c, 0.0f, 2), ((ch2) qz6Var10.getValue()).U);
                    f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var11, 48);
                    int iHashCode4 = Long.hashCode(ra3Var11.T);
                    qk5 qk5VarL4 = ra3Var11.l();
                    lu4 lu4VarD4 = x29.d(ra3Var11, lu4VarE3);
                    qk1.h.getClass();
                    ra3Var11.e0();
                    if (ra3Var11.S) {
                        ra3Var11.k(e04Var);
                    } else {
                        ra3Var11.n0();
                    }
                    t58.e(m7a.a0, ra3Var11, f96VarA2);
                    t58.e(m7a.Z, ra3Var11, qk5VarL4);
                    t58.e(m7a.b0, ra3Var11, Integer.valueOf(iHashCode4));
                    t58.d(ra3Var11);
                    t58.e(m7a.Y, ra3Var11, lu4VarD4);
                    boolean zH10 = ra3Var11.h(q05Var2);
                    Object objO12 = ra3Var11.O();
                    if (zH10 || objO12 == lo8Var) {
                        objO12 = new u5(q05Var2, i2);
                        ra3Var11.k0(objO12);
                    }
                    x7a.c((x83) objO12, null, false, null, null, null, null, vp8.a, ra3Var11, 805306368, 510);
                    h5a.b(ra3Var11, new k74(1.0f, true));
                    boolean zH11 = ra3Var11.h(xr1Var);
                    Object objO13 = ra3Var11.O();
                    if (zH11 || objO13 == lo8Var) {
                        objO13 = new rr1(xr1Var, i5);
                        ra3Var11.k0(objO13);
                    }
                    x7a.a((x83) objO13, null, false, null, null, null, null, null, vp8.b, ra3Var11, 805306368, 510);
                    ra3Var11.p(true);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 20:
                ((Integer) obj2).getClass();
                h79.b((dm1) obj6, (jq3) obj5, (z83) obj4, (ra3) obj, hv9.j(7));
                return mm7Var;
            case 21:
                oy4 oy4Var6 = (oy4) obj6;
                nv2 nv2Var = (nv2) obj5;
                av2 av2Var = (av2) obj4;
                ra3 ra3Var12 = (ra3) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (ra3Var12.R(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    int i7 = ((ru2) oy4Var6.getValue()).c;
                    Integer num = ((ru2) oy4Var6.getValue()).d;
                    rv2 rv2Var = nv2Var.b;
                    boolean z9 = rv2Var == rv2.W || rv2Var == rv2.X || rv2Var == rv2.z0 || rv2Var == rv2.g0;
                    int i8 = 1;
                    pd4 pd4VarC = pv2.c(1, z9);
                    boolean zH12 = ra3Var12.h(av2Var);
                    Object objO14 = ra3Var12.O();
                    if (zH12 || objO14 == lo8Var) {
                        objO14 = new fu2(av2Var, i8);
                        ra3Var12.k0(objO14);
                    }
                    z83 z83Var = (z83) objO14;
                    boolean zH13 = ra3Var12.h(av2Var);
                    Object objO15 = ra3Var12.O();
                    if (zH13 || objO15 == lo8Var) {
                        objO15 = new fu2(av2Var, i4);
                        ra3Var12.k0(objO15);
                    }
                    pv2.a(i7, num, pd4VarC, z83Var, (z83) objO15, null, ra3Var12, 0, 32);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 22:
                ((Integer) obj2).getClass();
                ju9.a((hs4) obj6, (gr0) obj5, (ht0) obj4, (ra3) obj, hv9.j(65));
                return mm7Var;
            case 23:
                xj1 xj1Var3 = m7a.Y;
                xj1 xj1Var4 = m7a.b0;
                xj1 xj1Var5 = m7a.Z;
                xj1 xj1Var6 = m7a.a0;
                List<k21> list2 = (List) obj6;
                Set set = (Set) obj5;
                z83 z83Var2 = (z83) obj4;
                ra3 ra3Var13 = (ra3) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (ra3Var13.R(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var13, 0);
                    int iHashCode5 = Long.hashCode(ra3Var13.T);
                    qk5 qk5VarL5 = ra3Var13.l();
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarD5 = x29.d(ra3Var13, iu4Var3);
                    qk1.h.getClass();
                    ra3Var13.e0();
                    if (ra3Var13.S) {
                        ra3Var13.k(e04Var);
                    } else {
                        ra3Var13.n0();
                    }
                    t58.e(xj1Var6, ra3Var13, hh1VarA2);
                    t58.e(xj1Var5, ra3Var13, qk5VarL5);
                    hi0.r(iHashCode5, ra3Var13, xj1Var4, ra3Var13);
                    t58.e(xj1Var3, ra3Var13, lu4VarD5);
                    k2a.b(R.string.dynamic_cards_edit_selected, ra3Var13, 0);
                    Object objO16 = ra3Var13.O();
                    if (objO16 == lo8Var) {
                        vw6 vw6Var = new vw6();
                        for (k21 k21Var7 : list2) {
                            vw6Var.put(Long.valueOf(k21Var7.a), Boolean.valueOf(set.contains(Long.valueOf(k21Var7.a))));
                            xj1Var3 = xj1Var3;
                            xj1Var4 = xj1Var4;
                        }
                        xj1Var = xj1Var3;
                        xj1Var2 = xj1Var4;
                        ra3Var13.k0(vw6Var);
                        obj3 = vw6Var;
                    } else {
                        xj1Var = xj1Var3;
                        xj1Var2 = xj1Var4;
                        obj3 = objO16;
                    }
                    vw6 vw6Var2 = (vw6) obj3;
                    lu4 lu4VarC3 = hi0.c(1.0f, x79.o(iu4Var3, st6.d / 2.0f), false);
                    boolean zH14 = ra3Var13.h(list2);
                    Object objO17 = ra3Var13.O();
                    Object obj7 = objO17;
                    if (zH14 || objO17 == lo8Var) {
                        s61 s61Var = new s61(23, list2, vw6Var2);
                        ra3Var13.k0(s61Var);
                        obj7 = s61Var;
                    }
                    s8a.a(lu4VarC3, null, null, null, null, null, false, null, (z83) obj7, ra3Var13, 0, 510);
                    lu4 lu4VarJ = ze9.j(iu4Var3, 20.0f, 16.0f);
                    f96 f96VarA3 = e96.a(isVar, ro3.e0, ra3Var13, 0);
                    int iHashCode6 = Long.hashCode(ra3Var13.T);
                    qk5 qk5VarL6 = ra3Var13.l();
                    lu4 lu4VarD6 = x29.d(ra3Var13, lu4VarJ);
                    qk1.h.getClass();
                    ra3Var13.e0();
                    if (ra3Var13.S) {
                        ra3Var13.k(e04Var);
                    } else {
                        ra3Var13.n0();
                    }
                    t58.e(xj1Var6, ra3Var13, f96VarA3);
                    t58.e(xj1Var5, ra3Var13, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var13, xj1Var2, ra3Var13);
                    t58.e(xj1Var, ra3Var13, lu4VarD6);
                    jw6 jw6Var = vw6Var2.X;
                    if (jw6Var == null || !jw6Var.U.isEmpty()) {
                        Object it = jw6Var.iterator();
                        while (true) {
                            if (!((h0) it).hasNext()) {
                                z = true;
                            } else if (!((Boolean) ((yz6) it).next()).booleanValue()) {
                                z = false;
                            }
                        }
                    } else {
                        z = true;
                    }
                    boolean zG = ra3Var13.g(z);
                    Object objO18 = ra3Var13.O();
                    Object obj8 = objO18;
                    if (zG || objO18 == lo8Var) {
                        i71 i71Var = new i71(z, vw6Var2, 4);
                        ra3Var13.k0(i71Var);
                        obj8 = i71Var;
                    }
                    x7a.c((x83) obj8, ze9.m(iu4Var3, 0.0f, 0.0f, 16.0f, 0.0f, 11), false, null, null, null, null, i29.c(887562758, new ch3(0, z), ra3Var13), ra3Var13, 805306368, 508);
                    h5a.b(ra3Var13, new k74(1.0f, true));
                    boolean zF = ra3Var13.f(z83Var2);
                    Object objO19 = ra3Var13.O();
                    Object obj9 = objO19;
                    if (zF || objO19 == lo8Var) {
                        dh3 dh3Var = new dh3(z83Var2, vw6Var2, 0);
                        ra3Var13.k0(dh3Var);
                        obj9 = dh3Var;
                    }
                    x7a.a((x83) obj9, null, false, null, null, null, null, null, b19.a, ra3Var13, 805306368, 510);
                    ra3Var13.p(true);
                    ra3Var13.p(true);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case 24:
                wf5 wf5Var = (wf5) obj6;
                bz6 bz6Var = (bz6) obj5;
                ks ksVar = (ks) obj4;
                dc2 dc2Var = (dc2) obj;
                in1 in1Var = (in1) obj2;
                if (in1.h(in1Var.a) == Integer.MAX_VALUE) {
                    yv3.a("LazyVerticalStaggeredGrid's width should be bound by parent.");
                }
                d64 d64Var = d64.U;
                int iH = in1.h(in1Var.a) - dc2Var.W(ze9.f(wf5Var, d64Var) + ze9.g(wf5Var, d64Var));
                int iW = dc2Var.W(ksVar.b());
                int i9 = bz6Var.a;
                int i10 = iH - ((i9 - 1) * iW);
                int i11 = i10 / i9;
                int i12 = i10 % i9;
                int[] iArr = new int[i9];
                int i13 = 0;
                while (i13 < i9) {
                    iArr[i13] = i11 < 0 ? 0 : (i13 < i12 ? 1 : 0) + i11;
                    i13++;
                }
                int[] iArr2 = new int[i9];
                ksVar.k(dc2Var, iH, iArr, d64Var, iArr2);
                return new ds1(18, iArr2, iArr);
            case 25:
                ((Integer) obj2).getClass();
                aaa.a((rb4) obj6, (fc4) obj5, (x83) obj4, (ra3) obj, hv9.j(7));
                return mm7Var;
            case 26:
                rt0 rt0Var = (rt0) obj6;
                m85 m85Var = (m85) obj5;
                qz6 qz6Var11 = (qz6) obj4;
                ra3 ra3Var14 = (ra3) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (ra3Var14.R(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    boolean z10 = rt0Var.m;
                    boolean zD = z10 ? true : oz3.d((Boolean) qz6Var11.getValue(), Boolean.TRUE);
                    boolean zH15 = ra3Var14.h(m85Var);
                    Object objO20 = ra3Var14.O();
                    if (zH15 || objO20 == lo8Var) {
                        objO20 = new s21(m85Var, i2);
                        ra3Var14.k0(objO20);
                    }
                    v1a.a(R.string.use_custom_settings, zD, z10, (z83) objO20, ra3Var14, 0);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                z6 z6Var2 = (z6) obj5;
                oy4 oy4Var7 = (oy4) obj6;
                qz6 qz6Var12 = (qz6) obj4;
                ra3 ra3Var15 = (ra3) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (ra3Var15.R(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    boolean z11 = ((y31) oy4Var7.getValue()).a.w0;
                    boolean zBooleanValue3 = z11 ? true : ((Boolean) qz6Var12.getValue()).booleanValue();
                    boolean zH16 = ra3Var15.h(z6Var2);
                    Object objO21 = ra3Var15.O();
                    if (zH16 || objO21 == lo8Var) {
                        objO21 = new j31(z6Var2, i3);
                        ra3Var15.k0(objO21);
                    }
                    v1a.a(R.string.use_custom_settings, zBooleanValue3, z11, (z83) objO21, ra3Var15, 0);
                } else {
                    ra3Var15.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return a(obj, obj2);
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                t7a.e((gr1) obj6, null, null, new fy0(fFloatValue, (jg6) obj5, (uz4) obj4, (rp1) null), 3);
                return mm7Var;
        }
    }

    public /* synthetic */ e8(int i, oy4 oy4Var, Object obj, Object obj2) {
        this.U = i;
        this.W = obj;
        this.V = oy4Var;
        this.X = obj2;
    }

    public /* synthetic */ e8(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public /* synthetic */ e8(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.U = i2;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }
}
