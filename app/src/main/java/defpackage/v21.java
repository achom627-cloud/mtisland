package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v21 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ v21(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.W = obj;
        this.V = obj2;
        this.X = obj3;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        a17 a17Var = (a17) this.W;
        c17 c17Var = (c17) this.V;
        q05 q05Var = (q05) this.X;
        s70 s70Var = (s70) obj;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        s70Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ra3Var.f(s70Var) ? 4 : 2;
        }
        if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
            boolean z = !oz3.d(a17Var, new a17());
            boolean zH = ra3Var.h(c17Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new t07(c17Var, 0);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean zH2 = ra3Var.h(q05Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new ak4(q05Var, 19);
                ra3Var.k0(objO2);
            }
            u5a.a(s70Var, z, x83Var, (x83) objO2, ra3Var, iIntValue & 14);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        js jsVar = i18.c;
        int i2 = 5;
        iu4 iu4Var = iu4.b;
        int i3 = 2;
        e04 e04Var = u64.M0;
        int i4 = 3;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.X;
        Object obj5 = this.V;
        Object obj6 = this.W;
        switch (i) {
            case 0:
                pg1 pg1Var = (pg1) obj6;
                qz6 qz6Var = (qz6) obj5;
                qz6 qz6Var2 = (qz6) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    lu4 lu4VarD = s27.d(ln8.e(r48.d(nt6.e(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, 8.0f, 16.0f, 0.0f), 64.0f), ef1.b, t86.a(100)), t86.a(100)), st6.t, ((hn4) ra3Var.j(jn4.a)).a.B, t86.a(100));
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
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
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    boolean zE = ra3Var.e(((y31) qz6Var.getValue()).a.u) | ra3Var.f(pg1Var);
                    Object objO = ra3Var.O();
                    if (zE || objO == lo8Var) {
                        objO = pg1Var.d(Long.valueOf(((y31) qz6Var.getValue()).a.u));
                        ra3Var.k0(objO);
                    }
                    hf1 hf1Var = (hf1) objO;
                    long jC = hf1Var.c(((n31) qz6Var2.getValue()).b);
                    vm0.a();
                    qz6 qz6VarB = at6.b(jC, u2a.f(350, 0, null, 6), null, ra3Var, 0, 12);
                    long jD = hf1Var.d(((n31) qz6Var2.getValue()).b);
                    vm0.a();
                    qz6 qz6VarB2 = at6.b(jD, u2a.f(350, 0, null, 6), null, ra3Var, 0, 12);
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new ib4(5);
                        ra3Var.k0(objO2);
                    }
                    cp5 cp5Var = new cp5(26400L, 120000L, (z83) objO2);
                    xz2 xz2Var = nt6.c;
                    k21 k21Var = ((y31) qz6Var.getValue()).a;
                    long j = ((ef1) qz6VarB.getValue()).a;
                    long j2 = ((ef1) qz6VarB2.getValue()).a;
                    g77 g77Var = k21.h1;
                    be9.c(xz2Var, k21Var, cp5Var, true, 20.0f, j, j2, ra3Var, 3654);
                    ra3Var.p(true);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                qz6 qz6Var3 = (qz6) obj5;
                cl4 cl4Var = (cl4) obj6;
                e6 e6Var = (e6) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k21 k21Var2 = ((y31) qz6Var3.getValue()).a;
                    boolean zH = ra3Var2.h(cl4Var);
                    Object objO3 = ra3Var2.O();
                    if (zH || objO3 == lo8Var) {
                        objO3 = new y5(cl4Var, 0);
                        ra3Var2.k0(objO3);
                    }
                    x83 x83Var = (x83) objO3;
                    boolean zH2 = ra3Var2.h(e6Var);
                    Object objO4 = ra3Var2.O();
                    if (zH2 || objO4 == lo8Var) {
                        objO4 = new x5(e6Var, 6);
                        ra3Var2.k0(objO4);
                    }
                    z83 z83Var = (z83) objO4;
                    boolean zH3 = ra3Var2.h(e6Var);
                    Object objO5 = ra3Var2.O();
                    if (zH3 || objO5 == lo8Var) {
                        objO5 = new x5(e6Var, 7);
                        ra3Var2.k0(objO5);
                    }
                    g77 g77Var2 = k21.h1;
                    c5a.a(iu4.b, k21Var2, x83Var, z83Var, (z83) objO5, ra3Var2, 70);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                qz6 qz6Var4 = (qz6) obj5;
                dt7 dt7Var = (dt7) obj6;
                j7 j7Var = (j7) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    y31 y31Var = (y31) qz6Var4.getValue();
                    boolean zH4 = ra3Var3.h(dt7Var) | ra3Var3.h(j7Var);
                    Object objO6 = ra3Var3.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new n(i3, dt7Var, j7Var);
                        ra3Var3.k0(objO6);
                    }
                    z83 z83Var2 = (z83) objO6;
                    boolean zH5 = ra3Var3.h(j7Var);
                    Object objO7 = ra3Var3.O();
                    if (zH5 || objO7 == lo8Var) {
                        objO7 = new b7(j7Var, 10);
                        ra3Var3.k0(objO7);
                    }
                    r3a.a(iu4.b, y31Var, z83Var2, (x83) objO7, ra3Var3, (y31.c << 3) | 6);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                lq lqVar = (lq) obj6;
                oq oqVar = (oq) obj5;
                wf5 wf5Var = (wf5) obj4;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    fg1 fg1Var = ((hn4) ra3Var4.j(jn4.a)).a;
                    u65 u65Var = new u65(fg1Var.h, fg1Var.i, fg1Var.g, fg1Var.f);
                    String strC = p6a.c(R.string.hint_title, ra3Var4);
                    String strC2 = p6a.c(lqVar.W, ra3Var4);
                    boolean zH6 = ra3Var4.h(oqVar) | ra3Var4.d(lqVar.ordinal());
                    Object objO8 = ra3Var4.O();
                    if (zH6 || objO8 == lo8Var) {
                        objO8 = new p3(9, oqVar, lqVar);
                        ra3Var4.k0(objO8);
                    }
                    l59.b(u65Var, R.drawable.ic_hint_sparkle, strC, strC2, null, (x83) objO8, null, wf5Var, ra3Var4, 0, 80);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                o90 o90Var = (o90) obj5;
                ch6 ch6Var = (ch6) obj4;
                if (obj6 != q90.l) {
                    l79.b(o90Var.V, obj6, ((bh6) ch6Var).U);
                }
                return mm7Var;
            case 5:
                oy4 oy4Var = (oy4) obj6;
                oy4 oy4Var2 = (oy4) obj5;
                oy4 oy4Var3 = (oy4) obj4;
                u70 u70Var = (u70) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var5.f(u70Var) ? 4 : 2;
                }
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    g21 g21Var = (g21) oy4Var.getValue();
                    Object objO9 = ra3Var5.O();
                    if (objO9 == lo8Var) {
                        objO9 = new sh(oy4Var2, 7);
                        ra3Var5.k0(objO9);
                    }
                    z83 z83Var3 = (z83) objO9;
                    Object objO10 = ra3Var5.O();
                    if (objO10 == lo8Var) {
                        objO10 = new sh(oy4Var3, 8);
                        ra3Var5.k0(objO10);
                    }
                    f58.b(u70Var, g21Var, z83Var3, (z83) objO10, ra3Var5, (iIntValue5 & 14) | 3456);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 6:
                er3 er3Var = (er3) obj6;
                x6 x6Var = (x6) obj5;
                oy4 oy4Var4 = (oy4) obj4;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    er3 er3Var2 = ((y31) oy4Var4.getValue()).a.N;
                    boolean zH7 = ra3Var6.h(x6Var);
                    Object objO11 = ra3Var6.O();
                    if (zH7 || objO11 == lo8Var) {
                        objO11 = new b31(x6Var, 13);
                        ra3Var6.k0(objO11);
                    }
                    z83 z83Var4 = (z83) objO11;
                    boolean zH8 = ra3Var6.h(x6Var);
                    Object objO12 = ra3Var6.O();
                    if (zH8 || objO12 == lo8Var) {
                        objO12 = new b31(x6Var, 14);
                        ra3Var6.k0(objO12);
                    }
                    a3a.a(R.string.player_buttons_shape, er3Var2, er3Var, z83Var4, (z83) objO12, false, ra3Var6, 1572870, 0);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 7:
                fg1 fg1Var2 = (fg1) obj6;
                dt7 dt7Var2 = (dt7) obj5;
                x83 x83Var2 = (x83) obj4;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode2 = Long.hashCode(ra3Var7.T);
                    qk5 qk5VarL2 = ra3Var7.l();
                    lu4 lu4VarD3 = x29.d(ra3Var7, iu4Var);
                    qk1.h.getClass();
                    ra3Var7.e0();
                    if (ra3Var7.S) {
                        ra3Var7.k(e04Var);
                    } else {
                        ra3Var7.n0();
                    }
                    t58.e(m7a.a0, ra3Var7, sn4VarD);
                    t58.e(m7a.Z, ra3Var7, qk5VarL2);
                    t58.e(m7a.b0, ra3Var7, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var7);
                    t58.e(m7a.Y, ra3Var7, lu4VarD3);
                    long j3 = fg1Var2.h;
                    long j4 = fg1Var2.i;
                    i07 i07Var = jn4.a;
                    lq3 lq3Var = new lq3(j3, j4, ((hn4) ra3Var7.j(i07Var)).a.F, ((hn4) ra3Var7.j(i07Var)).a.s);
                    s86 s86Var = t86.a;
                    lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
                    int i5 = st6.a;
                    lu4 lu4VarE = ln8.e(nt6.i(lu4VarK, 48.0f), s86Var);
                    float f = gn1.a;
                    lu4 lu4VarA = s1a.a(lu4VarE, 1.0f);
                    boolean zH9 = ra3Var7.h(dt7Var2) | ra3Var7.f(x83Var2);
                    Object objO13 = ra3Var7.O();
                    if (zH9 || objO13 == lo8Var) {
                        objO13 = new b51(dt7Var2, x83Var2, 1);
                        ra3Var7.k0(objO13);
                    }
                    r4a.b((x83) objO13, lu4VarA, false, lq3Var, null, s86Var, ep8.a, ra3Var7, 1572864, 20);
                    ra3Var7.a0(-2258143);
                    ra3Var7.p(false);
                    ra3Var7.p(true);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 8:
                pi3 pi3Var = (pi3) obj6;
                vi3 vi3Var = (vi3) obj5;
                oy4 oy4Var5 = (oy4) obj4;
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var8, 0);
                    int iHashCode3 = Long.hashCode(ra3Var8.T);
                    qk5 qk5VarL3 = ra3Var8.l();
                    lu4 lu4VarD4 = x29.d(ra3Var8, lu4VarC);
                    qk1.h.getClass();
                    ra3Var8.e0();
                    if (ra3Var8.S) {
                        ra3Var8.k(e04Var);
                    } else {
                        ra3Var8.n0();
                    }
                    t58.e(m7a.a0, ra3Var8, hh1VarA);
                    t58.e(m7a.Z, ra3Var8, qk5VarL3);
                    t58.e(m7a.b0, ra3Var8, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var8);
                    t58.e(m7a.Y, ra3Var8, lu4VarD4);
                    lu4 lu4VarM = ze9.m(iu4Var2, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    pi3.X.getClass();
                    boolean z = pi3Var != pi3.Y;
                    boolean zH10 = ra3Var8.h(vi3Var);
                    Object objO14 = ra3Var8.O();
                    if (zH10 || objO14 == lo8Var) {
                        objO14 = new zy2(i2, vi3Var, oy4Var5);
                        ra3Var8.k0(objO14);
                    }
                    wf7.a(lu4VarM, R.string.haptic_level_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO14, false), null, null, ra3Var8, 0, 24);
                    Object objO15 = ra3Var8.O();
                    if (objO15 == lo8Var) {
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_haptic_level_off);
                        Integer numValueOf2 = Integer.valueOf(R.string.haptic_level_off);
                        r67 r67Var = r67.U;
                        objO15 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_haptic_level_light), Integer.valueOf(R.string.haptic_level_light), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_haptic_level_medium), Integer.valueOf(R.string.haptic_level_medium), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_haptic_level_strong), Integer.valueOf(R.string.haptic_level_strong), null, r67Var, null, null, null, 500));
                        ra3Var8.k0(objO15);
                    }
                    List list = (List) objO15;
                    lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i6 = st6.a;
                    lu4 lu4VarE2 = nt6.e(lu4VarC2, 72.0f);
                    int iIndexOf = ti3.a.indexOf(pi3Var);
                    int i7 = iIndexOf < 0 ? 0 : iIndexOf;
                    ra4 ra4VarC = s7a.c(0, ra3Var8, true);
                    boolean zD = ra3Var8.d(pi3Var == null ? -1 : pi3Var.ordinal()) | ra3Var8.h(vi3Var);
                    Object objO16 = ra3Var8.O();
                    if (zD || objO16 == lo8Var) {
                        objO16 = new ni(20, pi3Var, vi3Var, oy4Var5);
                        ra3Var8.k0(objO16);
                    }
                    gt9.b(lu4VarE2, list, i7, ra4VarC, false, false, false, (z83) objO16, ra3Var8, 0, 112);
                    ra3Var8.p(true);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 9:
                m85 m85Var = (m85) obj6;
                qz6 qz6Var5 = (qz6) obj5;
                qz6 qz6Var6 = (qz6) obj4;
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var9, 0);
                    int iHashCode4 = Long.hashCode(ra3Var9.T);
                    qk5 qk5VarL4 = ra3Var9.l();
                    lu4 lu4VarD5 = x29.d(ra3Var9, iu4Var);
                    qk1.h.getClass();
                    ra3Var9.e0();
                    if (ra3Var9.S) {
                        ra3Var9.k(e04Var);
                    } else {
                        ra3Var9.n0();
                    }
                    t58.e(m7a.a0, ra3Var9, hh1VarA2);
                    t58.e(m7a.Z, ra3Var9, qk5VarL4);
                    t58.e(m7a.b0, ra3Var9, Integer.valueOf(iHashCode4));
                    t58.d(ra3Var9);
                    t58.e(m7a.Y, ra3Var9, lu4VarD5);
                    boolean zH11 = ra3Var9.h(m85Var);
                    Object objO17 = ra3Var9.O();
                    if (zH11 || objO17 == lo8Var) {
                        objO17 = new t21(m85Var, 13);
                        ra3Var9.k0(objO17);
                    }
                    x83 x83Var3 = (x83) objO17;
                    boolean zBooleanValue = ((Boolean) qz6Var5.getValue()).booleanValue();
                    boolean zH12 = ra3Var9.h(m85Var);
                    Object objO18 = ra3Var9.O();
                    if (zH12 || objO18 == lo8Var) {
                        objO18 = new s21(m85Var, 17);
                        ra3Var9.k0(objO18);
                    }
                    k58.e(R.string.settings_capsule_shizuku, x83Var3, qz8.k(new tm7(R.string.notifications_hide_system_popups, R.string.notifications_hide_system_popups_description, (z83) objO18, zBooleanValue, false)), ra3Var9, 512);
                    er6 er6Var = (er6) qz6Var6.getValue();
                    boolean zBooleanValue2 = ((Boolean) qz6Var5.getValue()).booleanValue();
                    boolean zH13 = ra3Var9.h(m85Var);
                    Object objO19 = ra3Var9.O();
                    if (zH13 || objO19 == lo8Var) {
                        objO19 = new t21(m85Var, 14);
                        ra3Var9.k0(objO19);
                    }
                    p3a.a(er6Var, zBooleanValue2, (x83) objO19, ra3Var9, 0, 0);
                    ra3Var9.p(true);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 10:
                q05 q05Var = (q05) obj6;
                qc3 qc3Var = (qc3) obj5;
                xc3 xc3Var = (xc3) obj4;
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    boolean zH14 = ra3Var10.h(q05Var) | ra3Var10.h(qc3Var);
                    Object objO20 = ra3Var10.O();
                    if (zH14 || objO20 == lo8Var) {
                        objO20 = new vb3(q05Var, qc3Var, i4);
                        ra3Var10.k0(objO20);
                    }
                    xq7.c((x83) objO20, ra3Var10, 0);
                    b4 b4Var = new b4(3);
                    boolean zH15 = ra3Var10.h(qc3Var);
                    Object objO21 = ra3Var10.O();
                    if (zH15 || objO21 == lo8Var) {
                        objO21 = new p1(qc3Var, 13);
                        ra3Var10.k0(objO21);
                    }
                    cl4 cl4VarQ = pz9.q(b4Var, (z83) objO21, ra3Var10, 0);
                    String str = xc3Var.o;
                    boolean zH16 = ra3Var10.h(cl4VarQ);
                    Object objO22 = ra3Var10.O();
                    if (zH16 || objO22 == lo8Var) {
                        objO22 = new y5(cl4VarQ, 2);
                        ra3Var10.k0(objO22);
                    }
                    x83 x83Var4 = (x83) objO22;
                    boolean zH17 = ra3Var10.h(qc3Var);
                    Object objO23 = ra3Var10.O();
                    if (zH17 || objO23 == lo8Var) {
                        objO23 = new p1(qc3Var, 14);
                        ra3Var10.k0(objO23);
                    }
                    u1a.b(iu4.b, str, x83Var4, (z83) objO23, ra3Var10, 6);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 11:
                qz6 qz6Var7 = (qz6) obj5;
                wn6 wn6Var = (wn6) obj6;
                cl4 cl4Var2 = (cl4) obj4;
                q74 q74Var = (q74) obj;
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ra3Var11.f(q74Var) ? 4 : 2;
                }
                if (ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    hh1 hh1VarA3 = gh1.a(jsVar, ro3.h0, ra3Var11, 0);
                    int iHashCode5 = Long.hashCode(ra3Var11.T);
                    qk5 qk5VarL5 = ra3Var11.l();
                    iu4 iu4Var3 = iu4.b;
                    lu4 lu4VarD6 = x29.d(ra3Var11, iu4Var3);
                    qk1.h.getClass();
                    ra3Var11.e0();
                    if (ra3Var11.S) {
                        ra3Var11.k(e04Var);
                    } else {
                        ra3Var11.n0();
                    }
                    t58.e(m7a.a0, ra3Var11, hh1VarA3);
                    t58.e(m7a.Z, ra3Var11, qk5VarL5);
                    t58.e(m7a.b0, ra3Var11, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var11);
                    t58.e(m7a.Y, ra3Var11, lu4VarD6);
                    lu4 lu4VarM2 = ze9.m(nt6.p(nt6.c(iu4Var3, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC3 = p6a.c(R.string.backup_title, ra3Var11);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC3, lu4VarM2, ((hn4) ra3Var11.j(i07Var2)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var11.j(i07Var2)).b.h, ra3Var11, 0, 0, 131064);
                    lu4 lu4VarB = q74.b(q74Var, ze9.m(iu4Var3, 0.0f, 14.0f, 0.0f, 0.0f, 13));
                    float f2 = st6.f;
                    lu4 lu4VarF = nt6.f(lu4VarB, f2, Float.NaN);
                    boolean zBooleanValue3 = ((Boolean) qz6Var7.getValue()).booleanValue();
                    sq1 sq1Var = sq1.V;
                    boolean zH18 = ra3Var11.h(wn6Var);
                    Object objO24 = ra3Var11.O();
                    if (zH18 || objO24 == lo8Var) {
                        objO24 = new pn6(wn6Var, i2);
                        ra3Var11.k0(objO24);
                    }
                    x83 x83Var5 = (x83) objO24;
                    boolean zH19 = ra3Var11.h(wn6Var);
                    Object objO25 = ra3Var11.O();
                    if (zH19 || objO25 == lo8Var) {
                        objO25 = new pn6(wn6Var, 6);
                        ra3Var11.k0(objO25);
                    }
                    m2a.d(lu4VarF, zBooleanValue3, true, false, R.drawable.ic_download, R.string.backup_save_title, R.string.backup_save_description, sq1Var, x83Var5, (x83) objO25, dx2.TEAL, ra3Var11, 113249664, 48);
                    lu4 lu4VarF2 = nt6.f(q74.b(q74Var, ze9.m(iu4Var3, 0.0f, 2.0f, 0.0f, 0.0f, 13)), f2, Float.NaN);
                    boolean zBooleanValue4 = ((Boolean) qz6Var7.getValue()).booleanValue();
                    sq1 sq1Var2 = sq1.X;
                    boolean zH20 = ra3Var11.h(wn6Var);
                    Object objO26 = ra3Var11.O();
                    if (zH20 || objO26 == lo8Var) {
                        objO26 = new pn6(wn6Var, 7);
                        ra3Var11.k0(objO26);
                    }
                    x83 x83Var6 = (x83) objO26;
                    boolean zH21 = ra3Var11.h(cl4Var2);
                    Object objO27 = ra3Var11.O();
                    if (zH21 || objO27 == lo8Var) {
                        objO27 = new y5(cl4Var2, 3);
                        ra3Var11.k0(objO27);
                    }
                    m2a.d(lu4VarF2, zBooleanValue4, true, false, R.drawable.ic_backup_restore, R.string.backup_restore_title, R.string.backup_restore_description, sq1Var2, x83Var6, (x83) objO27, dx2.GREEN, ra3Var11, 113249664, 48);
                    ra3Var11.p(true);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 12:
                q74 q74Var2 = (q74) obj6;
                qz6 qz6Var8 = (qz6) obj5;
                Context context = (Context) obj4;
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var12.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    hh1 hh1VarA4 = gh1.a(jsVar, ro3.h0, ra3Var12, 0);
                    int iHashCode6 = Long.hashCode(ra3Var12.T);
                    qk5 qk5VarL6 = ra3Var12.l();
                    lu4 lu4VarD7 = x29.d(ra3Var12, iu4Var);
                    qk1.h.getClass();
                    ra3Var12.e0();
                    if (ra3Var12.S) {
                        ra3Var12.k(e04Var);
                    } else {
                        ra3Var12.n0();
                    }
                    t58.e(m7a.a0, ra3Var12, hh1VarA4);
                    t58.e(m7a.Z, ra3Var12, qk5VarL6);
                    t58.e(m7a.b0, ra3Var12, Integer.valueOf(iHashCode6));
                    t58.d(ra3Var12);
                    t58.e(m7a.Y, ra3Var12, lu4VarD7);
                    lu4 lu4VarM3 = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 8.0f, 22.0f, 0.0f, 0.0f, 12);
                    String strC4 = p6a.c(R.string.app_settings_title_battery_warning, ra3Var12);
                    i07 i07Var3 = jn4.a;
                    nc7.b(strC4, lu4VarM3, ((hn4) ra3Var12.j(i07Var3)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var12.j(i07Var3)).b.h, ra3Var12, 0, 0, 131064);
                    lu4 lu4VarM4 = ze9.m(nt6.f(q74.b(q74Var2, iu4Var), st6.f, Float.NaN), 0.0f, 14.0f, 0.0f, 0.0f, 13);
                    boolean zBooleanValue5 = ((Boolean) qz6Var8.getValue()).booleanValue();
                    sq1 sq1Var3 = sq1.Y;
                    Object objO28 = ra3Var12.O();
                    if (objO28 == lo8Var) {
                        objO28 = new gg1(2);
                        ra3Var12.k0(objO28);
                    }
                    x83 x83Var7 = (x83) objO28;
                    boolean zH22 = ra3Var12.h(context);
                    Object objO29 = ra3Var12.O();
                    if (zH22 || objO29 == lo8Var) {
                        objO29 = new v1(context, 13);
                        ra3Var12.k0(objO29);
                    }
                    m2a.d(lu4VarM4, zBooleanValue5, false, false, R.drawable.ic_battery_optimization, R.string.app_settings_app_battery_optimization, R.string.app_settings_app_battery_optimization_description, sq1Var3, x83Var7, (x83) objO29, dx2.YELLOW, ra3Var12, 918556032, 48);
                    ra3Var12.p(true);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 13:
                os6 os6Var = (os6) obj6;
                qz6 qz6Var9 = (qz6) obj5;
                qz6 qz6Var10 = (qz6) obj4;
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((s70) obj).getClass();
                if (ra3Var13.R(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    Object objO30 = ra3Var13.O();
                    if (objO30 == lo8Var) {
                        objO30 = new gs6(qz6Var9, 1);
                        ra3Var13.k0(objO30);
                    }
                    x3a.b(os6Var, (x83) objO30, ((Boolean) qz6Var10.getValue()).booleanValue(), ra3Var13, 48);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case 14:
                return a(obj, obj2, obj3);
            case 15:
                l07 l07Var = (l07) obj6;
                a17 a17Var = (a17) obj5;
                c17 c17Var = (c17) obj4;
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var14.R(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    ln4.b(Integer.valueOf(l07Var.ordinal()), nt6.c(iu4Var, 1.0f), new g1(27), null, "statusBarTab", null, i29.c(-1237380305, new kd6(i4, a17Var, c17Var), ra3Var14), ra3Var14, 1597488, 40);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            default:
                ih1 ih1Var = (ih1) obj6;
                qz6 qz6Var11 = (qz6) obj5;
                uf7 uf7Var = (uf7) obj4;
                ra3 ra3Var15 = (ra3) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var15.R(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    do4.b(ih1Var, !((Boolean) qz6Var11.getValue()).booleanValue(), null, null, null, null, i29.c(-1337706782, new lq6(i2, uf7Var), ra3Var15), ra3Var15, 1572864, 30);
                } else {
                    ra3Var15.U();
                }
                return mm7Var;
        }
    }

    public /* synthetic */ v21(qz6 qz6Var, Object obj, Object obj2, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = obj;
        this.X = obj2;
    }
}
