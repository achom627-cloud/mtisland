package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dr1 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c0 = AtomicIntegerFieldUpdater.newUpdater(dr1.class, "workerCtl$volatile");
    public final b08 U;
    public final j26 V;
    public er1 W;
    public long X;
    public long Y;
    public int Z;
    public boolean a0;
    public final /* synthetic */ fr1 b0;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public dr1(fr1 fr1Var, int i) {
        this.b0 = fr1Var;
        setDaemon(true);
        setContextClassLoader(fr1.class.getClassLoader());
        this.U = new b08();
        this.V = new j26();
        this.W = er1.X;
        this.nextParkedWorker = fr1.e0;
        int iNanoTime = (int) System.nanoTime();
        this.Z = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final n87 a(boolean z) {
        n87 n87VarE;
        n87 n87VarE2;
        long j;
        er1 er1Var = this.W;
        fr1 fr1Var = this.b0;
        b08 b08Var = this.U;
        er1 er1Var2 = er1.U;
        if (er1Var != er1Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = fr1.c0;
            do {
                j = atomicLongFieldUpdater.get(fr1Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    n87 n87VarG = b08Var.g();
                    return (n87VarG == null && (n87VarG = (n87) fr1Var.Z.d()) == null) ? i(1) : n87VarG;
                }
            } while (!fr1.c0.compareAndSet(fr1Var, j, j - 4398046511104L));
            this.W = er1Var2;
        }
        if (z) {
            boolean z2 = d(fr1Var.U * 2) == 0;
            if (z2 && (n87VarE2 = e()) != null) {
                return n87VarE2;
            }
            n87 n87VarE3 = b08Var.e();
            if (n87VarE3 != null) {
                return n87VarE3;
            }
            if (!z2 && (n87VarE = e()) != null) {
                return n87VarE;
            }
        } else {
            n87 n87VarE4 = e();
            if (n87VarE4 != null) {
                return n87VarE4;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.Z;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.Z = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final n87 e() {
        int iD = d(2);
        fr1 fr1Var = this.b0;
        le3 le3Var = fr1Var.Z;
        le3 le3Var2 = fr1Var.Y;
        if (iD == 0) {
            n87 n87Var = (n87) le3Var2.d();
            return n87Var != null ? n87Var : (n87) le3Var.d();
        }
        n87 n87Var2 = (n87) le3Var.d();
        return n87Var2 != null ? n87Var2 : (n87) le3Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b0.X);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(er1 er1Var) {
        er1 er1Var2 = this.W;
        boolean z = er1Var2 == er1.U;
        if (z) {
            fr1.c0.addAndGet(this.b0, 4398046511104L);
        }
        if (er1Var2 != er1Var) {
            this.W = er1Var;
        }
        return z;
    }

    public final n87 i(int i) {
        n87 n87VarH;
        long jI;
        AtomicLongFieldUpdater atomicLongFieldUpdater = fr1.c0;
        fr1 fr1Var = this.b0;
        int i2 = (int) (atomicLongFieldUpdater.get(fr1Var) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int iD = d(i2);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            iD++;
            if (iD > i2) {
                iD = 1;
            }
            dr1 dr1Var = (dr1) fr1Var.a0.b(iD);
            if (dr1Var != null && dr1Var != this) {
                b08 b08Var = dr1Var.U;
                b08Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    int i4 = b08.d.get(b08Var);
                    int i5 = b08.c.get(b08Var);
                    while (true) {
                        if (i4 == i5 || (z && b08.e.get(b08Var) == 0)) {
                            n87VarH = null;
                            break;
                        }
                        int i6 = i4 + 1;
                        n87VarH = b08Var.h(i4, z);
                        if (n87VarH != null) {
                            break;
                        }
                        i4 = i6;
                    }
                } else {
                    n87VarH = b08Var.f();
                }
                j26 j26Var = this.V;
                if (n87VarH != null) {
                    j26Var.U = n87VarH;
                    jI = -1;
                } else {
                    jI = b08Var.i(i, j26Var);
                }
                if (jI == -1) {
                    n87 n87Var = (n87) j26Var.U;
                    j26Var.U = null;
                    return n87Var;
                }
                if (jI > 0) {
                    jMin = Math.min(jMin, jI);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.Y = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (fr1.d0.get(this.b0) != 1) {
                    er1 er1Var = this.W;
                    er1 er1Var2 = er1.Y;
                    if (er1Var == er1Var2) {
                        break loop0;
                    }
                    n87 n87VarA = a(this.a0);
                    if (n87VarA != null) {
                        this.Y = 0L;
                        fr1 fr1Var = this.b0;
                        this.X = 0L;
                        if (this.W == er1.W) {
                            this.W = er1.V;
                        }
                        if (!n87VarA.V) {
                            try {
                                n87VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(er1.V) && !fr1Var.y() && !fr1Var.v(fr1.c0.get(fr1Var))) {
                            fr1Var.y();
                        }
                        try {
                            n87VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        fr1.c0.addAndGet(fr1Var, -2097152L);
                        if (this.W == er1Var2) {
                            break;
                        }
                        this.W = er1.X;
                        break;
                    }
                    this.a0 = false;
                    if (this.Y == 0) {
                        Object obj = this.nextParkedWorker;
                        v2 v2Var = fr1.e0;
                        if (obj != v2Var) {
                            c0.set(this, -1);
                            while (this.nextParkedWorker != fr1.e0) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c0;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                fr1 fr1Var2 = this.b0;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = fr1.d0;
                                if (atomicIntegerFieldUpdater2.get(fr1Var2) == 1) {
                                    break;
                                }
                                er1 er1Var3 = this.W;
                                er1 er1Var4 = er1.Y;
                                if (er1Var3 == er1Var4) {
                                    break;
                                }
                                h(er1.W);
                                Thread.interrupted();
                                if (this.X == 0) {
                                    j = 2097151;
                                    this.X = System.nanoTime() + this.b0.W;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.b0.W);
                                if (System.nanoTime() - this.X >= 0) {
                                    this.X = 0L;
                                    fr1 fr1Var3 = this.b0;
                                    synchronized (fr1Var3.a0) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(fr1Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = fr1.c0;
                                                if (((int) (atomicLongFieldUpdater.get(fr1Var3) & j)) > fr1Var3.U && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i = this.indexInArray;
                                                    f(0);
                                                    fr1Var3.r(this, i, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(fr1Var3) & j);
                                                    if (andDecrement != i) {
                                                        Object objB = fr1Var3.a0.b(andDecrement);
                                                        objB.getClass();
                                                        dr1 dr1Var = (dr1) objB;
                                                        fr1Var3.a0.c(i, dr1Var);
                                                        dr1Var.f(i);
                                                        fr1Var3.r(dr1Var, andDecrement, i);
                                                    }
                                                    fr1Var3.a0.c(andDecrement, null);
                                                    this.W = er1Var4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            fr1 fr1Var4 = this.b0;
                            if (this.nextParkedWorker == v2Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = fr1.b0;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(fr1Var4);
                                    int i2 = this.indexInArray;
                                    this.nextParkedWorker = fr1Var4.a0.b((int) (j2 & 2097151));
                                    fr1 fr1Var5 = fr1Var4;
                                    if (fr1.b0.compareAndSet(fr1Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2))) {
                                        break;
                                    } else {
                                        fr1Var4 = fr1Var5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(er1.W);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.Y);
                            this.Y = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(er1.Y);
    }
}
