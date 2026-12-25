package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c76 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ d76 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c76(d76 d76Var, int i) {
        super(1);
        this.V = i;
        this.W = d76Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        d76 d76Var = this.W;
        switch (i) {
            case 0:
                return Double.valueOf(d76Var.n.a(xu9.a(((Number) obj).doubleValue(), d76Var.e, d76Var.f)));
            default:
                return Double.valueOf(xu9.a(d76Var.k.a(((Number) obj).doubleValue()), d76Var.e, d76Var.f));
        }
    }
}
