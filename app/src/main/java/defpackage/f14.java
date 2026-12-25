package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class f14 implements t04 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(f14.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V;
    public static final /* synthetic */ long W;
    public static final /* synthetic */ long X;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = fb0.a;
        X = unsafe.objectFieldOffset(f14.class.getDeclaredField("_state$volatile"));
        V = AtomicReferenceFieldUpdater.newUpdater(f14.class, Object.class, "_parentHandle$volatile");
        W = unsafe.objectFieldOffset(f14.class.getDeclaredField("_parentHandle$volatile"));
    }

    public f14(boolean z) {
        this._state$volatile = z ? l99.g : l99.f;
    }

    public static ra1 i0(rf4 rf4Var) {
        while (rf4Var.n()) {
            rf4Var = rf4Var.m();
        }
        while (true) {
            rf4Var = rf4Var.l();
            if (!rf4Var.n()) {
                if (rf4Var instanceof ra1) {
                    return (ra1) rf4Var;
                }
                if (rf4Var instanceof b45) {
                    return null;
                }
            }
        }
    }

    public static String t0(Object obj) {
        if (!(obj instanceof z04)) {
            if (obj instanceof hu3) {
                return ((hu3) obj).h() ? "Active" : "New";
            }
            return obj instanceof hi1 ? "Cancelled" : "Completed";
        }
        z04 z04Var = (z04) obj;
        if (z04Var.d()) {
            return "Cancelling";
        }
        return z04.V.get(z04Var) == 1 ? "Completing" : "Active";
    }

    public final boolean A(Throwable th) {
        if (c0()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        qa1 qa1VarP = P();
        if (qa1VarP == null || qa1VarP == g45.U) {
            return z;
        }
        return qa1VarP.b(th) || z;
    }

    public String B() {
        return "Job was cancelled";
    }

    public boolean C(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return u(th) && M();
    }

    public final void D(hu3 hu3Var, Object obj) {
        qa1 qa1VarP = P();
        if (qa1VarP != null) {
            qa1VarP.a();
            q0(g45.U);
        }
        ii1 ii1Var = null;
        hi1 hi1Var = obj instanceof hi1 ? (hi1) obj : null;
        Throwable th = hi1Var != null ? hi1Var.a : null;
        if (hu3Var instanceof w04) {
            try {
                ((w04) hu3Var).s(th);
                return;
            } catch (Throwable th2) {
                X(new ii1("Exception in completion handler " + hu3Var + " for " + this, th2));
                return;
            }
        }
        b45 b45VarI = hu3Var.i();
        if (b45VarI != null) {
            b45VarI.c(new qd4(1), 1);
            Object objK = b45VarI.k();
            objK.getClass();
            for (rf4 rf4VarL = (rf4) objK; !rf4VarL.equals(b45VarI); rf4VarL = rf4VarL.l()) {
                if (rf4VarL instanceof w04) {
                    try {
                        ((w04) rf4VarL).s(th);
                    } catch (Throwable th3) {
                        if (ii1Var != null) {
                            fv9.a(ii1Var, th3);
                        } else {
                            ii1Var = new ii1("Exception in completion handler " + rf4VarL + " for " + this, th3);
                        }
                    }
                }
            }
            if (ii1Var != null) {
                X(ii1Var);
            }
        }
    }

    @Override // defpackage.t04
    public final qa1 E(f14 f14Var) {
        f14 f14Var2;
        ra1 ra1Var = new ra1(f14Var);
        ra1Var.a0 = this;
        loop0: while (true) {
            Object objS = this.S();
            if (objS instanceof cr2) {
                cr2 cr2Var = (cr2) objS;
                if (cr2Var.U) {
                    while (true) {
                        U.getClass();
                        Unsafe unsafe = fb0.a;
                        long j = X;
                        f14Var2 = this;
                        if (unsafe.compareAndSwapObject(f14Var2, j, objS, ra1Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(f14Var2, j) != objS) {
                            break;
                        }
                        this = f14Var2;
                    }
                } else {
                    f14Var2 = this;
                    f14Var2.m0(cr2Var);
                }
                this = f14Var2;
            } else {
                f14Var2 = this;
                boolean z = objS instanceof hu3;
                g45 g45Var = g45.U;
                Throwable thC = null;
                if (!z) {
                    Object objS2 = f14Var2.S();
                    hi1 hi1Var = objS2 instanceof hi1 ? (hi1) objS2 : null;
                    ra1Var.s(hi1Var != null ? hi1Var.a : null);
                    return g45Var;
                }
                b45 b45VarI = ((hu3) objS).i();
                if (b45VarI != null) {
                    if (b45VarI.c(ra1Var, 7)) {
                        break;
                    }
                    boolean zC = b45VarI.c(ra1Var, 3);
                    Object objS3 = f14Var2.S();
                    if (objS3 instanceof z04) {
                        thC = ((z04) objS3).c();
                    } else {
                        hi1 hi1Var2 = objS3 instanceof hi1 ? (hi1) objS3 : null;
                        if (hi1Var2 != null) {
                            thC = hi1Var2.a;
                        }
                    }
                    ra1Var.s(thC);
                    if (zC) {
                        break;
                    }
                    return g45Var;
                }
                f14Var2.n0((w04) objS);
                this = f14Var2;
            }
        }
        return ra1Var;
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.t04
    public final uu4 G() {
        e14 e14Var = e14.b0;
        qj7.f(3, e14Var);
        return new uu4(this, e14Var);
    }

    public final Throwable H(Object obj) {
        Throwable thC;
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new u04(B(), null, this) : th;
        }
        obj.getClass();
        f14 f14Var = (f14) obj;
        Object objS = f14Var.S();
        if (objS instanceof z04) {
            thC = ((z04) objS).c();
        } else if (objS instanceof hi1) {
            thC = ((hi1) objS).a;
        } else {
            if (objS instanceof hu3) {
                ev2.i(objS, "Cannot be cancelling child in this state: ");
                return null;
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new u04("Parent job is ".concat(t0(objS)), thC, f14Var) : cancellationException;
    }

    public final Object J(z04 z04Var, Object obj) throws Throwable {
        Throwable th;
        f14 f14Var;
        z04 z04Var2;
        hi1 hi1Var = obj instanceof hi1 ? (hi1) obj : null;
        Throwable th2 = hi1Var != null ? hi1Var.a : null;
        synchronized (z04Var) {
            try {
                z04Var.d();
                ArrayList arrayListE = z04Var.e(th2);
                Throwable thL = L(z04Var, arrayListE);
                if (thL != null) {
                    try {
                        if (arrayListE.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListE.size()));
                            int size = arrayListE.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayListE.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != thL && th3 != thL && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    fv9.a(thL, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thL != null && thL != th2) {
                    obj = new hi1(thL, false);
                }
                if (thL != null && (A(thL) || W(thL))) {
                    obj.getClass();
                    hi1.b.compareAndSet((hi1) obj, 0, 1);
                }
                k0(obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
                Object iu3Var = obj instanceof hu3 ? new iu3((hu3) obj) : obj;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe = fb0.a;
                    long j = X;
                    f14Var = this;
                    z04Var2 = z04Var;
                    if (unsafe.compareAndSwapObject(f14Var, j, z04Var2, iu3Var) || unsafe.getObjectVolatile(f14Var, j) != z04Var2) {
                        break;
                    }
                    this = f14Var;
                    z04Var = z04Var2;
                }
                f14Var.D(z04Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Object K() throws Throwable {
        Object objS = S();
        if (objS instanceof hu3) {
            ev2.r("This job has not completed yet");
            return null;
        }
        if (objS instanceof hi1) {
            throw ((hi1) objS).a;
        }
        return l99.b(objS);
    }

    public final Throwable L(z04 z04Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (z04Var.d()) {
                return new u04(B(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof df7) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof df7)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean M() {
        return true;
    }

    public boolean N() {
        return this instanceof ei1;
    }

    public final b45 O(hu3 hu3Var) {
        b45 b45VarI = hu3Var.i();
        if (b45VarI != null) {
            return b45VarI;
        }
        if (hu3Var instanceof cr2) {
            return new b45();
        }
        if (hu3Var instanceof w04) {
            n0((w04) hu3Var);
            return null;
        }
        ev2.i(hu3Var, "State should have list: ");
        return null;
    }

    public final qa1 P() {
        V.getClass();
        return (qa1) fb0.a.getObjectVolatile(this, W);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        return e69.f(this, wq1Var);
    }

    public final Object S() {
        U.getClass();
        return fb0.a.getObjectVolatile(this, X);
    }

    @Override // defpackage.t04
    public final CancellationException U() {
        CancellationException cancellationException;
        Object objS = S();
        if (objS instanceof z04) {
            Throwable thC = ((z04) objS).c();
            if (thC == null) {
                ev2.i(this, "Job is still new or active: ");
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
            return cancellationException == null ? new u04(strConcat, thC, this) : cancellationException;
        }
        if (objS instanceof hu3) {
            ev2.i(this, "Job is still new or active: ");
            return null;
        }
        if (!(objS instanceof hi1)) {
            return new u04(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((hi1) objS).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new u04(B(), th, this) : cancellationException;
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    public boolean W(Throwable th) {
        return false;
    }

    public final void Y(t04 t04Var) {
        g45 g45Var = g45.U;
        if (t04Var == null) {
            q0(g45Var);
            return;
        }
        t04Var.start();
        qa1 qa1VarE = t04Var.E(this);
        q0(qa1VarE);
        if (Z()) {
            qa1VarE.a();
            q0(g45Var);
        }
    }

    @Override // defpackage.t04
    public final boolean Z() {
        return !(S() instanceof hu3);
    }

    public final mf2 a0(boolean z, w04 w04Var) {
        f14 f14Var;
        w04 w04Var2;
        boolean zC;
        w04Var.a0 = this;
        loop0: while (true) {
            Object objS = this.S();
            if (!(objS instanceof cr2)) {
                f14Var = this;
                w04Var2 = w04Var;
                boolean z2 = objS instanceof hu3;
                g45 g45Var = g45.U;
                if (z2) {
                    hu3 hu3Var = (hu3) objS;
                    b45 b45VarI = hu3Var.i();
                    if (b45VarI == null) {
                        f14Var.n0((w04) objS);
                    } else {
                        if (w04Var2.r()) {
                            z04 z04Var = hu3Var instanceof z04 ? (z04) hu3Var : null;
                            Throwable thC = z04Var != null ? z04Var.c() : null;
                            if (thC == null) {
                                zC = b45VarI.c(w04Var2, 5);
                            } else if (z) {
                                w04Var2.s(thC);
                                return g45Var;
                            }
                        } else {
                            zC = b45VarI.c(w04Var2, 1);
                        }
                        if (zC) {
                            break;
                        }
                    }
                    this = f14Var;
                    w04Var = w04Var2;
                } else if (z) {
                    Object objS2 = f14Var.S();
                    hi1 hi1Var = objS2 instanceof hi1 ? (hi1) objS2 : null;
                    w04Var2.s(hi1Var != null ? hi1Var.a : null);
                }
                return g45Var;
            }
            cr2 cr2Var = (cr2) objS;
            if (cr2Var.U) {
                while (true) {
                    U.getClass();
                    Unsafe unsafe = fb0.a;
                    long j = X;
                    f14Var = this;
                    w04Var2 = w04Var;
                    if (unsafe.compareAndSwapObject(f14Var, j, objS, w04Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(f14Var, j) != objS) {
                        break;
                    }
                    this = f14Var;
                    w04Var = w04Var2;
                }
            } else {
                f14Var = this;
                w04Var2 = w04Var;
                f14Var.m0(cr2Var);
            }
            this = f14Var;
            w04Var = w04Var2;
        }
        return w04Var2;
    }

    @Override // defpackage.t04
    public final mf2 b0(z83 z83Var) {
        return a0(true, new h04(z83Var));
    }

    public boolean c0() {
        return this instanceof s40;
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        return e69.g(this, wq1Var);
    }

    public void e(Object obj) {
        d(obj);
    }

    public final boolean e0(Object obj) {
        Object objW0;
        do {
            objW0 = w0(S(), obj);
            if (objW0 == l99.a) {
                return false;
            }
            if (objW0 == l99.b) {
                return true;
            }
        } while (objW0 == l99.c);
        d(objW0);
        return true;
    }

    public final Object f0(Object obj) {
        Object objW0;
        do {
            objW0 = w0(S(), obj);
            if (objW0 == l99.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                hi1 hi1Var = obj instanceof hi1 ? (hi1) obj : null;
                throw new IllegalStateException(str, hi1Var != null ? hi1Var.a : null);
            }
        } while (objW0 == l99.c);
        return objW0;
    }

    @Override // defpackage.vq1
    public final wq1 getKey() {
        return m7a.d0;
    }

    @Override // defpackage.t04
    public boolean h() {
        Object objS = S();
        return (objS instanceof hu3) && ((hu3) objS).h();
    }

    public String h0() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.t04
    public final boolean isCancelled() {
        Object objS = S();
        if (objS instanceof hi1) {
            return true;
        }
        return (objS instanceof z04) && ((z04) objS).d();
    }

    public final void j0(b45 b45Var, Throwable th) {
        b45Var.c(new qd4(4), 4);
        Object objK = b45Var.k();
        objK.getClass();
        ii1 ii1Var = null;
        for (rf4 rf4VarL = (rf4) objK; !rf4VarL.equals(b45Var); rf4VarL = rf4VarL.l()) {
            if ((rf4VarL instanceof w04) && ((w04) rf4VarL).r()) {
                try {
                    ((w04) rf4VarL).s(th);
                } catch (Throwable th2) {
                    if (ii1Var != null) {
                        fv9.a(ii1Var, th2);
                    } else {
                        ii1Var = new ii1("Exception in completion handler " + rf4VarL + " for " + this, th2);
                    }
                }
            }
        }
        if (ii1Var != null) {
            X(ii1Var);
        }
        A(th);
    }

    public final Object k(rp1 rp1Var) {
        Object objS;
        do {
            objS = S();
            if (!(objS instanceof hu3)) {
                if (objS instanceof hi1) {
                    throw ((hi1) objS).a;
                }
                return l99.b(objS);
            }
        } while (r0(objS) < 0);
        x04 x04Var = new x04(o6a.c(rp1Var), this);
        x04Var.x();
        x04Var.A(new ql0(2, u6a.f(this, true, new m66(x04Var))));
        return x04Var.v();
    }

    @Override // defpackage.t04, defpackage.q81
    public void m(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new u04(B(), null, this);
        }
        w(cancellationException);
    }

    public final void m0(cr2 cr2Var) {
        b45 b45Var = new b45();
        Object du3Var = cr2Var.U ? b45Var : new du3(b45Var);
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = X;
            f14 f14Var = this;
            cr2 cr2Var2 = cr2Var;
            if (unsafe.compareAndSwapObject(f14Var, j, cr2Var2, du3Var) || unsafe.getObjectVolatile(f14Var, j) != cr2Var2) {
                return;
            }
            this = f14Var;
            cr2Var = cr2Var2;
        }
    }

    public final void n0(w04 w04Var) {
        w04Var.e(new b45());
        rf4 rf4VarL = w04Var.l();
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = X;
            f14 f14Var = this;
            w04 w04Var2 = w04Var;
            if (unsafe.compareAndSwapObject(f14Var, j, w04Var2, rf4VarL) || unsafe.getObjectVolatile(f14Var, j) != w04Var2) {
                return;
            }
            this = f14Var;
            w04Var = w04Var2;
        }
    }

    public final void p0(w04 w04Var) {
        f14 f14Var;
        while (true) {
            Object objS = this.S();
            if (!(objS instanceof w04)) {
                if (!(objS instanceof hu3) || ((hu3) objS).i() == null) {
                    return;
                }
                w04Var.o();
                return;
            }
            if (objS != w04Var) {
                return;
            }
            while (true) {
                U.getClass();
                Unsafe unsafe = fb0.a;
                long j = X;
                f14Var = this;
                if (unsafe.compareAndSwapObject(f14Var, j, objS, l99.g)) {
                    return;
                }
                if (unsafe.getObjectVolatile(f14Var, j) != objS) {
                    break;
                } else {
                    this = f14Var;
                }
            }
            this = f14Var;
        }
    }

    public final void q0(qa1 qa1Var) {
        V.getClass();
        fb0.a.putObjectVolatile(this, W, qa1Var);
    }

    public Object r() {
        return K();
    }

    public final int r0(Object obj) {
        Unsafe unsafe;
        boolean z = obj instanceof cr2;
        long j = X;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
        if (!z) {
            f14 f14Var = this;
            Object obj2 = obj;
            if (!(obj2 instanceof du3)) {
                return 0;
            }
            b45 b45Var = ((du3) obj2).U;
            do {
                atomicReferenceFieldUpdater.getClass();
                f14 f14Var2 = f14Var;
                unsafe = fb0.a;
                Object obj3 = obj2;
                boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(f14Var2, X, obj3, b45Var);
                f14Var = f14Var2;
                obj2 = obj3;
                if (zCompareAndSwapObject) {
                    f14Var.l0();
                    return 1;
                }
            } while (unsafe.getObjectVolatile(f14Var, j) == obj2);
            return -1;
        }
        if (((cr2) obj).U) {
            return 0;
        }
        while (true) {
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe2 = fb0.a;
            f14 f14Var3 = this;
            Object obj4 = obj;
            if (unsafe2.compareAndSwapObject(f14Var3, X, obj4, l99.g)) {
                f14Var3.l0();
                return 1;
            }
            if (unsafe2.getObjectVolatile(f14Var3, j) != obj4) {
                return -1;
            }
            this = f14Var3;
            obj = obj4;
        }
    }

    @Override // defpackage.t04
    public final Object s0(rp1 rp1Var) {
        Object objS;
        mm7 mm7Var;
        do {
            objS = S();
            boolean z = objS instanceof hu3;
            mm7Var = mm7.a;
            if (!z) {
                u6a.c(rp1Var.i());
                return mm7Var;
            }
        } while (r0(objS) < 0);
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        wl0Var.A(new ql0(2, u6a.f(this, true, new n66(wl0Var))));
        Object objV = wl0Var.v();
        hr1 hr1Var = hr1.U;
        if (objV != hr1Var) {
            objV = mm7Var;
        }
        return objV == hr1Var ? objV : mm7Var;
    }

    @Override // defpackage.t04
    public final boolean start() {
        int iR0;
        do {
            iR0 = r0(S());
            if (iR0 == 0) {
                return false;
            }
        } while (iR0 != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(h0() + '{' + t0(S()) + '}');
        sb.append('@');
        sb.append(o82.c(this));
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[PHI: r0
      0x003c: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v9 java.lang.Object) binds: [B:3:0x0008, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:37:0x0075, B:35:0x006b, B:36:0x006f), top: B:74:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x005e A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:37:0x0075, B:35:0x006b, B:36:0x006f), top: B:74:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[Catch: all -> 0x005c, TryCatch #0 {, blocks: (B:24:0x004b, B:26:0x0056, B:31:0x005e, B:37:0x0075, B:35:0x006b, B:36:0x006f), top: B:74:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:74:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0040, please report this as an issue */
    public final boolean u(Object obj) {
        Throwable thH;
        Object objS;
        Throwable thC;
        v2 v2Var;
        hu3 hu3Var;
        Object objW0;
        Object objW1 = l99.a;
        if (N()) {
            do {
                Object objS2 = S();
                if (objS2 instanceof hu3) {
                    if (objS2 instanceof z04) {
                        if (z04.V.get((z04) objS2) == 1) {
                        }
                    }
                    objW1 = w0(objS2, new hi1(H(obj), false));
                }
                objW1 = l99.a;
                break;
            } while (objW1 == l99.c);
            if (objW1 != l99.b) {
                if (objW1 == l99.a) {
                    thH = null;
                    while (true) {
                        objS = S();
                        if (objS instanceof z04) {
                            synchronized (objS) {
                                if (((z04) objS).b() == l99.e) {
                                    v2Var = l99.d;
                                } else {
                                    boolean zD = ((z04) objS).d();
                                    if (obj == null || !zD) {
                                        if (thH == null) {
                                            thH = H(obj);
                                        }
                                        ((z04) objS).a(thH);
                                    }
                                    thC = zD ? null : ((z04) objS).c();
                                    if (thC != null) {
                                        j0(((z04) objS).U, thC);
                                    }
                                    v2Var = l99.a;
                                }
                            }
                        } else if (objS instanceof hu3) {
                            if (thH == null) {
                                thH = H(obj);
                            }
                            hu3Var = (hu3) objS;
                            if (hu3Var.h()) {
                                objW0 = w0(objS, new hi1(thH, false));
                                if (objW0 != l99.a) {
                                    ev2.i(objS, "Cannot happen in ");
                                    return false;
                                }
                                if (objW0 != l99.c) {
                                    objW1 = objW0;
                                    break;
                                }
                            } else if (v0(hu3Var, thH)) {
                                v2Var = l99.a;
                            }
                        } else {
                            v2Var = l99.d;
                        }
                        objW1 = v2Var;
                        break;
                    }
                }
                if (objW1 != l99.a && objW1 != l99.b) {
                    if (objW1 == l99.d) {
                        return false;
                    }
                    d(objW1);
                    return true;
                }
            }
        } else {
            if (objW1 == l99.a) {
                thH = null;
                while (true) {
                    objS = S();
                    if (objS instanceof z04) {
                        synchronized (objS) {
                            if (((z04) objS).b() == l99.e) {
                                v2Var = l99.d;
                            } else {
                                boolean zD2 = ((z04) objS).d();
                                if (obj == null) {
                                    if (thH == null) {
                                        thH = H(obj);
                                    }
                                    ((z04) objS).a(thH);
                                } else {
                                    if (thH == null) {
                                        thH = H(obj);
                                    }
                                    ((z04) objS).a(thH);
                                }
                                if (zD2) {
                                }
                                if (thC != null) {
                                    j0(((z04) objS).U, thC);
                                }
                                v2Var = l99.a;
                            }
                        }
                    } else if (objS instanceof hu3) {
                        if (thH == null) {
                            thH = H(obj);
                        }
                        hu3Var = (hu3) objS;
                        if (hu3Var.h()) {
                            objW0 = w0(objS, new hi1(thH, false));
                            if (objW0 != l99.a) {
                                ev2.i(objS, "Cannot happen in ");
                                return false;
                            }
                            if (objW0 != l99.c) {
                                objW1 = objW0;
                                break;
                            }
                        } else if (v0(hu3Var, thH)) {
                            v2Var = l99.a;
                        }
                    } else {
                        v2Var = l99.d;
                    }
                    objW1 = v2Var;
                    break;
                }
            }
            if (objW1 != l99.a) {
                if (objW1 == l99.d) {
                    return false;
                }
                d(objW1);
                return true;
            }
        }
        return true;
    }

    public final boolean u0(hu3 hu3Var, Object obj) {
        Object iu3Var = obj instanceof hu3 ? new iu3((hu3) obj) : obj;
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = X;
            f14 f14Var = this;
            hu3 hu3Var2 = hu3Var;
            if (unsafe.compareAndSwapObject(f14Var, j, hu3Var2, iu3Var)) {
                f14Var.k0(obj);
                f14Var.D(hu3Var2, obj);
                return true;
            }
            if (unsafe.getObjectVolatile(f14Var, j) != hu3Var2) {
                return false;
            }
            this = f14Var;
            hu3Var = hu3Var2;
        }
    }

    @Override // defpackage.t04
    public final mf2 v(boolean z, boolean z2, z83 z83Var) {
        return a0(z2, z ? new g04(z83Var) : new h04(z83Var));
    }

    public final boolean v0(hu3 hu3Var, Throwable th) {
        b45 b45VarO = O(hu3Var);
        if (b45VarO == null) {
            return false;
        }
        z04 z04Var = new z04(b45VarO, th);
        while (true) {
            U.getClass();
            Unsafe unsafe = fb0.a;
            long j = X;
            f14 f14Var = this;
            hu3 hu3Var2 = hu3Var;
            if (unsafe.compareAndSwapObject(f14Var, j, hu3Var2, z04Var)) {
                f14Var.j0(b45VarO, th);
                return true;
            }
            if (unsafe.getObjectVolatile(f14Var, j) != hu3Var2) {
                return false;
            }
            this = f14Var;
            hu3Var = hu3Var2;
        }
    }

    public void w(Throwable th) {
        u(th);
    }

    public final Object w0(Object obj, Object obj2) {
        if (!(obj instanceof hu3)) {
            return l99.a;
        }
        if (((obj instanceof cr2) || (obj instanceof w04)) && !(obj instanceof ra1) && !(obj2 instanceof hi1)) {
            return u0((hu3) obj, obj2) ? obj2 : l99.c;
        }
        hu3 hu3Var = (hu3) obj;
        b45 b45VarO = O(hu3Var);
        if (b45VarO == null) {
            return l99.c;
        }
        z04 z04Var = hu3Var instanceof z04 ? (z04) hu3Var : null;
        if (z04Var == null) {
            z04Var = new z04(b45VarO, null);
        }
        synchronized (z04Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = z04.V;
            if (atomicIntegerFieldUpdater.get(z04Var) == 1) {
                return l99.a;
            }
            atomicIntegerFieldUpdater.set(z04Var, 1);
            if (z04Var != hu3Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, hu3Var, z04Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != hu3Var) {
                        return l99.c;
                    }
                }
            }
            boolean zD = z04Var.d();
            hi1 hi1Var = obj2 instanceof hi1 ? (hi1) obj2 : null;
            if (hi1Var != null) {
                z04Var.a(hi1Var.a);
            }
            Throwable thC = zD ? null : z04Var.c();
            if (thC != null) {
                j0(b45VarO, thC);
            }
            ra1 ra1VarI0 = i0(b45VarO);
            if (ra1VarI0 != null && x0(z04Var, ra1VarI0, obj2)) {
                return l99.b;
            }
            b45VarO.c(new qd4(2), 2);
            ra1 ra1VarI1 = i0(b45VarO);
            return (ra1VarI1 == null || !x0(z04Var, ra1VarI1, obj2)) ? J(z04Var, obj2) : l99.b;
        }
    }

    public final boolean x0(z04 z04Var, ra1 ra1Var, Object obj) {
        while (u6a.f(ra1Var.b0, false, new y04(this, z04Var, ra1Var, obj)) == g45.U) {
            ra1Var = i0(ra1Var);
            if (ra1Var == null) {
                return false;
            }
        }
        return true;
    }

    public void X(ii1 ii1Var) {
        throw ii1Var;
    }

    public void d(Object obj) {
    }

    public void k0(Object obj) {
    }

    public void l0() {
    }
}
