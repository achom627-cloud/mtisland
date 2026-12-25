package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class wl0 extends we2 implements ul0, ir1, dw7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(wl0.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater a0 = AtomicReferenceFieldUpdater.newUpdater(wl0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b0;
    public static final /* synthetic */ long c0;
    public static final /* synthetic */ long d0;
    public final rp1 X;
    public final xq1 Y;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = fb0.a;
        d0 = unsafe.objectFieldOffset(wl0.class.getDeclaredField("_state$volatile"));
        b0 = AtomicReferenceFieldUpdater.newUpdater(wl0.class, Object.class, "_parentHandle$volatile");
        c0 = unsafe.objectFieldOffset(wl0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public wl0(int i, rp1 rp1Var) {
        super(i);
        this.X = rp1Var;
        this.Y = rp1Var.i();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = o3.U;
    }

    public static void C(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object J(p45 p45Var, Object obj, int i, o93 o93Var) {
        if (obj instanceof hi1) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (o93Var != null || (p45Var instanceof rl0)) {
            return new fi1(obj, p45Var instanceof rl0 ? (rl0) p45Var : null, o93Var, (Throwable) null, 16);
        }
        return obj;
    }

    public final void A(p45 p45Var) {
        wl0 wl0Var;
        Unsafe unsafe;
        wl0 wl0Var2;
        while (true) {
            a0.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = d0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof o3) {
                while (true) {
                    Unsafe unsafe3 = fb0.a;
                    wl0Var = this;
                    if (unsafe3.compareAndSwapObject(wl0Var, d0, objectVolatile, p45Var)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(wl0Var, j) != objectVolatile) {
                        break;
                    } else {
                        this = wl0Var;
                    }
                }
            } else {
                wl0Var = this;
                if ((objectVolatile instanceof rl0) || (objectVolatile instanceof og6)) {
                    C(p45Var, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof hi1) {
                    hi1 hi1Var = (hi1) objectVolatile;
                    if (!hi1.b.compareAndSet(hi1Var, 0, 1)) {
                        C(p45Var, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof yl0) {
                        Throwable th = hi1Var.a;
                        if (p45Var instanceof rl0) {
                            wl0Var.m((rl0) p45Var, th);
                            return;
                        } else {
                            p45Var.getClass();
                            wl0Var.o((og6) p45Var, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof fi1) {
                    fi1 fi1Var = (fi1) objectVolatile;
                    if (fi1Var.b != null) {
                        C(p45Var, objectVolatile);
                        throw null;
                    }
                    if (p45Var instanceof og6) {
                        return;
                    }
                    p45Var.getClass();
                    rl0 rl0Var = (rl0) p45Var;
                    Throwable th2 = fi1Var.e;
                    if (th2 != null) {
                        wl0Var.m(rl0Var, th2);
                        return;
                    }
                    fi1 fi1VarA = fi1.a(fi1Var, rl0Var, null, 29);
                    do {
                        unsafe = fb0.a;
                        wl0Var2 = wl0Var;
                        if (unsafe.compareAndSwapObject(wl0Var, d0, objectVolatile, fi1VarA)) {
                            return;
                        } else {
                            wl0Var = wl0Var2;
                        }
                    } while (unsafe.getObjectVolatile(wl0Var2, j) == objectVolatile);
                } else {
                    wl0 wl0Var3 = wl0Var;
                    if (p45Var instanceof og6) {
                        return;
                    }
                    p45Var.getClass();
                    fi1 fi1Var2 = new fi1(objectVolatile, (rl0) p45Var, (o93) null, (Throwable) null, 28);
                    while (true) {
                        fi1 fi1Var3 = fi1Var2;
                        Unsafe unsafe4 = fb0.a;
                        wl0Var = wl0Var3;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(wl0Var, d0, objectVolatile, fi1Var3);
                        fi1Var2 = fi1Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(wl0Var, j) != objectVolatile) {
                            break;
                        } else {
                            wl0Var3 = wl0Var;
                        }
                    }
                }
            }
            this = wl0Var;
        }
    }

    public final boolean B() {
        return this.W == 2 && ((ue2) this.X).q();
    }

    public String D() {
        return "CancellableContinuation";
    }

    public final void E() {
        Throwable thS;
        rp1 rp1Var = this.X;
        ue2 ue2Var = rp1Var instanceof ue2 ? (ue2) rp1Var : null;
        if (ue2Var == null || (thS = ue2Var.s(this)) == null) {
            return;
        }
        q();
        a(thS);
    }

    public final boolean F() {
        a0.getClass();
        Unsafe unsafe = fb0.a;
        long j = d0;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        if ((objectVolatile instanceof fi1) && ((fi1) objectVolatile).d != null) {
            q();
            return false;
        }
        Z.set(this, 536870911);
        unsafe.putObjectVolatile(this, j, o3.U);
        return true;
    }

    public final void G(Object obj, z83 z83Var) {
        H(obj, this.W, new vl0(0, z83Var));
    }

    public final void H(Object obj, int i, o93 o93Var) {
        wl0 wl0Var;
        while (true) {
            a0.getClass();
            Unsafe unsafe = fb0.a;
            long j = d0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof p45)) {
                wl0 wl0Var2 = this;
                if (objectVolatile instanceof yl0) {
                    yl0 yl0Var = (yl0) objectVolatile;
                    if (yl0.c.compareAndSet(yl0Var, 0, 1)) {
                        if (o93Var != null) {
                            wl0Var2.n(o93Var, yl0Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ev2.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objJ = J((p45) objectVolatile, obj, i, o93Var);
            while (true) {
                Unsafe unsafe2 = fb0.a;
                wl0Var = this;
                if (unsafe2.compareAndSwapObject(wl0Var, d0, objectVolatile, objJ)) {
                    if (!wl0Var.B()) {
                        wl0Var.q();
                    }
                    wl0Var.r(i);
                    return;
                } else if (unsafe2.getObjectVolatile(wl0Var, j) != objectVolatile) {
                    break;
                } else {
                    this = wl0Var;
                }
            }
            this = wl0Var;
        }
    }

    public final void I(zq1 zq1Var, Object obj) {
        rp1 rp1Var = this.X;
        ue2 ue2Var = rp1Var instanceof ue2 ? (ue2) rp1Var : null;
        H(obj, (ue2Var != null ? ue2Var.X : null) == zq1Var ? 4 : this.W, null);
    }

    public final v2 K(Object obj, o93 o93Var) {
        wl0 wl0Var;
        while (true) {
            a0.getClass();
            Unsafe unsafe = fb0.a;
            long j = d0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof p45)) {
                return null;
            }
            Object objJ = J((p45) objectVolatile, obj, this.W, o93Var);
            while (true) {
                Unsafe unsafe2 = fb0.a;
                wl0Var = this;
                if (unsafe2.compareAndSwapObject(wl0Var, d0, objectVolatile, objJ)) {
                    boolean zB = wl0Var.B();
                    v2 v2Var = xl4.a;
                    if (!zB) {
                        wl0Var.q();
                    }
                    return v2Var;
                }
                if (unsafe2.getObjectVolatile(wl0Var, j) != objectVolatile) {
                    break;
                }
                this = wl0Var;
            }
            this = wl0Var;
        }
    }

    @Override // defpackage.ul0
    public final boolean a(Throwable th) {
        Throwable cancellationException;
        wl0 wl0Var;
        while (true) {
            a0.getClass();
            Unsafe unsafe = fb0.a;
            long j = d0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof p45)) {
                return false;
            }
            boolean z = (objectVolatile instanceof rl0) || (objectVolatile instanceof og6);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            yl0 yl0Var = new yl0(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = fb0.a;
                wl0Var = this;
                if (unsafe2.compareAndSwapObject(wl0Var, d0, objectVolatile, yl0Var)) {
                    p45 p45Var = (p45) objectVolatile;
                    if (p45Var instanceof rl0) {
                        wl0Var.m((rl0) objectVolatile, th);
                    } else if (p45Var instanceof og6) {
                        wl0Var.o((og6) objectVolatile, th);
                    }
                    if (!wl0Var.B()) {
                        wl0Var.q();
                    }
                    wl0Var.r(wl0Var.W);
                    return true;
                }
                if (unsafe2.getObjectVolatile(wl0Var, j) != objectVolatile) {
                    break;
                }
                this = wl0Var;
            }
            this = wl0Var;
        }
    }

    @Override // defpackage.dw7
    public final void b(og6 og6Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = Z;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                ev2.r("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        A(og6Var);
    }

    @Override // defpackage.we2
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        wl0 wl0Var;
        while (true) {
            a0.getClass();
            Unsafe unsafe = fb0.a;
            long j = d0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof p45) {
                ev2.r("Not completed");
                return;
            }
            if (objectVolatile instanceof hi1) {
                return;
            }
            if (objectVolatile instanceof fi1) {
                fi1 fi1Var = (fi1) objectVolatile;
                if (fi1Var.e != null) {
                    ev2.r("Must be called at most once");
                    return;
                }
                fi1 fi1VarA = fi1.a(fi1Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = fb0.a;
                    wl0 wl0Var2 = this;
                    if (unsafe2.compareAndSwapObject(wl0Var2, d0, objectVolatile, fi1VarA)) {
                        rl0 rl0Var = fi1Var.b;
                        if (rl0Var != null) {
                            wl0Var2.m(rl0Var, cancellationException);
                        }
                        o93 o93Var = fi1Var.c;
                        if (o93Var != null) {
                            wl0Var2.n(o93Var, cancellationException, fi1Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(wl0Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        wl0Var = wl0Var2;
                        break;
                    }
                    this = wl0Var2;
                }
            } else {
                wl0 wl0Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                fi1 fi1Var2 = new fi1(objectVolatile, (rl0) null, (o93) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    fi1 fi1Var3 = fi1Var2;
                    Unsafe unsafe3 = fb0.a;
                    wl0Var = wl0Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(wl0Var, d0, objectVolatile, fi1Var3);
                    fi1Var2 = fi1Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(wl0Var, j) != objectVolatile) {
                        break;
                    } else {
                        wl0Var3 = wl0Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = wl0Var;
        }
    }

    @Override // defpackage.we2
    public final rp1 d() {
        return this.X;
    }

    @Override // defpackage.we2
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    @Override // defpackage.ir1
    public final ir1 f() {
        rp1 rp1Var = this.X;
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    @Override // defpackage.we2
    public final Object g(Object obj) {
        return obj instanceof fi1 ? ((fi1) obj).a : obj;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.Y;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        Throwable thA = j66.a(obj);
        if (thA != null) {
            obj = new hi1(thA, false);
        }
        H(obj, this.W, null);
    }

    @Override // defpackage.we2
    public final Object k() {
        return w();
    }

    @Override // defpackage.ul0
    public final void l(Object obj, o93 o93Var) {
        H(obj, this.W, o93Var);
    }

    public final void m(rl0 rl0Var, Throwable th) {
        try {
            rl0Var.a(th);
        } catch (Throwable th2) {
            j69.b(this.Y, new ii1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n(o93 o93Var, Throwable th, Object obj) {
        xq1 xq1Var = this.Y;
        try {
            o93Var.h(th, obj, xq1Var);
        } catch (Throwable th2) {
            j69.b(xq1Var, new ii1("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o(og6 og6Var, Throwable th) {
        xq1 xq1Var = this.Y;
        int i = Z.get(this) & 536870911;
        if (i == 536870911) {
            ev2.r("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            og6Var.m(i, xq1Var);
        } catch (Throwable th2) {
            j69.b(xq1Var, new ii1("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.ul0
    public final v2 p(Object obj, o93 o93Var) {
        return K(obj, o93Var);
    }

    public final void q() {
        mf2 mf2VarU = u();
        if (mf2VarU == null) {
            return;
        }
        mf2VarU.a();
        b0.getClass();
        fb0.a.putObjectVolatile(this, c0, g45.U);
    }

    public final void r(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = Z;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    ev2.r("Already resumed");
                    return;
                }
                boolean z = i == 4;
                rp1 rp1Var = this.X;
                if (!z && (rp1Var instanceof ue2)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.W;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        ue2 ue2Var = (ue2) rp1Var;
                        zq1 zq1Var = ue2Var.X;
                        xq1 xq1VarI = ue2Var.Y.i();
                        if (s69.e(zq1Var, xq1VarI)) {
                            s69.d(zq1Var, xq1VarI, this);
                            return;
                        }
                        gv2 gv2VarA = ae7.a();
                        if (gv2VarA.W >= 4294967296L) {
                            gv2VarA.w0(this);
                            return;
                        }
                        gv2VarA.x0(true);
                        try {
                            dc9.a(this, rp1Var, true);
                            do {
                            } while (gv2VarA.z0());
                        } catch (Throwable th) {
                            try {
                                h(th);
                            } finally {
                                gv2VarA.v0(true);
                            }
                        }
                        return;
                    }
                }
                dc9.a(this, rp1Var, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable s(f14 f14Var) {
        return f14Var.U();
    }

    @Override // defpackage.ul0
    public final void t(Object obj) {
        r(this.W);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(D());
        sb.append('(');
        sb.append(o82.e(this.X));
        sb.append("){");
        Object objW = w();
        if (objW instanceof p45) {
            str = "Active";
        } else {
            str = objW instanceof yl0 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(o82.c(this));
        return sb.toString();
    }

    public final mf2 u() {
        b0.getClass();
        return (mf2) fb0.a.getObjectVolatile(this, c0);
    }

    public final Object v() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        t04 t04Var;
        boolean zB = B();
        do {
            atomicIntegerFieldUpdater = Z;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    ev2.r("Already suspended");
                    return null;
                }
                if (zB) {
                    E();
                }
                Object objW = w();
                if (objW instanceof hi1) {
                    throw ((hi1) objW).a;
                }
                int i3 = this.W;
                if ((i3 != 1 && i3 != 2) || (t04Var = (t04) this.Y.Q(m7a.d0)) == null || t04Var.h()) {
                    return g(objW);
                }
                CancellationException cancellationExceptionU = t04Var.U();
                c(cancellationExceptionU);
                throw cancellationExceptionU;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (u() == null) {
            y();
        }
        if (zB) {
            E();
        }
        return hr1.U;
    }

    public final Object w() {
        a0.getClass();
        return fb0.a.getObjectVolatile(this, d0);
    }

    public final void x() {
        mf2 mf2VarY = y();
        if (mf2VarY == null || (w() instanceof p45)) {
            return;
        }
        mf2VarY.a();
        b0.getClass();
        fb0.a.putObjectVolatile(this, c0, g45.U);
    }

    public final mf2 y() {
        t04 t04Var = (t04) this.Y.Q(m7a.d0);
        if (t04Var == null) {
            return null;
        }
        mf2 mf2VarF = u6a.f(t04Var, true, new pa1(this));
        while (true) {
            b0.getClass();
            Unsafe unsafe = fb0.a;
            long j = c0;
            wl0 wl0Var = this;
            if (unsafe.compareAndSwapObject(wl0Var, j, (Object) null, mf2VarF) || unsafe.getObjectVolatile(wl0Var, j) != null) {
                break;
            }
            this = wl0Var;
        }
        return mf2VarF;
    }

    public final void z(z83 z83Var) {
        A(new ql0(1, z83Var));
    }
}
