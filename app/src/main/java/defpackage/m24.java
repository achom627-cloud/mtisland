package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m24 implements p34 {
    public static final m24 a = new m24();
    public static final tl6 b = b2a.d("kotlinx.serialization.json.JsonNull", vl6.b, new rl6[0]);

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        s27.c(v82Var);
        if (v82Var.e()) {
            throw new x14(w6a.a(-1, "Expected 'null' literal", null, null, null));
        }
        return l24.INSTANCE;
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        ((l24) obj).getClass();
        s27.a(e27Var);
        e27Var.p();
    }
}
