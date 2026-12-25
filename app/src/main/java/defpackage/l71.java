package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l71 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ k81 V;

    public /* synthetic */ l71(k81 k81Var, int i) {
        this.U = i;
        this.V = k81Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        k81 k81Var = this.V;
        switch (i) {
            case 0:
                k81Var.g();
                break;
            case 1:
                k81Var.g();
                break;
            case 2:
                k81Var.f();
                break;
            case 3:
                gp0 gp0Var = new gp0(0L, false, 0.0f, false, false, false, 262143);
                lp0 lp0Var = lp0.U;
                k81Var.e(lp0Var);
                k81Var.i(new q60(lp0Var, gp0Var.c, 1));
                k81Var.f();
                break;
            case 4:
                k81Var.h();
                break;
            case 5:
                k81Var.h();
                break;
            default:
                xq7.I(k81Var, new r3(k81Var, null, 16));
                break;
        }
        return mm7Var;
    }
}
