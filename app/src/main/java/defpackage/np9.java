package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class np9 implements xu8 {
    public static final boolean X = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger Y = Logger.getLogger(np9.class.getName());
    public static final x79 Z;
    public static final Object a0;
    public volatile Object U;
    public volatile u39 V;
    public volatile qk9 W;

    static {
        x79 gh9Var;
        try {
            gh9Var = new da9(AtomicReferenceFieldUpdater.newUpdater(qk9.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(qk9.class, qk9.class, "b"), AtomicReferenceFieldUpdater.newUpdater(np9.class, qk9.class, "W"), AtomicReferenceFieldUpdater.newUpdater(np9.class, u39.class, "V"), AtomicReferenceFieldUpdater.newUpdater(np9.class, Object.class, "U"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gh9Var = new gh9();
        }
        Throwable th2 = th;
        Z = gh9Var;
        if (th2 != null) {
            Y.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        a0 = new Object();
    }

    public static void d(np9 np9Var) {
        qk9 qk9Var;
        x79 x79Var;
        u39 u39Var;
        u39 u39Var2;
        u39 u39Var3;
        do {
            qk9Var = np9Var.W;
            x79Var = Z;
        } while (!x79Var.t(np9Var, qk9Var, qk9.c));
        while (true) {
            u39Var = null;
            if (qk9Var == null) {
                break;
            }
            Thread thread = qk9Var.a;
            if (thread != null) {
                qk9Var.a = null;
                LockSupport.unpark(thread);
            }
            qk9Var = qk9Var.b;
        }
        do {
            u39Var2 = np9Var.V;
        } while (!x79Var.r(np9Var, u39Var2, u39.d));
        while (true) {
            u39Var3 = u39Var;
            u39Var = u39Var2;
            if (u39Var == null) {
                break;
            }
            u39Var2 = u39Var.c;
            u39Var.c = u39Var3;
        }
        while (u39Var3 != null) {
            Runnable runnable = u39Var3.a;
            u39 u39Var4 = u39Var3.c;
            f(runnable, u39Var3.b);
            u39Var3 = u39Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Y.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    public static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof aw8) {
            Throwable th = ((aw8) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof y09) {
            throw new ExecutionException(((y09) obj).a);
        }
        if (obj == a0) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.xu8
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        u39 u39Var = this.V;
        u39 u39Var2 = u39.d;
        if (u39Var != u39Var2) {
            u39 u39Var3 = new u39(runnable, executor);
            do {
                u39Var3.c = u39Var;
                if (Z.r(this, u39Var, u39Var3)) {
                    return;
                } else {
                    u39Var = this.V;
                }
            } while (u39Var != u39Var2);
        }
        f(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String c() {
        if (this instanceof ScheduledFuture) {
            return kq5.m(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        aw8 aw8Var;
        Object obj = this.U;
        if (obj != null) {
            return false;
        }
        if (X) {
            aw8Var = new aw8(new CancellationException("Future.cancel() was called."));
        } else {
            aw8Var = z ? aw8.b : aw8.c;
        }
        if (!Z.s(this, obj, aw8Var)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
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
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public final void g(qk9 qk9Var) {
        qk9Var.a = null;
        while (true) {
            qk9 qk9Var2 = this.W;
            if (qk9Var2 != qk9.c) {
                qk9 qk9Var3 = null;
                while (qk9Var2 != null) {
                    qk9 qk9Var4 = qk9Var2.b;
                    if (qk9Var2.a != null) {
                        qk9Var3 = qk9Var2;
                    } else if (qk9Var3 != null) {
                        qk9Var3.b = qk9Var4;
                        if (qk9Var3.a == null) {
                        }
                    } else if (!Z.t(this, qk9Var2, qk9Var4)) {
                    }
                    qk9Var2 = qk9Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.U;
        if (obj != null) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            qk9 qk9Var = this.W;
            qk9 qk9Var2 = qk9.c;
            if (qk9Var != qk9Var2) {
                qk9 qk9Var3 = new qk9();
                while (true) {
                    x79 x79Var = Z;
                    x79Var.p(qk9Var3, qk9Var);
                    if (x79Var.t(this, qk9Var, qk9Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(qk9Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.U;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(qk9Var3);
                        break;
                    }
                    qk9Var = this.W;
                    if (qk9Var == qk9Var2) {
                    }
                }
            }
            return h(this.U);
        }
        while (nanos > 0) {
            Object obj3 = this.U;
            if (obj3 != null) {
                return h(obj3);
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
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = true;
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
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

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U instanceof aw8;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.U instanceof aw8) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                strConcat = c();
            } catch (RuntimeException e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                e(sb);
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
        if (!Thread.interrupted()) {
            Object obj2 = this.U;
            if (obj2 != null) {
                return h(obj2);
            }
            qk9 qk9Var = this.W;
            qk9 qk9Var2 = qk9.c;
            if (qk9Var != qk9Var2) {
                qk9 qk9Var3 = new qk9();
                do {
                    x79 x79Var = Z;
                    x79Var.p(qk9Var3, qk9Var);
                    if (x79Var.t(this, qk9Var, qk9Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.U;
                            } else {
                                g(qk9Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    qk9Var = this.W;
                } while (qk9Var != qk9Var2);
            }
            return h(this.U);
        }
        throw new InterruptedException();
    }
}
