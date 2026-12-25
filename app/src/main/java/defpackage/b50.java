package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b50 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ h50 V;

    public /* synthetic */ b50(h50 h50Var, int i) {
        this.U = i;
        this.V = h50Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        h50 h50Var = this.V;
        switch (i) {
            case 0:
                h50Var.e();
                h50Var.m = false;
                h50Var.r = false;
                break;
            default:
                h50Var.getClass();
                h50Var.r = true;
                if (h50Var.f == null && h50Var.c()) {
                    h50Var.d();
                }
                break;
        }
        return mm7Var;
    }
}
