package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f83 implements AutoCloseable, k46 {
    public final t17 U;
    public final d83 V;
    public final ie5 W = new ie5(le5.b);
    public final LinkedHashMap X;
    public final Set Y;
    public final e83 Z;

    public f83(t17 t17Var, d83 d83Var) {
        this.U = t17Var;
        this.V = d83Var;
        jl4 jl4Var = t17Var.Y;
        LinkedHashMap linkedHashMap = new LinkedHashMap(xl4.d(jl4Var.c0));
        Iterator it = jl4Var.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            int i = ((u17) entry.getKey()).a;
            if (t17Var.g(i) == null) {
                ev2.r("Required value was null.");
                throw null;
            }
            t17Var.h(i).getClass();
            throw null;
        }
        this.X = linkedHashMap;
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList(ye1.r(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            sk0 sk0VarG = this.U.g(((u17) it2.next()).a);
            if (sk0VarG == null) {
                ev2.r("Required value was null.");
                throw null;
            }
            arrayList.add(sk0VarG);
        }
        this.Y = df1.r0(arrayList);
        this.Z = new e83();
    }

    @Override // defpackage.k46
    public final void F(z46 z46Var, long j, long j2) throws Throwable {
        z46Var.getClass();
        l83 l83Var = new l83(z46Var, j, j2, this.Y);
        this.W.m(j, j2, j, l83Var.d);
        pd4 pd4Var = l83Var.e;
        int iB = pd4Var.b();
        for (int i = 0; i < iB; i++) {
            j83 j83Var = (j83) pd4Var.get(i);
            Object obj = this.X.get(new u17(j83Var.c));
            if (obj == null) {
                ev2.r("Required value was null.");
                return;
            }
            Object obj2 = ((Map) obj).get(new je5(j83Var.d));
            if (obj2 == null) {
                ev2.r("Required value was null.");
                return;
            }
            ie5 ie5Var = (ie5) obj2;
            ie5Var.m(j, j2, j2, j83Var);
            if (!z46Var.U().keySet().contains(new u17(j83Var.c))) {
                ie5Var.g(l83Var.a);
            }
        }
        g83 g83Var = new g83(l83Var);
        this.Z.getClass();
        if (!z46Var.d0()) {
            this.V.g(z46Var.g());
        }
        g83Var.g();
    }

    @Override // defpackage.k46
    public final void I(z46 z46Var, long j, y46 y46Var) {
        this.W.h(j, new oe5(10));
        if (y46Var.Q()) {
            return;
        }
        Iterator it = z46Var.U().keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.X.get(new u17(((u17) it.next()).a));
            if (map != null) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    ((ie5) it2.next()).g(j);
                }
            }
        }
    }

    @Override // defpackage.k46
    public final void Q(z46 z46Var, long j, se seVar) {
        this.W.h(j, seVar);
    }

    @Override // defpackage.k46
    public final void R(m46 m46Var) {
        m46Var.getClass();
        this.V.g(m46Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.V.close();
        this.W.close();
        Iterator it = this.X.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((ie5) it2.next()).close();
            }
        }
    }

    @Override // defpackage.k46
    public final void m(z46 z46Var, long j, int i, int i2) {
        Map map = (Map) this.X.get(new u17(i));
        if (map == null) {
            return;
        }
        if (this.U.h(i) == null) {
            ev2.r("Required value was null.");
        } else {
            if (!map.containsKey(new je5(i2))) {
                ev2.r("Check failed.");
                return;
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((ie5) it.next()).g(j);
            }
        }
    }
}
