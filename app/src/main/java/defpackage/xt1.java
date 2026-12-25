package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xt1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ xt1(z83 z83Var, z83 z83Var2, int i) {
        this.U = i;
        this.V = z83Var;
        this.W = z83Var2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.W;
        z83 z83Var2 = this.V;
        switch (i) {
            case 0:
                p95 p95Var = (p95) obj;
                if (z83Var2 != null) {
                    z83Var2.n(Boolean.TRUE);
                }
                z83Var.n(Float.valueOf(Float.intBitsToFloat((int) (p95Var.a >> 32))));
                break;
            case 1:
                obj.getClass();
                if (z83Var2 != null) {
                    z83Var2.n(obj);
                }
                z83Var.n(obj);
                break;
            case 2:
                z83Var2.n(obj);
                z83Var.n(obj);
                break;
            default:
                z83Var2.n(obj);
                z83Var.n(obj);
                break;
        }
        return mm7Var;
    }
}
