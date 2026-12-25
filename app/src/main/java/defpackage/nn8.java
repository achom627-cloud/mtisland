package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nn8 implements Executor, Runnable {
    public static final Logger X = Logger.getLogger(nn8.class.getName());
    public static final d79 Y;
    public final Executor U;
    public final ConcurrentLinkedQueue V = new ConcurrentLinkedQueue();
    public volatile int W = 0;

    static {
        d79 mn8Var;
        try {
            mn8Var = new jn8(AtomicIntegerFieldUpdater.newUpdater(nn8.class, "W"));
        } catch (Throwable th) {
            X.logp(Level.SEVERE, "io.grpc.internal.SerializingExecutor", "getAtomicHelper", "FieldUpdaterAtomicHelper failed", th);
            mn8Var = new mn8();
        }
        Y = mn8Var;
    }

    public nn8(Executor executor) {
        c89.n(executor, "'executor' must not be null.");
        this.U = executor;
    }

    public final void a(Runnable runnable) {
        d79 d79Var = Y;
        if (d79Var.e(this)) {
            try {
                this.U.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.V.remove(runnable);
                }
                d79Var.f(this);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c89.n(runnable, "'r' must not be null.");
        this.V.add(runnable);
        a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        d79 d79Var = Y;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.V;
        while (true) {
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    Logger logger = X;
                    Level level = Level.SEVERE;
                    String string = runnable.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 35);
                    sb.append("Exception while executing runnable ");
                    sb.append(string);
                    logger.logp(level, "io.grpc.internal.SerializingExecutor", "run", sb.toString(), (Throwable) e);
                }
            } catch (Throwable th) {
                d79Var.f(this);
                throw th;
            }
        }
        d79Var.f(this);
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a(null);
    }
}
