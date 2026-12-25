package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qm3 extends eu {
    public final /* synthetic */ rm3 n;

    public qm3(rm3 rm3Var) {
        this.n = rm3Var;
    }

    @Override // defpackage.eu
    public final IOException j(IOException iOException) {
        return new SocketTimeoutException("timeout");
    }

    @Override // defpackage.eu
    public final void k() {
        this.n.g(pt2.b0);
        km3 km3Var = this.n.V;
        synchronized (km3Var) {
            long j = km3Var.h0;
            long j2 = km3Var.g0;
            if (j < j2) {
                return;
            }
            km3Var.g0 = j2 + 1;
            km3Var.i0 = System.nanoTime() + 1000000000;
            s87.c(km3Var.b0, kq5.q(new StringBuilder(), km3Var.W, " ping"), 0L, new nz2(7, km3Var), 6);
        }
    }

    public final void l() {
        if (i()) {
            throw j(null);
        }
    }
}
