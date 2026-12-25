package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fk8 implements Executor {
    public final hl8 U;
    public Executor V;

    public fk8(hl8 hl8Var) {
        this.U = hl8Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        synchronized (this) {
            try {
                if (this.V == null) {
                    Executor executor2 = (Executor) this.U.zza();
                    Executor executor3 = this.V;
                    if (executor2 == null) {
                        throw new NullPointerException(d89.j("%s.getObject()", executor3));
                    }
                    this.V = executor2;
                }
                executor = this.V;
            } catch (Throwable th) {
                throw th;
            }
        }
        executor.execute(runnable);
    }
}
