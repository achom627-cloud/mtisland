package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater b0 = AtomicLongFieldUpdater.newUpdater(fr1.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c0 = AtomicLongFieldUpdater.newUpdater(fr1.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d0 = AtomicIntegerFieldUpdater.newUpdater(fr1.class, "_isTerminated$volatile");
    public static final v2 e0 = new v2("NOT_IN_STACK", 2);
    public final int U;
    public final int V;
    public final long W;
    public final String X;
    public final le3 Y;
    public final le3 Z;
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final d56 a0;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public fr1(int i, int i2, long j, String str) {
        this.U = i;
        this.V = i2;
        this.W = j;
        this.X = str;
        if (i < 1) {
            ev2.g(j33.m(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            ev2.g(hi0.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            ev2.g(j33.m(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            ev2.g(kq5.m(j, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.Y = new le3();
        this.Z = new le3();
        this.a0 = new d56((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    public static /* synthetic */ void m(fr1 fr1Var, Runnable runnable, int i) {
        fr1Var.h(runnable, false, (i & 4) == 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        n87 n87VarA;
        if (d0.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            dr1 dr1Var = null;
            dr1 dr1Var2 = threadCurrentThread instanceof dr1 ? (dr1) threadCurrentThread : null;
            if (dr1Var2 != null && dr1Var2.b0 == this) {
                dr1Var = dr1Var2;
            }
            synchronized (this.a0) {
                i = (int) (c0.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.a0.b(i2);
                    objB.getClass();
                    dr1 dr1Var3 = (dr1) objB;
                    if (dr1Var3 != dr1Var) {
                        while (dr1Var3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(dr1Var3);
                            dr1Var3.join(10000L);
                        }
                        dr1Var3.U.d(this.Z);
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.Z.b();
            this.Y.b();
            while (true) {
                if (dr1Var != null) {
                    n87VarA = dr1Var.a(true);
                    if (n87VarA == null) {
                        n87VarA = (n87) this.Y.d();
                        if (n87VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    n87VarA = (n87) this.Y.d();
                    if (n87VarA == null && (n87VarA = (n87) this.Z.d()) == null) {
                        break;
                    }
                }
                try {
                    n87VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (dr1Var != null) {
                dr1Var.h(er1.Y);
            }
            b0.set(this, 0L);
            c0.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m(this, runnable, 6);
    }

    public final int g() {
        synchronized (this.a0) {
            try {
                if (d0.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = c0;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.U) {
                    return 0;
                }
                if (i >= this.V) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.a0.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                dr1 dr1Var = new dr1(this, i3);
                this.a0.c(i3, dr1Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                dr1Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Runnable runnable, boolean z, boolean z2) {
        n87 r87Var;
        er1 er1Var;
        v87.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof n87) {
            r87Var = (n87) runnable;
            r87Var.U = jNanoTime;
            r87Var.V = z;
        } else {
            r87Var = new r87(runnable, jNanoTime, z);
        }
        boolean z3 = r87Var.V;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c0;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        dr1 dr1Var = null;
        dr1 dr1Var2 = threadCurrentThread instanceof dr1 ? (dr1) threadCurrentThread : null;
        if (dr1Var2 != null && dr1Var2.b0 == this) {
            dr1Var = dr1Var2;
        }
        if (dr1Var != null && (er1Var = dr1Var.W) != er1.Y && (r87Var.V || er1Var != er1.V)) {
            dr1Var.a0 = true;
            r87Var = dr1Var.U.a(r87Var, z2);
        }
        if (r87Var != null) {
            if (!(r87Var.V ? this.Z.a(r87Var) : this.Y.a(r87Var))) {
                throw new RejectedExecutionException(kq5.q(new StringBuilder(), this.X, " was terminated"));
            }
        }
        if (z3) {
            if (y() || v(jAddAndGet)) {
                return;
            }
            y();
            return;
        }
        if (y() || v(atomicLongFieldUpdater.get(this))) {
            return;
        }
        y();
    }

    public final void r(dr1 dr1Var, int i, int i2) {
        while (true) {
            long j = b0.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = dr1Var.c();
                    while (true) {
                        if (objC == e0) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        dr1 dr1Var2 = (dr1) objC;
                        int iB = dr1Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = dr1Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                fr1 fr1Var = this;
                if (b0.compareAndSet(fr1Var, j, ((long) i3) | j2)) {
                    return;
                } else {
                    this = fr1Var;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        d56 d56Var = this.a0;
        int iA = d56Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            dr1 dr1Var = (dr1) d56Var.b(i6);
            if (dr1Var != null) {
                int iC = dr1Var.U.c();
                int iOrdinal = dr1Var.W.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iC);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iC);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iC > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iC);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        ev2.m();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = c0.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.X);
        sb4.append('@');
        sb4.append(o82.c(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.U;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.V);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.Y.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.Z.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean v(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.U;
        if (i < i2) {
            int iG = g();
            if (iG == 1 && i2 > 1) {
                g();
            }
            if (iG > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        fr1 fr1Var;
        v2 v2Var;
        int iB;
        while (true) {
            long j = b0.get(this);
            dr1 dr1Var = (dr1) this.a0.b((int) (2097151 & j));
            if (dr1Var == null) {
                dr1Var = null;
                fr1Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = dr1Var.c();
                while (true) {
                    v2Var = e0;
                    if (objC == v2Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    dr1 dr1Var2 = (dr1) objC;
                    iB = dr1Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = dr1Var2.c();
                    j = j;
                }
                if (iB >= 0) {
                    fr1 fr1Var2 = this;
                    boolean zCompareAndSet = b0.compareAndSet(fr1Var2, j, ((long) iB) | j2);
                    fr1Var = fr1Var2;
                    if (zCompareAndSet) {
                        dr1Var.g(v2Var);
                    }
                    this = fr1Var;
                } else {
                    continue;
                }
            }
            if (dr1Var == null) {
                return false;
            }
            if (dr1.c0.compareAndSet(dr1Var, -1, 0)) {
                LockSupport.unpark(dr1Var);
                return true;
            }
            this = fr1Var;
        }
    }
}
