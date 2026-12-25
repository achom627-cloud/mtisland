package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ql6 implements Executor {
    public final Executor V;
    public final ArrayDeque U = new ArrayDeque();
    public final rc W = new rc(12, this);
    public int X = 1;
    public long Y = 0;

    public ql6(Executor executor) {
        executor.getClass();
        this.V = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.U) {
            int i = this.X;
            if (i != 4 && i != 3) {
                long j = this.Y;
                boolean z = true;
                da6 da6Var = new da6(1, runnable);
                this.U.add(da6Var);
                this.X = 2;
                try {
                    this.V.execute(this.W);
                    if (this.X != 2) {
                        return;
                    }
                    synchronized (this.U) {
                        try {
                            if (this.Y == j && this.X == 2) {
                                this.X = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.U) {
                        try {
                            int i2 = this.X;
                            if ((i2 != 1 && i2 != 2) || !this.U.removeLastOccurrence(da6Var)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.U.add(runnable);
        }
    }
}
