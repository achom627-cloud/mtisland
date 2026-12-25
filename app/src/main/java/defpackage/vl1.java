package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vl1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(vl1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V;
    public static final /* synthetic */ long W;
    public static final /* synthetic */ long X;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = fb0.a;
        W = unsafe.objectFieldOffset(vl1.class.getDeclaredField("_next$volatile"));
        V = AtomicReferenceFieldUpdater.newUpdater(vl1.class, Object.class, "_prev$volatile");
        X = unsafe.objectFieldOffset(vl1.class.getDeclaredField("_prev$volatile"));
    }

    public vl1(og6 og6Var) {
        this._prev$volatile = og6Var;
    }

    public final void b() {
        V.getClass();
        fb0.a.putObjectVolatile(this, X, (Object) null);
    }

    public final vl1 c() {
        vl1 vl1VarF = f();
        while (vl1VarF != null && vl1VarF.g()) {
            V.getClass();
            vl1VarF = (vl1) fb0.a.getObjectVolatile(vl1VarF, X);
        }
        return vl1VarF;
    }

    public final vl1 d() {
        Object objE = e();
        if (objE == a69.a) {
            return null;
        }
        return (vl1) objE;
    }

    public final Object e() {
        U.getClass();
        return fb0.a.getObjectVolatile(this, W);
    }

    public final vl1 f() {
        V.getClass();
        return (vl1) fb0.a.getObjectVolatile(this, X);
    }

    public abstract boolean g();

    public final boolean h() {
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = W;
            vl1 vl1Var = this;
            if (unsafe.compareAndSwapObject(vl1Var, j, (Object) null, a69.a)) {
                return true;
            }
            if (unsafe.getObjectVolatile(vl1Var, j) != null) {
                return false;
            }
            this = vl1Var;
        }
    }

    public final void i() {
        vl1 vl1Var;
        Unsafe unsafe;
        if (d() == null) {
            return;
        }
        while (true) {
            vl1 vl1VarC = c();
            vl1 vl1VarD = d();
            vl1VarD.getClass();
            do {
                vl1Var = vl1VarD;
                if (!vl1Var.g()) {
                    break;
                } else {
                    vl1VarD = vl1Var.d();
                }
            } while (vl1VarD != null);
            while (true) {
                V.getClass();
                Unsafe unsafe2 = fb0.a;
                long j = X;
                Object objectVolatile = unsafe2.getObjectVolatile(vl1Var, j);
                vl1 vl1Var2 = ((vl1) objectVolatile) == null ? null : vl1VarC;
                while (true) {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(vl1Var, X, objectVolatile, vl1Var2)) {
                        break;
                    } else if (unsafe.getObjectVolatile(vl1Var, j) != objectVolatile) {
                    }
                }
            }
            if (vl1VarC != null) {
                U.getClass();
                unsafe.putObjectVolatile(vl1VarC, W, vl1Var);
            }
            if (!vl1Var.g() || vl1Var.d() == null) {
                if (vl1VarC == null || !vl1VarC.g()) {
                    return;
                }
            }
        }
    }

    public final boolean j(og6 og6Var) {
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = W;
            vl1 vl1Var = this;
            og6 og6Var2 = og6Var;
            if (unsafe.compareAndSwapObject(vl1Var, j, (Object) null, og6Var2)) {
                return true;
            }
            if (unsafe.getObjectVolatile(vl1Var, j) != null) {
                return false;
            }
            this = vl1Var;
            og6Var = og6Var2;
        }
    }
}
