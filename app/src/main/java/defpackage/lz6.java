package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lz6 implements kq6 {
    public final long U;
    public final long V;

    public lz6(long j, long j2) {
        this.U = j;
        this.V = j2;
        if (j < 0) {
            ev2.g(kq5.m(j, "stopTimeout(", " ms) cannot be negative"));
            throw null;
        }
        if (j2 >= 0) {
            return;
        }
        ev2.g(kq5.m(j2, "replayExpiration(", " ms) cannot be negative"));
        throw null;
    }

    @Override // defpackage.kq6
    public final t13 c(r37 r37Var) {
        return pz9.i(new g23(pz9.t(r37Var, new kz6(this, null)), new q3(2, 14, null), 1));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lz6)) {
            return false;
        }
        lz6 lz6Var = (lz6) obj;
        return this.U == lz6Var.U && this.V == lz6Var.V;
    }

    public final int hashCode() {
        return Long.hashCode(this.V) + (Long.hashCode(this.U) * 31);
    }

    public final String toString() {
        pd4 pd4Var = new pd4(2);
        long j = this.U;
        if (j > 0) {
            pd4Var.add("stopTimeout=" + j + "ms");
        }
        long j2 = this.V;
        if (j2 < Long.MAX_VALUE) {
            pd4Var.add("replayExpiration=" + j2 + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + df1.O(qz8.f(pd4Var), null, null, null, null, 63) + ')';
    }
}
