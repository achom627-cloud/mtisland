package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t31 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ b8 V;

    public /* synthetic */ t31(b8 b8Var, int i) {
        this.U = i;
        this.V = b8Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        b8 b8Var = this.V;
        switch (i) {
            case 0:
                b8Var.n(true, rg1.Z);
                break;
            case 1:
                b8Var.n(true, rg1.a0);
                break;
            case 2:
                b8Var.e();
                break;
            case 3:
                b8Var.q();
                break;
            case 4:
                b8Var.e();
                break;
            default:
                b8Var.getClass();
                xq7.I(b8Var, new o5(b8Var, z, null, 4));
                break;
        }
        return mm7Var;
    }
}
