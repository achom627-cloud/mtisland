package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er5 implements s96 {
    public final s96 U;
    public final long V;
    public final /* synthetic */ kr5 W;

    public er5(kr5 kr5Var, s96 s96Var) {
        s96Var.getClass();
        this.W = kr5Var;
        this.U = s96Var;
        this.V = paa.g();
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.close();
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final void f(double d, int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.f(d, i);
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final int getColumnCount() {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.getColumnCount();
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final String getColumnName(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.getColumnName(i);
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final double getDouble(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.getDouble(i);
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final long getLong(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.getLong(i);
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final void i(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.i(i);
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final boolean isNull(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.isNull(i);
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final void k(int i, long j) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.k(i, j);
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final void l() {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.l();
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final boolean m0() {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.m0();
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }

    @Override // defpackage.s96
    public final void reset() {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.reset();
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final void s(String str, int i) {
        str.getClass();
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            this.U.s(str, i);
        } else {
            dz9.d("Attempted to use statement on a different thread", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public final String t(int i) {
        if (this.W.e) {
            dz9.d("Statement is recycled", 21);
            throw null;
        }
        if (this.V == paa.g()) {
            return this.U.t(i);
        }
        dz9.d("Attempted to use statement on a different thread", 21);
        throw null;
    }
}
