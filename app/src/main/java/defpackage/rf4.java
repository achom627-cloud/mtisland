package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class rf4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(rf4.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V;
    public static final /* synthetic */ AtomicReferenceFieldUpdater W;
    public static final /* synthetic */ long X;
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ long Z;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = fb0.a;
        X = unsafe.objectFieldOffset(rf4.class.getDeclaredField("_next$volatile"));
        V = AtomicReferenceFieldUpdater.newUpdater(rf4.class, Object.class, "_prev$volatile");
        Y = unsafe.objectFieldOffset(rf4.class.getDeclaredField("_prev$volatile"));
        W = AtomicReferenceFieldUpdater.newUpdater(rf4.class, Object.class, "_removedRef$volatile");
        Z = unsafe.objectFieldOffset(rf4.class.getDeclaredField("_removedRef$volatile"));
    }

    public static rf4 g(rf4 rf4Var) {
        while (rf4Var.n()) {
            V.getClass();
            rf4Var = (rf4) fb0.a.getObjectVolatile(rf4Var, Y);
        }
        return rf4Var;
    }

    public final boolean c(rf4 rf4Var, int i) {
        rf4 rf4VarM;
        do {
            rf4VarM = m();
            if (rf4VarM instanceof qd4) {
                return (((qd4) rf4VarM).a0 & i) == 0 && rf4VarM.c(rf4Var, i);
            }
        } while (!rf4VarM.d(rf4Var, this));
        return true;
    }

    public final boolean d(rf4 rf4Var, rf4 rf4Var2) {
        V.getClass();
        Unsafe unsafe = fb0.a;
        unsafe.putObjectVolatile(rf4Var, Y, this);
        U.getClass();
        long j = X;
        unsafe.putObjectVolatile(rf4Var, j, rf4Var2);
        while (true) {
            Unsafe unsafe2 = fb0.a;
            rf4 rf4Var3 = this;
            rf4 rf4Var4 = rf4Var;
            rf4 rf4Var5 = rf4Var2;
            if (unsafe2.compareAndSwapObject(rf4Var3, X, rf4Var5, rf4Var4)) {
                rf4Var4.j(rf4Var5);
                return true;
            }
            if (unsafe2.getObjectVolatile(rf4Var3, j) != rf4Var5) {
                return false;
            }
            this = rf4Var3;
            rf4Var2 = rf4Var5;
            rf4Var = rf4Var4;
        }
    }

    public final void e(b45 b45Var) {
        rf4 rf4Var;
        b45 b45Var2;
        V.getClass();
        Unsafe unsafe = fb0.a;
        unsafe.putObjectVolatile(b45Var, Y, this);
        U.getClass();
        long j = X;
        unsafe.putObjectVolatile(b45Var, j, this);
        while (this.k() == this) {
            while (true) {
                Unsafe unsafe2 = fb0.a;
                rf4Var = this;
                b45Var2 = b45Var;
                if (unsafe2.compareAndSwapObject(rf4Var, X, this, b45Var2)) {
                    b45Var2.j(rf4Var);
                    return;
                } else {
                    if (unsafe2.getObjectVolatile(rf4Var, j) != rf4Var) {
                        break;
                    }
                    this = rf4Var;
                    b45Var = b45Var2;
                }
            }
            this = rf4Var;
            b45Var = b45Var2;
        }
    }

    public final rf4 f() {
        while (true) {
            V.getClass();
            Unsafe unsafe = fb0.a;
            long j = Y;
            rf4 rf4Var = (rf4) unsafe.getObjectVolatile(this, j);
            rf4 rf4Var2 = null;
            rf4 rf4Var3 = rf4Var;
            while (true) {
                U.getClass();
                if (rf4Var3 == null) {
                    e83.s();
                    return null;
                }
                Unsafe unsafe2 = fb0.a;
                long j2 = X;
                Object objectVolatile = unsafe2.getObjectVolatile(rf4Var3, j2);
                if (objectVolatile == this) {
                    if (rf4Var != rf4Var3) {
                        while (true) {
                            Unsafe unsafe3 = fb0.a;
                            rf4 rf4Var4 = this;
                            boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(rf4Var4, Y, rf4Var, rf4Var3);
                            rf4 rf4Var5 = rf4Var;
                            this = rf4Var4;
                            if (!zCompareAndSwapObject) {
                                if (unsafe3.getObjectVolatile(this, j) != rf4Var5) {
                                    break;
                                }
                                this = this;
                                rf4Var = rf4Var5;
                            }
                        }
                    }
                    return rf4Var3;
                }
                rf4Var = rf4Var;
                this = this;
                if (this.n()) {
                    return null;
                }
                if (!(objectVolatile instanceof j36)) {
                    objectVolatile.getClass();
                    rf4Var2 = rf4Var3;
                    rf4Var3 = (rf4) objectVolatile;
                } else if (rf4Var2 != null) {
                    rf4 rf4Var6 = ((j36) objectVolatile).a;
                    while (true) {
                        rf4 rf4Var7 = rf4Var3;
                        Unsafe unsafe4 = fb0.a;
                        boolean zCompareAndSwapObject2 = unsafe4.compareAndSwapObject(rf4Var2, X, rf4Var7, rf4Var6);
                        rf4Var3 = rf4Var7;
                        if (zCompareAndSwapObject2) {
                            rf4Var3 = rf4Var2;
                            rf4Var2 = null;
                            break;
                        }
                        if (unsafe4.getObjectVolatile(rf4Var2, j2) != rf4Var3) {
                            break;
                        }
                    }
                } else {
                    if (rf4Var3 == null) {
                        e83.s();
                        return null;
                    }
                    rf4Var3 = (rf4) unsafe2.getObjectVolatile(rf4Var3, j);
                }
            }
            this = this;
        }
    }

    public final void j(rf4 rf4Var) {
        rf4 rf4Var2;
        while (true) {
            V.getClass();
            if (rf4Var == null) {
                e83.s();
                return;
            }
            Unsafe unsafe = fb0.a;
            long j = Y;
            rf4 rf4Var3 = (rf4) unsafe.getObjectVolatile(rf4Var, j);
            if (this.k() != rf4Var) {
                return;
            }
            while (true) {
                if (rf4Var == null) {
                    e83.s();
                    return;
                }
                Unsafe unsafe2 = fb0.a;
                rf4Var2 = this;
                rf4 rf4Var4 = rf4Var;
                if (unsafe2.compareAndSwapObject(rf4Var4, Y, rf4Var3, rf4Var2)) {
                    if (rf4Var2.n()) {
                        rf4Var4.f();
                        return;
                    }
                    return;
                } else {
                    if (rf4Var4 == null) {
                        e83.s();
                        return;
                    }
                    rf4Var = rf4Var4;
                    if (unsafe2.getObjectVolatile(rf4Var4, j) != rf4Var3) {
                        break;
                    } else {
                        this = rf4Var2;
                    }
                }
            }
            this = rf4Var2;
        }
    }

    public final Object k() {
        U.getClass();
        return fb0.a.getObjectVolatile(this, X);
    }

    public final rf4 l() {
        Object objK = k();
        j36 j36Var = objK instanceof j36 ? (j36) objK : null;
        if (j36Var != null) {
            return j36Var.a;
        }
        objK.getClass();
        return (rf4) objK;
    }

    public final rf4 m() {
        rf4 rf4VarF = f();
        if (rf4VarF != null) {
            return rf4VarF;
        }
        V.getClass();
        return g((rf4) fb0.a.getObjectVolatile(this, Y));
    }

    public boolean n() {
        return k() instanceof j36;
    }

    public final rf4 o() {
        rf4 rf4Var;
        while (true) {
            Object objK = this.k();
            if (objK instanceof j36) {
                return ((j36) objK).a;
            }
            if (objK == this) {
                return (rf4) objK;
            }
            objK.getClass();
            rf4 rf4Var2 = (rf4) objK;
            j36 j36VarP = rf4Var2.p();
            while (true) {
                U.getClass();
                Unsafe unsafe = fb0.a;
                long j = X;
                rf4Var = this;
                if (unsafe.compareAndSwapObject(rf4Var, j, objK, j36VarP)) {
                    rf4Var2.f();
                    return null;
                }
                if (unsafe.getObjectVolatile(rf4Var, j) != objK) {
                    break;
                }
                this = rf4Var;
            }
            this = rf4Var;
        }
    }

    public final j36 p() {
        W.getClass();
        Unsafe unsafe = fb0.a;
        long j = Z;
        j36 j36Var = (j36) unsafe.getObjectVolatile(this, j);
        if (j36Var != null) {
            return j36Var;
        }
        j36 j36Var2 = new j36(this);
        unsafe.putObjectVolatile(this, j, j36Var2);
        return j36Var2;
    }

    public String toString() {
        return new r84(1, 3, o82.class, this, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;") + '@' + o82.c(this);
    }
}
