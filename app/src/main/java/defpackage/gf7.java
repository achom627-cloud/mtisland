package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gf7 implements r66 {
    public final long b;
    public final r66 c;

    public gf7(long j, r66 r66Var) {
        bj9.b("Timeout must be non-negative.", j >= 0);
        this.b = j;
        this.c = r66Var;
    }

    @Override // defpackage.r66
    public final q66 a(qj0 qj0Var) {
        q66 q66VarA = this.c.a(qj0Var);
        long j = this.b;
        return (j <= 0 || qj0Var.b < j - q66VarA.a) ? q66VarA : q66.d;
    }

    @Override // defpackage.r66
    public final long b() {
        return this.b;
    }
}
