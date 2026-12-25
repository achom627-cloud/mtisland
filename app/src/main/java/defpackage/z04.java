package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z04 implements hu3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater V = AtomicIntegerFieldUpdater.newUpdater(z04.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(z04.class, Object.class, "_rootCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X;
    public static final /* synthetic */ long Y;
    public static final /* synthetic */ long Z;
    public final b45 U;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    static {
        Unsafe unsafe = fb0.a;
        Z = unsafe.objectFieldOffset(z04.class.getDeclaredField("_rootCause$volatile"));
        X = AtomicReferenceFieldUpdater.newUpdater(z04.class, Object.class, "_exceptionsHolder$volatile");
        Y = unsafe.objectFieldOffset(z04.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public z04(b45 b45Var, Throwable th) {
        this.U = b45Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thC = c();
        if (thC == null) {
            g(th);
            return;
        }
        if (th == thC) {
            return;
        }
        Object objB = b();
        if (objB == null) {
            f(th);
            return;
        }
        if (!(objB instanceof Throwable)) {
            if (objB instanceof ArrayList) {
                ((ArrayList) objB).add(th);
                return;
            } else {
                ev2.i(objB, "State is ");
                return;
            }
        }
        if (th == objB) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objB);
        arrayList.add(th);
        f(arrayList);
    }

    public final Object b() {
        X.getClass();
        return fb0.a.getObjectVolatile(this, Y);
    }

    public final Throwable c() {
        W.getClass();
        return (Throwable) fb0.a.getObjectVolatile(this, Z);
    }

    public final boolean d() {
        return c() != null;
    }

    public final ArrayList e(Throwable th) {
        ArrayList arrayList;
        Object objB = b();
        if (objB == null) {
            arrayList = new ArrayList(4);
        } else if (objB instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objB);
            arrayList = arrayList2;
        } else {
            if (!(objB instanceof ArrayList)) {
                ev2.i(objB, "State is ");
                return null;
            }
            arrayList = (ArrayList) objB;
        }
        Throwable thC = c();
        if (thC != null) {
            arrayList.add(0, thC);
        }
        if (th != null && !th.equals(thC)) {
            arrayList.add(th);
        }
        f(l99.e);
        return arrayList;
    }

    public final void f(Object obj) {
        X.getClass();
        fb0.a.putObjectVolatile(this, Y, obj);
    }

    public final void g(Throwable th) {
        W.getClass();
        fb0.a.putObjectVolatile(this, Z, th);
    }

    @Override // defpackage.hu3
    public final boolean h() {
        return c() == null;
    }

    @Override // defpackage.hu3
    public final b45 i() {
        return this.U;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(d());
        sb.append(", completing=");
        sb.append(V.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(c());
        sb.append(", exceptions=");
        sb.append(b());
        sb.append(", list=");
        sb.append(this.U);
        sb.append(']');
        return sb.toString();
    }
}
