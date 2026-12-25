package defpackage;

import android.app.Activity;
import android.content.Context;
import com.pryshedko.mtisland.CallPermissionActivity;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ud0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ud0(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        ra3 ra3Var;
        int i = this.U;
        il3 il3Var = ej9.a;
        js jsVar = i18.c;
        tm9 tm9Var = i18.d;
        iu4 iu4Var = iu4.b;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        int i2 = 3;
        int i3 = 2;
        int i4 = 1;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj4;
                CallPermissionActivity callPermissionActivity = (CallPermissionActivity) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i5 = CallPermissionActivity.z0;
                if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var2.U();
                    return mm7Var;
                }
                lu4 lu4VarD = r48.d(nt6.c, p58.f(ra3Var2).F, il3Var);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarD);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1 xj1Var = m7a.a0;
                t58.e(xj1Var, ra3Var2, sn4VarD);
                xj1 xj1Var2 = m7a.Z;
                t58.e(xj1Var2, ra3Var2, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1 xj1Var3 = m7a.b0;
                t58.e(xj1Var3, ra3Var2, numValueOf);
                t58.d(ra3Var2);
                xj1 xj1Var4 = m7a.Y;
                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                iu4 iu4Var2 = iu4.b;
                lu4 lu4VarQ = nt6.q(iu4Var2, 3);
                b30 b30Var = ro3.Z;
                lu4 lu4VarA = t70.a.a(lu4VarQ, b30Var);
                z20 z20Var = ro3.i0;
                hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 48);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarA);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, hh1VarA);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD3);
                lu4 lu4VarQ2 = nt6.q(iu4Var2, 3);
                sn4 sn4VarD2 = o70.d(b30Var, false);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarQ2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD2);
                t58.e(xj1Var2, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD4);
                cs7 cs7VarD = do8.d(no8.e(R.drawable.cat_phone_3_3, ra3Var2, 6), ra3Var2);
                cs7 cs7VarD2 = do8.d(no8.e(R.drawable.cat_phone_3_2, ra3Var2, 6), ra3Var2);
                cs7 cs7VarD3 = do8.d(no8.e(R.drawable.cat_phone_3_1, ra3Var2, 6), ra3Var2);
                cs7 cs7VarD4 = do8.d(no8.e(R.drawable.cat_phone_3_4, ra3Var2, 6), ra3Var2);
                Object objO = ra3Var2.O();
                if (objO == lo8Var) {
                    ra3Var2.k0(iu4Var2);
                    objO = iu4Var2;
                }
                iu4 iu4Var3 = (iu4) objO;
                Object objO2 = ra3Var2.O();
                Object obj5 = objO2;
                if (objO2 == lo8Var) {
                    ra3Var2.k0("cat");
                    obj5 = "cat";
                }
                String str = (String) obj5;
                e5a.b(cs7VarD, str, iu4Var3, null, null, 0.0f, new o40(5, p58.f(ra3Var2).D), ra3Var2, 440, 56);
                e5a.b(cs7VarD4, str, iu4Var3, null, null, 0.0f, new o40(5, p58.f(ra3Var2).h), ra3Var2, 440, 56);
                e5a.b(cs7VarD2, str, iu4Var3, null, null, 0.0f, new o40(5, p58.f(ra3Var2).f), ra3Var2, 440, 56);
                e5a.b(cs7VarD3, str, iu4Var3, null, null, 0.0f, new o40(5, p58.f(ra3Var2).f), ra3Var2, 440, 56);
                ra3Var2.p(true);
                h5a.b(ra3Var2, nt6.e(iu4Var2, 22.0f));
                ia9.b(mk5.W, ra3Var2, 6);
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    ra3Var2.a0(737222513);
                    lu4 lu4VarE = ln8.e(nt6.p(nt6.r(ze9.k(iu4Var2, 16.0f, 0.0f, 2)), 3), t86.a(100));
                    boolean zH = ra3Var2.h(callPermissionActivity);
                    Object objO3 = ra3Var2.O();
                    Object obj6 = objO3;
                    if (zH || objO3 == lo8Var) {
                        o8 o8Var = new o8(10, callPermissionActivity);
                        ra3Var2.k0(o8Var);
                        obj6 = o8Var;
                    }
                    nc7.b(p6a.c(R.string.call_permission_no_permission_allowed, ra3Var2), nt6.p(ze9.i(r48.d(u58.b(lu4VarE, false, null, null, (x83) obj6, 15), p58.f(ra3Var2).D, il3Var), 32.0f), 2), p58.f(ra3Var2).q, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var2, 0, 0, 130040);
                    nc7.b(p6a.c(R.string.call_permission_no_permission_tap_to_close, ra3Var2), hi0.d(z20Var, nt6.p(nt6.r(ze9.m(iu4Var2, 0.0f, 8.0f, 0.0f, 0.0f, 5)), 2)), p58.f(ra3Var2).f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).o, ra3Var2, 0, 0, 131064);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(738886965);
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.p(true);
                return mm7Var;
            case 1:
                ey eyVar = (ey) obj4;
                ij1 ij1Var = (ij1) obj3;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    xz2 xz2Var = nt6.c;
                    boolean zH2 = ra3Var3.h(eyVar);
                    Object objO4 = ra3Var3.O();
                    if (zH2 || objO4 == lo8Var) {
                        objO4 = new wv5(14, eyVar);
                        ra3Var3.k0(objO4);
                    }
                    lu4 lu4VarB = d79.b(xz2Var, (z83) objO4);
                    sn4 sn4VarD3 = o70.d(ro3.V, false);
                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL4 = ra3Var3.l();
                    lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarB);
                    qk1.h.getClass();
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(m7a.a0, ra3Var3, sn4VarD3);
                    t58.e(m7a.Z, ra3Var3, qk5VarL4);
                    t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode4));
                    t58.d(ra3Var3);
                    t58.e(m7a.Y, ra3Var3, lu4VarD5);
                    j33.r(0, ij1Var, ra3Var3, true);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 2:
                oy4 oy4Var2 = (oy4) obj4;
                List list = (List) obj3;
                ra3 ra3Var4 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var4.R(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    ln4.b(Integer.valueOf(((Number) oy4Var2.getValue()).intValue()), nt6.c, new g1(28), null, "settings_page", null, i29.c(251152610, new in6(false ? 1 : 0, list), ra3Var4), ra3Var4, 1597488, 40);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 3:
                Boolean bool = (Boolean) obj4;
                fo6 fo6Var = (fo6) obj3;
                ra3 ra3Var5 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!ra3Var5.R(1 & iIntValue4, (iIntValue4 & 3) != 2)) {
                    ra3Var5.U();
                } else if (bool != null) {
                    xz2 xz2Var2 = nt6.c;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var5) + 22.0f, 7);
                    boolean zF = ra3Var5.f(bool) | ra3Var5.h(fo6Var);
                    Object objO5 = ra3Var5.O();
                    if (zF || objO5 == lo8Var) {
                        objO5 = new qp5(11, bool, fo6Var);
                        ra3Var5.k0(objO5);
                    }
                    s8a.a(xz2Var2, null, wf5VarD, null, null, null, false, null, (z83) objO5, ra3Var5, 6, 506);
                }
                return mm7Var;
            case 4:
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj4;
                Activity activity = (Activity) obj3;
                ra3 ra3Var6 = (ra3) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i6 = WidgetPickerActivity.A0;
                if (ra3Var6.R(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    lu4 lu4VarF = iw9.f(r48.d(nt6.c, ((hn4) ra3Var6.j(jn4.a)).a.F, il3Var), iw9.c);
                    sn4 sn4VarD4 = o70.d(ro3.V, false);
                    int iHashCode5 = Long.hashCode(ra3Var6.T);
                    qk5 qk5VarL5 = ra3Var6.l();
                    lu4 lu4VarD6 = x29.d(ra3Var6, lu4VarF);
                    qk1.h.getClass();
                    ra3Var6.e0();
                    if (ra3Var6.S) {
                        ra3Var6.k(e04Var);
                    } else {
                        ra3Var6.n0();
                    }
                    t58.e(m7a.a0, ra3Var6, sn4VarD4);
                    t58.e(m7a.Z, ra3Var6, qk5VarL5);
                    t58.e(m7a.b0, ra3Var6, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var6);
                    t58.e(m7a.Y, ra3Var6, lu4VarD6);
                    oy4 oy4VarB = a5a.b(widgetPickerActivity.x().n, kr2.U, null, ra3Var6, 112, 2);
                    sd6 sd6Var = widgetPickerActivity.x().b;
                    dc2 dc2Var = (dc2) ra3Var6.j(ol1.h);
                    Object objO6 = ra3Var6.O();
                    Object obj7 = objO6;
                    if (objO6 == lo8Var) {
                        ji5 ji5VarK = a5a.k(null);
                        ra3Var6.k0(ji5VarK);
                        obj7 = ji5VarK;
                    }
                    oy4 oy4Var3 = (oy4) obj7;
                    b4 b4Var = new b4(4);
                    boolean zH3 = ra3Var6.h(widgetPickerActivity) | ra3Var6.h(activity);
                    Object objO7 = ra3Var6.O();
                    Object obj8 = objO7;
                    if (zH3 || objO7 == lo8Var) {
                        u45 u45Var = new u45(19, oy4Var3, widgetPickerActivity, activity);
                        ra3Var6.k0(u45Var);
                        obj8 = u45Var;
                    }
                    cl4 cl4VarQ = pz9.q(b4Var, (z83) obj8, ra3Var6, 0);
                    oy4 oy4VarC = a5a.c(widgetPickerActivity.x().k, ra3Var6);
                    Object objO8 = ra3Var6.O();
                    Object obj9 = objO8;
                    if (objO8 == lo8Var) {
                        r43 r43Var = new r43();
                        ra3Var6.k0(r43Var);
                        obj9 = r43Var;
                    }
                    r43 r43Var2 = (r43) obj9;
                    bx6 bx6Var = (bx6) ra3Var6.j(ol1.q);
                    boolean zF2 = ra3Var6.f(oy4VarC) | ra3Var6.h(widgetPickerActivity);
                    Object objO9 = ra3Var6.O();
                    Object obj10 = objO9;
                    if (zF2 || objO9 == lo8Var) {
                        jx7 jx7Var = new jx7(oy4VarC, widgetPickerActivity, i4);
                        ra3Var6.k0(jx7Var);
                        obj10 = jx7Var;
                    }
                    j79.a(false, null, (x83) obj10, ra3Var6, 0, 3);
                    g69.b(i29.c(1243944471, new wo0(oy4VarC, widgetPickerActivity, bx6Var, r43Var2, dc2Var, sd6Var, oy4VarB, activity, cl4VarQ, oy4Var3), ra3Var6), ra3Var6, 6);
                    ra3Var6.p(true);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 5:
                ((Integer) obj2).getClass();
                zz9.a((r5) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 6:
                ((Integer) obj2).getClass();
                e0a.a((e6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 7:
                oy4 oy4Var4 = (oy4) obj4;
                e6 e6Var = (e6) obj3;
                ra3 ra3Var7 = (ra3) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (ra3Var7.R(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var7, 0);
                    int iHashCode6 = Long.hashCode(ra3Var7.T);
                    qk5 qk5VarL6 = ra3Var7.l();
                    lu4 lu4VarD7 = x29.d(ra3Var7, iu4Var);
                    qk1.h.getClass();
                    ra3Var7.e0();
                    if (ra3Var7.S) {
                        ra3Var7.k(e04Var);
                    } else {
                        ra3Var7.n0();
                    }
                    t58.e(m7a.a0, ra3Var7, hh1VarA2);
                    t58.e(m7a.Z, ra3Var7, qk5VarL6);
                    t58.e(m7a.b0, ra3Var7, Integer.valueOf(iHashCode6));
                    t58.d(ra3Var7);
                    t58.e(m7a.Y, ra3Var7, lu4VarD7);
                    boolean z = ((n31) oy4Var4.getValue()).a;
                    boolean z2 = ((n31) oy4Var4.getValue()).b;
                    boolean zH4 = ra3Var7.h(e6Var);
                    Object objO10 = ra3Var7.O();
                    if (zH4 || objO10 == lo8Var) {
                        objO10 = new t5(e6Var, false ? 1 : 0);
                        ra3Var7.k0(objO10);
                    }
                    x83 x83Var = (x83) objO10;
                    Object objO11 = ra3Var7.O();
                    if (objO11 == lo8Var) {
                        objO11 = new gg1(2);
                        ra3Var7.k0(objO11);
                    }
                    x83 x83Var2 = (x83) objO11;
                    Object objO12 = ra3Var7.O();
                    if (objO12 == lo8Var) {
                        objO12 = new gg1(2);
                        ra3Var7.k0(objO12);
                    }
                    x83 x83Var3 = (x83) objO12;
                    boolean zH5 = ra3Var7.h(e6Var);
                    Object objO13 = ra3Var7.O();
                    if (zH5 || objO13 == lo8Var) {
                        objO13 = new t5(e6Var, i4);
                        ra3Var7.k0(objO13);
                    }
                    x83 x83Var4 = (x83) objO13;
                    boolean zH6 = ra3Var7.h(e6Var);
                    Object objO14 = ra3Var7.O();
                    if (zH6 || objO14 == lo8Var) {
                        objO14 = new t5(e6Var, i3);
                        ra3Var7.k0(objO14);
                    }
                    r79.a(z, z2, R.string.add_barcode_title, false, false, true, x83Var, x83Var2, x83Var3, x83Var4, (x83) objO14, ra3Var7, 907766784, 0);
                    nq.a(lq.BARCODE, null, null, ra3Var7, 6, 6);
                    ra3Var7.p(true);
                } else {
                    ra3Var7.U();
                }
                return mm7Var;
            case 8:
                ((Integer) obj2).getClass();
                h0a.a((j6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 9:
                ((Integer) obj2).getClass();
                k0a.a((n6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 10:
                ((Integer) obj2).getClass();
                r0a.a((q6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 11:
                ((Integer) obj2).getClass();
                u0a.a((x6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 12:
                ((Integer) obj2).getClass();
                x0a.a((z6) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 13:
                oy4 oy4Var5 = (oy4) obj4;
                j7 j7Var = (j7) obj3;
                ra3 ra3Var8 = (ra3) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (ra3Var8.R(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    boolean z3 = ((n31) oy4Var5.getValue()).a;
                    boolean z4 = ((n31) oy4Var5.getValue()).b;
                    boolean zH7 = ra3Var8.h(j7Var);
                    Object objO15 = ra3Var8.O();
                    if (zH7 || objO15 == lo8Var) {
                        objO15 = new b7(j7Var, i4);
                        ra3Var8.k0(objO15);
                    }
                    x83 x83Var5 = (x83) objO15;
                    Object objO16 = ra3Var8.O();
                    if (objO16 == lo8Var) {
                        objO16 = new gg1(2);
                        ra3Var8.k0(objO16);
                    }
                    x83 x83Var6 = (x83) objO16;
                    Object objO17 = ra3Var8.O();
                    if (objO17 == lo8Var) {
                        objO17 = new gg1(2);
                        ra3Var8.k0(objO17);
                    }
                    x83 x83Var7 = (x83) objO17;
                    boolean zH8 = ra3Var8.h(j7Var);
                    Object objO18 = ra3Var8.O();
                    if (zH8 || objO18 == lo8Var) {
                        objO18 = new b7(j7Var, i3);
                        ra3Var8.k0(objO18);
                    }
                    x83 x83Var8 = (x83) objO18;
                    boolean zH9 = ra3Var8.h(j7Var);
                    Object objO19 = ra3Var8.O();
                    if (zH9 || objO19 == lo8Var) {
                        objO19 = new b7(j7Var, i2);
                        ra3Var8.k0(objO19);
                    }
                    r79.a(z3, z4, R.string.add_shortcut_title, true, false, true, x83Var5, x83Var6, x83Var7, x83Var8, (x83) objO19, ra3Var8, 907766784, 0);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
            case 14:
                ((Integer) obj2).getClass();
                a1a.a((j7) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 15:
                ((Integer) obj2).getClass();
                g1a.a((b8) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 16:
                ((Integer) obj2).getClass();
                cu1.a((l8) obj4, (q05) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case 17:
                l8 l8Var = (l8) obj4;
                qz6 qz6Var = (qz6) obj3;
                ra3 ra3Var9 = (ra3) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (ra3Var9.R(1 & iIntValue8, (iIntValue8 & 3) != 2)) {
                    boolean z5 = ((n31) qz6Var.getValue()).b;
                    boolean zH10 = ra3Var9.h(l8Var);
                    Object objO20 = ra3Var9.O();
                    if (zH10 || objO20 == lo8Var) {
                        objO20 = new d8(l8Var, 4);
                        ra3Var9.k0(objO20);
                    }
                    vt5.a(z5, (x83) objO20, ra3Var9, 0);
                } else {
                    ra3Var9.U();
                }
                return mm7Var;
            case 18:
                float fFloatValue = ((Float) obj).floatValue();
                ((cb) obj4).a(fFloatValue, ((Float) obj2).floatValue());
                ((g26) obj3).U = fFloatValue;
                return mm7Var;
            case 19:
                float fFloatValue2 = ((Float) obj).floatValue();
                float fFloatValue3 = ((Float) obj2).floatValue();
                fb fbVar = ((bb) obj4).a;
                fbVar.j.k(fFloatValue2);
                fbVar.k.k(fFloatValue3);
                ((g26) obj3).U = fFloatValue2;
                return mm7Var;
            case 20:
                md mdVar = (md) obj3;
                int iIntValue9 = ((Integer) obj).intValue();
                sk6 sk6Var = (sk6) obj2;
                if (!((tk6) obj4).b.c(sk6Var.f)) {
                    mdVar.g(iIntValue9, sk6Var);
                    mdVar.b0.c(mm7Var);
                }
                return mm7Var;
            case 21:
                ((Integer) obj2).getClass();
                y2a.b((Context) obj4, (z83) obj3, (ra3) obj, hv9.j(49));
                return mm7Var;
            case 22:
                String str2 = (String) obj4;
                ij1 ij1Var2 = (ij1) obj3;
                ra3 ra3Var10 = (ra3) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (ra3Var10.R(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    boolean zF3 = ra3Var10.f(str2);
                    Object objO21 = ra3Var10.O();
                    if (zF3 || objO21 == lo8Var) {
                        objO21 = new m5(str2, i2);
                        ra3Var10.k0(objO21);
                    }
                    lu4 lu4VarB2 = pk6.b(iu4Var, false, (z83) objO21);
                    sn4 sn4VarD5 = o70.d(ro3.V, false);
                    int iHashCode7 = Long.hashCode(ra3Var10.T);
                    qk5 qk5VarL7 = ra3Var10.l();
                    lu4 lu4VarD8 = x29.d(ra3Var10, lu4VarB2);
                    qk1.h.getClass();
                    ra3Var10.e0();
                    if (ra3Var10.S) {
                        ra3Var10.k(e04Var);
                    } else {
                        ra3Var10.n0();
                    }
                    t58.e(m7a.a0, ra3Var10, sn4VarD5);
                    t58.e(m7a.Z, ra3Var10, qk5VarL7);
                    t58.e(m7a.b0, ra3Var10, Integer.valueOf(iHashCode7));
                    t58.d(ra3Var10);
                    t58.e(m7a.Y, ra3Var10, lu4VarD8);
                    j33.r(0, ij1Var2, ra3Var10, true);
                } else {
                    ra3Var10.U();
                }
                return mm7Var;
            case 23:
                Integer num = (Integer) obj4;
                String str3 = (String) obj3;
                ra3 ra3Var11 = (ra3) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (ra3Var11.R(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    iu4 iu4Var4 = iu4.b;
                    lu4 lu4VarM = ze9.m(iu4Var4, 16.0f, 0.0f, 18.0f, 0.0f, 10);
                    f96 f96VarA = e96.a(tm9Var, ro3.f0, ra3Var11, 54);
                    int iHashCode8 = Long.hashCode(ra3Var11.T);
                    qk5 qk5VarL8 = ra3Var11.l();
                    lu4 lu4VarD9 = x29.d(ra3Var11, lu4VarM);
                    qk1.h.getClass();
                    ra3Var11.e0();
                    if (ra3Var11.S) {
                        ra3Var11.k(e04Var);
                    } else {
                        ra3Var11.n0();
                    }
                    t58.e(m7a.a0, ra3Var11, f96VarA);
                    t58.e(m7a.Z, ra3Var11, qk5VarL8);
                    t58.e(m7a.b0, ra3Var11, Integer.valueOf(iHashCode8));
                    t58.d(ra3Var11);
                    t58.e(m7a.Y, ra3Var11, lu4VarD9);
                    if (num != null) {
                        ra3Var11.a0(-1356883744);
                        uq3.a(no8.e(num.intValue(), ra3Var11, 6), null, null, 0L, ra3Var11, 48, 12);
                        ra3Var = ra3Var11;
                        h5a.b(ra3Var, nt6.n(iu4Var4, 12.0f));
                        ra3Var.p(false);
                    } else {
                        ra3Var = ra3Var11;
                        ra3Var.a0(-1356576224);
                        ra3Var.p(false);
                    }
                    nc7.b(str3, ze9.m(w48.j(), 0.0f, 0.0f, 0.0f, 1.5f, 7), 0L, null, 0L, n63.b0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var.j(jn4.a)).b.m, 0L, jaa.e(15.5d), null, null, 0L, 0L, new om5(), null, 0, 16252925), ra3Var, 1572912, 0, 131004);
                    ra3Var.p(true);
                } else {
                    ra3Var11.U();
                }
                return mm7Var;
            case 24:
                n37 n37Var = (n37) obj;
                in1 in1Var = (in1) obj2;
                return ((sn4) obj4).f(n37Var, n37Var.M(new ij1(-431986394, true, new ud0(25, (ij1) obj3, new u70(n37Var, in1Var.a))), mm7Var), in1Var.a);
            case 25:
                ij1 ij1Var3 = (ij1) obj4;
                u70 u70Var = (u70) obj3;
                ra3 ra3Var12 = (ra3) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (ra3Var12.R(1 & iIntValue12, (iIntValue12 & 3) != 2)) {
                    ij1Var3.h(u70Var, ra3Var12, 0);
                } else {
                    ra3Var12.U();
                }
                return mm7Var;
            case 26:
                wf5 wf5Var = (wf5) obj4;
                o93 o93Var = (o93) obj3;
                ra3 ra3Var13 = (ra3) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (ra3Var13.R(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    lu4 lu4VarH = ze9.h(nt6.a(iu4Var, ga0.c, ((Boolean) sr5.a.getValue()).booleanValue() ? 36.0f : 40.0f), wf5Var);
                    f96 f96VarA2 = e96.a(tm9Var, ro3.f0, ra3Var13, 54);
                    int iHashCode9 = Long.hashCode(ra3Var13.T);
                    qk5 qk5VarL9 = ra3Var13.l();
                    lu4 lu4VarD10 = x29.d(ra3Var13, lu4VarH);
                    qk1.h.getClass();
                    ra3Var13.e0();
                    if (ra3Var13.S) {
                        ra3Var13.k(e04Var);
                    } else {
                        ra3Var13.n0();
                    }
                    t58.e(m7a.a0, ra3Var13, f96VarA2);
                    t58.e(m7a.Z, ra3Var13, qk5VarL9);
                    t58.e(m7a.b0, ra3Var13, Integer.valueOf(iHashCode9));
                    t58.d(ra3Var13);
                    t58.e(m7a.Y, ra3Var13, lu4VarD10);
                    o93Var.h(h96.a, ra3Var13, 6);
                    ra3Var13.p(true);
                } else {
                    ra3Var13.U();
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                w8a.a((lu4) obj4, (a01) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                j6 j6Var = (j6) obj4;
                qz6 qz6Var2 = (qz6) obj3;
                ra3 ra3Var14 = (ra3) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (ra3Var14.R(1 & iIntValue14, (iIntValue14 & 3) != 2)) {
                    boolean z6 = ((n31) qz6Var2.getValue()).b;
                    boolean zH11 = ra3Var14.h(j6Var);
                    Object objO22 = ra3Var14.O();
                    if (zH11 || objO22 == lo8Var) {
                        objO22 = new yd0(j6Var, false ? 1 : 0);
                        ra3Var14.k0(objO22);
                    }
                    vt5.a(z6, (x83) objO22, ra3Var14, 0);
                } else {
                    ra3Var14.U();
                }
                return mm7Var;
            default:
                ((Integer) obj2).getClass();
                paa.b((g70) obj4, (z83) obj3, (ra3) obj, hv9.j(1));
                return mm7Var;
        }
    }

    public /* synthetic */ ud0(int i, Object obj, Object obj2, int i2) {
        this.U = i2;
        this.V = obj;
        this.W = obj2;
    }
}
