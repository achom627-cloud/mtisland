package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kx7 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ kx7(qz6 qz6Var, Object obj, Object obj2, Object obj3, int i) {
        this.U = i;
        this.V = qz6Var;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        ht0 ht0Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.W;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj7;
                bx6 bx6Var = (bx6) obj6;
                r43 r43Var = (r43) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ra3 ra3Var = (ra3) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                int i2 = WidgetPickerActivity.A0;
                ((lk) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ra3Var.g(zBooleanValue) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    ra3Var.U();
                } else {
                    long j = ef1.i;
                    ma7 ma7VarN = cn2.n(p58.f(ra3Var).q, p58.f(ra3Var).q, j, j, j, j, j, ra3Var, 2147469260);
                    xz2 xz2Var = nt6.c;
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, xz2Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, f96VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                    boolean zF = ra3Var.f(qz6Var) | ra3Var.h(widgetPickerActivity);
                    Object objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        objO = new jx7(qz6Var, widgetPickerActivity, 0);
                        ra3Var.k0(objO);
                    }
                    kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO, ra3Var, 0);
                    if (zBooleanValue) {
                        ra3Var.a0(1269685662);
                        boolean zF2 = ra3Var.f(bx6Var);
                        Object objO2 = ra3Var.O();
                        if (zF2 || objO2 == lo8Var) {
                            objO2 = new f5(r43Var, bx6Var, null, 4);
                            ra3Var.k0(objO2);
                        }
                        f79.c((n93) objO2, ra3Var, mm7Var);
                        lu4 lu4VarD2 = a89.d(g96.b(ze9.k(iu4Var, 0.0f, 0.0f, 2), 1.0f), r43Var);
                        String str = ((eb1) qz6Var.getValue()).c;
                        hd7 hd7VarA = hd7.a(p58.g(ra3Var).g, p58.f(ra3Var).q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
                        boolean zH = ra3Var.h(widgetPickerActivity);
                        Object objO3 = ra3Var.O();
                        if (zH || objO3 == lo8Var) {
                            objO3 = new y97(11, widgetPickerActivity);
                            ra3Var.k0(objO3);
                        }
                        n9a.b(str, (z83) objO3, lu4VarD2, false, hd7VarA, u59.a, null, null, null, null, true, 0, 0, null, ma7VarN, ra3Var, 12582912, 12582912, 4063064);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(1271578553);
                        nc7.b(p6a.c(R.string.widget_picker_title, ra3Var), nt6.p(ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 20.0f, 0.0f, 16.0f, 0.0f, 10), 2), p58.f(ra3Var).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).g, ra3Var, 1572864, 0, 131000);
                        lq3 lq3Var = new lq3(p58.f(ra3Var).H, p58.f(ra3Var).s, p58.f(ra3Var).F, p58.f(ra3Var).s);
                        s86 s86Var = t86.a;
                        lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                        int i3 = st6.a;
                        lu4 lu4VarE = ln8.e(nt6.i(lu4VarM, 40.0f), s86Var);
                        boolean zH2 = ra3Var.h(widgetPickerActivity);
                        Object objO4 = ra3Var.O();
                        if (zH2 || objO4 == lo8Var) {
                            objO4 = new gc7(8, widgetPickerActivity);
                            ra3Var.k0(objO4);
                        }
                        r4a.b((x83) objO4, lu4VarE, false, lq3Var, null, s86Var, i29.c(166801652, new db7(8, (byte) 0), ra3Var), ra3Var, 1572864, 20);
                        ra3Var.p(false);
                    }
                    ra3Var.p(true);
                }
                break;
            default:
                oy4 oy4Var = (oy4) qz6Var;
                ht0 ht0Var2 = (ht0) obj7;
                oy4 oy4Var2 = (oy4) obj6;
                an0 an0Var = (an0) obj5;
                er0 er0Var = (er0) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                int i4 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? ra3Var2.f(er0Var) : ra3Var2.h(er0Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i4 |= ra3Var2.g(zBooleanValue2) ? 32 : 16;
                }
                if (!ra3Var2.R(i4 & 1, (i4 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    boolean z = (i4 & 112) == 32;
                    Object objO5 = ra3Var2.O();
                    if (z || objO5 == lo8Var) {
                        objO5 = a5a.e(new lq0(oy4Var2, an0Var, zBooleanValue2, 0));
                        ra3Var2.k0(objO5);
                    }
                    qz6 qz6Var2 = (qz6) objO5;
                    Object objO6 = ra3Var2.O();
                    if (objO6 == lo8Var) {
                        objO6 = a5a.e(new nn0(an0Var, 7));
                        ra3Var2.k0(objO6);
                    }
                    qz6 qz6Var3 = (qz6) objO6;
                    hs4 hs4VarG = r48.g(((Boolean) qz6Var2.getValue()).booleanValue(), ((Boolean) qz6Var3.getValue()).booleanValue(), ra3Var2, 0);
                    Object objO7 = ra3Var2.O();
                    Object obj8 = objO7;
                    if (objO7 == lo8Var) {
                        tj3 tj3Var = new tj3();
                        tj3Var.a = null;
                        ra3Var2.k0(tj3Var);
                        obj8 = tj3Var;
                    }
                    tj3 tj3Var2 = (tj3) obj8;
                    if (oy4Var.getValue() == null || oz3.d(er0Var, oy4Var.getValue()) || (ht0Var = tj3Var2.a) == null) {
                        tj3Var2.a = ht0Var2;
                    } else {
                        ht0Var2 = ht0Var;
                    }
                    e39.b(new gx5[]{qq3.a.a(Integer.valueOf(hs4VarG.a)), qq3.b.a(Boolean.valueOf(!((Boolean) qz6Var3.getValue()).booleanValue()))}, i29.c(-1648769274, new e8(9, er0Var, hs4VarG, ht0Var2), ra3Var2), ra3Var2, 48);
                }
                break;
        }
        return mm7Var;
    }
}
