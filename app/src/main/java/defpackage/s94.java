package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s94 {
    public final /* synthetic */ v94 a;

    public /* synthetic */ s94(v94 v94Var) {
        this.a = v94Var;
    }

    public static v84 b(s94 s94Var, int i) {
        v94 v94Var = s94Var.a;
        dw6 dw6VarD = x4a.d();
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            o94 o94Var = (o94) v94Var.f.getValue();
            return v94Var.q.a(i, o94Var.j, v94Var.d, new an3(i, o94Var));
        } finally {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
        }
    }

    public zm4 a() {
        return new zm4(this.a.j());
    }
}
