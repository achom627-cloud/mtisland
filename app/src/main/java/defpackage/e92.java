package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e92 extends lv2 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final e92 f0;
    public static final long g0;

    static {
        Long l;
        e92 e92Var = new e92();
        f0 = e92Var;
        e92Var.x0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        g0 = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.lv2
    public final void C0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.C0(runnable);
    }

    @Override // defpackage.lv2
    public final Thread G0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f0.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.lv2
    public final void I0(long j, jv2 jv2Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void O0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            K0();
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ae7.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    O0();
                    if (H0()) {
                        return;
                    }
                    G0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jY0 = y0();
                    if (jY0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = g0 + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            O0();
                            if (H0()) {
                                return;
                            }
                            G0();
                            return;
                        }
                        if (jY0 > j2) {
                            jY0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jY0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            O0();
                            if (H0()) {
                                return;
                            }
                            G0();
                            return;
                        }
                        LockSupport.parkNanos(this, jY0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            O0();
            if (!H0()) {
                G0();
            }
            throw th;
        }
    }

    @Override // defpackage.lv2, defpackage.gv2
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // defpackage.mb2
    public final mf2 y(long j, Runnable runnable, xq1 xq1Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return g45.U;
        }
        long jNanoTime = System.nanoTime();
        iv2 iv2Var = new iv2(runnable, j2 + jNanoTime);
        L0(jNanoTime, iv2Var);
        return iv2Var;
    }
}
