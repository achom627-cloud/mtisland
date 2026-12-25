package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yl3 implements ix6 {
    public final op3 U;
    public final a73 V;
    public boolean W;
    public final /* synthetic */ dm3 X;

    public yl3(dm3 dm3Var, op3 op3Var) {
        op3Var.getClass();
        this.X = dm3Var;
        this.U = op3Var;
        this.V = new a73(((k06) dm3Var.c.W).U.j());
    }

    @Override // defpackage.ix6
    public long K(long j, c90 c90Var) throws IOException {
        dm3 dm3Var = this.X;
        c90Var.getClass();
        try {
            return ((k06) dm3Var.c.W).K(j, c90Var);
        } catch (IOException e) {
            dm3Var.b.h();
            g(dm3.f);
            throw e;
        }
    }

    public final void g(gj3 gj3Var) {
        z95 z95Var;
        fa6 fa6Var;
        gj3Var.getClass();
        dm3 dm3Var = this.X;
        int i = dm3Var.d;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + dm3Var.d);
        }
        a73 a73Var = this.V;
        cf7 cf7Var = a73Var.e;
        a73Var.e = cf7.d;
        cf7Var.a();
        cf7Var.b();
        dm3Var.d = 6;
        if (gj3Var.size() <= 0 || (z95Var = dm3Var.a) == null || (fa6Var = z95Var.j) == null) {
            return;
        }
        rn3.b(fa6Var, this.U, gj3Var);
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.V;
    }
}
