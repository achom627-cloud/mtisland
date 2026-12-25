package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r91 implements p34 {
    public static final r91 a = new r91();
    public static final ku5 b = new ku5("kotlin.Char", hu5.d);

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        return Character.valueOf(v82Var.f());
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        e27Var.e(((Character) obj).charValue());
    }
}
