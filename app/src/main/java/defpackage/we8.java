package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we8 implements Executor {
    public final Thread.UncaughtExceptionHandler U;
    public final ConcurrentLinkedQueue V = new ConcurrentLinkedQueue();
    public final AtomicReference W = new AtomicReference();

    public we8(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.U = uncaughtExceptionHandler;
    }

    public final void a() {
        AtomicReference atomicReference;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.V;
        do {
            Thread threadCurrentThread = Thread.currentThread();
            do {
                atomicReference = this.W;
                if (atomicReference.compareAndSet(null, threadCurrentThread)) {
                    while (true) {
                        try {
                            Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                            if (runnable == null) {
                                break;
                            }
                            try {
                                runnable.run();
                            } catch (Throwable th) {
                                this.U.uncaughtException(Thread.currentThread(), th);
                            }
                        } catch (Throwable th2) {
                            atomicReference.set(null);
                            throw th2;
                        }
                    }
                    atomicReference.set(null);
                }
            } while (atomicReference.get() == null);
            return;
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public final void b(Runnable runnable) {
        c89.n(runnable, "runnable is null");
        this.V.add(runnable);
    }

    public final void c() {
        c89.k("Not called from the SynchronizationContext", Thread.currentThread() == this.W.get());
    }

    public final i58 d(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        ve8 ve8Var = new ve8(runnable);
        ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new x46(2, this, ve8Var, runnable, false), j, timeUnit);
        i58 i58Var = new i58();
        i58Var.U = ve8Var;
        c89.n(scheduledFutureSchedule, "future");
        i58Var.V = scheduledFutureSchedule;
        return i58Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
