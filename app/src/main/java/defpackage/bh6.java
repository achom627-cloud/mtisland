package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bh6 implements rl0, ch6, dw7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Z = AtomicReferenceFieldUpdater.newUpdater(bh6.class, Object.class, "state$volatile");
    public static final /* synthetic */ long a0 = fb0.a.objectFieldOffset(bh6.class.getDeclaredField("state$volatile"));
    public final xq1 U;
    public Object W;
    private volatile /* synthetic */ Object state$volatile = lr9.a;
    public ArrayList V = new ArrayList(2);
    public int X = -1;
    public Object Y = lr9.d;

    public bh6(xq1 xq1Var) {
        this.U = xq1Var;
    }

    @Override // defpackage.rl0
    public final void a(Throwable th) {
        bh6 bh6Var;
        while (true) {
            Z.getClass();
            Unsafe unsafe = fb0.a;
            long j = a0;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == lr9.b) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = fb0.a;
                bh6Var = this;
                if (unsafe2.compareAndSwapObject(bh6Var, a0, objectVolatile, lr9.c)) {
                    ArrayList arrayList = bh6Var.V;
                    if (arrayList == null) {
                        return;
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((zg6) obj).a();
                    }
                    bh6Var.Y = lr9.d;
                    bh6Var.V = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(bh6Var, j) != objectVolatile) {
                    break;
                } else {
                    this = bh6Var;
                }
            }
            this = bh6Var;
        }
    }

    @Override // defpackage.dw7
    public final void b(og6 og6Var, int i) {
        this.W = og6Var;
        this.X = i;
    }

    public final void c(zg6 zg6Var) {
        ArrayList arrayList = this.V;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zg6 zg6Var2 = (zg6) obj;
            if (zg6Var2 != zg6Var) {
                zg6Var2.a();
            }
        }
        Z.getClass();
        fb0.a.putObjectVolatile(this, a0, lr9.b);
        this.Y = lr9.d;
        this.V = null;
    }

    public final Object d(sp1 sp1Var) {
        Z.getClass();
        Object objectVolatile = fb0.a.getObjectVolatile(this, a0);
        objectVolatile.getClass();
        zg6 zg6Var = (zg6) objectVolatile;
        Object obj = this.Y;
        c(zg6Var);
        o93 o93Var = zg6Var.c;
        Object obj2 = zg6Var.a;
        Object obj3 = zg6Var.d;
        Object objH = o93Var.h(obj2, obj3, obj);
        rp1 rp1Var = zg6Var.e;
        return obj3 == lr9.e ? ((z83) rp1Var).n(sp1Var) : ((n93) rp1Var).k(objH, sp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(sp1 sp1Var) {
        ah6 ah6Var;
        if (sp1Var instanceof ah6) {
            ah6Var = (ah6) sp1Var;
            int i = ah6Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ah6Var.Z = i - Integer.MIN_VALUE;
            } else {
                ah6Var = new ah6(this, sp1Var);
            }
        } else {
            ah6Var = new ah6(this, sp1Var);
        }
        Object obj = ah6Var.X;
        int i2 = ah6Var.Z;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            ah6Var.Z = 1;
            if (l(ah6Var) != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ah6Var.Z = 2;
        Object objD = d(ah6Var);
        return objD == hr1Var ? hr1Var : objD;
    }

    public final zg6 f(Object obj) {
        ArrayList arrayList = this.V;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (((zg6) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        zg6 zg6Var = (zg6) obj2;
        if (zg6Var != null) {
            return zg6Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(gh5 gh5Var, n93 n93Var) {
        i(new zg6(this, gh5Var.V, (o93) gh5Var.W, (o93) gh5Var.X, null, (e67) n93Var, (o93) gh5Var.Y), false);
    }

    public final boolean h() {
        Z.getClass();
        return fb0.a.getObjectVolatile(this, a0) instanceof zg6;
    }

    public final void i(zg6 zg6Var, boolean z) {
        Object obj = zg6Var.a;
        Z.getClass();
        Unsafe unsafe = fb0.a;
        long j = a0;
        if (unsafe.getObjectVolatile(this, j) instanceof zg6) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.V;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((zg6) obj2).a == obj) {
                        e83.t(obj, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        zg6Var.b.h(obj, this, zg6Var.d);
        if (this.Y != lr9.d) {
            fb0.a.putObjectVolatile(this, j, zg6Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.V;
            arrayList2.getClass();
            arrayList2.add(zg6Var);
        }
        zg6Var.g = this.W;
        zg6Var.h = this.X;
        this.W = null;
        this.X = -1;
    }

    public final boolean j(Object obj, Object obj2) {
        return k(obj, obj2) == 0;
    }

    public final int k(Object obj, Object obj2) {
        bh6 bh6Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Z.getClass();
            Unsafe unsafe3 = fb0.a;
            long j = a0;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof ul0) {
                zg6 zg6VarF = this.f(obj);
                if (zg6VarF != null) {
                    o93 o93Var = zg6VarF.f;
                    o93 o93Var2 = o93Var != null ? (o93) o93Var.h(this, zg6VarF.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = fb0.a;
                        bh6Var = this;
                        if (unsafe4.compareAndSwapObject(bh6Var, a0, objectVolatile, zg6VarF)) {
                            ul0 ul0Var = (ul0) objectVolatile;
                            bh6Var.Y = obj2;
                            v2 v2VarP = ul0Var.p(mm7.a, o93Var2);
                            if (v2VarP == null) {
                                bh6Var.Y = lr9.d;
                                return 2;
                            }
                            ul0Var.t(v2VarP);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(bh6Var, j) != objectVolatile) {
                            break;
                        }
                        this = bh6Var;
                    }
                } else {
                    continue;
                }
            } else {
                bh6Var = this;
                if (oz3.d(objectVolatile, lr9.b) || (objectVolatile instanceof zg6)) {
                    return 3;
                }
                if (oz3.d(objectVolatile, lr9.c)) {
                    return 2;
                }
                if (oz3.d(objectVolatile, lr9.a)) {
                    List listK = qz8.k(obj);
                    do {
                        unsafe2 = fb0.a;
                        if (unsafe2.compareAndSwapObject(bh6Var, a0, objectVolatile, listK)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(bh6Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        ev2.i(objectVolatile, "Unexpected state: ");
                        return 0;
                    }
                    ArrayList arrayListV = df1.V((Collection) objectVolatile, obj);
                    do {
                        unsafe = fb0.a;
                        if (unsafe.compareAndSwapObject(bh6Var, a0, objectVolatile, arrayListV)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(bh6Var, j) == objectVolatile);
                }
            }
            this = bh6Var;
        }
    }

    public final Object l(ah6 ah6Var) {
        mm7 mm7Var;
        wl0 wl0Var;
        Unsafe unsafe;
        wl0 wl0Var2 = new wl0(1, o6a.c(ah6Var));
        wl0Var2.x();
        loop0: while (true) {
            Z.getClass();
            Unsafe unsafe2 = fb0.a;
            long j = a0;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            mm7Var = mm7.a;
            wl0 wl0Var3 = wl0Var2;
            v2 v2Var = lr9.a;
            if (objectVolatile == v2Var) {
                wl0 wl0Var4 = wl0Var3;
                while (true) {
                    Unsafe unsafe3 = fb0.a;
                    wl0Var = wl0Var4;
                    if (unsafe3.compareAndSwapObject(this, a0, objectVolatile, wl0Var4)) {
                        wl0Var.A(this);
                        break loop0;
                    }
                    if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                        break;
                    }
                    wl0Var4 = wl0Var;
                }
                wl0Var2 = wl0Var;
            } else {
                wl0Var = wl0Var3;
                if (!(objectVolatile instanceof List)) {
                    if (!(objectVolatile instanceof zg6)) {
                        ev2.i(objectVolatile, "unexpected state: ");
                        return null;
                    }
                    zg6 zg6Var = (zg6) objectVolatile;
                    Object obj = this.Y;
                    o93 o93Var = zg6Var.f;
                    wl0Var.l(mm7Var, o93Var != null ? (o93) o93Var.h(this, zg6Var.d, obj) : null);
                    break;
                }
                do {
                    unsafe = fb0.a;
                    if (unsafe.compareAndSwapObject(this, a0, objectVolatile, v2Var)) {
                        Iterator it = ((Iterable) objectVolatile).iterator();
                        while (it.hasNext()) {
                            zg6 zg6VarF = f(it.next());
                            zg6VarF.getClass();
                            zg6VarF.g = null;
                            zg6VarF.h = -1;
                            i(zg6VarF, true);
                        }
                        break;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                wl0Var2 = wl0Var;
            }
        }
        Object objV = wl0Var.v();
        return objV == hr1.U ? objV : mm7Var;
    }
}
