package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zu7 implements so7 {
    public final HashSet U;
    public final tp7 Y;
    public final oi0 Z;
    public final oi0 a0;
    public final HashSet c0;
    public final HashMap d0;
    public final h56 e0;
    public final h56 f0;
    public final HashMap V = new HashMap();
    public final HashMap W = new HashMap();
    public final HashMap X = new HashMap();
    public final rg0 b0 = new rg0(this);

    public zu7(oi0 oi0Var, oi0 oi0Var2, HashSet hashSet, tp7 tp7Var, b66 b66Var) {
        this.Z = oi0Var;
        this.a0 = oi0Var2;
        this.Y = tp7Var;
        this.U = hashSet;
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            to7 to7Var = (to7) it.next();
            map.put(to7Var, to7Var.o(oi0Var.m(), null, to7Var.g(true, tp7Var)));
        }
        this.d0 = map;
        HashSet hashSet2 = new HashSet(map.values());
        this.c0 = hashSet2;
        this.e0 = new h56(oi0Var, hashSet2);
        if (this.a0 != null) {
            this.f0 = new h56(this.a0, hashSet2);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            to7 to7Var2 = (to7) it2.next();
            this.X.put(to7Var2, Boolean.FALSE);
            this.W.put(to7Var2, new yu7(oi0Var, this, b66Var));
        }
    }

    public static void u(g57 g57Var, db2 db2Var, jm6 jm6Var) {
        g57Var.d();
        try {
            saa.a();
            g57Var.a();
            f57 f57Var = g57Var.l;
            Objects.requireNonNull(f57Var);
            f57Var.g(db2Var, new b57(f57Var, 0));
        } catch (cb2 unused) {
            hm6 hm6Var = jm6Var.f;
            if (hm6Var != null) {
                hm6Var.a(jm6Var);
            }
        }
    }

    public static db2 v(to7 to7Var) {
        List listB = to7Var instanceof es3 ? to7Var.o.b() : Collections.unmodifiableList(to7Var.o.g.a);
        bj9.f(null, listB.size() <= 1);
        if (listB.size() == 1) {
            return (db2) listB.get(0);
        }
        return null;
    }

    @Override // defpackage.so7
    public final void e(to7 to7Var) {
        db2 db2VarV;
        saa.a();
        g57 g57Var = (g57) this.V.get(to7Var);
        Objects.requireNonNull(g57Var);
        if (x(to7Var) && (db2VarV = v(to7Var)) != null) {
            u(g57Var, db2VarV, to7Var.o);
        }
    }

    @Override // defpackage.so7
    public final void n(to7 to7Var) {
        saa.a();
        if (x(to7Var)) {
            return;
        }
        this.X.put(to7Var, Boolean.TRUE);
        db2 db2VarV = v(to7Var);
        if (db2VarV != null) {
            g57 g57Var = (g57) this.V.get(to7Var);
            Objects.requireNonNull(g57Var);
            u(g57Var, db2VarV, to7Var.o);
        }
    }

    @Override // defpackage.so7
    public final void p(to7 to7Var) {
        saa.a();
        if (x(to7Var)) {
            this.X.put(to7Var, Boolean.FALSE);
            g57 g57Var = (g57) this.V.get(to7Var);
            Objects.requireNonNull(g57Var);
            saa.a();
            g57Var.a();
            g57Var.l.a();
        }
    }

    @Override // defpackage.so7
    public final void r(to7 to7Var) {
        saa.a();
        if (x(to7Var)) {
            g57 g57Var = (g57) this.V.get(to7Var);
            Objects.requireNonNull(g57Var);
            db2 db2VarV = v(to7Var);
            if (db2VarV != null) {
                u(g57Var, db2VarV, to7Var.o);
                return;
            }
            saa.a();
            g57Var.a();
            g57Var.l.a();
        }
    }

    public final zw t(to7 to7Var, h56 h56Var, oi0 oi0Var, g57 g57Var, int i, boolean z) {
        int i2;
        int iK = oi0Var.b().k(i);
        boolean zE = uh7.e(g57Var.b);
        qp7 qp7Var = (qp7) this.d0.get(to7Var);
        Objects.requireNonNull(qp7Var);
        ls5 ls5VarB = h56Var.b(qp7Var, g57Var.d, uh7.b(g57Var.b), z);
        Rect rect = ls5VarB.a;
        Size size = ls5VarB.b;
        int i3 = uh7.i((g57Var.i + oi0Var.b().k(((os3) to7Var.h).z(0))) - iK);
        boolean zN = to7Var.n(oi0Var) ^ zE;
        if (to7Var instanceof zs5) {
            i2 = 1;
        } else {
            i2 = to7Var instanceof es3 ? 4 : 2;
        }
        return new zw(UUID.randomUUID(), i2, to7Var instanceof es3 ? 256 : 34, rect, uh7.g(i3, size), i3, zN);
    }

    public final HashMap w(g57 g57Var, boolean z) {
        HashMap map = new HashMap();
        for (to7 to7Var : this.U) {
            qp7 qp7Var = (qp7) this.d0.get(to7Var);
            Objects.requireNonNull(qp7Var);
            Size size = this.e0.b(qp7Var, g57Var.d, uh7.b(g57Var.b), z).c;
            map.put(to7Var, size);
            cba.b("VirtualCameraAdapter", "Selected child size: " + size + ", useCase: " + to7Var);
        }
        return map;
    }

    public final boolean x(to7 to7Var) {
        Boolean bool = (Boolean) this.X.get(to7Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    public final void y(HashMap map, HashMap map2) {
        HashMap map3 = this.V;
        map3.clear();
        map3.putAll(map);
        for (Map.Entry entry : map3.entrySet()) {
            to7 to7Var = (to7) entry.getKey();
            g57 g57Var = (g57) entry.getValue();
            to7Var.B(g57Var.d);
            to7Var.A(g57Var.b);
            uw uwVarB = g57Var.g.b();
            Size size = (Size) map2.get(to7Var);
            if (size != null) {
                uwVarB.d = size;
            }
            to7Var.E(uwVarB.a(), null);
            to7Var.r();
        }
    }
}
