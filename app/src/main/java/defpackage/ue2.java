package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ue2 extends we2 implements ir1, rp1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b0 = AtomicReferenceFieldUpdater.newUpdater(ue2.class, Object.class, "_reusableCancellableContinuation$volatile");
    public static final /* synthetic */ long c0 = fb0.a.objectFieldOffset(ue2.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    public final zq1 X;
    public final sp1 Y;
    public Object Z;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final Object a0;

    public ue2(zq1 zq1Var, sp1 sp1Var) {
        super(-1);
        this.X = zq1Var;
        this.Y = sp1Var;
        this.Z = s69.a;
        this.a0 = bu9.d(sp1Var.i());
    }

    @Override // defpackage.ir1
    public final ir1 f() {
        return this.Y;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.Y.i();
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        Throwable thA = j66.a(obj);
        Object hi1Var = thA == null ? obj : new hi1(thA, false);
        sp1 sp1Var = this.Y;
        xq1 xq1VarI = sp1Var.i();
        zq1 zq1Var = this.X;
        if (s69.e(zq1Var, xq1VarI)) {
            this.Z = hi1Var;
            this.W = 0;
            s69.d(zq1Var, sp1Var.i(), this);
            return;
        }
        gv2 gv2VarA = ae7.a();
        if (gv2VarA.W >= 4294967296L) {
            this.Z = hi1Var;
            this.W = 0;
            gv2VarA.w0(this);
            return;
        }
        gv2VarA.x0(true);
        try {
            xq1 xq1VarI2 = sp1Var.i();
            Object objE = bu9.e(xq1VarI2, this.a0);
            try {
                sp1Var.j(obj);
                bu9.c(xq1VarI2, objE);
                while (gv2VarA.z0()) {
                }
            } catch (Throwable th) {
                bu9.c(xq1VarI2, objE);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2);
            } finally {
                gv2VarA.v0(true);
            }
        }
    }

    @Override // defpackage.we2
    public final Object k() {
        Object obj = this.Z;
        this.Z = s69.a;
        return obj;
    }

    public final void m() {
        do {
            b0.getClass();
        } while (fb0.a.getObjectVolatile(this, c0) == s69.b);
    }

    public final wl0 n() {
        ue2 ue2Var;
        while (true) {
            b0.getClass();
            Unsafe unsafe = fb0.a;
            long j = c0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            v2 v2Var = s69.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, v2Var);
                return null;
            }
            if (objectVolatile instanceof wl0) {
                while (true) {
                    Unsafe unsafe2 = fb0.a;
                    ue2Var = this;
                    if (unsafe2.compareAndSwapObject(ue2Var, c0, objectVolatile, v2Var)) {
                        return (wl0) objectVolatile;
                    }
                    if (unsafe2.getObjectVolatile(ue2Var, j) != objectVolatile) {
                        break;
                    }
                    this = ue2Var;
                }
            } else {
                ue2Var = this;
                if (objectVolatile != v2Var && !(objectVolatile instanceof Throwable)) {
                    ev2.i(objectVolatile, "Inconsistent state ");
                    return null;
                }
            }
            this = ue2Var;
        }
    }

    public final wl0 o() {
        b0.getClass();
        Object objectVolatile = fb0.a.getObjectVolatile(this, c0);
        if (objectVolatile instanceof wl0) {
            return (wl0) objectVolatile;
        }
        return null;
    }

    public final boolean q() {
        b0.getClass();
        return fb0.a.getObjectVolatile(this, c0) != null;
    }

    public final boolean r(Throwable th) {
        ue2 ue2Var;
        Throwable th2;
        Unsafe unsafe;
        while (true) {
            b0.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = c0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            v2 v2Var = s69.b;
            if (oz3.d(objectVolatile, v2Var)) {
                while (true) {
                    Unsafe unsafe3 = fb0.a;
                    ue2 ue2Var2 = this;
                    th2 = th;
                    ue2Var = ue2Var2;
                    if (unsafe3.compareAndSwapObject(ue2Var2, c0, v2Var, th2)) {
                        return true;
                    }
                    if (unsafe3.getObjectVolatile(ue2Var, j) != v2Var) {
                        break;
                    }
                    this = ue2Var;
                    th = th2;
                }
            } else {
                ue2Var = this;
                th2 = th;
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(ue2Var, c0, objectVolatile, (Object) null)) {
                        return false;
                    }
                } while (unsafe.getObjectVolatile(ue2Var, j) == objectVolatile);
            }
            this = ue2Var;
            th = th2;
        }
    }

    public final Throwable s(wl0 wl0Var) {
        Unsafe unsafe;
        ue2 ue2Var;
        wl0 wl0Var2;
        while (true) {
            b0.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = c0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            v2 v2Var = s69.b;
            if (objectVolatile != v2Var) {
                ue2 ue2Var2 = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ev2.i(objectVolatile, "Inconsistent state ");
                    return null;
                }
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(ue2Var2, c0, objectVolatile, (Object) null)) {
                        return (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ue2Var2, j) == objectVolatile);
                ev2.o("Failed requirement.");
                return null;
            }
            while (true) {
                Unsafe unsafe3 = fb0.a;
                ue2Var = this;
                wl0Var2 = wl0Var;
                if (unsafe3.compareAndSwapObject(ue2Var, c0, v2Var, wl0Var2)) {
                    return null;
                }
                if (unsafe3.getObjectVolatile(ue2Var, j) != v2Var) {
                    break;
                }
                this = ue2Var;
                wl0Var = wl0Var2;
            }
            this = ue2Var;
            wl0Var = wl0Var2;
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.X + ", " + o82.e(this.Y) + ']';
    }

    @Override // defpackage.we2
    public final rp1 d() {
        return this;
    }
}
