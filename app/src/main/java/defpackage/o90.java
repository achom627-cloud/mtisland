package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class o90 implements q81 {
    public static final /* synthetic */ AtomicLongFieldUpdater X = AtomicLongFieldUpdater.newUpdater(o90.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater Y = AtomicLongFieldUpdater.newUpdater(o90.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater Z = AtomicLongFieldUpdater.newUpdater(o90.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater a0 = AtomicLongFieldUpdater.newUpdater(o90.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b0 = AtomicReferenceFieldUpdater.newUpdater(o90.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater d0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e0;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f0;
    public static final /* synthetic */ long g0;
    public static final /* synthetic */ long h0;
    public static final /* synthetic */ long i0;
    public static final /* synthetic */ long j0;
    public static final /* synthetic */ long k0;
    public final int U;
    public final z83 V;
    public final g8 W;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = fb0.a;
        k0 = unsafe.objectFieldOffset(o90.class.getDeclaredField("sendSegment$volatile"));
        c0 = AtomicReferenceFieldUpdater.newUpdater(o90.class, Object.class, "receiveSegment$volatile");
        j0 = unsafe.objectFieldOffset(o90.class.getDeclaredField("receiveSegment$volatile"));
        d0 = AtomicReferenceFieldUpdater.newUpdater(o90.class, Object.class, "bufferEndSegment$volatile");
        h0 = unsafe.objectFieldOffset(o90.class.getDeclaredField("bufferEndSegment$volatile"));
        e0 = AtomicReferenceFieldUpdater.newUpdater(o90.class, Object.class, "_closeCause$volatile");
        g0 = unsafe.objectFieldOffset(o90.class.getDeclaredField("_closeCause$volatile"));
        f0 = AtomicReferenceFieldUpdater.newUpdater(o90.class, Object.class, "closeHandler$volatile");
        i0 = unsafe.objectFieldOffset(o90.class.getDeclaredField("closeHandler$volatile"));
    }

    public o90(int i, z83 z83Var) {
        long j;
        this.U = i;
        this.V = z83Var;
        if (i < 0) {
            ev2.g(j33.m(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        d91 d91Var = q90.a;
        if (i != 0) {
            j = i != Integer.MAX_VALUE ? i : Long.MAX_VALUE;
        } else {
            j = 0;
        }
        this.bufferEnd$volatile = j;
        this.completedExpandBuffersAndPauseFlag$volatile = Z.get(this);
        d91 d91Var2 = new d91(0L, null, this, 3);
        this.sendSegment$volatile = d91Var2;
        this.receiveSegment$volatile = d91Var2;
        if (I()) {
            d91Var2 = q90.a;
            d91Var2.getClass();
        }
        this.bufferEndSegment$volatile = d91Var2;
        this.W = z83Var != null ? new g8(2, this) : null;
        this._closeCause$volatile = q90.s;
    }

    public static void B(o90 o90Var) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = a0;
        if ((atomicLongFieldUpdater.addAndGet(o90Var, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(o90Var) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static Object L(o90 o90Var, sp1 sp1Var) throws Throwable {
        d91 d91Var;
        Throwable th;
        d91 d91Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c0;
        atomicReferenceFieldUpdater.getClass();
        h90 h90VarE = null;
        if (o90Var == null) {
            e83.s();
            return null;
        }
        d91 d91Var3 = (d91) fb0.a.getObjectVolatile(o90Var, j0);
        while (!o90Var.F()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(o90Var);
            long j = q90.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (d91Var3.Y != j2) {
                d91 d91VarT = o90Var.t(j2, d91Var3);
                if (d91VarT == null) {
                    continue;
                } else {
                    d91Var = d91VarT;
                }
            } else {
                d91Var = d91Var3;
            }
            o90 o90Var2 = o90Var;
            Object objT = o90Var2.T(d91Var, i, andIncrement, null);
            v2 v2Var = q90.m;
            if (objT == v2Var) {
                ev2.r("unexpected");
                return null;
            }
            v2 v2Var2 = q90.o;
            if (objT == v2Var2) {
                if (andIncrement < o90Var2.z()) {
                    d91Var.b();
                }
                o90Var = o90Var2;
                d91Var3 = d91Var;
            } else {
                if (objT != q90.n) {
                    d91Var.b();
                    return objT;
                }
                z83 z83Var = o90Var2.V;
                wl0 wl0VarD = jaa.d(o6a.c(sp1Var));
                try {
                    Object objT2 = o90Var2.T(d91Var, i, andIncrement, wl0VarD);
                    if (objT2 == v2Var) {
                        wl0VarD.b(d91Var, i);
                    } else if (objT2 == v2Var2) {
                        if (andIncrement < o90Var2.z()) {
                            d91Var.b();
                        }
                        d91 d91Var4 = (d91) atomicReferenceFieldUpdater.get(o90Var2);
                        while (true) {
                            if (o90Var2.F()) {
                                wl0VarD.j(new g66(o90Var2.x()));
                            } else {
                                wl0 wl0Var = wl0VarD;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(o90Var2);
                                    long j3 = q90.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (d91Var4.Y != j4) {
                                        try {
                                            d91 d91VarT2 = o90Var2.t(j4, d91Var4);
                                            if (d91VarT2 == null) {
                                                wl0VarD = wl0Var;
                                            } else {
                                                d91Var2 = d91VarT2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            wl0VarD = wl0Var;
                                            wl0VarD.E();
                                            throw th;
                                        }
                                    } else {
                                        d91Var2 = d91Var4;
                                    }
                                    o90 o90Var3 = o90Var2;
                                    objT2 = o90Var3.T(d91Var2, i2, andIncrement2, wl0Var);
                                    o90Var2 = o90Var3;
                                    d91 d91Var5 = d91Var2;
                                    wl0VarD = wl0Var;
                                    if (objT2 == q90.m) {
                                        wl0VarD.b(d91Var5, i2);
                                    } else {
                                        if (objT2 != q90.o) {
                                            if (objT2 == q90.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            d91Var5.b();
                                            if (z83Var == null) {
                                                break;
                                            }
                                            h90VarE = o90Var2.e();
                                            break;
                                        }
                                        if (andIncrement2 < o90Var2.z()) {
                                            d91Var5.b();
                                        }
                                        d91Var4 = d91Var5;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    wl0VarD = wl0Var;
                                    th = th;
                                    wl0VarD.E();
                                    throw th;
                                }
                            }
                        }
                        wl0VarD.l(objT2, h90VarE);
                    } else {
                        d91Var.b();
                        if (z83Var != null) {
                            h90VarE = o90Var2.e();
                            break;
                        }
                        wl0VarD.l(objT2, h90VarE);
                    }
                    return wl0VarD.v();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thX = o90Var.x();
        int i3 = zy6.a;
        throw thX;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object M(o90 o90Var, sp1 sp1Var) {
        m90 m90Var;
        d91 d91Var;
        if (sp1Var instanceof m90) {
            m90Var = (m90) sp1Var;
            int i = m90Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                m90Var.Z = i - Integer.MIN_VALUE;
            } else {
                m90Var = new m90(o90Var, sp1Var);
            }
        } else {
            m90Var = new m90(o90Var, sp1Var);
        }
        m90 m90Var2 = m90Var;
        Object obj = m90Var2.X;
        int i2 = m90Var2.Z;
        if (i2 != 0) {
            if (i2 == 1) {
                fy9.e(obj);
                return ((c91) obj).a;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        c0.getClass();
        d91 d91Var2 = (d91) fb0.a.getObjectVolatile(o90Var, j0);
        while (!o90Var.F()) {
            long andIncrement = Y.getAndIncrement(o90Var);
            long j = q90.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (d91Var2.Y != j2) {
                d91 d91VarT = o90Var.t(j2, d91Var2);
                if (d91VarT == null) {
                    continue;
                } else {
                    d91Var = d91VarT;
                }
            } else {
                d91Var = d91Var2;
            }
            o90 o90Var2 = o90Var;
            Object objT = o90Var2.T(d91Var, i3, andIncrement, null);
            if (objT == q90.m) {
                ev2.r("unexpected");
                return null;
            }
            if (objT != q90.o) {
                if (objT != q90.n) {
                    d91Var.b();
                    return objT;
                }
                m90Var2.Z = 1;
                Object objN = o90Var2.N(d91Var, i3, andIncrement, m90Var2);
                hr1 hr1Var = hr1.U;
                return objN == hr1Var ? hr1Var : objN;
            }
            if (andIncrement < o90Var2.z()) {
                d91Var.b();
            }
            o90Var = o90Var2;
            d91Var2 = d91Var;
        }
        return new a91(o90Var.v());
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0155  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158 A[RETURN] */
    public static Object Q(o90 o90Var, Object obj, rp1 rp1Var) {
        mm7 mm7Var;
        Object objV;
        hr1 hr1Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b0;
        atomicReferenceFieldUpdater.getClass();
        d91 d91Var = (d91) fb0.a.getObjectVolatile(o90Var, k0);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = X;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(o90Var);
            long j = andIncrement & 1152921504606846975L;
            boolean zE = o90Var.E(andIncrement, false);
            int i = q90.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = d91Var.Y;
            hr1 hr1Var2 = hr1.U;
            mm7Var = mm7.a;
            if (j4 != j3) {
                d91 d91VarU = o90Var.u(j3, d91Var);
                if (d91VarU != null) {
                    d91Var = d91VarU;
                } else if (zE) {
                    Object objK = o90Var.K(rp1Var, obj);
                    if (objK == hr1Var2) {
                        return objK;
                    }
                }
            }
            int iD = d(o90Var, d91Var, i2, obj, j, null, zE);
            if (iD == 0) {
                d91Var.b();
                return mm7Var;
            }
            if (iD != 1) {
                if (iD == 2) {
                    if (!zE) {
                        break;
                    }
                    d91Var.n();
                    Object objK2 = o90Var.K(rp1Var, obj);
                    if (objK2 == hr1Var2) {
                        return objK2;
                    }
                } else {
                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = Y;
                    if (iD == 3) {
                        wl0 wl0VarD = jaa.d(o6a.c(rp1Var));
                        try {
                            int iD2 = d(o90Var, d91Var, i2, obj, j, wl0VarD, false);
                            if (iD2 != 0) {
                                if (iD2 == 1) {
                                    hr1Var2 = hr1Var2;
                                    wl0VarD.j(mm7Var);
                                } else if (iD2 != 2) {
                                    if (iD2 == 4) {
                                        hr1Var2 = hr1Var2;
                                        if (j < atomicLongFieldUpdater2.get(o90Var)) {
                                            d91Var.b();
                                        }
                                    } else {
                                        if (iD2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        d91Var.b();
                                        d91 d91Var2 = (d91) atomicReferenceFieldUpdater.get(o90Var);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(o90Var);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zE2 = o90Var.E(andIncrement2, false);
                                            int i3 = q90.b;
                                            long j6 = i3;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            hr1Var2 = hr1Var2;
                                            if (d91Var2.Y != j7) {
                                                d91 d91VarU2 = o90Var.u(j7, d91Var2);
                                                if (d91VarU2 != null) {
                                                    d91Var2 = d91VarU2;
                                                } else if (zE2) {
                                                }
                                            }
                                            int iD3 = d(o90Var, d91Var2, i4, obj, j5, wl0VarD, zE2);
                                            if (iD3 == 0) {
                                                d91Var2.b();
                                            } else if (iD3 != 1) {
                                                if (iD3 == 2) {
                                                    if (!zE2) {
                                                        wl0VarD.b(d91Var2, i4 + i3);
                                                        break;
                                                    }
                                                    d91Var2.n();
                                                } else {
                                                    if (iD3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iD3 != 4) {
                                                        if (iD3 == 5) {
                                                            d91Var2.b();
                                                        }
                                                    } else if (j5 < atomicLongFieldUpdater2.get(o90Var)) {
                                                        d91Var2.b();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    a(o90Var, obj, wl0VarD);
                                    break;
                                } else {
                                    hr1Var2 = hr1Var2;
                                    wl0VarD.b(d91Var, i2 + i);
                                }
                                objV = wl0VarD.v();
                                hr1Var = hr1Var2;
                                if (objV != hr1Var) {
                                    objV = mm7Var;
                                }
                                if (objV == hr1Var) {
                                    return objV;
                                }
                            } else {
                                hr1Var2 = hr1Var2;
                                d91Var.b();
                            }
                            wl0VarD.j(mm7Var);
                            objV = wl0VarD.v();
                            hr1Var = hr1Var2;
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
                    } else if (iD == 4) {
                        if (j < atomicLongFieldUpdater2.get(o90Var)) {
                            d91Var.b();
                        }
                        Object objK3 = o90Var.K(rp1Var, obj);
                        if (objK3 == hr1Var2) {
                            return objK3;
                        }
                    } else if (iD == 5) {
                        d91Var.b();
                    }
                }
            } else {
                break;
            }
        }
        return mm7Var;
    }

    public static final void a(o90 o90Var, Object obj, wl0 wl0Var) {
        z83 z83Var = o90Var.V;
        if (z83Var != null) {
            l79.b(z83Var, obj, wl0Var.Y);
        }
        wl0Var.j(new g66(o90Var.y()));
    }

    public static final int d(o90 o90Var, d91 d91Var, int i, Object obj, long j, Object obj2, boolean z) {
        d91Var.s(i, obj);
        if (z) {
            return o90Var.U(d91Var, i, obj, j, obj2, z);
        }
        Object objQ = d91Var.q(i);
        if (objQ == null) {
            if (o90Var.g(j)) {
                if (d91Var.p(i, null, q90.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (d91Var.p(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objQ instanceof dw7) {
            d91Var.s(i, null);
            if (o90Var.R(objQ, obj)) {
                d91Var.t(i, q90.i);
                return 0;
            }
            v2 v2Var = q90.k;
            if (d91Var.b0.getAndSet((i * 2) + 1, v2Var) == v2Var) {
                return 5;
            }
            d91Var.r(i, true);
            return 5;
        }
        return o90Var.U(d91Var, i, obj, j, obj2, z);
    }

    public final boolean A() {
        while (true) {
            c0.getClass();
            Unsafe unsafe = fb0.a;
            long j = j0;
            d91 d91VarT = (d91) unsafe.getObjectVolatile(this, j);
            AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
            long j2 = atomicLongFieldUpdater.get(this);
            if (z() <= j2) {
                return false;
            }
            long j3 = q90.b;
            long j4 = j2 / j3;
            if (d91VarT.Y == j4 || (d91VarT = t(j4, d91VarT)) != null) {
                d91VarT.b();
                int i = (int) (j2 % j3);
                while (true) {
                    Object objQ = d91VarT.q(i);
                    if (objQ != null && objQ != q90.e) {
                        if (objQ != q90.d) {
                            if (objQ != q90.j && objQ != q90.l && objQ != q90.i && objQ != q90.h) {
                                if (objQ != q90.g) {
                                    if (objQ == q90.f || j2 != atomicLongFieldUpdater.get(this)) {
                                        break;
                                        break;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        return true;
                    }
                    if (d91VarT.p(i, objQ, q90.h)) {
                        p();
                        break;
                    }
                }
                Y.compareAndSet(this, j2, j2 + 1);
            } else if (((d91) unsafe.getObjectVolatile(this, j)).Y < j4) {
                return false;
            }
        }
    }

    public final void C() {
        Object objectVolatile;
        o90 o90Var;
        loop0: while (true) {
            f0.getClass();
            Unsafe unsafe = fb0.a;
            long j = i0;
            objectVolatile = unsafe.getObjectVolatile(this, j);
            v2 v2Var = objectVolatile == null ? q90.q : q90.r;
            while (true) {
                Unsafe unsafe2 = fb0.a;
                o90Var = this;
                if (unsafe2.compareAndSwapObject(o90Var, i0, objectVolatile, v2Var)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(o90Var, j) != objectVolatile) {
                    break;
                } else {
                    this = o90Var;
                }
            }
            this = o90Var;
        }
        if (objectVolatile == null) {
            return;
        }
        qj7.f(1, objectVolatile);
        ((z83) objectVolatile).n(o90Var.v());
    }

    public final void D(ng ngVar) {
        Unsafe unsafe;
        while (true) {
            f0.getClass();
            Unsafe unsafe2 = fb0.a;
            o90 o90Var = this;
            if (unsafe2.compareAndSwapObject(o90Var, i0, (Object) null, ngVar)) {
                return;
            }
            long j = i0;
            if (unsafe2.getObjectVolatile(o90Var, j) != null) {
                while (true) {
                    Object objectVolatile = fb0.a.getObjectVolatile(o90Var, j);
                    v2 v2Var = q90.q;
                    if (objectVolatile != v2Var) {
                        if (objectVolatile == q90.r) {
                            ev2.r("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            ev2.i(objectVolatile, "Another handler is already registered: ");
                            return;
                        }
                    }
                    v2 v2Var2 = q90.r;
                    do {
                        o90 o90Var2 = o90Var;
                        unsafe = fb0.a;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(o90Var2, i0, v2Var, v2Var2);
                        o90Var = o90Var2;
                        if (zCompareAndSwapObject) {
                            ngVar.n(o90Var.v());
                            return;
                        }
                    } while (unsafe.getObjectVolatile(o90Var, j) == v2Var);
                }
            } else {
                this = o90Var;
            }
        }
    }

    public final boolean E(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                k(j & 1152921504606846975L);
                if (!z || !A()) {
                }
            } else {
                if (i != 3) {
                    e83.f(kq5.n("unexpected close status: ", i));
                    return false;
                }
                d91 d91VarK = k(j & 1152921504606846975L);
                ii1 ii1VarC = null;
                Object objA = null;
                loop0: do {
                    AtomicReferenceArray atomicReferenceArray = d91VarK.b0;
                    for (int i2 = q90.b - 1; -1 < i2; i2--) {
                        long j2 = (d91VarK.Y * ((long) q90.b)) + ((long) i2);
                        while (true) {
                            Object objQ = d91VarK.q(i2);
                            if (objQ == q90.i) {
                                break loop0;
                            }
                            v2 v2Var = q90.d;
                            AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
                            z83 z83Var = this.V;
                            if (objQ != v2Var) {
                                if (objQ != q90.e && objQ != null) {
                                    if (!(objQ instanceof dw7) && !(objQ instanceof ew7)) {
                                        v2 v2Var2 = q90.g;
                                        if (objQ == v2Var2 || objQ == q90.f) {
                                            break loop0;
                                        }
                                        if (objQ != v2Var2) {
                                            break;
                                        }
                                    } else {
                                        if (j2 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        dw7 dw7Var = objQ instanceof ew7 ? ((ew7) objQ).a : (dw7) objQ;
                                        if (d91VarK.p(i2, objQ, q90.l)) {
                                            if (z83Var != null) {
                                                ii1VarC = l79.c(z83Var, atomicReferenceArray.get(i2 * 2), ii1VarC);
                                            }
                                            objA = x5a.a(objA, dw7Var);
                                            d91VarK.s(i2, null);
                                            d91VarK.n();
                                            break;
                                        }
                                    }
                                } else {
                                    if (d91VarK.p(i2, objQ, q90.l)) {
                                        d91VarK.n();
                                        break;
                                    }
                                }
                            } else {
                                if (j2 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (d91VarK.p(i2, objQ, q90.l)) {
                                    if (z83Var != null) {
                                        ii1VarC = l79.c(z83Var, atomicReferenceArray.get(i2 * 2), ii1VarC);
                                    }
                                    d91VarK.s(i2, null);
                                    d91VarK.n();
                                    break;
                                }
                            }
                        }
                    }
                    d91VarK = (d91) d91VarK.f();
                } while (d91VarK != null);
                if (objA != null) {
                    if (objA instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objA;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            P((dw7) arrayList.get(size), false);
                        }
                    } else {
                        P((dw7) objA, false);
                    }
                }
                if (ii1VarC != null) {
                    throw ii1VarC;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean F() {
        return E(X.get(this), true);
    }

    public final boolean G() {
        return E(X.get(this), false);
    }

    public boolean H() {
        return false;
    }

    public final boolean I() {
        long j = Z.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final void J(long j, d91 d91Var) {
        o90 o90Var;
        d91 d91Var2;
        d91 d91Var3;
        while (d91Var.Y < j && (d91Var3 = (d91) d91Var.d()) != null) {
            d91Var = d91Var3;
        }
        while (true) {
            d91 d91Var4 = d91Var;
            while (d91Var4.g() && (d91Var2 = (d91) d91Var4.d()) != null) {
                d91Var4 = d91Var2;
            }
            while (true) {
                d0.getClass();
                Unsafe unsafe = fb0.a;
                long j2 = h0;
                og6 og6Var = (og6) unsafe.getObjectVolatile(this, j2);
                if (og6Var.Y >= d91Var4.Y) {
                    return;
                }
                if (!d91Var4.o()) {
                    break;
                }
                while (true) {
                    Unsafe unsafe2 = fb0.a;
                    o90Var = this;
                    if (unsafe2.compareAndSwapObject(o90Var, h0, og6Var, d91Var4)) {
                        if (og6Var.k()) {
                            og6Var.i();
                            return;
                        }
                        return;
                    } else if (unsafe2.getObjectVolatile(o90Var, j2) != og6Var) {
                        break;
                    } else {
                        this = o90Var;
                    }
                }
                if (d91Var4.k()) {
                    d91Var4.i();
                }
                this = o90Var;
            }
            d91Var = d91Var4;
        }
    }

    public final Object K(rp1 rp1Var, Object obj) {
        ii1 ii1VarC;
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        z83 z83Var = this.V;
        if (z83Var == null || (ii1VarC = l79.c(z83Var, obj, null)) == null) {
            wl0Var.j(new g66(y()));
        } else {
            fv9.a(ii1VarC, y());
            wl0Var.j(new g66(ii1VarC));
        }
        Object objV = wl0Var.v();
        return objV == hr1.U ? objV : mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d0 A[Catch: all -> 0x0050, PHI: r10
      0x00d0: PHI (r10v5 c91) = (r10v3 c91), (r10v13 c91) binds: [B:55:0x00e8, B:49:0x00ce] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0050, blocks: (B:15:0x003a, B:17:0x004b, B:20:0x0054, B:23:0x005a, B:25:0x0062, B:26:0x0065, B:27:0x006d, B:29:0x0073, B:30:0x0086, B:32:0x009a, B:37:0x00a4, B:39:0x00ad, B:40:0x00b1, B:42:0x00b5, B:44:0x00bd, B:46:0x00c2, B:48:0x00c6, B:50:0x00d0, B:51:0x00d4, B:52:0x00d8, B:53:0x00df, B:54:0x00e0), top: B:64:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(d91 d91Var, int i, long j, sp1 sp1Var) {
        n90 n90Var;
        c91 c91Var;
        d91 d91Var2;
        if (sp1Var instanceof n90) {
            n90Var = (n90) sp1Var;
            int i2 = n90Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n90Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                n90Var = new n90(this, sp1Var);
            }
        } else {
            n90Var = new n90(this, sp1Var);
        }
        Object objV = n90Var.X;
        int i3 = n90Var.Z;
        h90 h90VarF = null;
        if (i3 == 0) {
            fy9.e(objV);
            n90Var.Z = 1;
            wl0 wl0VarD = jaa.d(o6a.c(n90Var));
            try {
                k16 k16Var = new k16(wl0VarD);
                Object objT = T(d91Var, i, j, k16Var);
                if (objT == q90.m) {
                    k16Var.b(d91Var, i);
                } else {
                    Object obj = q90.o;
                    z83 z83Var = this.V;
                    if (objT == obj) {
                        if (j < z()) {
                            d91Var.b();
                        }
                        d91 d91Var3 = (d91) c0.get(this);
                        while (true) {
                            if (F()) {
                                wl0VarD.j(new c91(new a91(v())));
                            } else {
                                long andIncrement = Y.getAndIncrement(this);
                                long j2 = q90.b;
                                long j3 = andIncrement / j2;
                                int i4 = (int) (andIncrement % j2);
                                if (d91Var3.Y != j3) {
                                    d91 d91VarT = t(j3, d91Var3);
                                    if (d91VarT != null) {
                                        d91Var2 = d91VarT;
                                    }
                                } else {
                                    d91Var2 = d91Var3;
                                }
                                Object objT2 = T(d91Var2, i4, andIncrement, k16Var);
                                d91 d91Var4 = d91Var2;
                                if (objT2 == q90.m) {
                                    k16Var.b(d91Var4, i4);
                                } else if (objT2 == q90.o) {
                                    if (andIncrement < z()) {
                                        d91Var4.b();
                                    }
                                    d91Var3 = d91Var4;
                                } else {
                                    if (objT2 == q90.n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    d91Var4.b();
                                    c91Var = new c91(objT2);
                                    if (z83Var != null) {
                                        h90VarF = f();
                                    }
                                    wl0VarD.l(c91Var, h90VarF);
                                }
                            }
                        }
                    } else {
                        d91Var.b();
                        c91Var = new c91(objT);
                        if (z83Var != null) {
                            h90VarF = f();
                        }
                        wl0VarD.l(c91Var, h90VarF);
                    }
                }
                objV = wl0VarD.v();
                hr1 hr1Var = hr1.U;
                if (objV == hr1Var) {
                    return hr1Var;
                }
            } catch (Throwable th) {
                wl0VarD.E();
                throw th;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objV);
        }
        return ((c91) objV).a;
    }

    public final void O(ch6 ch6Var) {
        d91 d91Var;
        c0.getClass();
        d91 d91Var2 = (d91) fb0.a.getObjectVolatile(this, j0);
        while (!this.F()) {
            long andIncrement = Y.getAndIncrement(this);
            long j = q90.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (d91Var2.Y != j2) {
                d91 d91VarT = this.t(j2, d91Var2);
                if (d91VarT == null) {
                    continue;
                } else {
                    d91Var = d91VarT;
                }
            } else {
                d91Var = d91Var2;
            }
            Object objT = this.T(d91Var, i, andIncrement, ch6Var);
            d91Var2 = d91Var;
            if (objT == q90.m) {
                dw7 dw7Var = ch6Var instanceof dw7 ? (dw7) ch6Var : null;
                if (dw7Var != null) {
                    dw7Var.b(d91Var2, i);
                    return;
                }
                return;
            }
            if (objT != q90.o) {
                if (objT == q90.n) {
                    ev2.r("unexpected");
                    return;
                } else {
                    d91Var2.b();
                    ((bh6) ch6Var).Y = objT;
                    return;
                }
            }
            if (andIncrement < this.z()) {
                d91Var2.b();
            }
            this = this;
            ch6Var = ch6Var;
        }
        ((bh6) ch6Var).Y = q90.l;
    }

    public final void P(dw7 dw7Var, boolean z) {
        if (dw7Var instanceof ul0) {
            ((rp1) dw7Var).j(new g66(z ? x() : y()));
            return;
        }
        if (dw7Var instanceof k16) {
            ((k16) dw7Var).U.j(new c91(new a91(v())));
            return;
        }
        if (!(dw7Var instanceof g90)) {
            if (dw7Var instanceof ch6) {
                ((bh6) ((ch6) dw7Var)).j(this, q90.l);
                return;
            } else {
                ev2.i(dw7Var, "Unexpected waiter: ");
                return;
            }
        }
        g90 g90Var = (g90) dw7Var;
        wl0 wl0Var = g90Var.V;
        wl0Var.getClass();
        g90Var.V = null;
        g90Var.U = q90.l;
        Throwable thV = g90Var.W.v();
        if (thV == null) {
            wl0Var.j(Boolean.FALSE);
        } else {
            wl0Var.j(new g66(thV));
        }
    }

    public final boolean R(Object obj, Object obj2) {
        if (obj instanceof ch6) {
            return ((bh6) ((ch6) obj)).j(this, obj2);
        }
        boolean z = obj instanceof k16;
        z83 z83Var = this.V;
        if (z) {
            return q90.a(((k16) obj).U, new c91(obj2), z83Var != null ? f() : null);
        }
        if (!(obj instanceof g90)) {
            if (obj instanceof ul0) {
                return q90.a((ul0) obj, obj2, z83Var != null ? e() : null);
            }
            ev2.i(obj, "Unexpected receiver type: ");
            return false;
        }
        g90 g90Var = (g90) obj;
        wl0 wl0Var = g90Var.V;
        wl0Var.getClass();
        g90Var.V = null;
        g90Var.U = obj2;
        Boolean bool = Boolean.TRUE;
        z83 z83Var2 = g90Var.W.V;
        return q90.a(wl0Var, bool, z83Var2 != null ? new d71(8, z83Var2, obj2) : null);
    }

    public final boolean S(Object obj, d91 d91Var, int i) {
        kj7 kj7Var;
        boolean z = obj instanceof ul0;
        mm7 mm7Var = mm7.a;
        if (z) {
            return q90.a((ul0) obj, mm7Var, null);
        }
        if (!(obj instanceof ch6)) {
            ev2.i(obj, "Unexpected waiter: ");
            return false;
        }
        int iK = ((bh6) obj).k(this, mm7Var);
        kj7 kj7Var2 = kj7.U;
        kj7 kj7Var3 = kj7.V;
        if (iK == 0) {
            kj7Var = kj7Var2;
        } else if (iK == 1) {
            kj7Var = kj7Var3;
        } else if (iK == 2) {
            kj7Var = kj7.W;
        } else {
            if (iK != 3) {
                e83.j("Unexpected internal result: ", iK);
                return false;
            }
            kj7Var = kj7.X;
        }
        if (kj7Var == kj7Var3) {
            d91Var.s(i, null);
        }
        return kj7Var == kj7Var2;
    }

    public final Object T(d91 d91Var, int i, long j, Object obj) {
        Object objQ = d91Var.q(i);
        AtomicReferenceArray atomicReferenceArray = d91Var.b0;
        AtomicLongFieldUpdater atomicLongFieldUpdater = X;
        if (objQ == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return q90.n;
                }
                if (d91Var.p(i, objQ, obj)) {
                    p();
                    return q90.m;
                }
            }
        } else if (objQ == q90.d && d91Var.p(i, objQ, q90.i)) {
            p();
            Object obj2 = atomicReferenceArray.get(i * 2);
            d91Var.s(i, null);
            return obj2;
        }
        while (true) {
            Object objQ2 = d91Var.q(i);
            if (objQ2 == null || objQ2 == q90.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (d91Var.p(i, objQ2, q90.h)) {
                        p();
                        return q90.o;
                    }
                } else {
                    if (obj == null) {
                        return q90.n;
                    }
                    if (d91Var.p(i, objQ2, obj)) {
                        p();
                        return q90.m;
                    }
                }
            } else if (objQ2 != q90.d) {
                v2 v2Var = q90.j;
                if (objQ2 == v2Var) {
                    return q90.o;
                }
                if (objQ2 == q90.h) {
                    return q90.o;
                }
                if (objQ2 == q90.l) {
                    p();
                    return q90.o;
                }
                if (objQ2 != q90.g && d91Var.p(i, objQ2, q90.f)) {
                    boolean z = objQ2 instanceof ew7;
                    if (z) {
                        objQ2 = ((ew7) objQ2).a;
                    }
                    if (S(objQ2, d91Var, i)) {
                        d91Var.t(i, q90.i);
                        p();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        d91Var.s(i, null);
                        return obj3;
                    }
                    d91Var.t(i, v2Var);
                    d91Var.n();
                    if (z) {
                        p();
                    }
                    return q90.o;
                }
            } else if (d91Var.p(i, objQ2, q90.i)) {
                p();
                Object obj4 = atomicReferenceArray.get(i * 2);
                d91Var.s(i, null);
                return obj4;
            }
        }
    }

    public final int U(d91 d91Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objQ = d91Var.q(i);
            if (objQ == null) {
                if (!g(j) || z) {
                    if (z) {
                        if (d91Var.p(i, null, q90.j)) {
                            d91Var.n();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (d91Var.p(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (d91Var.p(i, null, q90.d)) {
                    break;
                }
            } else {
                if (objQ != q90.e) {
                    v2 v2Var = q90.k;
                    if (objQ == v2Var) {
                        d91Var.s(i, null);
                        return 5;
                    }
                    if (objQ == q90.h) {
                        d91Var.s(i, null);
                        return 5;
                    }
                    if (objQ == q90.l) {
                        d91Var.s(i, null);
                        G();
                        return 4;
                    }
                    d91Var.s(i, null);
                    if (objQ instanceof ew7) {
                        objQ = ((ew7) objQ).a;
                    }
                    if (R(objQ, obj)) {
                        d91Var.t(i, q90.i);
                        return 0;
                    }
                    if (d91Var.b0.getAndSet((i * 2) + 1, v2Var) != v2Var) {
                        d91Var.r(i, true);
                    }
                    return 5;
                }
                if (d91Var.p(i, objQ, q90.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void V(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        o90 o90Var = this;
        if (o90Var.I()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = Z;
            if (atomicLongFieldUpdater.get(o90Var) > j) {
                break;
            } else {
                o90Var = this;
            }
        }
        int i = q90.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = a0;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(o90Var);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(o90Var)) && j2 == atomicLongFieldUpdater.get(o90Var)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(o90Var);
                    if (atomicLongFieldUpdater2.compareAndSet(o90Var, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        o90Var = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(o90Var);
                    long j5 = atomicLongFieldUpdater2.get(o90Var);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(o90Var)) {
                        break;
                    }
                    if (z) {
                        o90Var = this;
                    } else {
                        o90Var = this;
                        atomicLongFieldUpdater2.compareAndSet(o90Var, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(o90Var);
                    if (atomicLongFieldUpdater2.compareAndSet(o90Var, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        o90Var = this;
                    }
                }
            }
        }
    }

    @Override // defpackage.il6
    public Object b(rp1 rp1Var, Object obj) {
        return Q(this, obj, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0072, please report this as an issue */
    @Override // defpackage.il6
    public Object c(Object obj) {
        int iD;
        mm7 mm7Var;
        dw7 dw7Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = X;
        long j = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j2 = 1152921504606846975L;
        boolean z2 = E(j, false) ? false : !g(j & 1152921504606846975L);
        b91 b91Var = c91.b;
        if (z2) {
            return b91Var;
        }
        Object obj2 = q90.j;
        b0.getClass();
        d91 d91Var = (d91) fb0.a.getObjectVolatile(this, k0);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & j2;
            boolean zE = E(andIncrement, z);
            int i = q90.b;
            long j4 = i;
            long j5 = j3 / j4;
            int i2 = (int) (j3 % j4);
            if (d91Var.Y == j5) {
                iD = d(this, d91Var, i2, obj, j3, obj2, zE);
                mm7Var = mm7.a;
                if (iD != 0) {
                    d91Var.b();
                    return mm7Var;
                }
                if (iD != 1) {
                    return mm7Var;
                }
                if (iD != 2) {
                    if (zE) {
                        d91Var.n();
                        return new a91(y());
                    }
                    dw7Var = obj2 instanceof dw7 ? (dw7) obj2 : null;
                    if (dw7Var != null) {
                        dw7Var.b(d91Var, i2 + i);
                    }
                    d91Var.n();
                    return b91Var;
                }
                if (iD != 3) {
                    ev2.r("unexpected");
                    return null;
                }
                if (iD != 4) {
                    if (j3 < Y.get(this)) {
                        d91Var.b();
                    }
                    return new a91(y());
                }
                if (iD == 5) {
                    d91Var.b();
                }
                z = false;
            } else {
                d91 d91VarU = u(j5, d91Var);
                if (d91VarU != null) {
                    d91Var = d91VarU;
                    iD = d(this, d91Var, i2, obj, j3, obj2, zE);
                    mm7Var = mm7.a;
                    if (iD != 0) {
                        d91Var.b();
                        return mm7Var;
                    }
                    if (iD != 1) {
                        return mm7Var;
                    }
                    if (iD != 2) {
                        if (zE) {
                            d91Var.n();
                            return new a91(y());
                        }
                        if (obj2 instanceof dw7) {
                        }
                        if (dw7Var != null) {
                            dw7Var.b(d91Var, i2 + i);
                        }
                        d91Var.n();
                        return b91Var;
                    }
                    if (iD != 3) {
                        ev2.r("unexpected");
                        return null;
                    }
                    if (iD != 4) {
                        if (j3 < Y.get(this)) {
                            d91Var.b();
                        }
                        return new a91(y());
                    }
                    if (iD == 5) {
                        d91Var.b();
                    }
                    z = false;
                } else {
                    if (zE) {
                        return new a91(y());
                    }
                    z = false;
                }
            }
            j2 = 1152921504606846975L;
        }
    }

    public final h90 e() {
        return new h90(3, this, o90.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 0, 0);
    }

    public final h90 f() {
        return new h90(3, this, o90.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 0, 1);
    }

    public final boolean g(long j) {
        return j < Z.get(this) || j < Y.get(this) + ((long) this.U);
    }

    public final boolean h(Throwable th) {
        return j(th, false);
    }

    public final d91 i() {
        d0.getClass();
        Unsafe unsafe = fb0.a;
        Object objectVolatile = unsafe.getObjectVolatile(this, h0);
        b0.getClass();
        d91 d91Var = (d91) unsafe.getObjectVolatile(this, k0);
        if (d91Var.Y > ((d91) objectVolatile).Y) {
            objectVolatile = d91Var;
        }
        c0.getClass();
        d91 d91Var2 = (d91) unsafe.getObjectVolatile(this, j0);
        if (d91Var2.Y > ((d91) objectVolatile).Y) {
            objectVolatile = d91Var2;
        }
        vl1 vl1Var = (vl1) objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vl1.U;
            Object objE = vl1Var.e();
            if (objE == a69.a) {
                break;
            }
            vl1 vl1Var2 = (vl1) objE;
            if (vl1Var2 != null) {
                vl1Var = vl1Var2;
            } else if (vl1Var.h()) {
                break;
            }
        }
        return (d91) vl1Var;
    }

    @Override // defpackage.q81
    public final g90 iterator() {
        return new g90(this);
    }

    public final boolean j(Throwable th, boolean z) {
        o90 o90Var;
        boolean z2;
        long j;
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = X;
        if (!z) {
            o90Var = this;
            break;
        }
        while (true) {
            long j4 = atomicLongFieldUpdater.get(this);
            if (((int) (j4 >> 60)) != 0) {
                o90Var = this;
                break;
            }
            d91 d91Var = q90.a;
            o90Var = this;
            if (atomicLongFieldUpdater.compareAndSet(o90Var, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                break;
            }
            this = o90Var;
        }
        v2 v2Var = q90.s;
        while (true) {
            e0.getClass();
            o90 o90Var2 = o90Var;
            Unsafe unsafe = fb0.a;
            long j5 = g0;
            Throwable th2 = th;
            boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(o90Var2, j5, v2Var, th2);
            o90Var = o90Var2;
            if (zCompareAndSwapObject) {
                z2 = true;
                break;
            }
            if (unsafe.getObjectVolatile(o90Var, j5) != v2Var) {
                z2 = false;
                break;
            }
            th = th2;
        }
        if (z) {
            do {
                j3 = atomicLongFieldUpdater.get(o90Var);
            } while (!atomicLongFieldUpdater.compareAndSet(o90Var, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(o90Var);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(o90Var, j, j2));
        }
        o90Var.G();
        if (z2) {
            o90Var.C();
        }
        return z2;
    }

    public final d91 k(long j) {
        long j2;
        d91 d91VarI = i();
        if (H()) {
            d91 d91Var = d91VarI;
            loop0: while (true) {
                int i = q90.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (d91Var.Y * ((long) q90.b)) + ((long) i);
                        if (j2 >= Y.get(this)) {
                            while (true) {
                                Object objQ = d91Var.q(i);
                                if (objQ != null && objQ != q90.e) {
                                    if (objQ != q90.d) {
                                        break;
                                    }
                                    break loop0;
                                }
                                if (d91Var.p(i, objQ, q90.l)) {
                                    d91Var.n();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        d91Var = (d91) d91Var.f();
                        if (d91Var == null) {
                        }
                    }
                    j2 = -1;
                    break loop0;
                }
            }
            if (j2 != -1) {
                l(j2);
            }
        }
        Object objA = null;
        loop3: for (d91 d91Var2 = d91VarI; d91Var2 != null; d91Var2 = (d91) d91Var2.f()) {
            for (int i2 = q90.b - 1; -1 < i2; i2--) {
                if ((d91Var2.Y * ((long) q90.b)) + ((long) i2) < j) {
                    break loop3;
                }
                while (true) {
                    Object objQ2 = d91Var2.q(i2);
                    if (objQ2 != null && objQ2 != q90.e) {
                        if (!(objQ2 instanceof ew7)) {
                            if (!(objQ2 instanceof dw7)) {
                                break;
                            }
                            if (d91Var2.p(i2, objQ2, q90.l)) {
                                objA = x5a.a(objA, objQ2);
                                d91Var2.r(i2, true);
                                break;
                            }
                        } else {
                            if (d91Var2.p(i2, objQ2, q90.l)) {
                                objA = x5a.a(objA, ((ew7) objQ2).a);
                                d91Var2.r(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (d91Var2.p(i2, objQ2, q90.l)) {
                            d91Var2.n();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                P((dw7) objA, true);
                return d91VarI;
            }
            ArrayList arrayList = (ArrayList) objA;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                P((dw7) arrayList.get(size), true);
            }
        }
        return d91VarI;
    }

    public final void l(long j) {
        ii1 ii1VarC;
        c0.getClass();
        d91 d91Var = (d91) fb0.a.getObjectVolatile(this, j0);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.U) + j2, Z.get(this))) {
                return;
            }
            this = this;
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                long j3 = q90.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (d91Var.Y != j4) {
                    d91 d91VarT = this.t(j4, d91Var);
                    if (d91VarT != null) {
                        d91Var = d91VarT;
                    }
                }
                d91 d91Var2 = d91Var;
                Object objT = this.T(d91Var2, i, j2, null);
                if (objT != q90.o) {
                    d91Var2.b();
                    z83 z83Var = this.V;
                    if (z83Var != null && (ii1VarC = l79.c(z83Var, objT, null)) != null) {
                        throw ii1VarC;
                    }
                } else if (j2 < this.z()) {
                    d91Var2.b();
                }
                d91Var = d91Var2;
            }
        }
    }

    @Override // defpackage.q81
    public final void m(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    @Override // defpackage.q81
    public final gh5 n() {
        k90 k90Var = k90.b0;
        qj7.f(3, k90Var);
        l90 l90Var = l90.b0;
        qj7.f(3, l90Var);
        return new gh5(this, k90Var, l90Var, this.W, 14);
    }

    @Override // defpackage.q81
    public final Object o(e67 e67Var) {
        return L(this, e67Var);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b3 A[EDGE_INSN: B:43:0x00b3->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00c0 A[EDGE_INSN: B:89:0x00c0->B:46:0x00c0 BREAK  A[LOOP:1: B:31:0x0080->B:92:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    public final void p() {
        int i;
        boolean z;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        Object objQ;
        if (I()) {
            return;
        }
        d0.getClass();
        d91 d91Var = (d91) fb0.a.getObjectVolatile(this, h0);
        while (true) {
            long andIncrement = Z.getAndIncrement(this);
            long j = q90.b;
            long j2 = andIncrement / j;
            if (this.z() <= andIncrement) {
                if (d91Var.Y < j2 && d91Var.d() != null) {
                    this.J(j2, d91Var);
                }
                B(this);
                return;
            }
            o90 o90Var = this;
            if (d91Var.Y == j2) {
                i = (int) (andIncrement % j);
                Object objQ2 = d91Var.q(i);
                z = objQ2 instanceof dw7;
                atomicLongFieldUpdater = Y;
                if (z || andIncrement < atomicLongFieldUpdater.get(o90Var) || !d91Var.p(i, objQ2, q90.g)) {
                    while (true) {
                        objQ = d91Var.q(i);
                        if (objQ instanceof dw7) {
                            if (andIncrement < atomicLongFieldUpdater.get(o90Var)) {
                                if (d91Var.p(i, objQ, new ew7((dw7) objQ))) {
                                    B(o90Var);
                                    return;
                                }
                            } else if (d91Var.p(i, objQ, q90.g)) {
                                if (!o90Var.S(objQ, d91Var, i)) {
                                    d91Var.t(i, q90.j);
                                    d91Var.n();
                                    break;
                                } else {
                                    d91Var.t(i, q90.d);
                                    B(o90Var);
                                    return;
                                }
                            }
                        } else {
                            if (objQ == q90.j) {
                                break;
                            }
                            if (objQ == null) {
                                if (d91Var.p(i, objQ, q90.e)) {
                                    B(o90Var);
                                    return;
                                }
                            } else if (objQ != q90.d || objQ == q90.h || objQ == q90.i || objQ == q90.k || objQ == q90.l) {
                                B(o90Var);
                                return;
                            } else if (objQ != q90.f) {
                                ev2.i(objQ, "Unexpected cell state: ");
                                return;
                            }
                        }
                    }
                    B(o90Var);
                } else if (o90Var.S(objQ2, d91Var, i)) {
                    d91Var.t(i, q90.d);
                    B(o90Var);
                    return;
                } else {
                    d91Var.t(i, q90.j);
                    d91Var.n();
                    B(o90Var);
                }
            } else {
                d91 d91VarR = o90Var.r(j2, d91Var, andIncrement);
                if (d91VarR == null) {
                    continue;
                } else {
                    d91Var = d91VarR;
                    i = (int) (andIncrement % j);
                    Object objQ3 = d91Var.q(i);
                    z = objQ3 instanceof dw7;
                    atomicLongFieldUpdater = Y;
                    if (z) {
                        while (true) {
                            objQ = d91Var.q(i);
                            if (objQ instanceof dw7) {
                                if (andIncrement < atomicLongFieldUpdater.get(o90Var)) {
                                    if (d91Var.p(i, objQ, new ew7((dw7) objQ))) {
                                        B(o90Var);
                                        return;
                                    }
                                } else if (d91Var.p(i, objQ, q90.g)) {
                                    if (!o90Var.S(objQ, d91Var, i)) {
                                        d91Var.t(i, q90.j);
                                        d91Var.n();
                                        break;
                                    } else {
                                        d91Var.t(i, q90.d);
                                        B(o90Var);
                                        return;
                                    }
                                }
                            } else {
                                if (objQ == q90.j) {
                                    break;
                                    break;
                                }
                                if (objQ == null) {
                                    if (objQ != q90.d) {
                                        if (objQ != q90.f) {
                                            ev2.i(objQ, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    B(o90Var);
                                    return;
                                }
                                if (d91Var.p(i, objQ, q90.e)) {
                                    B(o90Var);
                                    return;
                                }
                            }
                        }
                        B(o90Var);
                    } else {
                        while (true) {
                            objQ = d91Var.q(i);
                            if (objQ instanceof dw7) {
                                if (andIncrement < atomicLongFieldUpdater.get(o90Var)) {
                                    if (d91Var.p(i, objQ, new ew7((dw7) objQ))) {
                                        B(o90Var);
                                        return;
                                    }
                                } else if (d91Var.p(i, objQ, q90.g)) {
                                    if (!o90Var.S(objQ, d91Var, i)) {
                                        d91Var.t(i, q90.j);
                                        d91Var.n();
                                        break;
                                    } else {
                                        d91Var.t(i, q90.d);
                                        B(o90Var);
                                        return;
                                    }
                                }
                            } else {
                                if (objQ == q90.j) {
                                    break;
                                    break;
                                }
                                if (objQ == null) {
                                    if (objQ != q90.d) {
                                        if (objQ != q90.f) {
                                            ev2.i(objQ, "Unexpected cell state: ");
                                            return;
                                        }
                                    }
                                    B(o90Var);
                                    return;
                                }
                                if (d91Var.p(i, objQ, q90.e)) {
                                    B(o90Var);
                                    return;
                                }
                            }
                        }
                        B(o90Var);
                    }
                }
            }
            this = o90Var;
        }
    }

    @Override // defpackage.q81
    public final Object q() {
        d91 d91Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = X.get(this);
        if (E(j2, true)) {
            return new a91(v());
        }
        long j3 = j2 & 1152921504606846975L;
        b91 b91Var = c91.b;
        if (j >= j3) {
            return b91Var;
        }
        Object obj = q90.k;
        c0.getClass();
        d91 d91Var2 = (d91) fb0.a.getObjectVolatile(this, j0);
        while (!this.F()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = q90.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (d91Var2.Y != j5) {
                d91 d91VarT = this.t(j5, d91Var2);
                if (d91VarT == null) {
                    continue;
                } else {
                    d91Var = d91VarT;
                }
            } else {
                d91Var = d91Var2;
            }
            o90 o90Var = this;
            Object objT = o90Var.T(d91Var, i, andIncrement, obj);
            d91Var2 = d91Var;
            if (objT == q90.m) {
                dw7 dw7Var = obj instanceof dw7 ? (dw7) obj : null;
                if (dw7Var != null) {
                    dw7Var.b(d91Var2, i);
                }
                o90Var.V(andIncrement);
                d91Var2.n();
                return b91Var;
            }
            if (objT != q90.o) {
                if (objT != q90.n) {
                    d91Var2.b();
                    return objT;
                }
                ev2.r("unexpected");
                return null;
            }
            if (andIncrement < o90Var.z()) {
                d91Var2.b();
            }
            this = o90Var;
        }
        return new a91(this.v());
    }

    public final d91 r(long j, d91 d91Var, long j2) {
        Object objD;
        Unsafe unsafe;
        d91 d91Var2 = q90.a;
        p90 p90Var = p90.b0;
        loop0: while (true) {
            objD = a69.d(d91Var, j, p90Var);
            if (!a1a.d(objD)) {
                og6 og6VarC = a1a.c(objD);
                while (true) {
                    d0.getClass();
                    Unsafe unsafe2 = fb0.a;
                    long j3 = h0;
                    og6 og6Var = (og6) unsafe2.getObjectVolatile(this, j3);
                    if (og6Var.Y >= og6VarC.Y) {
                        break loop0;
                    }
                    if (!og6VarC.o()) {
                        break;
                    }
                    do {
                        unsafe = fb0.a;
                        if (unsafe.compareAndSwapObject(this, h0, og6Var, og6VarC)) {
                            if (!og6Var.k()) {
                                break loop0;
                            }
                            og6Var.i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == og6Var);
                    if (og6VarC.k()) {
                        og6VarC.i();
                    }
                }
            } else {
                break;
            }
        }
        if (a1a.d(objD)) {
            G();
            J(j, d91Var);
            B(this);
            return null;
        }
        d91 d91Var3 = (d91) a1a.c(objD);
        long j4 = d91Var3.Y;
        if (j4 <= j) {
            return d91Var3;
        }
        long j5 = j4 * ((long) q90.b);
        if (!Z.compareAndSet(this, j2 + 1, j5)) {
            B(this);
            return null;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = a0;
        if ((atomicLongFieldUpdater.addAndGet(this, j5 - j2) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
            }
        }
        return null;
    }

    @Override // defpackage.q81
    public final Object s(mh1 mh1Var) {
        return M(this, mh1Var);
    }

    public final d91 t(long j, d91 d91Var) {
        Object objD;
        d91 d91Var2;
        long j2;
        Unsafe unsafe;
        d91 d91Var3 = q90.a;
        p90 p90Var = p90.b0;
        loop0: while (true) {
            objD = a69.d(d91Var, j, p90Var);
            if (!a1a.d(objD)) {
                og6 og6VarC = a1a.c(objD);
                while (true) {
                    c0.getClass();
                    Unsafe unsafe2 = fb0.a;
                    long j3 = j0;
                    og6 og6Var = (og6) unsafe2.getObjectVolatile(this, j3);
                    if (og6Var.Y >= og6VarC.Y) {
                        break loop0;
                    }
                    if (!og6VarC.o()) {
                        break;
                    }
                    do {
                        unsafe = fb0.a;
                        if (unsafe.compareAndSwapObject(this, j0, og6Var, og6VarC)) {
                            if (!og6Var.k()) {
                                break loop0;
                            }
                            og6Var.i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j3) == og6Var);
                    if (og6VarC.k()) {
                        og6VarC.i();
                    }
                }
            } else {
                break;
            }
        }
        if (a1a.d(objD)) {
            G();
            if (d91Var.Y * ((long) q90.b) < z()) {
                d91Var.b();
                return null;
            }
        } else {
            d91 d91Var4 = (d91) a1a.c(objD);
            long j4 = d91Var4.Y;
            if (I() || j > Z.get(this) / ((long) q90.b)) {
                d91Var2 = d91Var4;
                break;
            }
            loop3: while (true) {
                d0.getClass();
                Unsafe unsafe3 = fb0.a;
                long j5 = h0;
                og6 og6Var2 = (og6) unsafe3.getObjectVolatile(this, j5);
                if (og6Var2.Y >= j4 || !d91Var4.o()) {
                    d91Var2 = d91Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe4 = fb0.a;
                    d91Var2 = d91Var4;
                    if (unsafe4.compareAndSwapObject(this, h0, og6Var2, d91Var4)) {
                        if (!og6Var2.k()) {
                            break loop3;
                        }
                        og6Var2.i();
                        break loop3;
                    }
                    if (unsafe4.getObjectVolatile(this, j5) != og6Var2) {
                        break;
                    }
                    d91Var4 = d91Var2;
                }
                if (d91Var2.k()) {
                    d91Var2.i();
                }
                d91Var4 = d91Var2;
            }
            if (j4 <= j) {
                return d91Var2;
            }
            long j6 = j4 * ((long) q90.b);
            do {
                j2 = Y.get(this);
                if (j2 >= j6) {
                    break;
                }
            } while (!Y.compareAndSet(this, j2, j6));
            if (j4 * ((long) q90.b) < z()) {
                d91Var2.b();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        int i;
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (X.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.U + ',');
        sb.append("data=[");
        c0.getClass();
        Unsafe unsafe = fb0.a;
        int i3 = 0;
        b0.getClass();
        Object objectVolatile = unsafe.getObjectVolatile(this, k0);
        int i4 = 1;
        d0.getClass();
        List listL = qz8.l(unsafe.getObjectVolatile(this, j0), objectVolatile, unsafe.getObjectVolatile(this, h0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((d91) obj) != q90.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            e83.b();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((d91) next).Y;
            do {
                Object next2 = it.next();
                long j2 = ((d91) next2).Y;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        d91 d91Var = (d91) next;
        long j3 = Y.get(this);
        long jZ = z();
        loop2: while (true) {
            int i5 = q90.b;
            int i6 = i3;
            while (i6 < i5) {
                i = i4;
                long j4 = (d91Var.Y * ((long) q90.b)) + ((long) i6);
                if (j4 >= jZ && j4 >= j3) {
                    break loop2;
                }
                Object objQ = d91Var.q(i6);
                Object obj2 = d91Var.b0.get(i6 * 2);
                if (objQ instanceof ul0) {
                    string = (jZ > j4 || j4 >= j3) ? (j3 > j4 || j4 >= jZ) ? "cont" : "send" : "receive";
                } else if (objQ instanceof ch6) {
                    string = (jZ > j4 || j4 >= j3) ? (j3 > j4 || j4 >= jZ) ? "select" : "onSend" : "onReceive";
                } else if (objQ instanceof k16) {
                    string = "receiveCatching";
                } else if (objQ instanceof ew7) {
                    string = "EB(" + objQ + ')';
                } else if (oz3.d(objQ, q90.f) || oz3.d(objQ, q90.g)) {
                    string = "resuming_sender";
                } else {
                    if (objQ != null && !objQ.equals(q90.e) && !objQ.equals(q90.i) && !objQ.equals(q90.h) && !objQ.equals(q90.k) && !objQ.equals(q90.j) && !objQ.equals(q90.l)) {
                        string = objQ.toString();
                    }
                    i6++;
                    i4 = i;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i6++;
                i4 = i;
            }
            i = i4;
            d91Var = (d91) d91Var.d();
            if (d91Var == null) {
                break;
            }
            i4 = i;
            i3 = 0;
        }
        if (r27.H(sb) == ',') {
            sb.deleteCharAt(sb.length() - i).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final d91 u(long j, d91 d91Var) {
        Object objD;
        long j2;
        long j3;
        Unsafe unsafe;
        d91 d91Var2 = q90.a;
        p90 p90Var = p90.b0;
        loop0: while (true) {
            objD = a69.d(d91Var, j, p90Var);
            if (!a1a.d(objD)) {
                og6 og6VarC = a1a.c(objD);
                while (true) {
                    b0.getClass();
                    Unsafe unsafe2 = fb0.a;
                    long j4 = k0;
                    og6 og6Var = (og6) unsafe2.getObjectVolatile(this, j4);
                    if (og6Var.Y >= og6VarC.Y) {
                        break loop0;
                    }
                    if (!og6VarC.o()) {
                        break;
                    }
                    do {
                        unsafe = fb0.a;
                        if (unsafe.compareAndSwapObject(this, k0, og6Var, og6VarC)) {
                            if (!og6Var.k()) {
                                break loop0;
                            }
                            og6Var.i();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(this, j4) == og6Var);
                    if (og6VarC.k()) {
                        og6VarC.i();
                    }
                }
            } else {
                break;
            }
        }
        boolean zD = a1a.d(objD);
        AtomicLongFieldUpdater atomicLongFieldUpdater = Y;
        if (zD) {
            G();
            if (d91Var.Y * ((long) q90.b) < atomicLongFieldUpdater.get(this)) {
                d91Var.b();
                return null;
            }
        } else {
            d91 d91Var3 = (d91) a1a.c(objD);
            long j5 = d91Var3.Y;
            if (j5 <= j) {
                return d91Var3;
            }
            long j6 = j5 * ((long) q90.b);
            do {
                j2 = X.get(this);
                j3 = 1152921504606846975L & j2;
                if (j3 >= j6) {
                    break;
                }
            } while (!X.compareAndSet(this, j2, j3 + (((long) ((int) (j2 >> 60))) << 60)));
            if (j5 * ((long) q90.b) < atomicLongFieldUpdater.get(this)) {
                d91Var3.b();
            }
        }
        return null;
    }

    public final Throwable v() {
        e0.getClass();
        return (Throwable) fb0.a.getObjectVolatile(this, g0);
    }

    public final gh5 w() {
        i90 i90Var = i90.b0;
        qj7.f(3, i90Var);
        j90 j90Var = j90.b0;
        qj7.f(3, j90Var);
        return new gh5(this, i90Var, j90Var, this.W, 14);
    }

    public final Throwable x() {
        Throwable thV = v();
        return thV == null ? new ee1("Channel was closed") : thV;
    }

    public final Throwable y() {
        Throwable thV = v();
        return thV == null ? new cc1("Channel was closed", 1) : thV;
    }

    public final long z() {
        return X.get(this) & 1152921504606846975L;
    }
}
