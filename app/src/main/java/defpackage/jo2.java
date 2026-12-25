package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jo2 extends cu7 {
    public final c82 b;
    public final dq6 c;
    public final e06 d;
    public final g06 e;

    public jo2(ra6 ra6Var, v22 v22Var, b52 b52Var, c82 c82Var) {
        ra6Var.getClass();
        v22Var.getClass();
        b52Var.getClass();
        c82Var.getClass();
        this.b = c82Var;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.c = dq6VarB;
        this.d = pz9.a(dq6VarB);
        String str = (String) ra6Var.a("profile_id");
        str = str == null ? "" : str;
        this.e = pz9.s(str.length() == 0 ? new xv0(c82Var.a.v(), 14) : c82Var.b(str), lv9.b(this), new lz6(5000L, Long.MAX_VALUE), null);
    }
}
