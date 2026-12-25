package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm3 extends yl3 {
    public boolean Y;

    @Override // defpackage.yl3, defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        c90Var.getClass();
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        if (this.Y) {
            return -1L;
        }
        long jK = super.K(j, c90Var);
        if (jK != -1) {
            return jK;
        }
        this.Y = true;
        g(gj3.V);
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.W) {
            return;
        }
        if (!this.Y) {
            g(dm3.f);
        }
        this.W = true;
    }
}
