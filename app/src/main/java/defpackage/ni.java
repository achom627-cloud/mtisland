package defpackage;

import android.app.RemoteAction;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.session.MediaController;
import android.os.Bundle;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ ni(jo1 jo1Var, bo7 bo7Var, t04 t04Var, vf6 vf6Var) {
        this.U = 9;
        this.V = jo1Var;
        this.W = t04Var;
        this.X = vf6Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd A[LOOP:0: B:15:0x0079->B:28:0x00bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:334:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [rp1] */
    /* JADX WARN: Type inference failed for: r15v17 */
    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        float f;
        am0 am0Var;
        kj2 kj2Var;
        Object objG;
        int i = this.U;
        vd5 vd5Var = vd5.V;
        vd5 vd5Var2 = vd5.U;
        int i2 = 8;
        int i3 = 2;
        uc ucVar = 0;
        boolean zBooleanValue = false;
        boolean z = false;
        int i4 = 1;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i) {
            case 0:
                zt7 zt7Var = (zt7) obj4;
                u64 u64Var = (u64) obj2;
                zt7 zt7Var2 = (zt7) obj3;
                am0 am0VarQ = ((lj2) obj).J().q();
                if (zt7Var.V.getVisibility() != 8) {
                    zt7Var.v0 = true;
                    of5 of5Var = u64Var.h0;
                    ucVar = of5Var instanceof uc ? (uc) of5Var : 0;
                    if (ucVar != 0) {
                        Canvas canvasA = zb.a(am0VarQ);
                        ucVar.getAndroidViewsHandler$ui().getClass();
                        zt7Var2.draw(canvasA);
                    }
                    zt7Var.v0 = false;
                }
                return mm7Var;
            case 1:
                z83 z83Var = (z83) obj4;
                oy4 oy4Var = (oy4) obj2;
                ac7 ac7Var = (ac7) obj;
                ((oy4) obj3).setValue(ac7Var);
                boolean zD = oz3.d((String) oy4Var.getValue(), ac7Var.a.V);
                nm nmVar = ac7Var.a;
                oy4Var.setValue(nmVar.V);
                if (!zD) {
                    z83Var.n(nmVar.V);
                }
                return mm7Var;
            case 2:
                t7a.e((gr1) obj4, null, null, new q((x43) obj, (oy4) obj3, (xg7) obj2, null, 12), 3);
                return mm7Var;
            case 3:
                p3 p3Var = new p3(15, (gr1) obj3, (xg7) obj2);
                o34[] o34VarArr = xk6.a;
                ((zk6) obj).b(mk6.c, new l1((String) obj4, p3Var));
                return mm7Var;
            case 4:
                z83 z83Var2 = (z83) obj4;
                ((kf2) obj).getClass();
                z83Var2.n(new up0(0, (List) obj3, (ug5) obj2));
                return new j4(i2, z83Var2);
            case 5:
                qx0 qx0Var = (qx0) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                ((kf2) obj).getClass();
                qx0Var.k.startListening();
                fx7 fx7Var = qx0Var.m;
                f21 f21Var = (f21) ((g21) obj2);
                int i5 = f21Var.b;
                int i6 = f21Var.c;
                Integer numValueOf = Integer.valueOf(i5);
                if (i5 <= 0) {
                    numValueOf = null;
                }
                oy4Var2.setValue(numValueOf != null ? (AppWidgetHostView) fx7Var.d.getOrDefault(new ix7(numValueOf.intValue(), i6), null) : null);
                return new ir(qx0Var, 1);
            case 6:
                Context context = (Context) obj4;
                AppWidgetHostView appWidgetHostView = (AppWidgetHostView) obj2;
                tx3 tx3Var = (tx3) obj;
                int i7 = ln4.i(xq7.O(context, (int) (tx3Var.a >> 32)));
                int i8 = ln4.i(xq7.O(context, (int) (tx3Var.a & 4294967295L)));
                Bundle bundle = new Bundle();
                bundle.putInt("appWidgetMinWidth", i7);
                bundle.putInt("appWidgetMinHeight", i8);
                bundle.putInt("appWidgetMaxWidth", i7);
                bundle.putInt("appWidgetMaxHeight", i8);
                bundle.putInt("appWidgetCategory", 1);
                ((AppWidgetManager) obj3).updateAppWidgetOptions(appWidgetHostView.getId(), bundle);
                appWidgetHostView.updateAppWidgetSize(bundle, i7, i8, i7, i8);
                return mm7Var;
            case 7:
                x83 x83Var = (x83) obj3;
                oy4 oy4Var3 = (oy4) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fFloatValue = ((Number) ((lj) obj4).e()).floatValue();
                if (fFloatValue > 0.001f) {
                    rs1 rs1Var = (rs1) x83Var.c();
                    if (pt0.e(rs1Var)) {
                        float fC = lj2Var.C(4.0f) * fFloatValue;
                        if (fC >= 0.3f) {
                            zf zfVarA = rs1Var.a();
                            ic1 ic1VarJ = lj2Var.J();
                            long jY = ic1VarJ.y();
                            ic1VarJ.q().m();
                            try {
                                ((i36) ic1VarJ.V).E(zfVarA, 0);
                                lj2.G0(lj2Var, zfVarA, ((ef1) oy4Var3.getValue()).a, 0.0f, new a37(fC * 2.0f, 0.0f, 0, 1, 22), 52);
                            } finally {
                                uq1.r(ic1VarJ, jY);
                            }
                        }
                    }
                }
                return mm7Var;
            case 8:
                x6 x6Var = (x6) obj4;
                er3 er3Var = (er3) obj3;
                oy4 oy4Var4 = (oy4) obj2;
                dn5 dn5Var = (dn5) dn5.g0.get(((Integer) obj).intValue());
                if (dn5Var != dn5.W && ((y31) oy4Var4.getValue()).a.N == er3.U) {
                    x6Var.u(er3Var);
                }
                x6Var.getClass();
                dn5Var.getClass();
                xq7.I(x6Var, new o(x6Var, dn5Var, ucVar, 4));
                return mm7Var;
            case 9:
                jo1 jo1Var = (jo1) obj4;
                t04 t04Var = (t04) obj3;
                vf6 vf6Var = (vf6) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                f = jo1Var.k0 ? 1.0f : -1.0f;
                wf6 wf6Var = jo1Var.j0;
                long jF = wf6Var.f(wf6Var.i(f * fFloatValue2));
                wf6 wf6Var2 = vf6Var.a;
                float fH = wf6Var.h(wf6Var.f(wf6Var2.d(wf6Var2.k, jF, 1))) * f;
                if (Math.abs(fH) < Math.abs(fFloatValue2)) {
                    t04Var.m(dv9.b("Scroll animation cancelled because scroll was not consumed (" + fH + " < " + fFloatValue2 + ")", null));
                }
                return mm7Var;
            case 10:
                hb4 hb4Var = (hb4) obj4;
                ac7 ac7Var2 = (ac7) obj3;
                s95 s95Var = (s95) obj2;
                lj2 lj2Var2 = (lj2) obj;
                tc7 tc7VarD = hb4Var.d();
                if (tc7VarD != null) {
                    am0 am0VarQ2 = lj2Var2.J().q();
                    long j = ((ad7) hb4Var.A.getValue()).a;
                    long j2 = ((ad7) hb4Var.B.getValue()).a;
                    sc7 sc7Var = tc7VarD.a;
                    vv4 vv4Var = sc7Var.b;
                    rc7 rc7Var = sc7Var.a;
                    sf sfVar = hb4Var.y;
                    long j3 = hb4Var.z;
                    if (!ad7.c(j)) {
                        sfVar.h(j3);
                        int iL = s95Var.l(ad7.f(j));
                        int iL2 = s95Var.l(ad7.e(j));
                        if (iL != iL2) {
                            am0VarQ2.i(sc7Var.i(iL, iL2), sfVar);
                        }
                    } else if (!ad7.c(j2)) {
                        long jB = rc7Var.b.b();
                        ef1 ef1Var = jB != 16 ? new ef1(jB) : null;
                        long j4 = ef1Var != null ? ef1Var.a : ef1.b;
                        sfVar.h(ef1.b(ef1.e(j4) * 0.2f, j4));
                        int iL3 = s95Var.l(ad7.f(j2));
                        int iL4 = s95Var.l(ad7.e(j2));
                        if (iL3 != iL4) {
                            am0VarQ2.i(sc7Var.i(iL3, iL4), sfVar);
                        }
                    } else if (!ad7.c(ac7Var2.b)) {
                        sfVar.h(j3);
                        long j5 = ac7Var2.b;
                        int iL5 = s95Var.l(ad7.f(j5));
                        int iL6 = s95Var.l(ad7.e(j5));
                        if (iL5 != iL6) {
                            am0VarQ2.i(sc7Var.i(iL5, iL6), sfVar);
                        }
                    }
                    boolean z2 = sc7Var.d() && rc7Var.f != 3;
                    if (z2) {
                        long j6 = sc7Var.c;
                        x16 x16VarC = nv9.c(0L, (((long) Float.floatToRawIntBits((int) (j6 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j6 >> 32))) << 32));
                        am0VarQ2.m();
                        am0.l(am0VarQ2, x16VarC);
                    }
                    px6 px6Var = rc7Var.b.a;
                    ga7 ga7Var = px6Var.m;
                    cc7 cc7Var = px6Var.a;
                    if (ga7Var == null) {
                        ga7Var = ga7.b;
                    }
                    ga7 ga7Var2 = ga7Var;
                    io6 io6Var = px6Var.n;
                    if (io6Var == null) {
                        io6Var = io6.d;
                    }
                    io6 io6Var2 = io6Var;
                    mj2 mj2Var = px6Var.p;
                    if (mj2Var == null) {
                        mj2Var = vz2.a;
                    }
                    mj2 mj2Var2 = mj2Var;
                    try {
                        x80 x80VarB = cc7Var.b();
                        bc7 bc7Var = bc7.a;
                        try {
                            if (x80VarB != null) {
                                am0Var = am0VarQ2;
                                vv4Var.k(am0Var, x80VarB, cc7Var != bc7Var ? cc7Var.c() : 1.0f, io6Var2, ga7Var2, mj2Var2);
                            } else {
                                am0Var = am0VarQ2;
                                vv4.j(vv4Var, am0Var, cc7Var != bc7Var ? cc7Var.a() : ef1.b, io6Var2, ga7Var2, mj2Var2, 0, 32);
                            }
                            if (z2) {
                                am0Var.j();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (z2) {
                                am0VarQ2.j();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return mm7Var;
            case 11:
                eb2 eb2Var = (eb2) obj4;
                ei1 ei1Var = (ei1) obj3;
                wa7 wa7Var = (wa7) obj2;
                Throwable th3 = (Throwable) obj;
                if (th3 == null) {
                    wa7Var.n(eb2Var.r());
                    ei1Var.e0(mm7Var);
                    return mm7Var;
                }
                if (th3 instanceof CancellationException) {
                    ei1Var.w((CancellationException) th3);
                } else {
                    ei1Var.y0(th3);
                }
                return mm7Var;
            case 12:
                z83 z83Var3 = (z83) obj3;
                dm1 dm1Var = (dm1) obj2;
                jq3 jq3Var = (jq3) df1.I(((Integer) obj).intValue(), (List) obj4);
                if (jq3Var != null) {
                    if (jq3Var == q39.b(dm1Var)) {
                        jq3Var = jq3.U;
                    }
                    z83Var3.n(jq3Var);
                }
                return mm7Var;
            case 13:
                g26 g26Var = (g26) obj4;
                wl wlVar = (wl) obj;
                float fFloatValue3 = ((Number) wlVar.e.getValue()).floatValue() - g26Var.U;
                float fA = ((xe6) obj3).a(fFloatValue3);
                g26Var.U = ((Number) wlVar.e.getValue()).floatValue();
                ((g26) obj2).U = ((Number) wlVar.a.b.n(wlVar.f)).floatValue();
                if (Math.abs(fFloatValue3 - fA) > 0.5f) {
                    wlVar.a();
                }
                return mm7Var;
            case 14:
                Context context2 = (Context) obj3;
                ca7 ca7Var = (ca7) obj2;
                mp1 mp1Var = (mp1) obj;
                List list = ((p97) obj4).a;
                int size = list.size();
                for (int i9 = 0; i9 < size; i9++) {
                    o97 o97Var = (o97) list.get(i9);
                    if (o97Var instanceof w97) {
                        w97 w97Var = (w97) o97Var;
                        mp1.b(mp1Var, new a0(15, w97Var), w97Var.c == 0 ? null : new ij1(-1930700965, true, new v97(i3, w97Var)), new up0(18, w97Var, ca7Var), 6);
                    } else if (o97Var instanceof da7) {
                        da7 da7Var = (da7) o97Var;
                        if (context2 != null) {
                            int i10 = da7Var.c;
                            TextClassification textClassification = da7Var.b;
                            Drawable drawable = da7Var.d;
                            if (i10 < 0) {
                                mp1.b(mp1Var, new aw4(20, textClassification), drawable != null ? new ij1(-1123224187, true, new v97(z ? 1 : 0, drawable)) : null, new ga5(23, context2, textClassification), 6);
                            } else {
                                RemoteAction remoteAction = textClassification.getActions().get(i10);
                                mp1.b(mp1Var, new aw4(21, remoteAction), drawable != null ? new ij1(1106162332, true, new v97(i4, drawable)) : null, new fa5(27, remoteAction), 6);
                            }
                        }
                    } else if (o97Var instanceof ba7) {
                        mp1Var.a.add(tp8.b);
                    }
                }
                return mm7Var;
            case 15:
                tw6 tw6Var = (tw6) obj4;
                uz4 uz4Var = (uz4) obj3;
                tw6Var.add(uz4Var);
                return new ek((od2) obj2, uz4Var, tw6Var);
            case 16:
                vn4 vn4Var = (vn4) obj4;
                ti2 ti2Var = (ti2) obj3;
                tl5 tl5Var = (tl5) obj2;
                sl5 sl5Var = (sl5) obj;
                boolean zV = vn4Var.v();
                gb gbVar = ti2Var.i0;
                float f2 = zV ? gbVar.g().f(((mc2) ti2Var.i0.h).getValue()) : ((fi5) gbVar.i).i();
                boolean zV2 = vn4Var.v();
                if (Float.isNaN(f2)) {
                    throw new hb(zV2, ti2Var.l0, ti2Var.i0.g(), ((mc2) ti2Var.i0.h).getValue());
                }
                f = (x99.h(ti2Var).t0 == d64.V && ti2Var.k0 == vd5Var) ? -1.0f : 1.0f;
                vd5 vd5Var3 = ti2Var.k0;
                float f3 = vd5Var3 == vd5Var ? f * f2 : 0.0f;
                if (vd5Var3 != vd5Var2) {
                    f2 = 0.0f;
                }
                sl5Var.U = true;
                sl5Var.i(tl5Var, ln4.i(f3), ln4.i(f2), 0.0f);
                sl5Var.U = false;
                return mm7Var;
            case 17:
                ui2 ui2Var = (ui2) obj3;
                tl5 tl5Var2 = (tl5) obj2;
                sl5 sl5Var2 = (sl5) obj;
                boolean zV3 = ((vn4) obj4).v();
                fb fbVar = ui2Var.i0;
                float fD = zV3 ? fbVar.d().d(ui2Var.i0.h.getValue()) : fbVar.f();
                vd5 vd5Var4 = ui2Var.k0;
                sl5Var2.i(tl5Var2, ln4.i(vd5Var4 == vd5Var ? fD : 0.0f), ln4.i(vd5Var4 == vd5Var2 ? fD : 0.0f), 0.0f);
                return mm7Var;
            case 18:
                eb ebVar = (eb) obj4;
                vd5 vd5Var5 = (vd5) obj2;
                long j7 = ((qh2) obj).a;
                long jI = ((ej2) obj3).H0 ? p95.i(-1.0f, j7) : p95.i(1.0f, j7);
                xi2 xi2Var = dj2.a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (vd5Var5 == vd5Var2 ? jI & 4294967295L : jI >> 32));
                switch (ebVar.a) {
                    case 0:
                        fb fbVar2 = (fb) ebVar.b;
                        bb.a(fbVar2.n, fbVar2.e(fIntBitsToFloat));
                        return mm7Var;
                    default:
                        ((bv6) ebVar.b).b(fIntBitsToFloat);
                        return mm7Var;
                }
            case 19:
                n43 n43Var = (n43) obj3;
                z83 z83Var4 = (z83) obj2;
                b53 b53Var = (b53) obj;
                if (!oz3.d(b53Var, (b53) obj4)) {
                    if (oz3.d(b53Var, n43Var.c)) {
                        ev2.r("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) z83Var4.n(b53Var)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 20:
                pi3 pi3Var = (pi3) obj4;
                vi3 vi3Var = (vi3) obj3;
                oy4 oy4Var5 = (oy4) obj2;
                pi3 pi3Var2 = (pi3) df1.I(((Integer) obj).intValue(), ti3.a);
                if (pi3Var2 != null && pi3Var2 != pi3Var) {
                    xq7.I(vi3Var, new jn2(vi3Var, pi3Var2, (rp1) ucVar, 28));
                    oy4Var5.setValue(Integer.valueOf(((Number) oy4Var5.getValue()).intValue() + 1));
                }
                return mm7Var;
            case 21:
                n04 n04Var = (n04) obj4;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                List list2 = n04Var.b;
                j94Var.h(list2.size(), null, new j5(12, list2), new ij1(2039820996, true, new vx0(list2, (List) obj3, n04Var, (x83) obj2, 2)));
                return mm7Var;
            case 22:
                w64 w64Var = (w64) obj4;
                cm0 cm0Var = w64Var.U;
                z83 z83Var5 = (z83) obj2;
                lj2 lj2Var3 = (lj2) obj;
                kj2 kj2Var2 = w64Var.V;
                w64Var.V = (kj2) obj3;
                try {
                    dc2 dc2VarS = lj2Var3.J().s();
                    d64 d64VarU = lj2Var3.J().u();
                    am0 am0VarQ3 = lj2Var3.J().q();
                    long jY2 = lj2Var3.J().y();
                    tg3 tg3Var = (tg3) lj2Var3.J().W;
                    dc2 dc2VarS2 = cm0Var.V.s();
                    d64 d64VarU2 = cm0Var.V.u();
                    am0 am0VarQ4 = cm0Var.V.q();
                    long jY3 = cm0Var.V.y();
                    ic1 ic1Var = cm0Var.V;
                    try {
                        tg3 tg3Var2 = (tg3) ic1Var.W;
                        ic1Var.F(dc2VarS);
                        ic1Var.G(d64VarU);
                        ic1Var.E(am0VarQ3);
                        ic1Var.H(jY2);
                        ic1Var.W = tg3Var;
                        am0VarQ3.m();
                        try {
                            z83Var5.n(w64Var);
                            am0VarQ3.j();
                            ic1 ic1Var2 = cm0Var.V;
                            ic1Var2.F(dc2VarS2);
                            ic1Var2.G(d64VarU2);
                            ic1Var2.E(am0VarQ4);
                            ic1Var2.H(jY3);
                            ic1Var2.W = tg3Var2;
                            w64Var.V = kj2Var2;
                            return mm7Var;
                        } catch (Throwable th4) {
                            kj2Var = kj2Var2;
                            try {
                                am0VarQ3.j();
                                ic1 ic1Var3 = cm0Var.V;
                                ic1Var3.F(dc2VarS2);
                                ic1Var3.G(d64VarU2);
                                ic1Var3.E(am0VarQ4);
                                ic1Var3.H(jY3);
                                ic1Var3.W = tg3Var2;
                                throw th4;
                            } catch (Throwable th5) {
                                th = th5;
                                w64Var.V = kj2Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        kj2Var = kj2Var2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    kj2Var = kj2Var2;
                }
                break;
            case 23:
                Void r1 = (Void) obj;
                ((kk0) obj4).e((ml0) obj3, qp1.a((Context) obj2));
                return r1;
            case 24:
                fc4 fc4Var = (fc4) obj4;
                final nc4 nc4Var = (nc4) obj3;
                final z83 z83Var6 = (z83) obj2;
                final j26 j26Var = new j26();
                cc4 cc4Var = new cc4() { // from class: ac4
                    @Override // defpackage.cc4
                    public final void r(fc4 fc4Var2, rb4 rb4Var) {
                        int i11 = bc4.a[rb4Var.ordinal()];
                        j26 j26Var2 = j26Var;
                        if (i11 == 1) {
                            j26Var2.U = z83Var6.n(nc4Var);
                        } else {
                            if (i11 != 2) {
                                return;
                            }
                            ly lyVar = (ly) j26Var2.U;
                            if (lyVar != null) {
                                lyVar.a();
                            }
                            j26Var2.U = null;
                        }
                    }
                };
                fc4Var.i().a(cc4Var);
                return new ek(i3, fc4Var, cc4Var, j26Var);
            case 25:
                fc4 fc4Var2 = (fc4) obj4;
                ni1 ni1Var = new ni1(i4, (rb4) obj3, (oy4) obj2);
                fc4Var2.i().a(ni1Var);
                return new my(5, fc4Var2, ni1Var);
            case 26:
                oy4 oy4Var6 = (oy4) obj3;
                List list3 = (List) obj2;
                if (Float.intBitsToFloat((int) (((p95) obj).a >> 32)) < ((int) (((l67) ((pq5) obj4)).s0 >> 32)) / 2) {
                    if (((Number) oy4Var6.getValue()).intValue() != 0) {
                        oy4Var6.setValue(Integer.valueOf(((Number) oy4Var6.getValue()).intValue() - 1));
                    }
                } else if (((Number) oy4Var6.getValue()).intValue() != list3.size() - 1) {
                    oy4Var6.setValue(Integer.valueOf(((Number) oy4Var6.getValue()).intValue() + 1));
                }
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                j26 j26Var2 = (j26) obj3;
                j26 j26Var3 = (j26) obj2;
                long jLongValue = ((Long) obj).longValue();
                MediaController mediaController = (MediaController) ((j26) obj4).U;
                if (mediaController != null) {
                    cp4.H(j26Var3);
                    mediaController.getTransportControls().seekTo(jLongValue);
                    ((x83) j26Var2.U).c();
                }
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ew4 ew4Var = (ew4) obj3;
                j26 j26Var4 = (j26) obj2;
                if (((Set) obj4).contains(obj) && (objG = ew4Var.c.g(obj)) != null) {
                    if (objG instanceof iy4) {
                        iy4 iy4Var = (iy4) objG;
                        Object[] objArr = iy4Var.b;
                        long[] jArr = iy4Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i11 = 0;
                            while (true) {
                                long j8 = jArr[i11];
                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                                    for (int i13 = 0; i13 < i12; i13++) {
                                        if ((255 & j8) < 128) {
                                            il6 il6Var = (il6) objArr[(i11 << 3) + i13];
                                            if (j26Var4.U == null) {
                                                j26Var4.U = new ArrayList();
                                            }
                                            ((List) j26Var4.U).add(il6Var);
                                        }
                                        j8 >>= 8;
                                    }
                                    if (i12 == 8) {
                                        if (i11 != length) {
                                            i11++;
                                        }
                                    }
                                } else if (i11 != length) {
                                    i11++;
                                }
                            }
                        }
                    } else {
                        il6 il6Var2 = (il6) objG;
                        if (j26Var4.U == null) {
                            j26Var4.U = new ArrayList();
                        }
                        ((List) j26Var4.U).add(il6Var2);
                    }
                }
                return mm7Var;
            default:
                ((dt7) obj4).d();
                ((z83) ((oy4) obj2).getValue()).n(Float.valueOf(xu9.b(Float.intBitsToFloat((int) (((p95) obj).a >> 32)) / ((int) (((l67) ((pq5) obj3)).s0 >> 32)), 0.0f, 1.0f)));
                return mm7Var;
        }
    }

    public /* synthetic */ ni(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public /* synthetic */ ni(g26 g26Var, xe6 xe6Var, g26 g26Var2, g92 g92Var) {
        this.U = 13;
        this.V = g26Var;
        this.W = xe6Var;
        this.X = g26Var2;
    }

    public /* synthetic */ ni(zt7 zt7Var, u64 u64Var, zt7 zt7Var2) {
        this.U = 0;
        this.V = zt7Var;
        this.X = u64Var;
        this.W = zt7Var2;
    }
}
