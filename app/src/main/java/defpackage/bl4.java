package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bl4 implements or5 {
    public final i86 U;
    public tx3 V;
    public d64 W;
    public tx3 X;
    public lx3 Y;

    public bl4(i86 i86Var) {
        this.U = i86Var;
    }

    @Override // defpackage.or5
    public final long b(px3 px3Var, long j, d64 d64Var, long j2) {
        lx3 lx3Var = this.Y;
        if (lx3Var != null) {
            tx3 tx3Var = this.V;
            if ((tx3Var == null ? false : tx3.a(tx3Var.a, j)) && this.W == d64Var) {
                tx3 tx3Var2 = this.X;
                if (tx3Var2 != null ? tx3.a(tx3Var2.a, j2) : false) {
                    return lx3Var.a;
                }
            }
        }
        long jB = this.U.b(px3Var, j, d64Var, j2);
        this.V = new tx3(j);
        this.W = d64Var;
        this.X = new tx3(j2);
        this.Y = new lx3(jB);
        return jB;
    }
}
