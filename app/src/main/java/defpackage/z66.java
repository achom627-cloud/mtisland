package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z66 implements pg2 {
    public final /* synthetic */ int U;
    public final /* synthetic */ d76 V;

    public /* synthetic */ z66(d76 d76Var, int i) {
        this.U = i;
        this.V = d76Var;
    }

    @Override // defpackage.pg2
    public final double a(double d) {
        int i = this.U;
        d76 d76Var = this.V;
        switch (i) {
            case 0:
                return xu9.a(d76Var.k.a(d), d76Var.e, d76Var.f);
            default:
                return d76Var.n.a(xu9.a(d, d76Var.e, d76Var.f));
        }
    }
}
