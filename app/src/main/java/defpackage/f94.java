package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f94 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ g94 V;

    public /* synthetic */ f94(g94 g94Var, int i) {
        this.U = i;
        this.V = g94Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        g94 g94Var = this.V;
        switch (i) {
            case 0:
                return Float.valueOf(g94Var.j0.b());
            case 1:
                return Float.valueOf(g94Var.j0.f());
            default:
                return Float.valueOf(g94Var.j0.a() - g94Var.j0.e());
        }
    }
}
