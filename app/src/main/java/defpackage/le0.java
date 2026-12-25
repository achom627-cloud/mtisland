package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class le0 implements le4 {
    public final WeakReference U;
    public final ke0 V = new ke0(this);

    public le0(ie0 ie0Var) {
        this.U = new WeakReference(ie0Var);
    }

    @Override // defpackage.le4
    public final void a(Runnable runnable, Executor executor) {
        this.V.a(runnable, executor);
    }

    public final boolean c(Throwable th) {
        return this.V.j(th);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ie0 ie0Var = (ie0) this.U.get();
        boolean zCancel = this.V.cancel(z);
        if (zCancel && ie0Var != null) {
            ie0Var.a = null;
            ie0Var.b = null;
            ie0Var.c.k(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.V.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.V.U instanceof v0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.V.isDone();
    }

    public final String toString() {
        return this.V.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.V.get(j, timeUnit);
    }
}
