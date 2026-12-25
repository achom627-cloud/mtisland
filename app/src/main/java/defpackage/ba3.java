package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ba3 implements le4 {
    public final le4 U;
    public ie0 V;

    public ba3() {
        this.U = l9a.c(new i36(23, this));
    }

    @Override // defpackage.le4
    public final void a(Runnable runnable, Executor executor) {
        this.U.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.U.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.U.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.U.get(j, timeUnit);
    }

    public ba3(le4 le4Var) {
        le4Var.getClass();
        this.U = le4Var;
    }
}
