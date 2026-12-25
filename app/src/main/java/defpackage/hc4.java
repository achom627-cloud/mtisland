package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc4 {
    public sb4 a;
    public cc4 b;

    public final void a(fc4 fc4Var, rb4 rb4Var) {
        sb4 sb4VarA = rb4Var.a();
        sb4 sb4Var = this.a;
        if (sb4VarA.compareTo(sb4Var) < 0) {
            sb4Var = sb4VarA;
        }
        this.a = sb4Var;
        this.b.r(fc4Var, rb4Var);
        this.a = sb4VarA;
    }
}
