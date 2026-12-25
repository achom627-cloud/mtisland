package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yh1 implements k46 {
    public final LinkedHashMap U = new LinkedHashMap();
    public volatile Map V = lr2.U;

    @Override // defpackage.k46
    public final void E(z46 z46Var) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new uh1((k46) entry.getKey(), z46Var, 0));
        }
    }

    @Override // defpackage.k46
    public final void F(final z46 z46Var, final long j, final long j2) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            final k46 k46Var = (k46) entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: xh1
                @Override // java.lang.Runnable
                public final void run() {
                    k46Var.F(z46Var, j, j2);
                }
            });
        }
    }

    @Override // defpackage.k46
    public final void G(z46 z46Var, long j, te teVar) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new vh1((k46) entry.getKey(), z46Var, j, teVar, 1));
        }
    }

    @Override // defpackage.k46
    public final void I(z46 z46Var, long j, y46 y46Var) {
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new vh1((k46) entry.getKey(), z46Var, j, y46Var, 0));
        }
    }

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new th1((k46) entry.getKey(), z46Var, j, seVar, 0));
        }
    }

    @Override // defpackage.k46
    public final void R(m46 m46Var) {
        m46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new kd(11, (k46) entry.getKey(), m46Var));
        }
    }

    public final void a(k46 k46Var, ic icVar) {
        icVar.getClass();
        if (this.V.containsKey(k46Var)) {
            throw new IllegalStateException((k46Var + " was already registered!").toString());
        }
        synchronized (this.U) {
            this.U.put(k46Var, icVar);
            this.V = xl4.j(this.U);
        }
    }

    public final void b(k46 k46Var) {
        k46Var.getClass();
        synchronized (this.U) {
            this.U.remove(k46Var);
            this.V = xl4.j(this.U);
        }
    }

    @Override // defpackage.k46
    public final void h(z46 z46Var, long j, se seVar) {
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new th1((k46) entry.getKey(), z46Var, j, seVar, 1));
        }
    }

    @Override // defpackage.k46
    public final void m(final z46 z46Var, final long j, final int i, final int i2) {
        for (Map.Entry entry : this.V.entrySet()) {
            final k46 k46Var = (k46) entry.getKey();
            ((Executor) entry.getValue()).execute(new Runnable() { // from class: wh1
                @Override // java.lang.Runnable
                public final void run() {
                    k46Var.m(z46Var, j, i, i2);
                }
            });
        }
    }

    @Override // defpackage.k46
    public final void v(z46 z46Var) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new uh1((k46) entry.getKey(), z46Var, 1));
        }
    }

    @Override // defpackage.k46
    public final void y(z46 z46Var, long j) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new og0(1, j, (k46) entry.getKey(), z46Var));
        }
    }

    @Override // defpackage.k46
    public final void z(z46 z46Var) {
        z46Var.getClass();
        for (Map.Entry entry : this.V.entrySet()) {
            ((Executor) entry.getValue()).execute(new uh1((k46) entry.getKey(), z46Var, 2));
        }
    }
}
