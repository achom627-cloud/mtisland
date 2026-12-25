package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eb5 {
    public final Runnable a;
    public final g77 b = new g77(new fa5(2, this));

    public eb5(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(fc4 fc4Var, za5 za5Var) {
        za5Var.getClass();
        final ic4 ic4VarI = fc4Var.i();
        if (ic4VarI.h == sb4.U) {
            return;
        }
        ya5 ya5Var = new ya5(za5Var, new ab5(fc4Var, za5Var));
        za5Var.a.add(ya5Var);
        ya5Var.g(false);
        gh5.f(b().c, ya5Var);
        final t92 t92Var = new t92(ya5Var, this, ic4VarI);
        ic4VarI.a(t92Var);
        za5Var.c.add(new AutoCloseable() { // from class: bb5
            @Override // java.lang.AutoCloseable
            public final void close() {
                ic4VarI.f(t92Var);
            }
        });
    }

    public final cb5 b() {
        return (cb5) this.b.getValue();
    }

    public final void c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        b().c.h(new wa5(onBackInvokedDispatcher, 0), 1);
        b().c.h(new wa5(onBackInvokedDispatcher, 1000000), 0);
    }
}
