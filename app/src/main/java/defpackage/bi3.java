package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bi3 implements or5 {
    public final o9 U;
    public final u95 V;
    public long W = 0;

    public bi3(o9 o9Var, u95 u95Var) {
        this.U = o9Var;
        this.V = u95Var;
    }

    @Override // defpackage.or5
    public final long b(px3 px3Var, long j, d64 d64Var, long j2) {
        long jA = this.V.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.W;
        }
        this.W = jA;
        return lx3.d(lx3.d((((long) px3Var.b) & 4294967295L) | (((long) px3Var.a) << 32), h6a.e(jA)), this.U.a(j2, 0L, d64Var));
    }
}
