package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 implements le4 {
    public static final boolean X = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger Y = Logger.getLogger(c1.class.getName());
    public static final ty9 Z;
    public static final Object a0;
    public volatile Object U;
    public volatile y0 V;
    public volatile b1 W;

    static {
        ty9 a1Var;
        try {
            a1Var = new z0(AtomicReferenceFieldUpdater.newUpdater(b1.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(b1.class, b1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(c1.class, b1.class, "W"), AtomicReferenceFieldUpdater.newUpdater(c1.class, y0.class, "V"), AtomicReferenceFieldUpdater.newUpdater(c1.class, Object.class, "U"));
            th = null;
        } catch (Throwable th) {
            th = th;
            a1Var = new a1();
        }
        Z = a1Var;
        if (th != null) {
            Y.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        a0 = new Object();
    }

    public static void d(c1 c1Var) {
        b1 b1Var;
        y0 y0Var;
        y0 y0Var2;
        y0 y0Var3;
        do {
            b1Var = c1Var.W;
        } while (!Z.c(c1Var, b1Var, b1.c));
        while (true) {
            y0Var = null;
            if (b1Var == null) {
                break;
            }
            Thread thread = b1Var.a;
            if (thread != null) {
                b1Var.a = null;
                LockSupport.unpark(thread);
            }
            b1Var = b1Var.b;
        }
        do {
            y0Var2 = c1Var.V;
        } while (!Z.a(c1Var, y0Var2, y0.d));
        while (true) {
            y0Var3 = y0Var;
            y0Var = y0Var2;
            if (y0Var == null) {
                break;
            }
            y0Var2 = y0Var.c;
            y0Var.c = y0Var3;
        }
        while (y0Var3 != null) {
            y0 y0Var4 = y0Var3.c;
            e(y0Var3.a, y0Var3.b);
            y0Var3 = y0Var4;
        }
    }

    public static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Y.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object f(Object obj) throws ExecutionException {
        if (obj instanceof v0) {
            Throwable th = ((v0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof x0) {
            throw new ExecutionException(((x0) obj).a);
        }
        if (obj == a0) {
            return null;
        }
        return obj;
    }

    public static Object g(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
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

    @Override // defpackage.le4
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        y0 y0Var = this.V;
        y0 y0Var2 = y0.d;
        if (y0Var != y0Var2) {
            y0 y0Var3 = new y0(runnable, executor);
            do {
                y0Var3.c = y0Var;
                if (Z.a(this, y0Var, y0Var3)) {
                    return;
                } else {
                    y0Var = this.V;
                }
            } while (y0Var != y0Var2);
        }
        e(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(objG == this ? "this future" : String.valueOf(objG));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        v0 v0Var;
        Object obj = this.U;
        if (obj != null) {
            return false;
        }
        if (X) {
            v0Var = new v0(new CancellationException("Future.cancel() was called."), z);
        } else {
            v0Var = z ? v0.b : v0.c;
        }
        if (!Z.b(this, obj, v0Var)) {
            return false;
        }
        d(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        b1 b1Var = b1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.U;
        if (obj != null) {
            return f(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            b1 b1Var2 = this.W;
            if (b1Var2 != b1Var) {
                b1 b1Var3 = new b1();
                while (true) {
                    ty9 ty9Var = Z;
                    ty9Var.f(b1Var3, b1Var2);
                    if (ty9Var.c(this, b1Var2, b1Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                i(b1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.U;
                            if (obj2 != null) {
                                return f(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        i(b1Var3);
                        break;
                    }
                    b1Var2 = this.W;
                    if (b1Var2 == b1Var) {
                    }
                }
            }
            return f(this.U);
        }
        while (nanos > 0) {
            Object obj3 = this.U;
            if (obj3 != null) {
                return f(obj3);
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
        StringBuilder sbS = kq5.s(j, "Waited ", " ");
        sbS.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbS.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(hi0.l(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(b1 b1Var) {
        b1Var.a = null;
        while (true) {
            b1 b1Var2 = this.W;
            if (b1Var2 == b1.c) {
                return;
            }
            b1 b1Var3 = null;
            while (b1Var2 != null) {
                b1 b1Var4 = b1Var2.b;
                if (b1Var2.a != null) {
                    b1Var3 = b1Var2;
                } else if (b1Var3 != null) {
                    b1Var3.b = b1Var4;
                    if (b1Var3.a == null) {
                    }
                } else if (!Z.c(this, b1Var2, b1Var4)) {
                }
                b1Var2 = b1Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U instanceof v0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U != null;
    }

    public boolean j(Throwable th) {
        th.getClass();
        if (!Z.b(this, null, new x0(th))) {
            return false;
        }
        d(this);
        return true;
    }

    public final String toString() {
        String strH;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.U instanceof v0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strH = h();
            } catch (RuntimeException e) {
                strH = "Exception thrown from implementation: " + e.getClass();
            }
            if (strH != null && !strH.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strH);
                sb.append("]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        b1 b1Var = b1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.U;
            if (obj2 != null) {
                return f(obj2);
            }
            b1 b1Var2 = this.W;
            if (b1Var2 != b1Var) {
                b1 b1Var3 = new b1();
                do {
                    ty9 ty9Var = Z;
                    ty9Var.f(b1Var3, b1Var2);
                    if (ty9Var.c(this, b1Var2, b1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.U;
                            } else {
                                i(b1Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return f(obj);
                    }
                    b1Var2 = this.W;
                } while (b1Var2 != b1Var);
            }
            return f(this.U);
        }
        throw new InterruptedException();
    }
}
