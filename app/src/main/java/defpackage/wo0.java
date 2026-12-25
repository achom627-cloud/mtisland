package defpackage;

import android.app.Activity;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wo0 implements o93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ qz6 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    public /* synthetic */ wo0(oy4 oy4Var, WidgetPickerActivity widgetPickerActivity, bx6 bx6Var, r43 r43Var, dc2 dc2Var, sd6 sd6Var, oy4 oy4Var2, Activity activity, cl4 cl4Var, oy4 oy4Var3) {
        this.V = oy4Var;
        this.Y = widgetPickerActivity;
        this.Z = bx6Var;
        this.a0 = r43Var;
        this.b0 = dc2Var;
        this.c0 = sd6Var;
        this.W = oy4Var2;
        this.d0 = activity;
        this.e0 = cl4Var;
        this.X = oy4Var3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.e0;
        Object obj5 = this.d0;
        Object obj6 = this.c0;
        Object obj7 = this.b0;
        Object obj8 = this.a0;
        Object obj9 = this.Z;
        Object obj10 = this.Y;
        switch (i) {
            case 0:
                final q05 q05Var = (q05) obj10;
                final oy4 oy4Var = (oy4) obj9;
                final bp0 bp0Var = (bp0) obj5;
                final dt7 dt7Var = (dt7) obj4;
                final qz6 qz6Var = (qz6) obj6;
                final oy4 oy4Var2 = (oy4) obj8;
                final oy4 oy4Var3 = (oy4) obj7;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((ih1) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    xz2 xz2Var = nt6.c;
                    final oy4 oy4Var4 = this.X;
                    ij1 ij1VarC = i29.c(6351680, new vo0(2, q05Var, oy4Var4), ra3Var);
                    final qz6 qz6Var2 = this.V;
                    final qz6 qz6Var3 = this.W;
                    gf5.e(xz2Var, false, null, ij1VarC, i29.c(1232017473, new n93() { // from class: yo0
                        @Override // defpackage.n93
                        public final Object k(Object obj11, Object obj12) {
                            bp0 bp0Var2;
                            qz6 qz6Var4;
                            oy4 oy4Var5;
                            ra3 ra3Var2 = (ra3) obj11;
                            int iIntValue2 = ((Integer) obj12).intValue();
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                xz2 xz2Var2 = nt6.c;
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode = Long.hashCode(ra3Var2.T);
                                qk5 qk5VarL = ra3Var2.l();
                                lu4 lu4VarD = x29.d(ra3Var2, xz2Var2);
                                qk1.h.getClass();
                                ra3Var2.e0();
                                if (ra3Var2.S) {
                                    ra3Var2.k(u64.M0);
                                } else {
                                    ra3Var2.n0();
                                }
                                t58.e(m7a.a0, ra3Var2, sn4VarD);
                                t58.e(m7a.Z, ra3Var2, qk5VarL);
                                t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                                t58.d(ra3Var2);
                                t58.e(m7a.Y, ra3Var2, lu4VarD);
                                float f = gn1.a;
                                oy4 oy4Var6 = oy4Var4;
                                ij1 ij1VarC2 = i29.c(-279914046, new vd(oy4Var6, 1), ra3Var2);
                                qz6 qz6Var5 = qz6Var3;
                                qz6 qz6Var6 = qz6Var;
                                oy4 oy4Var7 = oy4Var;
                                oy4 oy4Var8 = oy4Var2;
                                ij1 ij1VarC3 = i29.c(-1464989215, new c7(qz6Var5, qz6Var6, oy4Var6, oy4Var7, oy4Var8, 2), ra3Var2);
                                boolean zF = ra3Var2.f(oy4Var7);
                                qz6 qz6Var7 = qz6Var2;
                                boolean zF2 = zF | ra3Var2.f(qz6Var7);
                                bp0 bp0Var3 = bp0Var;
                                boolean zH = zF2 | ra3Var2.h(bp0Var3);
                                dt7 dt7Var2 = dt7Var;
                                boolean zH2 = zH | ra3Var2.h(dt7Var2);
                                Object objO = ra3Var2.O();
                                if (zH2 || objO == wk1.a) {
                                    objO = new q70(oy4Var7, bp0Var3, qz6Var7, dt7Var2, oy4Var8, oy4Var3, 1);
                                    bp0Var2 = bp0Var3;
                                    qz6Var4 = qz6Var7;
                                    oy4Var5 = oy4Var8;
                                    ra3Var2.k0(objO);
                                } else {
                                    qz6Var4 = qz6Var7;
                                    bp0Var2 = bp0Var3;
                                    oy4Var5 = oy4Var8;
                                }
                                gf5.c(xz2Var2, ij1VarC2, ij1VarC3, (z83) objO, false, null, null, null, ra3Var2, 3462, 480);
                                cs9.a(t70.a, i29.c(938294970, new e01(bp0Var2, q05Var, qz6Var4, oy4Var5), ra3Var2), ra3Var2, 54);
                                ra3Var2.p(true);
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 27654, 6);
                }
                break;
            default:
                final WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj10;
                bx6 bx6Var = (bx6) obj9;
                r43 r43Var = (r43) obj8;
                final dc2 dc2Var = (dc2) obj7;
                final sd6 sd6Var = (sd6) obj6;
                final Activity activity = (Activity) obj5;
                final cl4 cl4Var = (cl4) obj4;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                int i2 = WidgetPickerActivity.A0;
                ((ih1) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    qz6 qz6Var4 = this.V;
                    Boolean boolValueOf = Boolean.valueOf(((eb1) qz6Var4.getValue()).b);
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                    int i3 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                    Object objO = ra3Var2.O();
                    lo8 lo8Var = wk1.a;
                    if (objO == lo8Var) {
                        objO = new nr7(15);
                        ra3Var2.k0(objO);
                    }
                    ln4.b(boolValueOf, lu4VarE, (z83) objO, null, null, null, i29.c(-1250709030, new kx7(qz6Var4, widgetPickerActivity, bx6Var, r43Var, 0), ra3Var2), ra3Var2, 1573248, 56);
                    final dt7 dt7Var2 = (dt7) ra3Var2.j(xq7.f);
                    final v94 v94VarA = y94.a(0, 0, 3, ra3Var2);
                    xz2 xz2Var2 = nt6.c;
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, xz2Var2);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, sn4VarD);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    Boolean boolValueOf2 = Boolean.valueOf(((eb1) qz6Var4.getValue()).a);
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new nr7(16);
                        ra3Var2.k0(objO2);
                    }
                    z83 z83Var = (z83) objO2;
                    final qz6 qz6Var5 = this.W;
                    final oy4 oy4Var5 = this.X;
                    ln4.b(boolValueOf2, null, z83Var, null, null, null, i29.c(-1569864032, new p93() { // from class: lx7
                        @Override // defpackage.p93
                        public final Object s(Object obj11, Object obj12, Object obj13, Object obj14) {
                            boolean zBooleanValue = ((Boolean) obj12).booleanValue();
                            ra3 ra3Var3 = (ra3) obj13;
                            int iIntValue3 = ((Integer) obj14).intValue();
                            int i4 = WidgetPickerActivity.A0;
                            ((lk) obj11).getClass();
                            if ((iIntValue3 & 48) == 0) {
                                iIntValue3 |= ra3Var3.g(zBooleanValue) ? 32 : 16;
                            }
                            if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                ra3Var3.U();
                            } else if (zBooleanValue) {
                                ra3Var3.a0(79562526);
                                xz2 xz2Var3 = nt6.c;
                                sn4 sn4VarD2 = o70.d(ro3.Z, false);
                                int iHashCode2 = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL2 = ra3Var3.l();
                                lu4 lu4VarD2 = x29.d(ra3Var3, xz2Var3);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, sn4VarD2);
                                t58.e(m7a.Z, ra3Var3, qk5VarL2);
                                t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode2));
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD2);
                                hw5.a(null, 0L, 0.0f, 0L, 0, 0.0f, ra3Var3, 0);
                                ra3Var3.p(true);
                                ra3Var3.p(false);
                            } else {
                                ra3Var3.a0(80000525);
                                int i5 = ln4.i(dc2Var.C(st6.m));
                                WidgetPickerActivity widgetPickerActivity2 = widgetPickerActivity;
                                widgetPickerActivity2.x().e.getClass();
                                zf zfVarA = dk5.a(er3.W, i5);
                                lu4 lu4VarO = x79.o(iu4.b, st6.d / 2.0f);
                                wf5 wf5Var = new wf5(16.0f, 22.0f, 16.0f, sd6Var.j + 16.0f);
                                qz6 qz6Var6 = qz6Var5;
                                boolean zF = ra3Var3.f(qz6Var6) | ra3Var3.h(zfVarA);
                                dt7 dt7Var3 = dt7Var2;
                                boolean zH = zF | ra3Var3.h(dt7Var3) | ra3Var3.h(widgetPickerActivity2);
                                Activity activity2 = activity;
                                boolean zH2 = zH | ra3Var3.h(activity2);
                                cl4 cl4Var2 = cl4Var;
                                boolean zH3 = zH2 | ra3Var3.h(cl4Var2);
                                Object objO3 = ra3Var3.O();
                                if (zH3 || objO3 == wk1.a) {
                                    is0 is0Var = new is0(qz6Var6, zfVarA, dt7Var3, widgetPickerActivity2, activity2, cl4Var2, oy4Var5, 6);
                                    ra3Var3.k0(is0Var);
                                    objO3 = is0Var;
                                }
                                s8a.a(lu4VarO, v94VarA, wf5Var, null, null, null, false, null, (z83) objO3, ra3Var3, 0, 504);
                                ra3Var3.p(false);
                            }
                            return mm7.a;
                        }
                    }, ra3Var2), ra3Var2, 1573248, 58);
                    ze9.a(v94VarA, ze9.m(nt6.b(t70.a.a(iu4Var, ro3.a0), 1.0f), 0.0f, 22.0f, 4.0f, 0.0f, 9), ((hn4) ra3Var2.j(jn4.a)).a.a, ra3Var2, 0);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ wo0(q05 q05Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, bp0 bp0Var, dt7 dt7Var, oy4 oy4Var4, oy4 oy4Var5, oy4 oy4Var6, oy4 oy4Var7) {
        this.Y = q05Var;
        this.X = oy4Var;
        this.Z = oy4Var2;
        this.V = oy4Var3;
        this.d0 = bp0Var;
        this.e0 = dt7Var;
        this.W = oy4Var4;
        this.c0 = oy4Var5;
        this.a0 = oy4Var6;
        this.b0 = oy4Var7;
    }
}
