package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z65 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ z65(xc3 xc3Var, oy4 oy4Var, Context context, String str, q05 q05Var) {
        this.U = 3;
        this.V = xc3Var;
        this.X = oy4Var;
        this.Z = context;
        this.W = str;
        this.Y = q05Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        js jsVar = i18.c;
        int i2 = 10;
        iu4 iu4Var = iu4.b;
        int i3 = 17;
        int i4 = 6;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        int i5 = 14;
        Object obj4 = this.W;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.Z;
        Object obj8 = this.V;
        switch (i) {
            case 0:
                q05 q05Var = (q05) obj5;
                m85 m85Var = (m85) obj8;
                List list = (List) obj6;
                Context context = (Context) obj7;
                qz6 qz6Var = (qz6) obj4;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new ak4(q05Var, i2);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    boolean zH2 = ra3Var.h(m85Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new t21(m85Var, i4);
                        ra3Var.k0(objO2);
                    }
                    k49.a(R.string.set_up_applications_title, true, x83Var, (x83) objO2, null, ra3Var, 48, 32);
                    lu4 lu4VarO = x79.o(nt6.c, st6.d / 2.0f);
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
                    boolean zH3 = ra3Var.h(list) | ra3Var.h(m85Var) | ra3Var.h(context) | ra3Var.f(qz6Var);
                    Object objO3 = ra3Var.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new n7(list, qz6Var, m85Var, context);
                        ra3Var.k0(objO3);
                    }
                    s8a.a(lu4VarO, null, wf5VarD, null, null, null, false, null, (z83) objO3, ra3Var, 0, 506);
                }
                break;
            case 1:
                m85 m85Var2 = (m85) obj8;
                qz6 qz6Var2 = (qz6) obj4;
                oy4 oy4Var = (oy4) obj7;
                List list2 = (List) obj6;
                q05 q05Var2 = (q05) obj5;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    gf5.e(nt6.c, m85Var2.k.a() != 2, s1a.a(iu4Var, ((Number) qz6Var2.getValue()).floatValue()), i29.c(-356736643, new ow4(12, m85Var2, oy4Var), ra3Var2), i29.c(1309137052, new d85(list2, m85Var2, q05Var2), ra3Var2), ra3Var2, 27654, 0);
                }
                break;
            case 2:
                jq3 jq3Var = (jq3) obj5;
                jq3 jq3Var2 = (jq3) obj8;
                z83 z83Var = (z83) obj7;
                List list3 = (List) obj6;
                dm1 dm1Var = (dm1) obj4;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    iu4 iu4Var2 = iu4.b;
                    lu4 lu4VarP = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var3, 0);
                    int iHashCode = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL = ra3Var3.l();
                    lu4 lu4VarD = x29.d(ra3Var3, lu4VarP);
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
                    lu4 lu4VarM = ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    boolean z = jq3Var != jq3Var2;
                    boolean zF = ra3Var3.f(z83Var);
                    Object objO4 = ra3Var3.O();
                    if (zF || objO4 == lo8Var) {
                        objO4 = new pr0(5, z83Var);
                        ra3Var3.k0(objO4);
                    }
                    wf7.a(lu4VarM, R.string.icon_cross_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO4, false), null, null, ra3Var3, 0, 24);
                    Object objO5 = ra3Var3.O();
                    if (objO5 == lo8Var) {
                        objO5 = new ta1(i3);
                        ra3Var3.k0(objO5);
                    }
                    ln4.b(list3, null, (z83) objO5, null, "iconAnimationItems", null, i29.c(934206383, new es1(0, jq3Var, z83Var, dm1Var), ra3Var3), ra3Var3, 1597824, 42);
                    ra3Var3.p(true);
                }
                break;
            case 3:
                xc3 xc3Var = (xc3) obj8;
                oy4 oy4Var2 = (oy4) obj6;
                Context context2 = (Context) obj7;
                String str = (String) obj4;
                q05 q05Var3 = (q05) obj5;
                s70 s70Var = (s70) obj;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                s70Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= ra3Var4.f(s70Var) ? 4 : 2;
                }
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ra3Var4.U();
                } else {
                    boolean z2 = xc3Var.a && ((Boolean) oy4Var2.getValue()).booleanValue();
                    boolean zH4 = ra3Var4.h(context2) | ra3Var4.f(str);
                    Object objO6 = ra3Var4.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new uq(1, context2, str);
                        ra3Var4.k0(objO6);
                    }
                    x83 x83Var2 = (x83) objO6;
                    boolean zH5 = ra3Var4.h(q05Var3);
                    Object objO7 = ra3Var4.O();
                    if (zH5 || objO7 == lo8Var) {
                        objO7 = new u5(q05Var3, 22);
                        ra3Var4.k0(objO7);
                    }
                    d9a.c(s70Var, z2, x83Var2, (x83) objO7, ra3Var4, iIntValue4 & 14);
                }
                break;
            case 4:
                q65 q65Var = (q65) obj5;
                qz6 qz6Var3 = (qz6) obj4;
                qz6 qz6Var4 = (qz6) obj8;
                oy4 oy4Var3 = (oy4) obj6;
                oy4 oy4Var4 = (oy4) obj7;
                g96 g96Var = (g96) obj;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                g96Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ra3Var5.f(g96Var) ? 4 : 2;
                }
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ra3Var5.U();
                } else {
                    do4.d(((mv7) qz6Var3.getValue()) != null && ((Boolean) qz6Var4.getValue()).booleanValue(), g96Var.a(iu4Var), ts2.e(null, 3).a(ts2.h(null, 0.8f, 5)), ts2.g(null, 3).a(ts2.i(null, 0.8f, 5)), null, i29.c(390771076, new p55(qz6Var3, oy4Var3, 1), ra3Var5), ra3Var5, 200064, 16);
                    lu4 lu4VarM2 = ze9.m(g96Var.a(iu4Var), 0.0f, 0.0f, 14.0f, 0.0f, 11);
                    g65 g65Var = (g65) oy4Var4.getValue();
                    boolean zH6 = ra3Var5.h(q65Var);
                    Object objO8 = ra3Var5.O();
                    if (zH6 || objO8 == lo8Var) {
                        objO8 = new s55(q65Var, 1);
                        ra3Var5.k0(objO8);
                    }
                    rc9.o(lu4VarM2, g65Var, (x83) objO8, ra3Var5, 0);
                }
                break;
            case 5:
                oy4 oy4Var5 = (oy4) obj5;
                oy4 oy4Var6 = (oy4) obj8;
                x6 x6Var = (x6) obj6;
                qz6 qz6Var5 = (qz6) obj4;
                qz6 qz6Var6 = (qz6) obj7;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ra3Var6.U();
                } else {
                    Object objO9 = ra3Var6.O();
                    if (objO9 == lo8Var) {
                        final b31 b31Var = new b31(x6Var, 29);
                        Integer numValueOf = Integer.valueOf(R.drawable.ic_delay_0s);
                        final Object[] objArr = null == true ? 1 : 0;
                        k04 k04Var = new k04(numValueOf, null, R.string.player_closing_delay_0, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i6 = objArr;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i6) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i6 = 1;
                        k04 k04Var2 = new k04(Integer.valueOf(R.drawable.ic_delay_5s), null, R.string.player_closing_delay_5, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i7 = i6;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i7) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i7 = 2;
                        k04 k04Var3 = new k04(Integer.valueOf(R.drawable.ic_delay_15s), null, R.string.player_closing_delay_15, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i8 = i7;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i8) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i8 = 3;
                        k04 k04Var4 = new k04(Integer.valueOf(R.drawable.ic_delay_30s), null, R.string.player_closing_delay_30, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i9 = i8;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i9) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i9 = 4;
                        k04 k04Var5 = new k04(Integer.valueOf(R.drawable.ic_delay_60s), null, R.string.player_closing_delay_60, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i10 = i9;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i10) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085);
                        final int i10 = 5;
                        n04 n04Var = new n04(R.string.player_closing_delay_title, qz8.l(k04Var, k04Var2, k04Var3, k04Var4, k04Var5, new k04(Integer.valueOf(R.drawable.ic_delay_2m), null, R.string.player_closing_delay_2m, null, null, null, false, false, null, null, new x83() { // from class: xd2
                            @Override // defpackage.x83
                            public final Object c() {
                                int i11 = i10;
                                mm7 mm7Var2 = mm7.a;
                                b31 b31Var2 = b31Var;
                                switch (i11) {
                                    case 0:
                                        b31Var2.n(0L);
                                        break;
                                    case 1:
                                        b31Var2.n(5000L);
                                        break;
                                    case 2:
                                        b31Var2.n(15000L);
                                        break;
                                    case 3:
                                        b31Var2.n(30000L);
                                        break;
                                    case 4:
                                        b31Var2.n(60000L);
                                        break;
                                    default:
                                        b31Var2.n(120000L);
                                        break;
                                }
                                return mm7Var2;
                            }
                        }, 4085)), kr2.U);
                        ra3Var6.k0(n04Var);
                        objO9 = n04Var;
                    }
                    n04 n04Var2 = (n04) objO9;
                    boolean zE = ra3Var6.e(((y31) qz6Var5.getValue()).a.x);
                    Object objO10 = ra3Var6.O();
                    if (zE || objO10 == lo8Var) {
                        long j = ((y31) qz6Var5.getValue()).a.x;
                        int i11 = R.string.player_closing_delay_0;
                        if (j != 0) {
                            if (j == 5000) {
                                i11 = R.string.player_closing_delay_5;
                            } else if (j == 10000 || j == 15000) {
                                i11 = R.string.player_closing_delay_15;
                            } else if (j == 30000) {
                                i11 = R.string.player_closing_delay_30;
                            } else if (j == 60000) {
                                i11 = R.string.player_closing_delay_60;
                            } else if (j == 120000) {
                                i11 = R.string.player_closing_delay_2m;
                            }
                        }
                        objO10 = Integer.valueOf(i11);
                        ra3Var6.k0(objO10);
                    }
                    int iIntValue7 = ((Number) objO10).intValue();
                    long j2 = ((y31) qz6Var5.getValue()).a.x;
                    boolean zG = ra3Var6.g(((y31) qz6Var5.getValue()).a.d0) | ra3Var6.e(j2);
                    Object objO11 = ra3Var6.O();
                    if (zG || objO11 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new rm7(R.string.player_closing_delay_title, R.string.player_closing_delay_description, n04Var2, 0, (int) ((y31) qz6Var5.getValue()).a.x, iIntValue7));
                        pd4VarG.add(new tm7(R.string.add_player_vibration, -1, ((y31) qz6Var5.getValue()).a.d0, true, true, new z94(19, x6Var, qz6Var5)));
                        objO11 = qz8.f(pd4VarG);
                        ra3Var6.k0(objO11);
                    }
                    List list4 = (List) objO11;
                    boolean zBooleanValue = ((Boolean) qz6Var6.getValue()).booleanValue();
                    boolean zF2 = ra3Var6.f(oy4Var5);
                    Object objO12 = ra3Var6.O();
                    if (zF2 || objO12 == lo8Var) {
                        objO12 = new l84(oy4Var5, 17);
                        ra3Var6.k0(objO12);
                    }
                    x83 x83Var3 = (x83) objO12;
                    boolean zF3 = ra3Var6.f(oy4Var6);
                    Object objO13 = ra3Var6.O();
                    if (zF3 || objO13 == lo8Var) {
                        objO13 = new l84(oy4Var6, 18);
                        ra3Var6.k0(objO13);
                    }
                    ee9.e(zBooleanValue, x83Var3, (x83) objO13, ra3Var6, 0);
                    Object objO14 = ra3Var6.O();
                    if (objO14 == lo8Var) {
                        objO14 = new gg1(2);
                        ra3Var6.k0(objO14);
                    }
                    x83 x83Var4 = (x83) objO14;
                    boolean zH7 = ra3Var6.h(x6Var);
                    Object objO15 = ra3Var6.O();
                    if (zH7 || objO15 == lo8Var) {
                        objO15 = new w21(x6Var, i5);
                        ra3Var6.k0(objO15);
                    }
                    k58.e(R.string.set_up_applications_title, x83Var4, qz8.k(new sm7(R.string.add_player_set_up_media_applications, R.string.add_player_set_up_media_applications_description, (x83) objO15, null, Integer.valueOf(R.drawable.ic_android_mini_24), null, 104)), ra3Var6, 560);
                    boolean zH8 = ra3Var6.h(x6Var);
                    Object objO16 = ra3Var6.O();
                    if (zH8 || objO16 == lo8Var) {
                        objO16 = new w21(x6Var, 15);
                        ra3Var6.k0(objO16);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO16, list4, ra3Var6, 0);
                }
                break;
            case 6:
                v94 v94Var = (v94) obj5;
                ij1 ij1Var = (ij1) obj8;
                z83 z83Var2 = (z83) obj6;
                lu4 lu4Var = (lu4) obj7;
                wf5 wf5Var = (wf5) obj4;
                u70 u70Var = (u70) obj;
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= ra3Var7.f(u70Var) ? 4 : 2;
                }
                if (!ra3Var7.R(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    ra3Var7.U();
                } else {
                    boolean zI = gf5.i(u70Var.d(), u70Var.c());
                    iu4 iu4Var3 = iu4.b;
                    if (!zI) {
                        ra3Var7.a0(-1889766106);
                        hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var7, 0);
                        int iHashCode2 = Long.hashCode(ra3Var7.T);
                        qk5 qk5VarL2 = ra3Var7.l();
                        lu4 lu4VarD2 = x29.d(ra3Var7, iu4Var3);
                        qk1.h.getClass();
                        ra3Var7.e0();
                        if (ra3Var7.S) {
                            ra3Var7.k(u64.M0);
                        } else {
                            ra3Var7.n0();
                        }
                        t58.e(m7a.a0, ra3Var7, hh1VarA2);
                        t58.e(m7a.Z, ra3Var7, qk5VarL2);
                        t58.e(m7a.b0, ra3Var7, Integer.valueOf(iHashCode2));
                        t58.d(ra3Var7);
                        t58.e(m7a.Y, ra3Var7, lu4VarD2);
                        ij1Var.k(ra3Var7, 0);
                        s8a.a(lu4Var, v94Var, wf5Var, null, null, null, false, null, z83Var2, ra3Var7, 0, 504);
                        ra3Var7.p(true);
                        ra3Var7.p(false);
                    } else {
                        ra3Var7.a0(-1890072293);
                        Object objO17 = ra3Var7.O();
                        if (objO17 == lo8Var) {
                            objO17 = new ba5(6);
                            ra3Var7.k0(objO17);
                        }
                        x83 x83Var5 = (x83) objO17;
                        int i12 = st6.a;
                        gf5.f(iu4Var3, v94Var, true, x83Var5, 98.0f, h39.a, ij1Var, z83Var2, null, ra3Var7, 100863366);
                        ra3Var7.p(false);
                    }
                }
                break;
            default:
                oy4 oy4Var7 = (oy4) obj8;
                u10 u10Var = (u10) obj7;
                List list5 = (List) obj6;
                q05 q05Var4 = (q05) obj5;
                oy4 oy4Var8 = (oy4) obj4;
                s70 s70Var2 = (s70) obj;
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                s70Var2.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ra3Var8.f(s70Var2) ? 4 : 2;
                }
                if (!ra3Var8.R(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    ra3Var8.U();
                } else {
                    boolean z3 = oy4Var7.getValue() != null;
                    boolean zH9 = ra3Var8.h(u10Var);
                    Object objO18 = ra3Var8.O();
                    if (zH9 || objO18 == lo8Var) {
                        objO18 = new ga5(11, oy4Var7, u10Var);
                        ra3Var8.k0(objO18);
                    }
                    cs9.e(s70Var2, z3, (x83) objO18, ra3Var8, iIntValue9 & 14);
                    int iIntValue10 = ((Number) oy4Var8.getValue()).intValue();
                    ArrayList arrayList = new ArrayList(ye1.r(list5, 10));
                    Iterator it = list5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((tl2) it.next()).a);
                    }
                    boolean zH10 = ra3Var8.h(u10Var);
                    Object objO19 = ra3Var8.O();
                    if (zH10 || objO19 == lo8Var) {
                        objO19 = new ks4(u10Var, i4);
                        ra3Var8.k0(objO19);
                    }
                    z83 z83Var3 = (z83) objO19;
                    boolean zH11 = ra3Var8.h(q05Var4);
                    Object objO20 = ra3Var8.O();
                    if (zH11 || objO20 == lo8Var) {
                        objO20 = new ak4(q05Var4, i3);
                        ra3Var8.k0(objO20);
                    }
                    cs9.b(iIntValue10, arrayList, z83Var3, (x83) objO20, s70Var2.a(iu4Var, ro3.c0), ra3Var8, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ z65(jq3 jq3Var, jq3 jq3Var2, z83 z83Var, List list, dm1 dm1Var) {
        this.U = 2;
        this.Y = jq3Var;
        this.V = jq3Var2;
        this.Z = z83Var;
        this.X = list;
        this.W = dm1Var;
    }

    public /* synthetic */ z65(oy4 oy4Var, u10 u10Var, List list, q05 q05Var, oy4 oy4Var2) {
        this.U = 7;
        this.V = oy4Var;
        this.Z = u10Var;
        this.X = list;
        this.Y = q05Var;
        this.W = oy4Var2;
    }

    public /* synthetic */ z65(oy4 oy4Var, oy4 oy4Var2, x6 x6Var, qz6 qz6Var, qz6 qz6Var2) {
        this.U = 5;
        this.Y = oy4Var;
        this.V = oy4Var2;
        this.X = x6Var;
        this.W = qz6Var;
        this.Z = qz6Var2;
    }

    public /* synthetic */ z65(q65 q65Var, qz6 qz6Var, qz6 qz6Var2, oy4 oy4Var, oy4 oy4Var2) {
        this.U = 4;
        this.Y = q65Var;
        this.W = qz6Var;
        this.V = qz6Var2;
        this.X = oy4Var;
        this.Z = oy4Var2;
    }

    public /* synthetic */ z65(m85 m85Var, qz6 qz6Var, oy4 oy4Var, List list, q05 q05Var) {
        this.U = 1;
        this.V = m85Var;
        this.W = qz6Var;
        this.Z = oy4Var;
        this.X = list;
        this.Y = q05Var;
    }

    public /* synthetic */ z65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.U = i;
        this.Y = obj;
        this.V = obj2;
        this.X = obj3;
        this.Z = obj4;
        this.W = obj5;
    }
}
