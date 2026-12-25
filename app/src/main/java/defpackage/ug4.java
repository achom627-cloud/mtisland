package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ug4 implements p34 {
    public static final ug4 a = new ug4();
    public static final ku5 b = new ku5("kotlin.Long", hu5.h);

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        return Long.valueOf(v82Var.b());
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        e27Var.n(((Number) obj).longValue());
    }
}
