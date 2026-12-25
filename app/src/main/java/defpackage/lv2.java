package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lv2 extends gv2 implements mb2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a0 = AtomicReferenceFieldUpdater.newUpdater(lv2.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b0;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c0;
    public static final /* synthetic */ long d0;
    public static final /* synthetic */ long e0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = fb0.a;
        e0 = unsafe.objectFieldOffset(lv2.class.getDeclaredField("_queue$volatile"));
        b0 = AtomicReferenceFieldUpdater.newUpdater(lv2.class, Object.class, "_delayed$volatile");
        d0 = unsafe.objectFieldOffset(lv2.class.getDeclaredField("_delayed$volatile"));
        c0 = AtomicIntegerFieldUpdater.newUpdater(lv2.class, "_isCompleted$volatile");
    }

    public final void A0() {
        lv2 lv2Var;
        Unsafe unsafe;
        while (true) {
            a0.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = e0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            v2 v2Var = o79.b;
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe3 = fb0.a;
                    lv2 lv2Var2 = this;
                    lv2Var = lv2Var2;
                    if (unsafe3.compareAndSwapObject(lv2Var2, e0, (Object) null, v2Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(lv2Var, j) != null) {
                        break;
                    } else {
                        this = lv2Var;
                    }
                }
            } else {
                lv2Var = this;
                if (objectVolatile instanceof uf4) {
                    ((uf4) objectVolatile).c();
                    return;
                }
                if (objectVolatile == v2Var) {
                    return;
                }
                uf4 uf4Var = new uf4(8, true);
                uf4Var.a((Runnable) objectVolatile);
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(lv2Var, e0, objectVolatile, uf4Var)) {
                        return;
                    }
                } while (unsafe.getObjectVolatile(lv2Var, j) == objectVolatile);
            }
            this = lv2Var;
        }
    }

    public final Runnable B0() {
        lv2 lv2Var;
        Unsafe unsafe;
        while (true) {
            a0.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = e0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                return null;
            }
            if (objectVolatile instanceof uf4) {
                uf4 uf4Var = (uf4) objectVolatile;
                Object objE = uf4Var.e();
                if (objE == uf4.g) {
                    uf4 uf4VarD = uf4Var.d();
                    while (true) {
                        Unsafe unsafe3 = fb0.a;
                        lv2Var = this;
                        if (unsafe3.compareAndSwapObject(lv2Var, e0, objectVolatile, uf4VarD) || unsafe3.getObjectVolatile(lv2Var, j) != objectVolatile) {
                            break;
                        }
                        this = lv2Var;
                    }
                } else {
                    return (Runnable) objE;
                }
            } else {
                lv2Var = this;
                if (objectVolatile == o79.b) {
                    return null;
                }
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(lv2Var, e0, objectVolatile, (Object) null)) {
                        return (Runnable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(lv2Var, j) == objectVolatile);
            }
            this = lv2Var;
        }
    }

    public void C0(Runnable runnable) {
        D0();
        if (!E0(runnable)) {
            e92.f0.C0(runnable);
            return;
        }
        Thread threadG0 = G0();
        if (Thread.currentThread() != threadG0) {
            LockSupport.unpark(threadG0);
        }
    }

    public final void D0() {
        jv2 jv2VarB;
        b0.getClass();
        kv2 kv2Var = (kv2) fb0.a.getObjectVolatile(this, d0);
        if (kv2Var == null || de7.b.get(kv2Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (kv2Var) {
                try {
                    jv2[] jv2VarArr = kv2Var.a;
                    jv2VarB = null;
                    jv2 jv2Var = jv2VarArr != null ? jv2VarArr[0] : null;
                    if (jv2Var != null) {
                        if (jNanoTime - jv2Var.U >= 0 ? E0(jv2Var) : false) {
                            jv2VarB = kv2Var.b(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (jv2VarB != null);
    }

    public final boolean E0(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            a0.getClass();
            Unsafe unsafe4 = fb0.a;
            long j = e0;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (c0.get(this) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(this, e0, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof uf4) {
                uf4 uf4Var = (uf4) objectVolatile;
                int iA = uf4Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    uf4 uf4VarD = uf4Var.d();
                    do {
                        unsafe2 = fb0.a;
                        if (unsafe2.compareAndSwapObject(this, e0, objectVolatile, uf4VarD)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == o79.b) {
                    return false;
                }
                uf4 uf4Var2 = new uf4(8, true);
                uf4Var2.a((Runnable) objectVolatile);
                uf4Var2.a(runnable);
                do {
                    unsafe3 = fb0.a;
                    if (unsafe3.compareAndSwapObject(this, e0, objectVolatile, uf4Var2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    public final long F0() {
        jv2 jv2Var;
        rs rsVar = this.Y;
        if (((rsVar == null || rsVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            a0.getClass();
            Unsafe unsafe = fb0.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, e0);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uf4) {
                    long j = uf4.f.get((uf4) objectVolatile);
                    if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == o79.b) {
                    return Long.MAX_VALUE;
                }
            }
            b0.getClass();
            kv2 kv2Var = (kv2) unsafe.getObjectVolatile(this, d0);
            if (kv2Var != null) {
                synchronized (kv2Var) {
                    jv2[] jv2VarArr = kv2Var.a;
                    jv2Var = jv2VarArr != null ? jv2VarArr[0] : null;
                }
                if (jv2Var != null) {
                    long jNanoTime = jv2Var.U - System.nanoTime();
                    if (jNanoTime >= 0) {
                        return jNanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public abstract Thread G0();

    public final boolean H0() {
        rs rsVar = this.Y;
        if (rsVar != null ? rsVar.isEmpty() : true) {
            b0.getClass();
            Unsafe unsafe = fb0.a;
            kv2 kv2Var = (kv2) unsafe.getObjectVolatile(this, d0);
            if (kv2Var != null && de7.b.get(kv2Var) != 0) {
                return false;
            }
            a0.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, e0);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uf4) {
                    long j = uf4.f.get((uf4) objectVolatile);
                    return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == o79.b) {
                }
            }
            return true;
        }
        return false;
    }

    public void I0(long j, jv2 jv2Var) {
        e92.f0.L0(j, jv2Var);
    }

    public final void J0() {
        jv2 jv2VarB;
        long jNanoTime = System.nanoTime();
        while (true) {
            b0.getClass();
            kv2 kv2Var = (kv2) fb0.a.getObjectVolatile(this, d0);
            if (kv2Var == null) {
                return;
            }
            synchronized (kv2Var) {
                jv2VarB = de7.b.get(kv2Var) > 0 ? kv2Var.b(0) : null;
            }
            if (jv2VarB == null) {
                return;
            } else {
                I0(jNanoTime, jv2VarB);
            }
        }
    }

    public final void K0() {
        a0.getClass();
        Unsafe unsafe = fb0.a;
        unsafe.putObjectVolatile(this, e0, (Object) null);
        b0.getClass();
        unsafe.putObjectVolatile(this, d0, (Object) null);
    }

    public final void L0(long j, jv2 jv2Var) {
        Thread threadG0;
        int iM0 = M0(j, jv2Var);
        if (iM0 == 0) {
            if (!N0(jv2Var) || Thread.currentThread() == (threadG0 = G0())) {
                return;
            }
            LockSupport.unpark(threadG0);
            return;
        }
        if (iM0 == 1) {
            I0(j, jv2Var);
        } else {
            if (iM0 == 2) {
                return;
            }
            ev2.r("unexpected result");
        }
    }

    public final int M0(long j, jv2 jv2Var) {
        lv2 lv2Var;
        Unsafe unsafe;
        if (c0.get(this) == 1) {
            return 1;
        }
        b0.getClass();
        Unsafe unsafe2 = fb0.a;
        long j2 = d0;
        kv2 kv2Var = (kv2) unsafe2.getObjectVolatile(this, j2);
        if (kv2Var == null) {
            kv2 kv2Var2 = new kv2();
            kv2Var2.c = j;
            while (true) {
                unsafe = fb0.a;
                lv2Var = this;
                if (unsafe.compareAndSwapObject(lv2Var, d0, (Object) null, kv2Var2) || unsafe.getObjectVolatile(lv2Var, j2) != null) {
                    break;
                }
                this = lv2Var;
            }
            Object objectVolatile = unsafe.getObjectVolatile(lv2Var, j2);
            objectVolatile.getClass();
            kv2Var = (kv2) objectVolatile;
        } else {
            lv2Var = this;
        }
        return jv2Var.c(j, kv2Var, lv2Var);
    }

    public final boolean N0(jv2 jv2Var) {
        b0.getClass();
        kv2 kv2Var = (kv2) fb0.a.getObjectVolatile(this, d0);
        jv2 jv2Var2 = null;
        if (kv2Var != null) {
            synchronized (kv2Var) {
                jv2[] jv2VarArr = kv2Var.a;
                jv2Var2 = jv2VarArr != null ? jv2VarArr[0] : null;
            }
        }
        return jv2Var2 == jv2Var;
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        C0(runnable);
    }

    @Override // defpackage.mb2
    public final void g(long j, wl0 wl0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            hv2 hv2Var = new hv2(this, j2 + jNanoTime, wl0Var);
            L0(jNanoTime, hv2Var);
            wl0Var.A(new ql0(2, hv2Var));
        }
    }

    @Override // defpackage.gv2
    public void shutdown() {
        ae7.a.set(null);
        c0.set(this, 1);
        A0();
        while (y0() <= 0) {
        }
        J0();
    }

    @Override // defpackage.gv2
    public final long y0() {
        if (z0()) {
            return 0L;
        }
        D0();
        Runnable runnableB0 = B0();
        if (runnableB0 == null) {
            return F0();
        }
        runnableB0.run();
        return 0L;
    }
}
