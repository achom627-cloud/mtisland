package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n28 implements Runnable {
    public final p87 U;

    public n28() {
        this.U = null;
    }

    public void a(Exception exc) {
        p87 p87Var = this.U;
        if (p87Var != null) {
            p87Var.a(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public n28(p87 p87Var) {
        this.U = p87Var;
    }
}
