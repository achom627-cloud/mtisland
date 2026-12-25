package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ez4 extends dl6 implements cz4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater d0 = AtomicReferenceFieldUpdater.newUpdater(ez4.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long e0 = fb0.a.objectFieldOffset(ez4.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public ez4() {
        super(1);
        this.owner$volatile = dc9.a;
    }

    public final boolean e() {
        return Math.max(dl6.a0.get(this), 0) == 0;
    }

    public final boolean f() {
        int i = i();
        if (i == 0) {
            return true;
        }
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            ev2.r("unexpected");
            return false;
        }
        e83.f("This mutex is already locked by the specified owner: null");
        return false;
    }

    @Override // defpackage.cz4
    public final void g(Object obj) {
        while (this.e()) {
            d0.getClass();
            Unsafe unsafe = fb0.a;
            long j = e0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            v2 v2Var = dc9.a;
            if (objectVolatile != v2Var) {
                if (objectVolatile != obj && obj != null) {
                    e83.o("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    Unsafe unsafe2 = fb0.a;
                    ez4 ez4Var = this;
                    if (unsafe2.compareAndSwapObject(ez4Var, e0, objectVolatile, v2Var)) {
                        ez4Var.c();
                        return;
                    } else {
                        if (unsafe2.getObjectVolatile(ez4Var, j) != objectVolatile) {
                            this = ez4Var;
                            break;
                        }
                        this = ez4Var;
                    }
                }
            }
        }
        ev2.r("This mutex is not locked");
    }

    @Override // defpackage.cz4
    public final Object h(rp1 rp1Var) {
        boolean zF = f();
        mm7 mm7Var = mm7.a;
        if (!zF) {
            wl0 wl0VarD = jaa.d(o6a.c(rp1Var));
            try {
                dz4 dz4Var = new dz4(this, wl0VarD);
                while (true) {
                    int andDecrement = dl6.a0.getAndDecrement(this);
                    if (andDecrement <= this.U) {
                        if (andDecrement > 0) {
                            dz4Var.l(mm7Var, this.V);
                            break;
                        }
                        if (b(dz4Var)) {
                            break;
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

    public final int i() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = dl6.a0;
            int i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = this.U;
            if (i2 > i3) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i3));
            } else {
                if (i2 <= 0) {
                    return 1;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    d0.getClass();
                    fb0.a.putObjectVolatile(this, e0, (Object) null);
                    return 0;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(o82.c(this));
        sb.append("[isLocked=");
        sb.append(e());
        sb.append(",owner=");
        d0.getClass();
        sb.append(fb0.a.getObjectVolatile(this, e0));
        sb.append(']');
        return sb.toString();
    }
}
