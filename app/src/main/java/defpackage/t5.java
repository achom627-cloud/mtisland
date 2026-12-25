package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ e6 V;

    public /* synthetic */ t5(e6 e6Var, int i) {
        this.U = i;
        this.V = e6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        e6 e6Var = this.V;
        switch (i) {
            case 0:
                e6Var.e();
                break;
            case 1:
                t04 t04Var = e6Var.f;
                if (t04Var != null) {
                    t04Var.m(null);
                }
                xq7.I(e6Var, new j10(e6Var, null, 1));
                break;
            case 2:
                xq7.I(e6Var, new j10(e6Var, null, 3));
                break;
            case 3:
                e6Var.e();
                break;
            case 4:
                xq7.I(e6Var, new b6(e6Var, false, null, 1));
                break;
            case 5:
                e6Var.n(true, rg1.X);
                break;
            case 6:
                e6Var.h();
                break;
            case 7:
                e6Var.n(false, null);
                break;
            default:
                e6Var.m();
                break;
        }
        return mm7Var;
    }
}
