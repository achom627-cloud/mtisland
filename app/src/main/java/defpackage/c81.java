package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c81 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;
    public final /* synthetic */ n93 W;
    public final /* synthetic */ ff1 X;

    public /* synthetic */ c81(dt7 dt7Var, n93 n93Var, ff1 ff1Var, int i) {
        this.U = i;
        this.V = dt7Var;
        this.W = n93Var;
        this.X = ff1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ff1 ff1Var = this.X;
        n93 n93Var = this.W;
        dt7 dt7Var = this.V;
        switch (i) {
            case 0:
                dt7Var.d();
                n93Var.k(Long.valueOf(ff1Var.a), Boolean.TRUE);
                break;
            case 1:
                dt7Var.d();
                n93Var.k(Long.valueOf(ff1Var.a), Boolean.FALSE);
                break;
            case 2:
                dt7Var.d();
                n93Var.k(Long.valueOf(ff1Var.a), Boolean.TRUE);
                break;
            default:
                dt7Var.d();
                n93Var.k(Long.valueOf(ff1Var.a), Boolean.FALSE);
                break;
        }
        return mm7Var;
    }
}
