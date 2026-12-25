package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b08 {
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(b08.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ long f = fb0.a.objectFieldOffset(b08.class.getDeclaredField("lastScheduledTask$volatile"));
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(b08.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(b08.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(b08.class, "blockingTasksInBuffer$volatile");

    public final n87 a(n87 n87Var, boolean z) {
        if (z) {
            return b(n87Var);
        }
        b.getClass();
        n87 n87Var2 = (n87) fb0.a.getAndSetObject(this, f, n87Var);
        if (n87Var2 == null) {
            return null;
        }
        return b(n87Var2);
    }

    public final n87 b(n87 n87Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c;
        if (atomicIntegerFieldUpdater.get(this) - d.get(this) == 127) {
            return n87Var;
        }
        if (n87Var.V) {
            e.incrementAndGet(this);
        }
        int i = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(i) == null) {
                atomicReferenceArray.lazySet(i, n87Var);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int c() {
        b.getClass();
        Object objectVolatile = fb0.a.getObjectVolatile(this, f);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = c;
        return objectVolatile != null ? (atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this)) + 1 : atomicIntegerFieldUpdater2.get(this) - atomicIntegerFieldUpdater.get(this);
    }

    public final void d(le3 le3Var) {
        b.getClass();
        n87 n87Var = (n87) fb0.a.getAndSetObject(this, f, (Object) null);
        if (n87Var != null) {
            le3Var.a(n87Var);
        }
        while (true) {
            n87 n87VarF = f();
            if (n87VarF == null) {
                return;
            } else {
                le3Var.a(n87VarF);
            }
        }
    }

    public final n87 e() {
        b.getClass();
        n87 n87Var = (n87) fb0.a.getAndSetObject(this, f, (Object) null);
        return n87Var == null ? f() : n87Var;
    }

    public final n87 f() {
        n87 n87Var;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = d;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i, i + 1) && (n87Var = (n87) this.a.getAndSet(i2, null)) != null) {
                if (n87Var.V) {
                    e.decrementAndGet(this);
                }
                return n87Var;
            }
        }
    }

    public final n87 g() {
        b08 b08Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = fb0.a;
            long j = f;
            n87 n87Var = (n87) unsafe.getObjectVolatile(this, j);
            if (n87Var == null || !n87Var.V) {
                break;
            }
            while (true) {
                Unsafe unsafe2 = fb0.a;
                b08Var = this;
                if (unsafe2.compareAndSwapObject(b08Var, f, n87Var, (Object) null)) {
                    return n87Var;
                }
                if (unsafe2.getObjectVolatile(b08Var, j) != n87Var) {
                    break;
                }
                this = b08Var;
            }
            this = b08Var;
        }
        b08 b08Var2 = this;
        int i = d.get(b08Var2);
        int i2 = c.get(b08Var2);
        while (i != i2 && e.get(b08Var2) != 0) {
            i2--;
            n87 n87VarH = b08Var2.h(i2, true);
            if (n87VarH != null) {
                return n87VarH;
            }
        }
        return null;
    }

    public final n87 h(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        n87 n87Var = (n87) atomicReferenceArray.get(i2);
        if (n87Var != null && n87Var.V == z) {
            while (!atomicReferenceArray.compareAndSet(i2, n87Var, null)) {
                if (atomicReferenceArray.get(i2) != n87Var) {
                }
            }
            if (z) {
                e.decrementAndGet(this);
            }
            return n87Var;
        }
        return null;
    }

    public final long i(int i, j26 j26Var) {
        b08 b08Var;
        while (true) {
            b.getClass();
            Unsafe unsafe = fb0.a;
            long j = f;
            n87 n87Var = (n87) unsafe.getObjectVolatile(this, j);
            if (n87Var == null) {
                return -2L;
            }
            if (((n87Var.V ? 1 : 2) & i) == 0) {
                return -2L;
            }
            v87.f.getClass();
            long jNanoTime = System.nanoTime() - n87Var.U;
            long j2 = v87.b;
            if (jNanoTime < j2) {
                return j2 - jNanoTime;
            }
            while (true) {
                Unsafe unsafe2 = fb0.a;
                b08Var = this;
                if (unsafe2.compareAndSwapObject(b08Var, f, n87Var, (Object) null)) {
                    j26Var.U = n87Var;
                    return -1L;
                }
                if (unsafe2.getObjectVolatile(b08Var, j) != n87Var) {
                    break;
                }
                this = b08Var;
            }
            this = b08Var;
        }
    }
}
