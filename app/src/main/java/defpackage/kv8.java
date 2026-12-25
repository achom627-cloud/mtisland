package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kv8 extends kt8 implements xu8 {
    public xu8 b0;
    public ScheduledFuture c0;

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof ys8) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((ys8) obj).b);
            throw cancellationException;
        }
        if (obj instanceof bt8) {
            throw new ExecutionException(((bt8) obj).a);
        }
        if (obj == kt8.X) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof zs8);
    }

    public static Object h(xu8 xu8Var) {
        Object obj;
        Throwable thD;
        if (xu8Var instanceof kv8) {
            Object ys8Var = ((kv8) xu8Var).U;
            if (ys8Var instanceof ys8) {
                ys8 ys8Var2 = (ys8) ys8Var;
                if (ys8Var2.a) {
                    Throwable th = ys8Var2.b;
                    ys8Var = th != null ? new ys8(th, false) : ys8.d;
                }
            }
            Objects.requireNonNull(ys8Var);
            return ys8Var;
        }
        if ((xu8Var instanceof kt8) && (thD = ((kt8) xu8Var).d()) != null) {
            return new bt8(thD);
        }
        boolean zIsCancelled = xu8Var.isCancelled();
        boolean z = true;
        if ((!kt8.Z) && zIsCancelled) {
            ys8 ys8Var3 = ys8.d;
            Objects.requireNonNull(ys8Var3);
            return ys8Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = xu8Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e) {
                return new bt8(e);
            } catch (CancellationException e2) {
                return !zIsCancelled ? new bt8(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(xu8Var)), e2)) : new ys8(e2, false);
            } catch (ExecutionException e3) {
                return zIsCancelled ? new ys8(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xu8Var)), e3), false) : new bt8(e3.getCause());
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new ys8(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(xu8Var))), false);
        }
        return obj == null ? kt8.X : obj;
    }

    public static void j(kv8 kv8Var) {
        ct8 ct8Var = null;
        while (true) {
            kv8Var.getClass();
            for (ht8 ht8VarF = kt8.a0.f(kv8Var); ht8VarF != null; ht8VarF = ht8VarF.b) {
                Thread thread = ht8VarF.a;
                if (thread != null) {
                    ht8VarF.a = null;
                    LockSupport.unpark(thread);
                }
            }
            xu8 xu8Var = kv8Var.b0;
            if ((kv8Var.U instanceof ys8) & (xu8Var != null)) {
                Object obj = kv8Var.U;
                xu8Var.cancel((obj instanceof ys8) && ((ys8) obj).a);
            }
            ScheduledFuture scheduledFuture = kv8Var.c0;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            kv8Var.b0 = null;
            kv8Var.c0 = null;
            ct8 ct8Var2 = ct8Var;
            ct8 ct8VarE = kt8.a0.e(kv8Var);
            ct8 ct8Var3 = ct8Var2;
            while (ct8VarE != null) {
                ct8 ct8Var4 = ct8VarE.c;
                ct8VarE.c = ct8Var3;
                ct8Var3 = ct8VarE;
                ct8VarE = ct8Var4;
            }
            while (ct8Var3 != null) {
                Runnable runnable = ct8Var3.a;
                ct8 ct8Var5 = ct8Var3.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof zs8) {
                    zs8 zs8Var = (zs8) runnable;
                    kv8Var = zs8Var.U;
                    if (kv8Var.U != zs8Var) {
                        continue;
                    } else if (kt8.a0.j(kv8Var, zs8Var, h(zs8Var.V))) {
                        ct8Var = ct8Var5;
                    }
                } else {
                    Executor executor = ct8Var3.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ct8Var3 = ct8Var5;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            kt8.Y.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    @Override // defpackage.xu8
    public final void b(Runnable runnable, Executor executor) {
        ct8 ct8Var;
        ct8 ct8Var2 = ct8.d;
        if (executor == null) {
            b66.d("Executor was null.");
            return;
        }
        if (!isDone() && (ct8Var = this.V) != ct8Var2) {
            ct8 ct8Var3 = new ct8(runnable, executor);
            do {
                ct8Var3.c = ct8Var;
                if (kt8.a0.i(this, ct8Var, ct8Var3)) {
                    return;
                } else {
                    ct8Var = this.V;
                }
            } while (ct8Var != ct8Var2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ys8 ys8Var;
        Object obj = this.U;
        if (!(obj instanceof zs8) && !(obj == null)) {
            return false;
        }
        if (kt8.Z) {
            ys8Var = new ys8(new CancellationException("Future.cancel() was called."), z);
        } else {
            ys8Var = z ? ys8.c : ys8.d;
            Objects.requireNonNull(ys8Var);
        }
        boolean z2 = false;
        while (true) {
            if (kt8.a0.j(this, obj, ys8Var)) {
                j(this);
                if (obj instanceof zs8) {
                    xu8 xu8Var = ((zs8) obj).V;
                    if (xu8Var instanceof kv8) {
                        this = (kv8) xu8Var;
                        obj = this.U;
                        if ((obj == null) | (obj instanceof zs8)) {
                            z2 = true;
                        }
                    } else {
                        xu8Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.U;
            if (g(obj)) {
                return z2;
            }
        }
    }

    @Override // defpackage.kt8
    public final Throwable d() {
        if (!(this instanceof kv8)) {
            return null;
        }
        Object obj = this.U;
        if (obj instanceof bt8) {
            return ((bt8) obj).a;
        }
        return null;
    }

    public final String f() {
        xu8 xu8Var = this.b0;
        ScheduledFuture scheduledFuture = this.c0;
        if (xu8Var == null) {
            return null;
        }
        String strO = kq5.o("inputFuture=[", xu8Var.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strO + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strO;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        ht8 ht8Var = ht8.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.U;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            ht8 ht8Var2 = this.W;
            if (ht8Var2 != ht8Var) {
                ht8 ht8Var3 = new ht8();
                while (true) {
                    s79 s79Var = kt8.a0;
                    s79Var.g(ht8Var3, ht8Var2);
                    if (s79Var.k(this, ht8Var2, ht8Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(ht8Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.U;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(ht8Var3);
                        break;
                    }
                    long j4 = j3;
                    ht8Var2 = this.W;
                    if (ht8Var2 != ht8Var) {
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
            if ((obj4 != null) && g(obj4)) {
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
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < j2) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(hi0.l(strConcat, " for ", string));
    }

    public final void i(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U instanceof ys8;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.U;
        return (obj != null) & g(obj);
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
        if (this.U instanceof ys8) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.U;
            if (obj instanceof zs8) {
                sb.append(", setFuture=[");
                xu8 xu8Var = ((zs8) obj).V;
                try {
                    if (xu8Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(xu8Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strConcat = f();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        ht8 ht8Var = ht8.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.U;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            ht8 ht8Var2 = this.W;
            if (ht8Var2 != ht8Var) {
                ht8 ht8Var3 = new ht8();
                do {
                    s79 s79Var = kt8.a0;
                    s79Var.g(ht8Var3, ht8Var2);
                    if (s79Var.k(this, ht8Var2, ht8Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.U;
                            } else {
                                c(ht8Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ht8Var2 = this.W;
                } while (ht8Var2 != ht8Var);
            }
            Object obj3 = this.U;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
