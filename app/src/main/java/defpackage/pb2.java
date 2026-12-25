package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pb2 implements hx5 {
    public hx5 a;

    public static void a(pb2 pb2Var, hx5 hx5Var) {
        if (pb2Var.a != null) {
            throw new IllegalStateException();
        }
        pb2Var.a = hx5Var;
    }

    @Override // defpackage.ix5
    public final Object get() {
        hx5 hx5Var = this.a;
        if (hx5Var != null) {
            return hx5Var.get();
        }
        throw new IllegalStateException();
    }
}
