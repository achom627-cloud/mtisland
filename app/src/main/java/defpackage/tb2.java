package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tb2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ vb2 V;

    public /* synthetic */ tb2(vb2 vb2Var, int i) {
        this.U = i;
        this.V = vb2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        p76 o76Var;
        int i = this.U;
        vb2 vb2Var = this.V;
        switch (i) {
            case 0:
                g76 g76Var = (g76) d39.b(vb2Var, k76.b);
                l76 l76Var = vb2Var.s0;
                if (g76Var == null) {
                    if (l76Var != null) {
                        vb2Var.Y0(l76Var);
                    }
                    vb2Var.s0 = null;
                } else if (l76Var == null) {
                    nx4 nx4Var = vb2Var.k0;
                    tb2 tb2Var = vb2Var.y0;
                    lj7 lj7Var = j76.a;
                    l76 l76Var2 = new l76();
                    l76Var2.X0(new vg(nx4Var, tb2Var));
                    vb2Var.X0(l76Var2);
                    vb2Var.s0 = l76Var2;
                }
                return mm7.a;
            default:
                gv4 gv4Var = ((hn4) d39.b(vb2Var, jn4.a)).d;
                x76 x76Var = (x76) d39.b(vb2Var, k76.a);
                g76 g76Var2 = (g76) d39.b(vb2Var, k76.b);
                u76 u76Var = vb2Var.w0;
                if (u76Var != null && oz3.d(vb2Var.u0, x76Var) && oz3.d(vb2Var.t0, g76Var2) && oz3.d(vb2Var.v0, gv4Var)) {
                    return u76Var;
                }
                t76 s76Var = vb2Var.o0 ? new s76() : tm9.b0;
                if (vb2Var.p0) {
                    x76Var.getClass();
                    o76Var = new o76();
                } else {
                    o76Var = lo8.b0;
                }
                u76 u76Var2 = new u76(vb2Var.l0, vb2Var.m0, vb2Var.x0, s76Var, o76Var, vb2Var.q0 ? new q76() : z09.a0, vb2Var.r0 ? new m76() : g68.b0);
                vb2Var.w0 = u76Var2;
                vb2Var.u0 = x76Var;
                vb2Var.t0 = g76Var2;
                vb2Var.v0 = gv4Var;
                return u76Var2;
        }
    }
}
