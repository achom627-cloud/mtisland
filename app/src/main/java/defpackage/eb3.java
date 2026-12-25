package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eb3 implements Cloneable {
    public final ib3 U;
    public ib3 V;

    public eb3(ib3 ib3Var) {
        this.U = ib3Var;
        if (ib3Var.g()) {
            ev2.o("Default instance must be immutable.");
            throw null;
        }
        this.V = ib3Var.i();
    }

    public final ib3 a() {
        ib3 ib3VarB = b();
        ib3VarB.getClass();
        if (ib3.f(ib3VarB, true)) {
            return ib3VarB;
        }
        throw new im7();
    }

    public final ib3 b() {
        boolean zG = this.V.g();
        ib3 ib3Var = this.V;
        if (!zG) {
            return ib3Var;
        }
        ib3Var.getClass();
        xw5 xw5Var = xw5.c;
        xw5Var.getClass();
        xw5Var.a(ib3Var.getClass()).b(ib3Var);
        ib3Var.h();
        return this.V;
    }

    public final void c() {
        if (this.V.g()) {
            return;
        }
        ib3 ib3VarI = this.U.i();
        ib3 ib3Var = this.V;
        xw5 xw5Var = xw5.c;
        xw5Var.getClass();
        xw5Var.a(ib3VarI.getClass()).a(ib3VarI, ib3Var);
        this.V = ib3VarI;
    }

    public final Object clone() {
        eb3 eb3Var = (eb3) this.U.c(5);
        eb3Var.V = b();
        return eb3Var;
    }
}
