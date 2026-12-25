package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vw6 implements zz6, Map, l34 {
    public uw6 U;
    public final jw6 V;
    public final jw6 W;
    public final jw6 X;

    public vw6() {
        rk5 rk5Var = rk5.W;
        dw6 dw6VarJ = iw6.j();
        uw6 uw6Var = new uw6(dw6VarJ.g(), rk5Var);
        if (!(dw6VarJ instanceof oe3)) {
            uw6Var.b = new uw6(1L, rk5Var);
        }
        this.U = uw6Var;
        this.V = new jw6(this, 0);
        this.W = new jw6(this, 1);
        this.X = new jw6(this, 2);
    }

    public static final boolean a(vw6 vw6Var, uw6 uw6Var, int i, rk5 rk5Var) {
        boolean z;
        synchronized (qs9.a) {
            int i2 = uw6Var.d;
            if (i2 == i) {
                uw6Var.c = rk5Var;
                z = true;
                uw6Var.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.zz6
    public final c07 b() {
        return this.U;
    }

    @Override // java.util.Map
    public final void clear() {
        dw6 dw6VarJ;
        uw6 uw6Var = this.U;
        uw6Var.getClass();
        uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
        rk5 rk5Var = rk5.W;
        if (rk5Var != uw6Var2.c) {
            uw6 uw6Var3 = this.U;
            uw6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                uw6 uw6Var4 = (uw6) iw6.w(uw6Var3, this, dw6VarJ);
                synchronized (qs9.a) {
                    uw6Var4.c = rk5Var;
                    uw6Var4.d++;
                }
            }
            iw6.n(dw6VarJ, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return d().c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return d().c.containsValue(obj);
    }

    public final uw6 d() {
        uw6 uw6Var = this.U;
        uw6Var.getClass();
        return (uw6) iw6.t(uw6Var, this);
    }

    @Override // defpackage.zz6
    public final void e(c07 c07Var) {
        c07Var.getClass();
        this.U = (uw6) c07Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.V;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return d().c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return d().c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.W;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        rk5 rk5Var;
        int i;
        Object objPut;
        dw6 dw6VarJ;
        boolean zA;
        do {
            synchronized (qs9.a) {
                uw6 uw6Var = this.U;
                uw6Var.getClass();
                uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                rk5Var = uw6Var2.c;
                i = uw6Var2.d;
            }
            rk5Var.getClass();
            tk5 tk5VarB = rk5Var.b();
            objPut = tk5VarB.put(obj, obj2);
            rk5 rk5VarB = tk5VarB.b();
            if (oz3.d(rk5VarB, rk5Var)) {
                break;
            }
            uw6 uw6Var3 = this.U;
            uw6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zA = a(this, (uw6) iw6.w(uw6Var3, this, dw6VarJ), i, rk5VarB);
            }
            iw6.n(dw6VarJ, this);
        } while (!zA);
        return objPut;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        rk5 rk5Var;
        int i;
        dw6 dw6VarJ;
        boolean zA;
        do {
            synchronized (qs9.a) {
                uw6 uw6Var = this.U;
                uw6Var.getClass();
                uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                rk5Var = uw6Var2.c;
                i = uw6Var2.d;
            }
            rk5Var.getClass();
            tk5 tk5VarB = rk5Var.b();
            tk5VarB.putAll(map);
            rk5 rk5VarB = tk5VarB.b();
            if (oz3.d(rk5VarB, rk5Var)) {
                return;
            }
            uw6 uw6Var3 = this.U;
            uw6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zA = a(this, (uw6) iw6.w(uw6Var3, this, dw6VarJ), i, rk5VarB);
            }
            iw6.n(dw6VarJ, this);
        } while (!zA);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        rk5 rk5Var;
        int i;
        V vRemove;
        dw6 dw6VarJ;
        boolean zA;
        do {
            synchronized (qs9.a) {
                uw6 uw6Var = this.U;
                uw6Var.getClass();
                uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                rk5Var = uw6Var2.c;
                i = uw6Var2.d;
            }
            rk5Var.getClass();
            tk5 tk5VarB = rk5Var.b();
            vRemove = tk5VarB.remove(obj);
            rk5 rk5VarB = tk5VarB.b();
            if (oz3.d(rk5VarB, rk5Var)) {
                break;
            }
            uw6 uw6Var3 = this.U;
            uw6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zA = a(this, (uw6) iw6.w(uw6Var3, this, dw6VarJ), i, rk5VarB);
            }
            iw6.n(dw6VarJ, this);
        } while (!zA);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        rk5 rk5Var = d().c;
        rk5Var.getClass();
        return rk5Var.V;
    }

    public final String toString() {
        uw6 uw6Var = this.U;
        uw6Var.getClass();
        return "SnapshotStateMap(value=" + ((uw6) iw6.h(uw6Var)).c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.X;
    }
}
