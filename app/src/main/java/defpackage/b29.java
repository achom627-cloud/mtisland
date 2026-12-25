package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b29 implements Cloneable {
    public final n29 U;
    public n29 V;

    public b29(n29 n29Var) {
        this.U = n29Var;
        if (n29Var.h()) {
            ev2.o("Default instance must be immutable.");
            throw null;
        }
        this.V = (n29) n29Var.j(4);
    }

    public final n29 a() {
        boolean zH = this.V.h();
        n29 n29Var = this.V;
        if (zH) {
            n29Var.getClass();
            p69.b.a(n29Var.getClass()).a(n29Var);
            n29Var.e();
            n29Var = this.V;
        }
        n29Var.getClass();
        if (n29.i(n29Var, true)) {
            return n29Var;
        }
        throw new t89();
    }

    public final void b() {
        if (this.V.h()) {
            return;
        }
        n29 n29Var = (n29) this.U.j(4);
        p69.b.a(n29Var.getClass()).b(n29Var, this.V);
        this.V = n29Var;
    }

    public final Object clone() {
        b29 b29Var = (b29) this.U.j(5);
        boolean zH = this.V.h();
        n29 n29Var = this.V;
        if (zH) {
            n29Var.getClass();
            p69.b.a(n29Var.getClass()).a(n29Var);
            n29Var.e();
            n29Var = this.V;
        }
        b29Var.V = n29Var;
        return b29Var;
    }
}
