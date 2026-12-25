package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class dl6 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(dl6.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater X;
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y;
    public static final /* synthetic */ AtomicLongFieldUpdater Z;
    public static final /* synthetic */ AtomicIntegerFieldUpdater a0;
    public static final /* synthetic */ long b0;
    public static final /* synthetic */ long c0;
    public final int U;
    public final g8 V;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = fb0.a;
        b0 = unsafe.objectFieldOffset(dl6.class.getDeclaredField("head$volatile"));
        X = AtomicLongFieldUpdater.newUpdater(dl6.class, "deqIdx$volatile");
        Y = AtomicReferenceFieldUpdater.newUpdater(dl6.class, Object.class, "tail$volatile");
        c0 = unsafe.objectFieldOffset(dl6.class.getDeclaredField("tail$volatile"));
        Z = AtomicLongFieldUpdater.newUpdater(dl6.class, "enqIdx$volatile");
        a0 = AtomicIntegerFieldUpdater.newUpdater(dl6.class, "_availablePermits$volatile");
    }

    public dl6(int i) {
        this.U = i;
        if (i <= 0) {
            ev2.g(kq5.n("Semaphore should have at least 1 permit, but had ", i));
            throw null;
        }
        if (i < 0) {
            ev2.g(kq5.n("The number of acquired permits should be in 0..", i));
            throw null;
        }
        gl6 gl6Var = new gl6(0L, null, 2);
        this.head$volatile = gl6Var;
        this.tail$volatile = gl6Var;
        this._availablePermits$volatile = i;
        this.V = new g8(28, this);
    }

    public final Object a(sp1 sp1Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = a0;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.U;
        } while (andDecrement > i);
        mm7 mm7Var = mm7.a;
        if (andDecrement <= 0) {
            wl0 wl0VarD = jaa.d(o6a.c(sp1Var));
            try {
                if (!b(wl0VarD)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                wl0VarD.l(mm7Var, this.V);
                                break;
                            }
                            if (b(wl0VarD)) {
                                break;
                            }
                        }
                    }
                }
                Object objV = wl0VarD.v();
                hr1 hr1Var = hr1.U;
                if (objV != hr1Var) {
                    objV = mm7Var;
                }
                if (objV == hr1Var) {
                    return objV;
                }
            } catch (Throwable th) {
                wl0VarD.E();
                throw th;
            }
        }
        return mm7Var;
    }

    public final boolean b(dw7 dw7Var) {
        Object objD;
        Unsafe unsafe;
        dl6 dl6Var = this;
        Y.getClass();
        Unsafe unsafe2 = fb0.a;
        long j = c0;
        gl6 gl6Var = (gl6) unsafe2.getObjectVolatile(dl6Var, j);
        long andIncrement = Z.getAndIncrement(dl6Var);
        bl6 bl6Var = bl6.b0;
        long j2 = andIncrement / ((long) fl6.f);
        loop0: while (true) {
            objD = a69.d(gl6Var, j2, bl6Var);
            if (a1a.d(objD)) {
                break;
            }
            og6 og6VarC = a1a.c(objD);
            while (true) {
                og6 og6Var = (og6) fb0.a.getObjectVolatile(dl6Var, j);
                if (og6Var.Y >= og6VarC.Y) {
                    dl6Var = this;
                    break loop0;
                }
                if (!og6VarC.o()) {
                    break;
                }
                do {
                    unsafe = fb0.a;
                    dl6Var = this;
                    if (unsafe.compareAndSwapObject(dl6Var, c0, og6Var, og6VarC)) {
                        if (!og6Var.k()) {
                            break loop0;
                        }
                        og6Var.i();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(dl6Var, j) == og6Var);
                if (og6VarC.k()) {
                    og6VarC.i();
                }
            }
            dl6Var = this;
        }
        gl6 gl6Var2 = (gl6) a1a.c(objD);
        AtomicReferenceArray atomicReferenceArray = gl6Var2.a0;
        int i = (int) (andIncrement % ((long) fl6.f));
        while (!atomicReferenceArray.compareAndSet(i, null, dw7Var)) {
            if (atomicReferenceArray.get(i) != null) {
                v2 v2Var = fl6.b;
                v2 v2Var2 = fl6.c;
                while (!atomicReferenceArray.compareAndSet(i, v2Var, v2Var2)) {
                    if (atomicReferenceArray.get(i) != v2Var) {
                        return false;
                    }
                }
                ((ul0) dw7Var).l(mm7.a, dl6Var.V);
                return true;
            }
        }
        dw7Var.b(gl6Var2, i);
        return true;
    }

    public final void c() {
        int i;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = a0;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.U;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                e83.j("The number of released permits cannot be greater than ", i2);
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!d());
    }

    public final boolean d() {
        Object objD;
        Unsafe unsafe;
        W.getClass();
        Unsafe unsafe2 = fb0.a;
        long j = b0;
        gl6 gl6Var = (gl6) unsafe2.getObjectVolatile(this, j);
        long andIncrement = X.getAndIncrement(this);
        long j2 = andIncrement / ((long) fl6.f);
        cl6 cl6Var = cl6.b0;
        loop0: while (true) {
            objD = a69.d(gl6Var, j2, cl6Var);
            if (a1a.d(objD)) {
                break;
            }
            og6 og6VarC = a1a.c(objD);
            while (true) {
                og6 og6Var = (og6) fb0.a.getObjectVolatile(this, j);
                if (og6Var.Y >= og6VarC.Y) {
                    break loop0;
                }
                if (!og6VarC.o()) {
                    break;
                }
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(this, b0, og6Var, og6VarC)) {
                        if (!og6Var.k()) {
                            break loop0;
                        }
                        og6Var.i();
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == og6Var);
                if (og6VarC.k()) {
                    og6VarC.i();
                }
            }
        }
        gl6 gl6Var2 = (gl6) a1a.c(objD);
        AtomicReferenceArray atomicReferenceArray = gl6Var2.a0;
        gl6Var2.b();
        boolean z = false;
        if (gl6Var2.Y <= j2) {
            int i = (int) (andIncrement % ((long) fl6.f));
            Object andSet = atomicReferenceArray.getAndSet(i, fl6.b);
            if (andSet == null) {
                int i2 = fl6.a;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (atomicReferenceArray.get(i) == fl6.c) {
                        return true;
                    }
                }
                v2 v2Var = fl6.b;
                v2 v2Var2 = fl6.d;
                while (!atomicReferenceArray.compareAndSet(i, v2Var, v2Var2)) {
                    if (atomicReferenceArray.get(i) != v2Var) {
                        return !z;
                    }
                }
                z = true;
                return !z;
            }
            if (andSet != fl6.e) {
                boolean z2 = andSet instanceof ul0;
                mm7 mm7Var = mm7.a;
                if (!z2) {
                    if (andSet instanceof ch6) {
                        return ((bh6) ((ch6) andSet)).j(this, mm7Var);
                    }
                    ev2.i(andSet, "unexpected: ");
                    return false;
                }
                ul0 ul0Var = (ul0) andSet;
                v2 v2VarP = ul0Var.p(mm7Var, this.V);
                if (v2VarP != null) {
                    ul0Var.t(v2VarP);
                    return true;
                }
            }
        }
        return false;
    }
}
