package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 implements s96 {
    public final s96 U;

    public sm1(s96 s96Var) {
        this.U = s96Var;
    }

    @Override // defpackage.s96
    public final boolean Y() {
        return this.U.Y();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        s96 s96Var = this.U;
        s96Var.reset();
        s96Var.l();
    }

    @Override // defpackage.s96
    public final void f(double d, int i) {
        this.U.f(d, i);
    }

    @Override // defpackage.s96
    public final int getColumnCount() {
        return this.U.getColumnCount();
    }

    @Override // defpackage.s96
    public final String getColumnName(int i) {
        return this.U.getColumnName(i);
    }

    @Override // defpackage.s96
    public final double getDouble(int i) {
        return this.U.getDouble(i);
    }

    @Override // defpackage.s96
    public final long getLong(int i) {
        return this.U.getLong(i);
    }

    @Override // defpackage.s96
    public final void i(int i) {
        this.U.i(i);
    }

    @Override // defpackage.s96
    public final boolean isNull(int i) {
        return this.U.isNull(i);
    }

    @Override // defpackage.s96
    public final void k(int i, long j) {
        this.U.k(i, j);
    }

    @Override // defpackage.s96
    public final void l() {
        this.U.l();
    }

    @Override // defpackage.s96
    public final boolean m0() {
        return this.U.m0();
    }

    @Override // defpackage.s96
    public final void reset() {
        this.U.reset();
    }

    @Override // defpackage.s96
    public final void s(String str, int i) {
        str.getClass();
        this.U.s(str, i);
    }

    @Override // defpackage.s96
    public final String t(int i) {
        return this.U.t(i);
    }
}
