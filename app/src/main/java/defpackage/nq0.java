package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nq0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ug5 V;

    public /* synthetic */ nq0(ug5 ug5Var, int i) {
        this.U = i;
        this.V = ug5Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int iK;
        int i = this.U;
        ug5 ug5Var = this.V;
        switch (i) {
            case 0:
                return new ch5(Integer.valueOf(ug5Var.k()), Float.valueOf(((fi5) ug5Var.d.Y).i()));
            case 1:
                return Float.valueOf(((fi5) ug5Var.d.Y).i());
            case 2:
                return Integer.valueOf(ug5Var.k());
            case 3:
                return Integer.valueOf(ug5Var.m());
            case 4:
                return Integer.valueOf(ug5Var.m());
            case 5:
                return Integer.valueOf(ug5Var.k.b() ? ug5Var.r.a() : ug5Var.k());
            case 6:
                boolean zB = ug5Var.k.b();
                gi5 gi5Var = ug5Var.q;
                if (!zB) {
                    iK = ug5Var.k();
                } else if (gi5Var.a() != -1) {
                    iK = gi5Var.a();
                } else {
                    float fAbs = Math.abs(((fi5) ug5Var.d.Y).i());
                    dc2 dc2Var = ug5Var.n;
                    vg5 vg5Var = wg5.a;
                    if (fAbs >= Math.abs(Math.min(dc2Var.C(56.0f), ug5Var.n() / 2.0f) / ug5Var.n())) {
                        boolean zBooleanValue = ((Boolean) ug5Var.E.getValue()).booleanValue();
                        int i2 = ug5Var.e;
                        iK = zBooleanValue ? i2 + 1 : i2;
                    } else {
                        iK = ug5Var.k();
                    }
                }
                return Integer.valueOf(ug5Var.j(iK));
            case 7:
                return Integer.valueOf(ug5Var.m());
            case 8:
                return Integer.valueOf(ug5Var.k());
            case 9:
                return Boolean.valueOf(ug5Var.k.b());
            case 10:
                return Integer.valueOf(ug5Var.k());
            default:
                return Boolean.valueOf(ug5Var.k.b());
        }
    }
}
