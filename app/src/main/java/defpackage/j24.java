package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j24 implements p34 {
    public static final j24 a = new j24();
    public static final ku5 b = b2a.a("kotlinx.serialization.json.JsonLiteral");

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        d27 d27VarC = s27.c(v82Var);
        z14 z14VarH = d27VarC.H();
        if (z14VarH instanceof i24) {
            return (i24) z14VarH;
        }
        throw new x14(w6a.a(-1, "Unexpected JSON element, expected JsonLiteral, had " + m26.a(z14VarH.getClass()), null, null, d27VarC.I().a.k ? w6a.d(z14VarH.toString(), -1).toString() : null));
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        Boolean bool;
        i24 i24Var = (i24) obj;
        i24Var.getClass();
        String str = i24Var.V;
        s27.a(e27Var);
        if (i24Var.U) {
            e27Var.u(str);
            return;
        }
        Long lV = y27.v(str);
        if (lV != null) {
            e27Var.n(lV.longValue());
            return;
        }
        uk7 uk7VarW = e58.w(str);
        if (uk7VarW != null) {
            e27Var.j(yk7.b).n(uk7VarW.U);
            return;
        }
        Double dJ = x27.j(str);
        if (dJ != null) {
            e27Var.f(dJ.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else {
            bool = str.equals("false") ? Boolean.FALSE : null;
        }
        if (bool != null) {
            e27Var.b(bool.booleanValue());
        } else {
            e27Var.u(str);
        }
    }
}
