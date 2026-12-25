package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mw2 extends lw2 implements mb2 {
    public final Executor W;

    public mw2(Executor executor) {
        Method method;
        this.W = executor;
        Method method2 = ul1.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = ul1.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        try {
            this.W.execute(runnable);
        } catch (RejectedExecutionException e) {
            u6a.a(xq1Var, dv9.b("The task was rejected", e));
            da2 da2Var = af2.a;
            o92.W.T(xq1Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.W;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof mw2) && ((mw2) obj).W == this.W;
    }

    @Override // defpackage.mb2
    public final void g(long j, wl0 wl0Var) {
        Executor executor = this.W;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            ju8 ju8Var = new ju8(4, this, wl0Var);
            xq1 xq1Var = wl0Var.Y;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(ju8Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                u6a.a(xq1Var, dv9.b("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            wl0Var.A(new ql0(0, scheduledFutureSchedule));
        } else {
            e92.f0.g(j, wl0Var);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.W);
    }

    @Override // defpackage.zq1
    public final String toString() {
        return this.W.toString();
    }

    @Override // defpackage.mb2
    public final mf2 y(long j, Runnable runnable, xq1 xq1Var) {
        Executor executor = this.W;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                u6a.a(xq1Var, dv9.b("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new lf2(scheduledFutureSchedule) : e92.f0.y(j, runnable, xq1Var);
    }
}
