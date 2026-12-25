package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y68 implements Cloneable {
    public final f78 U;
    public f78 V;

    public y68(f78 f78Var) {
        this.U = f78Var;
        if (f78Var.j()) {
            ev2.o("Default instance must be immutable.");
            throw null;
        }
        this.V = (f78) f78Var.h(4, null);
    }

    public final void a() {
        if (this.V.j()) {
            return;
        }
        b();
    }

    public void b() {
        f78 f78Var = (f78) this.U.h(4, null);
        w78.b.a(f78Var.getClass()).d(f78Var, this.V);
        this.V = f78Var;
    }

    public f78 c() {
        boolean zJ = this.V.j();
        f78 f78Var = this.V;
        if (!zJ) {
            return f78Var;
        }
        f78Var.getClass();
        w78.b.a(f78Var.getClass()).f(f78Var);
        f78Var.k();
        return this.V;
    }

    public final Object clone() {
        y68 y68Var = (y68) this.U.h(5, null);
        y68Var.V = c();
        return y68Var;
    }

    public final f78 d() {
        f78 f78VarC = c();
        f78VarC.getClass();
        if (f78.i(f78VarC, true)) {
            return f78VarC;
        }
        throw new e88();
    }

    public /* bridge */ h68 e() {
        return c();
    }
}
