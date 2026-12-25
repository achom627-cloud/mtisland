package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z63 implements ix6 {
    public final ix6 U;

    public z63(ix6 ix6Var) {
        ix6Var.getClass();
        this.U = ix6Var;
    }

    @Override // defpackage.ix6
    public long K(long j, c90 c90Var) {
        c90Var.getClass();
        return this.U.K(j, c90Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.U.close();
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.U + ')';
    }
}
