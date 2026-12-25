package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qt9 {
    public static final /* synthetic */ int a = 0;

    public static final void a(String str, lu4 lu4Var, py5 py5Var, gg2 gg2Var, tm9 tm9Var, ra3 ra3Var, int i) {
        py5 py5Var2;
        tm9 tm9Var2;
        gg2 gg2Var2;
        tm9 tm9Var3;
        gg2 gg2Var3;
        py5 py5Var3;
        str.getClass();
        ra3Var.c0(-1591552014);
        if (((i | (ra3Var.f(str) ? 4 : 2) | 11392) & 46811) == 9362 && ra3Var.D()) {
            ra3Var.U();
            py5Var3 = py5Var;
            gg2Var3 = gg2Var;
            tm9Var3 = tm9Var;
        } else {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ra3Var.b0(-575043722);
                py5Var2 = new py5(ef1.e, ef1.b);
                ra3Var.p(false);
                tm9Var2 = new tm9(26);
                gg2Var2 = gg2.U;
            } else {
                ra3Var.U();
                py5Var2 = py5Var;
                gg2Var2 = gg2Var;
                tm9Var2 = tm9Var;
            }
            ra3Var.q();
            ra3Var.b0(511388516);
            boolean zF = ra3Var.f(str) | ra3Var.f(tm9Var2);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                tm9Var2.getClass();
                ch5 ch5Var = new ch5(rr2.V, "UTF-8");
                ch5 ch5Var2 = new ch5(rr2.W, 16);
                rr2 rr2Var = rr2.U;
                rt2 rt2Var = rt2.W;
                objO = (lb0) ur2.b(str, rt2Var, xl4.e(ch5Var, ch5Var2, new ch5(rr2Var, rt2Var))).f;
                ra3Var.k0(objO);
            }
            ra3Var.p(false);
            naa.a(r48.d(lu4Var, py5Var2.a, ej9.a), new fk(1, (lb0) objO, gg2Var2, py5Var2), ra3Var, 0);
            gg2 gg2Var4 = gg2Var2;
            tm9Var3 = tm9Var2;
            gg2Var3 = gg2Var4;
            py5Var3 = py5Var2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT == null) {
            return;
        }
        m16VarT.d = new qy5(str, lu4Var, py5Var3, gg2Var3, tm9Var3, i);
    }
}
