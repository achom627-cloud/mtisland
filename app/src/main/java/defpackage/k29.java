package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k29 extends AtomicReference implements Runnable {
    public static final lq2 W = new lq2(2);
    public static final lq2 X = new lq2(2);
    public final Callable U;
    public final /* synthetic */ o29 V;

    public k29(o29 o29Var, Callable callable) {
        this.V = o29Var;
        this.U = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        j19 j19Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof j19;
            lq2 lq2Var = X;
            if (!z2) {
                if (runnable != lq2Var) {
                    break;
                }
            } else {
                j19Var = (j19) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == lq2Var || compareAndSet(runnable, lq2Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(j19Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            o29 o29Var = this.V;
            boolean zIsDone = o29Var.isDone();
            lq2 lq2Var = W;
            if (zIsDone) {
                objCall = null;
            } else {
                try {
                    objCall = this.U.call();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, lq2Var)) {
                            a(threadCurrentThread);
                        }
                        boolean zJ = h09.a0.j(o29Var, null, new wz8(th));
                        if (zJ) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        if (!compareAndSet(threadCurrentThread, lq2Var)) {
                            a(threadCurrentThread);
                        }
                        o29Var.getClass();
                        if (h09.a0.j(o29Var, null, h09.X)) {
                            o29.h(o29Var);
                        }
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, lq2Var)) {
                a(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            o29Var.getClass();
            if (objCall == null) {
                objCall = h09.X;
            }
            if (h09.a0.j(o29Var, null, objCall)) {
                o29.h(o29Var);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == W) {
            string = "running=[DONE]";
        } else if (runnable instanceof j19) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
            sb.append("running=[RUNNING ON ");
            sb.append(name);
            sb.append(']');
            string = sb.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String string2 = this.U.toString();
        return kq5.r(new StringBuilder(string.length() + 2 + String.valueOf(string2).length()), string, ", ", string2);
    }
}
