package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m7 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ pg1 V;
    public final /* synthetic */ w7 W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ oy4 Y;

    public /* synthetic */ m7(pg1 pg1Var, w7 w7Var, qz6 qz6Var, oy4 oy4Var) {
        this.V = pg1Var;
        this.W = w7Var;
        this.X = qz6Var;
        this.Y = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        oy4 oy4Var = this.Y;
        qz6 qz6Var = this.X;
        w7 w7Var = this.W;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean z = ((n31) oy4Var.getValue()).b;
                    boolean zH = ra3Var.h(w7Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new k7(w7Var, 6);
                        ra3Var.k0(objO);
                    }
                    k21 k21Var = ((y31) qz6Var.getValue()).a;
                    g77 g77Var = k21.h1;
                    ms9.c(z, (x83) objO, k21Var, this.V, ra3Var, 512);
                    do4.d(((y31) qz6Var.getValue()).a.e == dv6.V, null, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, bg8.a, ra3Var, 200064, 18);
                    do4.d(((y31) qz6Var.getValue()).a.f == cv6.W, null, ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, bg8.b, ra3Var, 200064, 18);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    boolean zBooleanValue = ((Boolean) qz6Var.getValue()).booleanValue();
                    g77 g77Var2 = k21.h1;
                    long j = v90.a().m;
                    long j2 = ((y31) oy4Var.getValue()).a.m;
                    boolean z2 = ((y31) oy4Var.getValue()).a.n;
                    boolean zH2 = ra3Var2.h(w7Var);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new k7(w7Var, 14);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH3 = ra3Var2.h(w7Var);
                    Object objO3 = ra3Var2.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new p7(w7Var, 7);
                        ra3Var2.k0(objO3);
                    }
                    n93 n93Var = (n93) objO3;
                    boolean zH4 = ra3Var2.h(w7Var);
                    Object objO4 = ra3Var2.O();
                    if (zH4 || objO4 == lo8Var) {
                        objO4 = new r7(w7Var, 16);
                        ra3Var2.k0(objO4);
                    }
                    z83 z83Var = (z83) objO4;
                    boolean zH5 = ra3Var2.h(w7Var);
                    Object objO5 = ra3Var2.O();
                    if (zH5 || objO5 == lo8Var) {
                        objO5 = new r7(w7Var, 17);
                        ra3Var2.k0(objO5);
                    }
                    i1a.a(iu4Var, zBooleanValue, j, j2, z2, this.V, R.string.add_slider_toggle_colors, x83Var, n93Var, z83Var, (z83) objO5, ra3Var2, 6);
                    er3 er3Var = ((y31) oy4Var.getValue()).a.M;
                    er3 er3Var2 = v90.a().M;
                    boolean zH6 = ra3Var2.h(w7Var);
                    Object objO6 = ra3Var2.O();
                    if (zH6 || objO6 == lo8Var) {
                        objO6 = new r7(w7Var, 18);
                        ra3Var2.k0(objO6);
                    }
                    z83 z83Var2 = (z83) objO6;
                    boolean zH7 = ra3Var2.h(w7Var);
                    Object objO7 = ra3Var2.O();
                    if (zH7 || objO7 == lo8Var) {
                        objO7 = new r7(w7Var, 19);
                        ra3Var2.k0(objO7);
                    }
                    a3a.a(R.string.add_slider_toggle_shape, er3Var, er3Var2, z83Var2, (z83) objO7, false, ra3Var2, 6, 64);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ m7(oy4 oy4Var, w7 w7Var, qz6 qz6Var, pg1 pg1Var) {
        this.Y = oy4Var;
        this.W = w7Var;
        this.X = qz6Var;
        this.V = pg1Var;
    }
}
