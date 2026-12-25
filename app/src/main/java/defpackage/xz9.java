package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xz9 implements xu8 {
    public final WeakReference U;
    public final tx9 V = new tx9(this);

    public xz9(tr9 tr9Var) {
        this.U = new WeakReference(tr9Var);
    }

    @Override // defpackage.xu8
    public final void b(Runnable runnable, Executor executor) {
        this.V.b(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        tr9 tr9Var = (tr9) this.U.get();
        boolean zCancel = this.V.cancel(z);
        if (!zCancel || tr9Var == null) {
            return zCancel;
        }
        tr9Var.a = null;
        tr9Var.b = null;
        tr9Var.c.i(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.V.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.V.U instanceof aw8;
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
