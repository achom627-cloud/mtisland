package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q11 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n6 V;

    public /* synthetic */ q11(n6 n6Var, int i) {
        this.U = i;
        this.V = n6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        n6 n6Var = this.V;
        switch (i) {
            case 0:
                n6Var.h();
                break;
            case 1:
                n6Var.n(false, null);
                break;
            case 2:
                n6Var.m();
                break;
            case 3:
                n6Var.e();
                break;
            case 4:
                n6Var.q();
                break;
            case 5:
                n6Var.e();
                break;
            default:
                n6Var.getClass();
                xq7.I(n6Var, new m6(n6Var, true, null, 1));
                xq7.I(n6Var, new m6(n6Var, false, null, 0));
                break;
        }
        return mm7Var;
    }
}
