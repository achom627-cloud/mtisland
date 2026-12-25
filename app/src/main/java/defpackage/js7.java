package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class js7 implements hs7 {
    public final gs7 U;
    public final c46 V;
    public final long W;
    public final long X;

    public js7(gs7 gs7Var, c46 c46Var, long j) {
        this.U = gs7Var;
        this.V = c46Var;
        this.W = ((long) (gs7Var.o() + gs7Var.k())) * 1000000;
        this.X = j * 1000000;
    }

    @Override // defpackage.es7
    public final long b(hm hmVar, hm hmVar2, hm hmVar3) {
        return (3 * this.W) - this.X;
    }

    public final long c(long j) {
        long j2 = j + this.X;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.W;
        long jMin = Math.min(j2 / j3, 2L);
        return (this.V == c46.U || jMin % 2 == 0) ? j2 - (jMin * j3) : ((jMin + 1) * j3) - j2;
    }

    public final hm d(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        long j2 = this.X;
        long j3 = j + j2;
        long j4 = this.W;
        return j3 > j4 ? l(j4 - j2, hmVar, hmVar2, hmVar3) : hmVar2;
    }

    @Override // defpackage.es7
    public final hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return this.U.l(c(j), hmVar, hmVar2, d(j, hmVar, hmVar3, hmVar2));
    }

    @Override // defpackage.es7
    public final hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        return this.U.p(c(j), hmVar, hmVar2, d(j, hmVar, hmVar3, hmVar2));
    }
}
