package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t24 implements p34 {
    public static final t24 a = new t24();
    public static final tl6 b = b2a.d("kotlinx.serialization.json.JsonPrimitive", hu5.j, new rl6[0]);

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        d27 d27VarC = s27.c(v82Var);
        z14 z14VarH = d27VarC.H();
        if (z14VarH instanceof s24) {
            return (s24) z14VarH;
        }
        throw new x14(w6a.a(-1, "Unexpected JSON element, expected JsonPrimitive, had " + m26.a(z14VarH.getClass()), null, null, d27VarC.I().a.k ? w6a.d(z14VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        s24 s24Var = (s24) obj;
        s24Var.getClass();
        s27.a(e27Var);
        if (s24Var instanceof l24) {
            e27Var.s(m24.a, l24.INSTANCE);
        } else {
            e27Var.s(j24.a, (i24) s24Var);
        }
    }
}
