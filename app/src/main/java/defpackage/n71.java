package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n71 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ gp0 V;
    public final /* synthetic */ gp0 W;
    public final /* synthetic */ k81 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ pg1 Z;
    public final /* synthetic */ int a0;

    public /* synthetic */ n71(gp0 gp0Var, gp0 gp0Var2, k81 k81Var, boolean z, pg1 pg1Var, int i, int i2) {
        this.U = i2;
        this.V = gp0Var;
        this.W = gp0Var2;
        this.X = k81Var;
        this.Y = z;
        this.Z = pg1Var;
        this.a0 = i;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        e04 e04Var = u64.M0;
        js jsVar = i18.c;
        gp0 gp0Var = this.W;
        gp0 gp0Var2 = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(e04Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    float f = gp0Var2.e;
                    float f2 = gp0Var.e;
                    k81 k81Var = this.X;
                    boolean zH = ra3Var.h(k81Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new m71(k81Var, 8);
                        ra3Var.k0(objO);
                    }
                    e0a.d(iu4Var, R.string.card_color_outline_width, f, f2, 0.5f, 3.0f, 0.5f, null, (z83) objO, ra3Var, 1794054, 128);
                    w48.b(k81Var, lp0.V, this.Y, this.Z, this.a0, R.string.card_color_outline_color, R.string.card_color_outline_transparency, gp0Var2.f, gp0Var2.g, gp0Var.f, gp0Var2.h, gp0Var.h, null, false, ra3Var, 56, 12288);
                    ra3Var.p(true);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA2 = gh1.a(jsVar, ro3.h0, ra3Var2, 0);
                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL2 = ra3Var2.l();
                    lu4 lu4VarD2 = x29.d(ra3Var2, iu4.b);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA2);
                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD2);
                    w76 w76Var = gp0Var2.m;
                    w76 w76Var2 = gp0Var.m;
                    k81 k81Var2 = this.X;
                    boolean zH2 = ra3Var2.h(k81Var2);
                    Object objO2 = ra3Var2.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new m71(k81Var2, 7);
                        ra3Var2.k0(objO2);
                    }
                    w48.h(w76Var, w76Var2, (z83) objO2, ra3Var2, 6);
                    w48.b(k81Var2, lp0.W, this.Y, this.Z, this.a0, R.string.card_color_ripple_color, R.string.card_color_ripple_transparency, gp0Var2.j, gp0Var2.k, gp0Var.j, gp0Var2.l, gp0Var.l, null, gp0Var2.m != w76.X, ra3Var2, 56, 4096);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }
}
