package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o29 extends h09 implements RunnableFuture, le4 {
    public volatile k29 b0;

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof vz8) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((vz8) obj).b);
            throw cancellationException;
        }
        if (obj instanceof wz8) {
            throw new ExecutionException(((wz8) obj).a);
        }
        if (obj == h09.X) {
            return null;
        }
        return obj;
    }

    public static Object g(o29 o29Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = o29Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void h(o29 o29Var) {
        k29 k29Var;
        o29Var.getClass();
        for (e09 e09VarH = h09.a0.h(o29Var); e09VarH != null; e09VarH = e09VarH.b) {
            Thread thread = e09VarH.a;
            if (thread != null) {
                e09VarH.a = null;
                LockSupport.unpark(thread);
            }
        }
        Object obj = o29Var.U;
        if ((obj instanceof vz8) && ((vz8) obj).a && (k29Var = o29Var.b0) != null) {
            lq2 lq2Var = k29.X;
            lq2 lq2Var2 = k29.W;
            Runnable runnable = (Runnable) k29Var.get();
            if (runnable instanceof Thread) {
                j19 j19Var = new j19(k29Var);
                j19Var.a(Thread.currentThread());
                if (k29Var.compareAndSet(runnable, j19Var)) {
                    try {
                        Thread thread2 = (Thread) runnable;
                        thread2.interrupt();
                        if (((Runnable) k29Var.getAndSet(lq2Var2)) == lq2Var) {
                            LockSupport.unpark(thread2);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) k29Var.getAndSet(lq2Var2)) == lq2Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        o29Var.b0 = null;
        xz8 xz8VarI = h09.a0.i(o29Var);
        xz8 xz8Var = null;
        while (xz8VarI != null) {
            xz8 xz8Var2 = xz8VarI.c;
            xz8VarI.c = xz8Var;
            xz8Var = xz8VarI;
            xz8VarI = xz8Var2;
        }
        while (xz8Var != null) {
            Runnable runnable2 = xz8Var.a;
            xz8 xz8Var3 = xz8Var.c;
            Objects.requireNonNull(runnable2);
            Executor executor = xz8Var.b;
            Objects.requireNonNull(executor);
            j(runnable2, executor);
            xz8Var = xz8Var3;
        }
    }

    public static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger loggerA = h09.Y.a();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", hi0.m(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e);
        }
    }

    @Override // defpackage.le4
    public final void a(Runnable runnable, Executor executor) {
        xz8 xz8Var;
        xz8 xz8Var2 = xz8.d;
        c89.n(executor, "Executor was null.");
        if (!isDone() && (xz8Var = this.V) != xz8Var2) {
            xz8 xz8Var3 = new xz8(runnable, executor);
            do {
                xz8Var3.c = xz8Var;
                if (h09.a0.g(this, xz8Var, xz8Var3)) {
                    return;
                } else {
                    xz8Var = this.V;
                }
            } while (xz8Var != xz8Var2);
        }
        j(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        vz8 vz8Var;
        Object obj = this.U;
        if (obj != null) {
            return false;
        }
        if (h09.Z) {
            vz8Var = new vz8(new CancellationException("Future.cancel() was called."), z);
        } else {
            vz8Var = z ? vz8.c : vz8.d;
            Objects.requireNonNull(vz8Var);
        }
        if (!h09.a0.j(this, obj, vz8Var)) {
            return false;
        }
        h(this);
        return true;
    }

    @Override // defpackage.h09
    public final Throwable d() {
        if (!(this instanceof o29)) {
            return null;
        }
        Object obj = this.U;
        if (obj instanceof wz8) {
            return ((wz8) obj).a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String f() {
        k29 k29Var = this.b0;
        if (k29Var != null) {
            String string = k29Var.toString();
            StringBuilder sb = new StringBuilder(string.length() + 7);
            sb.append("task=[");
            sb.append(string);
            sb.append(']');
            return sb.toString();
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + 21);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        e09 e09Var = e09.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.U;
        if (obj != null) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e09 e09Var2 = this.W;
            if (e09Var2 != e09Var) {
                e09 e09Var3 = new e09();
                while (true) {
                    x89 x89Var = h09.a0;
                    x89Var.e(e09Var3, e09Var2);
                    if (x89Var.f(this, e09Var2, e09Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(e09Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.U;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(e09Var3);
                        break;
                    }
                    long j4 = j3;
                    e09Var2 = this.W;
                    if (e09Var2 != e09Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.U;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.U;
            if (obj4 != null) {
                return e(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        sb.append("Waited ");
        sb.append(j);
        sb.append(' ');
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                sb2.append(strConcat);
                sb2.append(jConvert);
                sb2.append(' ');
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(" ");
            }
            if (z) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13);
                sb3.append(strConcat);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(kq5.r(new StringBuilder(string3.length() + 5 + string.length()), string3, " for ", string));
    }

    public final void i(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            if (objG == null) {
                sb.append("null");
            } else if (objG == this) {
                sb.append("this future");
            } else {
                sb.append(objG.getClass().getName());
                sb.append('@');
                sb.append(Integer.toHexString(System.identityHashCode(objG)));
            }
            sb.append(']');
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append(']');
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U instanceof vz8;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U != null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        k29 k29Var = this.b0;
        if (k29Var != null) {
            k29Var.run();
        }
        this.b0 = null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.U instanceof vz8) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strConcat = f();
                if (a89.f(strConcat)) {
                    strConcat = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th.getClass()));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append(']');
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        e09 e09Var = e09.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.U;
            if (obj2 != null) {
                return e(obj2);
            }
            e09 e09Var2 = this.W;
            if (e09Var2 != e09Var) {
                e09 e09Var3 = new e09();
                do {
                    x89 x89Var = h09.a0;
                    x89Var.e(e09Var3, e09Var2);
                    if (x89Var.f(this, e09Var2, e09Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.U;
                            } else {
                                c(e09Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    e09Var2 = this.W;
                } while (e09Var2 != e09Var);
            }
            Object obj3 = this.U;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
