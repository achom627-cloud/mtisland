package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s65 implements p34 {
    public static final s65 a = new s65();
    public static final r65 b = r65.a;

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        throw new xl6("'kotlin.Nothing' does not have instances");
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        ((Void) obj).getClass();
        throw new xl6("'kotlin.Nothing' cannot be serialized");
    }
}
