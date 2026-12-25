package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gz6 implements es7 {
    public final es7 U;
    public final long V;

    public gz6(es7 es7Var, long j) {
        this.U = es7Var;
        this.V = j;
    }

    @Override // defpackage.es7
    public final boolean a() {
        return this.U.a();
    }

    @Override // defpackage.es7
    public final long b(hm hmVar, hm hmVar2, hm hmVar3) {
        return this.U.b(hmVar, hmVar2, hmVar3) + this.V;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gz6)) {
            return false;
        }
        gz6 gz6Var = (gz6) obj;
        return gz6Var.V == this.V && oz3.d(gz6Var.U, this.U);
    }

    public final int hashCode() {
        return Long.hashCode(this.V) + (this.U.hashCode() * 31);
    }

    @Override // defpackage.es7
    public final hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        long j2 = this.V;
        return j < j2 ? hmVar3 : this.U.l(j - j2, hmVar, hmVar2, hmVar3);
    }

    @Override // defpackage.es7
    public final hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        long j2 = this.V;
        return j < j2 ? hmVar : this.U.p(j - j2, hmVar, hmVar2, hmVar3);
    }
}
