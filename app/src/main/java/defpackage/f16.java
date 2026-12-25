package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f16 implements jx6 {
    public final jk5 U;
    public boolean V;
    public final d90 W = new d90();

    public f16(jk5 jk5Var) {
        this.U = jk5Var;
    }

    @Override // defpackage.jx6
    public final boolean J() {
        if (this.V) {
            ev2.r("Source is closed.");
            return false;
        }
        d90 d90Var = this.W;
        return d90Var.J() && this.U.L(d90Var, 8192L) == -1;
    }

    @Override // defpackage.vz5
    public final long L(d90 d90Var, long j) {
        d90Var.getClass();
        if (this.V) {
            ev2.r("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount: "));
            return 0L;
        }
        d90 d90Var2 = this.W;
        if (d90Var2.W == 0 && this.U.L(d90Var2, 8192L) == -1) {
            return -1L;
        }
        return d90Var2.L(d90Var, Math.min(j, d90Var2.W));
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws EOFException {
        if (this.V) {
            return;
        }
        this.V = true;
        this.U.Y = true;
        d90 d90Var = this.W;
        d90Var.skip(d90Var.W);
    }

    @Override // defpackage.jx6
    public final d90 d() {
        return this.W;
    }

    @Override // defpackage.jx6
    public final boolean e(long j) {
        d90 d90Var;
        if (this.V) {
            ev2.r("Source is closed.");
            return false;
        }
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount: "));
            return false;
        }
        do {
            d90Var = this.W;
            if (d90Var.W >= j) {
                return true;
            }
        } while (this.U.L(d90Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.jx6
    public final void n(long j) throws EOFException {
        if (!e(j)) {
            throw new EOFException(kq5.m(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // defpackage.jx6
    public final byte readByte() throws EOFException {
        n(1L);
        return this.W.readByte();
    }

    public final String toString() {
        return "buffered(" + this.U + ')';
    }
}
