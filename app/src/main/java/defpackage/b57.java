package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b57 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ f57 V;

    public /* synthetic */ b57(f57 f57Var, int i) {
        this.U = i;
        this.V = f57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        f57 f57Var = this.V;
        switch (i) {
            case 0:
                f57Var.a();
                break;
            case 1:
                f57Var.b();
                break;
            default:
                m57 m57Var = f57Var.q;
                if (m57Var != null) {
                    m57Var.m();
                }
                if (f57Var.p == null) {
                    f57Var.o.b();
                }
                f57Var.p = null;
                break;
        }
    }
}
