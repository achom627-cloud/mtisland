package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c24 implements p34 {
    public static final c24 a = new c24();
    public static final tl6 b = b2a.c("kotlinx.serialization.json.JsonElement", vq5.c, new rl6[0], new an3(21));

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        return s27.c(v82Var).H();
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        z14 z14Var = (z14) obj;
        z14Var.getClass();
        s27.a(e27Var);
        if (z14Var instanceof s24) {
            e27Var.s(t24.a, z14Var);
            return;
        }
        if (z14Var instanceof o24) {
            e27Var.s(q24.a, z14Var);
        } else if (z14Var instanceof k14) {
            e27Var.s(m14.a, z14Var);
        } else {
            ev2.m();
        }
    }
}
