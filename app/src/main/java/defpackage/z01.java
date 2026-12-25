package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z01 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bj0 V;

    public /* synthetic */ z01(bj0 bj0Var, int i) {
        this.U = i;
        this.V = bj0Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        boolean zC;
        int i = this.U;
        bj0 bj0Var = this.V;
        switch (i) {
            case 0:
                zC = xy9.c(bj0Var);
                break;
            default:
                ui0 ui0Var = vi0.f;
                vi0 vi0Var = bj0Var.b;
                ui0Var.getClass();
                zC = ui0.c(vi0Var);
                break;
        }
        return Boolean.valueOf(zC);
    }
}
