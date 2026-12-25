package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d71 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ d71(ij1 ij1Var, int i, Object obj) {
        this.U = 1;
        this.V = ij1Var;
        this.W = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        s86 s86Var = (s86) this.V;
        al4 al4Var = (al4) this.W;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((nl) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            lu4 lu4VarE = ln8.e(ze9.m(nt6.e(nt6.p(iu4.b, 3), st6.h), 0.0f, 0.0f, 16.0f, 0.0f, 11), s86Var);
            boolean zH = ra3Var.h(al4Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new bk4(al4Var, 5);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = u58.b(lu4VarE, false, null, null, (x83) objO, 15);
            i07 i07Var = jn4.a;
            nc7.b(p6a.c(R.string.main_screen_unlock_pro, ra3Var), j33.f(nt6.p(ze9.k(r48.d(lu4VarB, ((hn4) ra3Var.j(i07Var)).a.j, s86Var), 16.0f, 0.0f, 2), 2)), ((hn4) ra3Var.j(i07Var)).a.k, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.m, ra3Var, 0, 0, 131064);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) this.V;
        bx4 bx4Var = (bx4) this.W;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        int i = 0;
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zH = ra3Var.h(bx4Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new nw4(bx4Var, i);
                ra3Var.k0(objO);
            }
            v1a.a(R.string.dynamic_cards_side_bubbles, true, zBooleanValue, (z83) objO, ra3Var, 48);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        bx4 bx4Var = (bx4) this.V;
        qz6 qz6Var = (qz6) this.W;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            ls6 ls6Var = (ls6) qz6Var.getValue();
            boolean zH = ra3Var.h(bx4Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new nw4(bx4Var, 3);
                ra3Var.k0(objO);
            }
            p09.d(ls6Var, (z83) objO, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    private final Object i(Object obj, Object obj2, Object obj3) {
        q6 q6Var = (q6) this.V;
        qz6 qz6Var = (qz6) this.W;
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((q74) obj).getClass();
        int i = 1;
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean z = ((y31) qz6Var.getValue()).a.g1 == x25.U;
            int i2 = ((y31) qz6Var.getValue()).a.f1;
            boolean zG = ra3Var.g(((y31) qz6Var.getValue()).a.d0) | ra3Var.g(z) | ra3Var.d(i2);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zG || objO == lo8Var) {
                int i3 = 3;
                objO = qz8.l(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new o21(q6Var, i3)), new tm7(R.string.net_speed_use_bits, R.string.net_speed_use_bits_description, z, false, true, new lt1(q6Var, i2, i3)));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            wm8.a(q6Var, ra3Var, 8);
            x25 x25Var = ((y31) qz6Var.getValue()).a.g1;
            boolean zH = ra3Var.h(q6Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new o21(q6Var, 4);
                ra3Var.k0(objO2);
            }
            m58.c(i2, x25Var, (z83) objO2, ra3Var, 0);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new gg1(2);
                ra3Var.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            boolean zH2 = ra3Var.h(q6Var);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == lo8Var) {
                objO4 = new n21(q6Var, 6);
                ra3Var.k0(objO4);
            }
            k58.e(R.string.set_up_applications_title, x83Var, qz8.k(new sm7(R.string.add_card_set_up_apps, R.string.net_speed_apps_description, (x83) objO4, null, Integer.valueOf(R.drawable.ic_android_mini_24), null, 104)), ra3Var, 560);
            boolean zH3 = ra3Var.h(q6Var) | ra3Var.d(i2);
            Object objO5 = ra3Var.O();
            if (zH3 || objO5 == lo8Var) {
                objO5 = new ht1(q6Var, i2, i);
                ra3Var.k0(objO5);
            }
            k58.e(R.string.add_slider_vibration_behaviour, (x83) objO5, list, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        float f;
        int i = this.U;
        int i2 = 3;
        int i3 = 8;
        int i4 = 2;
        int i5 = 4;
        int i6 = 6;
        iu4 iu4Var = iu4.b;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.W;
        Object obj5 = this.V;
        int i7 = 1;
        boolean z = false;
        char c = 0;
        switch (i) {
            case 0:
                hp0 hp0Var = (hp0) obj5;
                ic1 ic1Var = (ic1) obj4;
                u70 u70Var = (u70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(u70Var) ? 4 : 2;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
                    long j = u70Var.b;
                    boolean zD = ra3Var.d(in1.h(j)) | ra3Var.d(in1.g(j)) | ra3Var.f(dc2Var);
                    Object objO = ra3Var.O();
                    if (zD || objO == lo8Var) {
                        float fC = dc2Var.C(16.0f);
                        float f2 = fC * 2.0f;
                        float fH = in1.h(j) - f2;
                        float fG = in1.g(j) - f2;
                        float fC2 = dc2Var.C(32.0f) * 0.974f;
                        float f3 = gn1.a;
                        rs1 rs1Var = new rs1(fC, fC, fH, fG, fC2, 0.6f, 8.0f, false);
                        float fC3 = dc2Var.C(48.0f);
                        float fC4 = dc2Var.C(24.0f);
                        ch5 ch5Var = new ch5(rs1Var, new rs1(uq1.x(fH, fC3, 2.0f, fC), dc2Var.C(10.0f) + fC, fC3, fC4, fC4 / 2.0f, 0.0f, false, 96));
                        ra3Var.k0(ch5Var);
                        objO = ch5Var;
                    }
                    ch5 ch5Var2 = (ch5) objO;
                    boolean zH = ra3Var.h(ch5Var2);
                    Object objO2 = ra3Var.O();
                    Object obj6 = objO2;
                    if (zH || objO2 == lo8Var) {
                        e71 e71Var = new e71(ch5Var2, 0);
                        ra3Var.k0(e71Var);
                        obj6 = e71Var;
                    }
                    x83 x83Var = (x83) obj6;
                    boolean zH2 = ra3Var.h(ch5Var2);
                    Object objO3 = ra3Var.O();
                    Object obj7 = objO3;
                    if (zH2 || objO3 == lo8Var) {
                        e71 e71Var2 = new e71(ch5Var2, 1);
                        ra3Var.k0(e71Var2);
                        obj7 = e71Var2;
                    }
                    f58.j(x83Var, (x83) obj7, hp0Var, ic1Var, false, nt6.c, false, false, false, null, null, null, null, null, null, bp8.a, ra3Var, 221184, 196608, 32704);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                ij1 ij1Var = (ij1) obj5;
                q74 q74Var = (q74) obj;
                boolean z2 = true;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                q74Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(q74Var) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18) {
                    z2 = false;
                }
                if (ra3Var2.R(iIntValue2 & 1, z2)) {
                    ij1Var.o(q74Var, ze9.m(nt6.p(nt6.c(q74.a(q74Var, iu4Var), 1.0f), 3), 16.0f, 16.0f, 16.0f, 0.0f, 8), this.W, ra3Var2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 2:
                s70 s70Var = (s70) obj5;
                q05 q05Var = (q05) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    lu4 lu4VarA = s70Var.a(iu4Var, ro3.c0);
                    Integer numValueOf = Integer.valueOf(R.drawable.ic_big_check);
                    boolean zH3 = ra3Var3.h(q05Var);
                    Object objO4 = ra3Var3.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new u5(q05Var, z ? 1 : 0);
                        ra3Var3.k0(objO4);
                    }
                    z5a.a(lu4VarA, numValueOf, R.string.settings_done, (x83) objO4, null, ra3Var3, 0, 16);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 3:
                sd6 sd6Var = (sd6) obj5;
                j7 j7Var = (j7) obj4;
                s70 s70Var2 = (s70) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                s70Var2.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var4.f(s70Var2) ? 4 : 2;
                }
                if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    lu4 lu4VarA2 = s70Var2.a(ze9.i(iu4Var, 20.0f + (((Configuration) ra3Var4.j(id.a)).orientation == 1 ? sd6Var.j : 0.0f)), ro3.c0);
                    Integer numValueOf2 = Integer.valueOf(R.drawable.ic_big_check);
                    boolean zH4 = ra3Var4.h(j7Var);
                    Object objO5 = ra3Var4.O();
                    if (zH4 || objO5 == lo8Var) {
                        objO5 = new b7(j7Var, z ? 1 : 0);
                        ra3Var4.k0(objO5);
                    }
                    z5a.a(lu4VarA2, numValueOf2, R.string.settings_done, (x83) objO5, null, ra3Var4, 0, 16);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 4:
                sd6 sd6Var2 = (sd6) obj5;
                w7 w7Var = (w7) obj4;
                s70 s70Var3 = (s70) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                s70Var3.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var5.f(s70Var3) ? 4 : 2;
                }
                if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    lu4 lu4VarA3 = s70Var3.a(ze9.i(iu4Var, 20.0f + (((Configuration) ra3Var5.j(id.a)).orientation == 1 ? sd6Var2.j : 0.0f)), ro3.c0);
                    Integer numValueOf3 = Integer.valueOf(R.drawable.ic_big_check);
                    boolean zH5 = ra3Var5.h(w7Var);
                    Object objO6 = ra3Var5.O();
                    if (zH5 || objO6 == lo8Var) {
                        objO6 = new k7(w7Var, i5);
                        ra3Var5.k0(objO6);
                    }
                    z5a.a(lu4VarA3, numValueOf3, R.string.settings_done, (x83) objO6, null, ra3Var5, 0, 16);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 5:
                k21 k21Var = (k21) obj5;
                l8 l8Var = (l8) obj4;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    int i8 = k21Var.j0;
                    boolean zH6 = ra3Var6.h(l8Var);
                    Object objO7 = ra3Var6.O();
                    if (zH6 || objO7 == lo8Var) {
                        objO7 = new h8(l8Var, i6);
                        ra3Var6.k0(objO7);
                    }
                    zw3.a(i8, (z83) objO7, ra3Var6, 0);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 6:
                l8 l8Var2 = (l8) obj5;
                qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean zG = ra3Var7.g(((y31) qz6Var.getValue()).a.d0);
                    Object objO8 = ra3Var7.O();
                    if (zG || objO8 == lo8Var) {
                        objO8 = qz8.k(new tm7(R.string.vibration_settings, -1, ((y31) qz6Var.getValue()).a.d0, true, true, new h8(l8Var2, i7)));
                        ra3Var7.k0(objO8);
                    }
                    List list = (List) objO8;
                    wm8.a(l8Var2, ra3Var7, 8);
                    boolean zH7 = ra3Var7.h(l8Var2);
                    Object objO9 = ra3Var7.O();
                    if (zH7 || objO9 == lo8Var) {
                        objO9 = new d8(l8Var2, 5);
                        ra3Var7.k0(objO9);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO9, list, ra3Var7, 0);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 7:
                d64 d64Var = (d64) obj5;
                ij1 ij1Var2 = (ij1) obj4;
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                if (ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    e39.a(ol1.n.a(d64Var), ij1Var2, ra3Var8, 8);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 8:
                l79.b((z83) obj5, obj4, (xq1) obj3);
                return mm7Var;
            case 9:
                qz6 qz6Var2 = (qz6) obj5;
                y31 y31Var = (y31) obj4;
                ra3 ra3Var9 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((s70) obj).getClass();
                if (ra3Var9.R(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    boolean zF = ra3Var9.f(qz6Var2);
                    Object objO10 = ra3Var9.O();
                    if (zF || objO10 == lo8Var) {
                        objO10 = new yu(qz6Var2, 29);
                        ra3Var9.k0(objO10);
                    }
                    x83 x83Var2 = (x83) objO10;
                    x83Var2.getClass();
                    lu4 lu4VarD = ia9.d(iu4Var, new kq0(z ? 1 : 0, x83Var2));
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var9.T);
                    qk5 qk5VarL = ra3Var9.l();
                    lu4 lu4VarD2 = x29.d(ra3Var9, lu4VarD);
                    qk1.h.getClass();
                    ra3Var9.e0();
                    if (ra3Var9.S) {
                        ra3Var9.k(u64.M0);
                    } else {
                        ra3Var9.n0();
                    }
                    t58.e(m7a.a0, ra3Var9, sn4VarD);
                    t58.e(m7a.Z, ra3Var9, qk5VarL);
                    t58.e(m7a.b0, ra3Var9, Integer.valueOf(iHashCode));
                    t58.d(ra3Var9);
                    t58.e(m7a.Y, ra3Var9, lu4VarD2);
                    k21 k21Var2 = y31Var.a;
                    g77 g77Var = k21.h1;
                    f58.q(k21Var2, ra3Var9, 8);
                    ra3Var9.p(true);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 10:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                in1 in1Var = (in1) obj3;
                vn4Var.getClass();
                nn4Var.getClass();
                rs1 rs1Var2 = (rs1) ((x83) obj5).c();
                int iC = xu9.c(ln4.i(((Number) ((x83) obj4).c()).floatValue() + rs1Var2.b + rs1Var2.d), in1.i(in1Var.a), in1.g(in1Var.a));
                tl5 tl5VarE = nn4Var.e(in1.a(in1Var.a, 0, 0, iC, iC, 3));
                return vn4Var.p0(tl5VarE.U, iC, lr2.U, new d0(tl5VarE, i2));
            case 11:
                h01 h01Var = (h01) obj5;
                qz6 qz6Var3 = (qz6) obj4;
                ra3 ra3Var10 = (ra3) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var10, 0);
                    int iHashCode2 = Long.hashCode(ra3Var10.T);
                    qk5 qk5VarL2 = ra3Var10.l();
                    lu4 lu4VarD3 = x29.d(ra3Var10, lu4VarC);
                    qk1.h.getClass();
                    ra3Var10.e0();
                    if (ra3Var10.S) {
                        ra3Var10.k(u64.M0);
                    } else {
                        ra3Var10.n0();
                    }
                    t58.e(m7a.a0, ra3Var10, hh1VarA);
                    t58.e(m7a.Z, ra3Var10, qk5VarL2);
                    t58.e(m7a.b0, ra3Var10, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var10);
                    t58.e(m7a.Y, ra3Var10, lu4VarD3);
                    wf7.a(ze9.m(iu4Var2, 0.0f, 14.0f, 0.0f, 0.0f, 13), R.string.capsule_visibility_global, null, null, null, ra3Var10, 0, 28);
                    lu4 lu4VarF = nt6.f(nt6.c(ze9.m(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f, 8), 1.0f), st6.f, Float.NaN);
                    sq1 sq1Var = sq1.Y;
                    boolean zBooleanValue = ((Boolean) qz6Var3.getValue()).booleanValue();
                    boolean zH8 = ra3Var10.h(h01Var);
                    Object objO11 = ra3Var10.O();
                    if (zH8 || objO11 == lo8Var) {
                        objO11 = new x(22, h01Var);
                        ra3Var10.k0(objO11);
                    }
                    m2a.g(lu4VarF, R.drawable.ic_lock, R.string.settings_show_cards_locked, R.string.settings_show_cards_locked_description, sq1Var, zBooleanValue, (z83) objO11, dx2.BLUE, false, ra3Var10, 100884480, 512);
                    ra3Var10.p(true);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 12:
                k21 k21Var3 = (k21) obj5;
                q6 q6Var = (q6) obj4;
                ra3 ra3Var11 = (ra3) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    int i9 = k21Var3.j0;
                    boolean zH9 = ra3Var11.h(q6Var);
                    Object objO12 = ra3Var11.O();
                    if (zH9 || objO12 == lo8Var) {
                        objO12 = new o21(q6Var, z ? 1 : 0);
                        ra3Var11.k0(objO12);
                    }
                    zw3.a(i9, (z83) objO12, ra3Var11, 0);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 13:
                gi5 gi5Var = (gi5) obj5;
                x6 x6Var = (x6) obj4;
                ra3 ra3Var12 = (ra3) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var12.R(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    gi5Var.getClass();
                    ln4.b(Integer.valueOf(gi5Var.a()), nt6.p(nt6.c(iu4Var, 1.0f), 3), new g1(27), null, null, null, i29.c(1150154910, new xf(i7, x6Var), ra3Var12), ra3Var12, 1572912, 56);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 14:
                dp5 dp5Var = (dp5) obj5;
                x83 x83Var3 = (x83) obj4;
                ra3 ra3Var13 = (ra3) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var13.R(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    o58.l(nt6.p(nt6.c(iu4Var, 1.0f), 3), dp5Var.U, x83Var3, ra3Var13, 6);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case 15:
                z83 z83Var = (z83) obj5;
                lp1 lp1Var = (lp1) obj4;
                ra3 ra3Var14 = (ra3) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                if (ra3Var14.R(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    Object objO13 = ra3Var14.O();
                    if (objO13 == lo8Var) {
                        objO13 = new mp1();
                        ra3Var14.k0(objO13);
                    }
                    mp1 mp1Var = (mp1) objO13;
                    mp1Var.a.clear();
                    z83Var.n(mp1Var);
                    mp1Var.a(lp1Var, ra3Var14, 0);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            case 16:
                sl2 sl2Var = (sl2) obj5;
                qz6 qz6Var4 = (qz6) obj4;
                ra3 ra3Var15 = (ra3) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var15.R(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    lu4 lu4VarM = ze9.m(x79.n(iu4Var), 0.0f, 0.0f, 2.0f, 0.0f, 11);
                    Integer numValueOf4 = Integer.valueOf(R.drawable.ic_done_all);
                    i07 i07Var = jn4.a;
                    long j2 = ((hn4) ra3Var15.j(i07Var)).a.j;
                    long j3 = ((hn4) ra3Var15.j(i07Var)).a.k;
                    s86 s86VarC = t86.c(30.0f, ((ch2) qz6Var4.getValue()).U, ((ch2) qz6Var4.getValue()).U, 30.0f);
                    boolean zH10 = ra3Var15.h(sl2Var);
                    Object objO14 = ra3Var15.O();
                    if (zH10 || objO14 == lo8Var) {
                        objO14 = new dl2(sl2Var, 5);
                        ra3Var15.k0(objO14);
                    }
                    z5a.b(lu4VarM, numValueOf4, R.string.enable_all, j2, j3, s86VarC, (x83) objO14, ra3Var15, 0);
                } else {
                    ra3Var15.U();
                }
                return mm7Var;
            case 17:
                bx2 bx2Var = (bx2) obj5;
                tn2 tn2Var = (tn2) obj4;
                ra3 ra3Var16 = (ra3) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var16.R(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    boolean zH11 = ra3Var16.h(tn2Var);
                    Object objO15 = ra3Var16.O();
                    if (zH11 || objO15 == lo8Var) {
                        objO15 = new on2(tn2Var, i5);
                        ra3Var16.k0(objO15);
                    }
                    xi9.a(bx2Var, (z83) objO15, ra3Var16, 6);
                } else {
                    ra3Var16.U();
                }
                return mm7Var;
            case 18:
                Boolean bool = (Boolean) obj5;
                tn2 tn2Var2 = (tn2) obj4;
                ra3 ra3Var17 = (ra3) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var17.R(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    boolean zF2 = ra3Var17.f(bool);
                    Object objO16 = ra3Var17.O();
                    if (zF2 || objO16 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.profile_settings_use_custom_card_radius, -1, bool != null ? bool.booleanValue() : false, false, true, new on2(tn2Var2, i6)));
                        objO16 = qz8.f(pd4VarG);
                        ra3Var17.k0(objO16);
                    }
                    List list2 = (List) objO16;
                    boolean zH12 = ra3Var17.h(tn2Var2);
                    Object objO17 = ra3Var17.O();
                    if (zH12 || objO17 == lo8Var) {
                        objO17 = new pn2(tn2Var2, z ? 1 : 0);
                        ra3Var17.k0(objO17);
                    }
                    k58.e(R.string.profile_settings_use_custom_card_radius, (x83) objO17, list2, ra3Var17, 0);
                } else {
                    ra3Var17.U();
                }
                return mm7Var;
            case 19:
                vr4 vr4Var = (vr4) obj5;
                tn2 tn2Var3 = (tn2) obj4;
                ra3 ra3Var18 = (ra3) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var18.R(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    boolean zH13 = ra3Var18.h(tn2Var3);
                    Object objO18 = ra3Var18.O();
                    if (zH13 || objO18 == lo8Var) {
                        objO18 = new on2(tn2Var3, i7);
                        ra3Var18.k0(objO18);
                    }
                    gi9.a(vr4Var, (z83) objO18, ra3Var18, 6);
                } else {
                    ra3Var18.U();
                }
                return mm7Var;
            case 20:
                mt0 mt0Var = (mt0) obj5;
                tn2 tn2Var4 = (tn2) obj4;
                ra3 ra3Var19 = (ra3) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var19.R(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    boolean zH14 = ra3Var19.h(tn2Var4);
                    Object objO19 = ra3Var19.O();
                    if (zH14 || objO19 == lo8Var) {
                        objO19 = new on2(tn2Var4, i3);
                        ra3Var19.k0(objO19);
                    }
                    ti9.a(mt0Var, (z83) objO19, ra3Var19, 6);
                } else {
                    ra3Var19.U();
                }
                return mm7Var;
            case 21:
                cw2 cw2Var = (cw2) obj5;
                qz6 qz6Var5 = (qz6) obj4;
                ra3 ra3Var20 = (ra3) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var20.R(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    lu4 lu4VarM2 = ze9.m(x79.n(iu4Var), 0.0f, 0.0f, 2.0f, 0.0f, 11);
                    Integer numValueOf5 = Integer.valueOf(R.drawable.ic_done_all);
                    i07 i07Var2 = jn4.a;
                    long j4 = ((hn4) ra3Var20.j(i07Var2)).a.j;
                    long j5 = ((hn4) ra3Var20.j(i07Var2)).a.k;
                    s86 s86VarC2 = t86.c(30.0f, ((ch2) qz6Var5.getValue()).U, ((ch2) qz6Var5.getValue()).U, 30.0f);
                    boolean zH15 = ra3Var20.h(cw2Var);
                    Object objO20 = ra3Var20.O();
                    if (zH15 || objO20 == lo8Var) {
                        objO20 = new vv2(cw2Var, i4);
                        ra3Var20.k0(objO20);
                    }
                    z5a.b(lu4VarM2, numValueOf5, R.string.enable_all, j4, j5, s86VarC2, (x83) objO20, ra3Var20, 0);
                } else {
                    ra3Var20.U();
                }
                return mm7Var;
            case 22:
                oy4 oy4Var = (oy4) obj5;
                Resources resources = (Resources) obj4;
                ra3 ra3Var21 = (ra3) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var21.R(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    ch5 ch5Var3 = (ch5) oy4Var.getValue();
                    b30 b30Var = ro3.Z;
                    Object objO21 = ra3Var21.O();
                    if (objO21 == lo8Var) {
                        objO21 = new sd2(25);
                        ra3Var21.k0(objO21);
                    }
                    z83 z83Var2 = (z83) objO21;
                    Object objO22 = ra3Var21.O();
                    if (objO22 == lo8Var) {
                        objO22 = new sd2(26);
                        ra3Var21.k0(objO22);
                    }
                    ln4.b(ch5Var3, null, z83Var2, b30Var, "catGesturePill", (z83) objO22, i29.c(1921715730, new xf(i5, resources), ra3Var21), ra3Var21, 1797504, 2);
                } else {
                    ra3Var21.U();
                }
                return mm7Var;
            case 23:
                oy4 oy4Var2 = (oy4) obj5;
                oy4 oy4Var3 = (oy4) obj4;
                ra3 ra3Var22 = (ra3) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var22.R(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    Object objO23 = ra3Var22.O();
                    if (objO23 == lo8Var) {
                        objO23 = new nh4(oy4Var2, oy4Var3, 0);
                        ra3Var22.k0(objO23);
                    }
                    r4a.a((x83) objO23, nt6.i(iu4Var, 44.0f), false, null, null, ra3Var22, 1572918);
                } else {
                    ra3Var22.U();
                }
                return mm7Var;
            case 24:
                return a(obj, obj2, obj3);
            case 25:
                return b(obj, obj2, obj3);
            case 26:
                return f(obj, obj2, obj3);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                a75 a75Var = (a75) obj5;
                b75 b75Var = (b75) obj4;
                ra3 ra3Var23 = (ra3) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((g96) obj).getClass();
                if (ra3Var23.R(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    f9a.b(a75Var.a, ze9.n((hd7) ra3Var23.j(nc7.a), b75Var.i), ef1.j, 8.0f, true, 0, false, false, ra3Var23, 28032, 224);
                } else {
                    ra3Var23.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return i(obj, obj2, obj3);
            default:
                ug5 ug5Var = (ug5) obj5;
                d64 d64Var2 = (d64) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                boolean zH16 = m89.h(ug5Var, fFloatValue);
                if (ug5Var.l().e != vd5.U && d64Var2 != d64.U) {
                    zH16 = !zH16;
                }
                int i10 = ug5Var.l().b;
                float fC5 = i10 == 0 ? 0.0f : m89.c(ug5Var) / i10;
                float f4 = fC5 - ((int) fC5);
                if (Math.abs(fFloatValue) >= ug5Var.n.C(400.0f)) {
                    c = fFloatValue > 0.0f ? (char) 1 : (char) 2;
                }
                if (c == 0) {
                    if (Math.abs(f4) <= 0.5f) {
                        float fAbs = Math.abs(fC5);
                        dc2 dc2Var2 = ug5Var.n;
                        vg5 vg5Var = wg5.a;
                        if (fAbs < Math.abs(Math.min(dc2Var2.C(56.0f), ug5Var.n() / 2.0f) / ug5Var.n()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !zH16) {
                            f = fFloatValue3;
                        } else {
                            f = fFloatValue2;
                        }
                    } else if (zH16) {
                        f = fFloatValue3;
                    } else {
                        f = fFloatValue2;
                    }
                } else if (c == 1) {
                    f = fFloatValue3;
                } else if (c == 2) {
                    f = fFloatValue2;
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(f);
        }
    }

    public /* synthetic */ d71(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }
}
