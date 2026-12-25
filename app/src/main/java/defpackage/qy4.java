package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qy4 implements g95 {
    public int U;
    public boolean V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;

    public boolean a(int i, int i2) {
        ju4 ju4Var = (ju4) ((yx4) this.X).g(this.U + i);
        ju4 ju4Var2 = (ju4) ((yx4) this.Y).g(this.U + i2);
        return oz3.d(ju4Var, ju4Var2) || ju4Var.getClass() == ju4Var2.getClass();
    }

    public void b() {
        synchronized (this.W) {
            try {
                if (this.V) {
                    return;
                }
                this.V = true;
                dz6 dz6Var = (dz6) this.Z;
                rp1 rp1Var = null;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                this.Z = null;
                t7a.e((gr1) this.X, null, null, new i7(this, rp1Var, 23), 3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.g95
    public void c(Executor executor, f95 f95Var) {
        b07 b07Var;
        synchronized (this.W) {
            b07 b07Var2 = (b07) ((HashMap) this.Y).remove(f95Var);
            if (b07Var2 != null) {
                b07Var2.W.set(false);
                ((CopyOnWriteArraySet) this.Z).remove(b07Var2);
            }
            b07Var = new b07((AtomicReference) this.X, executor, f95Var);
            ((HashMap) this.Y).put(f95Var, b07Var);
            ((CopyOnWriteArraySet) this.Z).add(b07Var);
        }
        b07Var.a(0);
    }

    @Override // defpackage.g95
    public void f(f95 f95Var) {
        synchronized (this.W) {
            b07 b07Var = (b07) ((HashMap) this.Y).remove(f95Var);
            if (b07Var != null) {
                b07Var.W.set(false);
                ((CopyOnWriteArraySet) this.Z).remove(b07Var);
            }
        }
    }
}
