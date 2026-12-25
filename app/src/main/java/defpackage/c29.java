package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c29 implements Executor {
    public static final uu8 Z = new uu8(1, c29.class);
    public final Executor U;
    public final ArrayDeque V = new ArrayDeque();
    public int Y = 1;
    public long W = 0;
    public final ju8 X = new ju8(this);

    public c29(Executor executor) {
        this.U = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        ArrayDeque arrayDeque = this.V;
        synchronized (arrayDeque) {
            int i = this.Y;
            if (i != 4 && i != 3) {
                long j = this.W;
                da6 da6Var = new da6(this, runnable);
                arrayDeque.add(da6Var);
                this.Y = 2;
                try {
                    this.U.execute(this.X);
                    if (this.Y != 2) {
                        return;
                    }
                    synchronized (this.V) {
                        try {
                            if (this.W == j && this.Y == 2) {
                                this.Y = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    ArrayDeque arrayDeque2 = this.V;
                    synchronized (arrayDeque2) {
                        try {
                            int i2 = this.Y;
                            boolean z = false;
                            if ((i2 == 1 || i2 == 2) && arrayDeque2.removeLastOccurrence(da6Var)) {
                                z = true;
                            }
                            if (!(th2 instanceof RejectedExecutionException) || z) {
                                throw th2;
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            arrayDeque.add(runnable);
        }
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(this.U);
        StringBuilder sb = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 20 + strValueOf.length() + 1);
        sb.append("SequentialExecutor@");
        sb.append(iIdentityHashCode);
        sb.append('{');
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
