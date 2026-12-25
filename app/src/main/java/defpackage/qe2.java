package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe2 implements AutoCloseable {
    public final pe2 U;
    public boolean V;
    public final /* synthetic */ se2 W;

    public qe2(se2 se2Var, pe2 pe2Var) {
        this.W = se2Var;
        this.U = pe2Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.V) {
            return;
        }
        this.V = true;
        se2 se2Var = this.W;
        synchronized (se2Var.b0) {
            pe2 pe2Var = this.U;
            int i = pe2Var.h - 1;
            pe2Var.h = i;
            if (i == 0 && pe2Var.f) {
                se2Var.G(pe2Var);
            }
        }
    }
}
