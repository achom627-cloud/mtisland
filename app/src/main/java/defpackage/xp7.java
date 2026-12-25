package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xp7 {
    public final cj0 a;
    public final lh0 b;
    public final ds1 c;
    public final f18 d;
    public final hj4 e;
    public final bk0 f;
    public final ix5 g;
    public final ix5 h;
    public final ol0 i;
    public final zh0 j;
    public final Object k;
    public final LinkedHashSet l;
    public final LinkedHashSet m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final LinkedHashSet q;
    public final or4 r;
    public final u47 s;
    public final x8a t;
    public final y97 u;
    public volatile dv1 v;
    public final ArrayList w;
    public final Set x;

    public xp7(cj0 cj0Var, lh0 lh0Var, ds1 ds1Var, f18 f18Var, hj4 hj4Var, Set set, we0 we0Var, bk0 bk0Var, pb2 pb2Var, ix5 ix5Var, ix5 ix5Var2, yr2 yr2Var, bj0 bj0Var, ol0 ol0Var, zh0 zh0Var, Context context, cf2 cf2Var) {
        lh0Var.getClass();
        f18Var.getClass();
        hj4Var.getClass();
        set.getClass();
        we0Var.getClass();
        bk0Var.getClass();
        pb2Var.getClass();
        ix5Var.getClass();
        ix5Var2.getClass();
        yr2Var.getClass();
        bj0Var.getClass();
        zh0Var.getClass();
        this.a = cj0Var;
        this.b = lh0Var;
        this.c = ds1Var;
        this.d = f18Var;
        this.e = hj4Var;
        this.f = bk0Var;
        this.g = pb2Var;
        this.h = ix5Var2;
        this.i = ol0Var;
        this.j = zh0Var;
        this.k = new Object();
        this.l = new LinkedHashSet();
        this.m = new LinkedHashSet();
        this.o = true;
        this.p = true;
        this.q = new LinkedHashSet();
        this.r = new or4(bj0Var, new nr4(), cf2Var);
        vi0 vi0Var = bj0Var.b;
        this.s = new u47(context, vi0Var, yr2Var, py2.j);
        this.t = new x8a(vi0Var);
        this.u = new y97(8, this);
        this.w = new ArrayList();
        Set setQ0 = df1.q0(set);
        setQ0.add(we0Var);
        this.x = setQ0;
    }

    public final void a(to7 to7Var) {
        to7Var.getClass();
        synchronized (this.k) {
            if (this.m.add(to7Var)) {
                l();
            }
        }
    }

    public final boolean b(LinkedHashSet linkedHashSet) {
        if (((Boolean) this.i.U.c(ol0.f0, Boolean.TRUE)).booleanValue() && !this.l.contains(this.r) && j(linkedHashSet)) {
            c();
            return true;
        }
        if (!linkedHashSet.contains(this.r) || j(linkedHashSet)) {
            return false;
        }
        or4 or4Var = this.r;
        or4Var.getClass();
        synchronized (this.k) {
            if (this.m.remove(or4Var)) {
                l();
            }
        }
        g(qz8.k(or4Var));
        or4Var.C((oi0) this.g.get());
        return true;
    }

    public final void c() {
        oi0 oi0Var = (oi0) this.g.get();
        or4 or4Var = this.r;
        or4Var.b(oi0Var, null, null, null);
        or4Var.E(gx.a(pr4.a).a(), null);
        d(qz8.k(or4Var));
        a(or4Var);
    }

    public final void d(List list) {
        synchronized (this.k) {
            if (list.isEmpty()) {
                if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "Attach [] from " + this + " (Ignored)");
                }
                return;
            }
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "Attaching " + list + " from " + this);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!this.l.contains((to7) obj)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                ((to7) obj2).v();
            }
            if (this.l.addAll(list) && !b(df1.L(this.l, this.m))) {
                n();
                this.e.a(df1.m0(this.l));
                k(this.l);
            }
            if (this.o) {
                int size2 = arrayList.size();
                while (i < size2) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ((to7) obj3).t();
                }
            } else {
                this.q.addAll(arrayList);
            }
        }
    }

    public final Object e(e67 e67Var) {
        List listM0;
        synchronized (this.k) {
            f();
            this.r.z();
            listM0 = df1.m0(this.w);
        }
        Object objB = y4a.b(listM0, e67Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public final void f() {
        t04 t04VarA;
        yo7 yo7VarH = h();
        this.v = null;
        lh0 lh0Var = this.b;
        mi0 mi0Var = (mi0) this.h.get();
        lh0Var.getClass();
        mi0Var.getClass();
        synchronized (lh0Var.b) {
            try {
                if (lh0Var.f) {
                    ArrayList arrayList = lh0Var.d;
                    vi0 vi0Var = (vi0) aaa.e(mi0Var, m26.a(vi0.class));
                    String str = vi0Var != null ? ((if0) vi0Var).U : null;
                    ii0 ii0Var = str != null ? new ii0(str) : null;
                    if (ii0Var == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.remove(ii0Var.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yo7VarH != null) {
            int i = 3;
            if (yo7VarH.h.a()) {
                yo7VarH.c.close();
                t04VarA = t7a.e(yo7VarH.b.e, null, null, new yk3(null, yo7VarH), 3);
            } else {
                t04VarA = z19.a(mm7.a);
            }
            this.w.add(t04VarA);
            t04VarA.b0(new yj7(i, this, t04VarA));
        }
        synchronized (this.k) {
        }
    }

    public final void g(List list) {
        synchronized (this.k) {
            if (list.isEmpty()) {
                if (cba.f("CXCP", 5)) {
                    Log.w("CXCP", "Detaching [] from " + this + " (Ignored)");
                }
                return;
            }
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "Detaching " + list + " from " + this);
            }
            this.m.removeAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                to7 to7Var = (to7) it.next();
                if (this.l.contains(to7Var)) {
                    to7Var.w();
                }
            }
            if (this.l.removeAll(list)) {
                if (b(df1.L(this.l, this.m))) {
                    return;
                }
                if (this.l.isEmpty()) {
                    this.d.e(false);
                    this.e.a(kr2.U);
                } else {
                    n();
                    this.e.a(df1.m0(this.l));
                }
                k(this.l);
            }
            this.q.removeAll(list);
        }
    }

    public final yo7 h() {
        dv1 dv1Var = this.v;
        if (dv1Var != null) {
            return (yo7) dv1Var.m.get();
        }
        return null;
    }

    public final int i() {
        int i;
        synchronized (this.k) {
            lh0 lh0Var = this.b;
            synchronized (lh0Var.b) {
                i = lh0Var.e;
            }
            return i == 2 ? 1 : 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [int] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [int] */
    /* JADX WARN: Type inference failed for: r6v21, types: [int] */
    /* JADX WARN: Type inference failed for: r6v23, types: [int] */
    public final boolean j(LinkedHashSet linkedHashSet) {
        boolean z;
        u47 u47Var;
        boolean z2;
        ?? r22;
        int i;
        qp7 qp7Var;
        ?? r0;
        List listK;
        if (((Boolean) this.i.U.c(ol0.f0, Boolean.TRUE)).booleanValue() && !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                to7 to7Var = (to7) it.next();
                or4 or4Var = this.r;
                if (!oz3.d(to7Var, or4Var)) {
                    List listB = to7Var.o.b();
                    listB.getClass();
                    if (!listB.isEmpty()) {
                        ?? arrayList = new ArrayList();
                        for (Object obj : this.l) {
                            if (!oz3.d((to7) obj, or4Var)) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty() && !arrayList.isEmpty()) {
                            im6 im6Var = new im6();
                            int size = arrayList.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                im6Var.a(((to7) obj2).o);
                            }
                            jm6 jm6VarB = im6Var.b();
                            List listUnmodifiableList = Collections.unmodifiableList(jm6VarB.g.a);
                            listUnmodifiableList.getClass();
                            List listB2 = jm6VarB.b();
                            listB2.getClass();
                            if (!listB2.isEmpty()) {
                                if (listB2.isEmpty()) {
                                    z = true;
                                    break;
                                }
                                Iterator it2 = listB2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z = true;
                                        break;
                                    }
                                    if (!oz3.d(((db2) it2.next()).j, MediaCodec.class)) {
                                        z = false;
                                        break;
                                    }
                                }
                                boolean zIsEmpty = listUnmodifiableList.isEmpty();
                                if (!z && !zIsEmpty) {
                                    break;
                                }
                                if (or4Var.c() == null) {
                                    or4Var.E(gx.a(pr4.a).a(), null);
                                }
                                ArrayList arrayList2 = new ArrayList();
                                int size2 = arrayList.size();
                                int i3 = 0;
                                while (true) {
                                    u47Var = this.s;
                                    if (i3 >= size2) {
                                        z2 = true;
                                        r22 = 0;
                                        break;
                                    }
                                    Object obj3 = arrayList.get(i3);
                                    i3++;
                                    to7 to7Var2 = (to7) obj3;
                                    Size sizeC = to7Var2.c();
                                    gx gxVar = to7Var2.i;
                                    if (sizeC == null || gxVar == null) {
                                        z2 = true;
                                        r22 = 0;
                                        if (cba.f("CXCP", 5)) {
                                            Log.w("CXCP", "Invalid surface resolution or stream spec is found.");
                                        }
                                        arrayList2.clear();
                                        break;
                                    }
                                    z47 z47VarP = u47Var.p(i(), to7Var2.h.t(), sizeC, to7Var2.h.l());
                                    int iT = to7Var2.h.t();
                                    ul2 ul2Var = gxVar.c;
                                    if (to7Var2 instanceof y17) {
                                        qp7 qp7Var2 = ((y17) to7Var2).h;
                                        qp7Var2.getClass();
                                        listK = (List) ((z17) qp7Var2).h(z17.V);
                                        listK.getClass();
                                    } else {
                                        listK = qz8.k(to7Var2.h.m());
                                    }
                                    List list = listK;
                                    zl1 zl1VarE = gxVar.f;
                                    if (zl1VarE == null) {
                                        zl1VarE = zx4.e();
                                    }
                                    zl1 zl1Var = zl1VarE;
                                    int i4 = gxVar.d;
                                    Range range = gxVar.e;
                                    Boolean bool = (Boolean) to7Var2.h.c(qp7.J, Boolean.FALSE);
                                    Objects.requireNonNull(bool);
                                    arrayList2.add(new xv(z47VarP, iT, sizeC, ul2Var, list, zl1Var, i4, range, bool.booleanValue(), to7Var2.h.p(sizeC)));
                                }
                                if (arrayList2.isEmpty()) {
                                    r0 = r22;
                                } else {
                                    ArrayList arrayList3 = new ArrayList();
                                    int size3 = arrayList.size();
                                    ?? r6 = r22;
                                    while (r6 < size3) {
                                        Object obj4 = arrayList.get(r6);
                                        r6++;
                                        to7 to7Var3 = (to7) obj4;
                                        List<db2> listB3 = to7Var3.o.b();
                                        listB3.getClass();
                                        for (db2 db2Var : listB3) {
                                            int i5 = i();
                                            int iT2 = to7Var3.h.t();
                                            Size size4 = db2Var.h;
                                            size4.getClass();
                                            arrayList3.add(u47Var.p(i5, iT2, size4, to7Var3.h.l()));
                                        }
                                    }
                                    int i6 = i();
                                    Iterator it3 = this.t.r(arrayList2, qz8.k(or4Var.h), qz8.k(Integer.valueOf((int) r22))).entrySet().iterator();
                                    do {
                                        if (!it3.hasNext()) {
                                            i = 8;
                                            break;
                                        }
                                        i = 10;
                                    } while (((ul2) ((Map.Entry) it3.next()).getValue()).b != 10);
                                    int i7 = i;
                                    boolean zA = bg8.a(arrayList);
                                    lt7 lt7VarC = bg8.c(arrayList, new wa7(14));
                                    ArrayList arrayList4 = new ArrayList();
                                    int size5 = arrayList.size();
                                    ?? r7 = r22;
                                    while (r7 < size5) {
                                        Object obj5 = arrayList.get(r7);
                                        r7++;
                                        if (obj5 instanceof es3) {
                                            arrayList4.add(obj5);
                                        }
                                    }
                                    es3 es3Var = (es3) df1.H(arrayList4);
                                    ?? r28 = (es3Var == null || (qp7Var = es3Var.h) == null || qp7Var.t() != 4101) ? r22 : z2;
                                    Range range2 = gx.h;
                                    range2.getClass();
                                    t47 t47Var = new t47(i6, i7, zA, lt7VarC, r28, false, false, false, range2, false);
                                    ArrayList arrayList5 = new ArrayList();
                                    arrayList5.addAll(arrayList3);
                                    int i8 = i();
                                    int iT3 = or4Var.h.t();
                                    Size sizeC2 = or4Var.c();
                                    sizeC2.getClass();
                                    arrayList5.add(u47Var.p(i8, iT3, sizeC2, or4Var.h.l()));
                                    kr2 kr2Var = kr2.U;
                                    boolean zA2 = this.s.a(t47Var, arrayList5, lr2.U, kr2Var, kr2Var);
                                    r0 = zA2;
                                    if (cba.f("CXCP", 3)) {
                                        Log.d("CXCP", "Combination of " + arrayList3 + " + " + or4Var + " is supported: " + zA2);
                                        r0 = zA2;
                                    }
                                }
                                return r0 != 0 ? z2 : r22;
                            }
                            break;
                        }
                        break;
                        break;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(LinkedHashSet linkedHashSet) {
        f();
        List listM0 = df1.m0(linkedHashSet);
        Object[] objArr = 0;
        if (listM0.isEmpty()) {
            for (wo7 wo7Var : this.x) {
                wo7Var.b(null);
                wo7Var.reset();
            }
            return;
        }
        if (!this.o) {
            Iterator it = this.x.iterator();
            while (it.hasNext()) {
                ((wo7) it.next()).b(null);
            }
        }
        qg3 qg3Var = new qg3(this.f);
        synchronized (this.k) {
        }
        lm6 lm6Var = new lm6(listM0, this.p);
        zh0 zh0Var = this.j;
        y97 y97Var = this.u;
        synchronized (this.k) {
        }
        zh0Var.getClass();
        y97Var.getClass();
        vo7 vo7Var = new vo7(y97Var, qg3Var, lm6Var, new g77(new sm5(12, lm6Var, zh0Var, qg3Var)));
        if (!this.o) {
            lh0 lh0Var = this.b;
            mi0 mi0Var = (mi0) this.h.get();
            lh0Var.getClass();
            mi0Var.getClass();
            synchronized (lh0Var.b) {
                try {
                    if (lh0Var.f) {
                        ArrayList arrayList = lh0Var.d;
                        vi0 vi0Var = (vi0) aaa.e(mi0Var, m26.a(vi0.class));
                        String str = vi0Var != null ? ((if0) vi0Var).U : null;
                        ii0 ii0Var = str != null ? new ii0(str) : null;
                        if (ii0Var == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(ii0Var.a);
                        synchronized (lh0Var.b) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        ds1 ds1Var = this.c;
        this.v = new dv1((av1) ds1Var.V, (bv1) ds1Var.W, vo7Var);
        yo7 yo7VarH = h();
        if (yo7VarH == null) {
            ev2.r("Required value was null.");
            return;
        }
        t7a.e(yo7VarH.b.e, null, null, new i7((rp1) (objArr == true ? 1 : 0), (Object) yo7VarH, 21), 3);
        Iterator it2 = this.x.iterator();
        while (it2.hasNext()) {
            ((wo7) it2.next()).b(yo7VarH.c);
        }
        t7a.e(yo7VarH.b.e, null, null, new o5((rp1) null, yo7VarH, this.n), 3);
        m(df1.L(this.l, this.m));
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Notifying " + this.q + " camera control ready");
        }
        Iterator it3 = this.q.iterator();
        while (it3.hasNext()) {
            ((to7) it3.next()).t();
        }
        this.q.clear();
    }

    public final void l() {
        if (this.l.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSetL = df1.L(this.l, this.m);
        if (((Boolean) this.i.U.c(ol0.f0, Boolean.TRUE)).booleanValue() && !this.l.contains(this.r) && j(linkedHashSetL)) {
            c();
            return;
        }
        if (!linkedHashSetL.contains(this.r) || j(linkedHashSetL)) {
            m(linkedHashSetL);
            return;
        }
        or4 or4Var = this.r;
        or4Var.getClass();
        synchronized (this.k) {
            if (this.m.remove(or4Var)) {
                l();
            }
        }
        g(qz8.k(or4Var));
        or4Var.C((oi0) this.g.get());
    }

    public final void m(LinkedHashSet linkedHashSet) {
        yo7 yo7VarH = h();
        if (yo7VarH != null) {
            yo7VarH.c.b(linkedHashSet, this.p);
            for (wo7 wo7Var : this.x) {
                if (wo7Var instanceof wp7) {
                    ((wp7) wo7Var).a(linkedHashSet);
                }
            }
        }
    }

    public final void n() {
        boolean z = false;
        LinkedHashSet linkedHashSet = this.l;
        if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (((Boolean) ((to7) it.next()).h.c(qp7.L, Boolean.FALSE)).booleanValue()) {
                    z = true;
                    break;
                }
            }
        }
        this.d.e(z);
    }

    public final String toString() {
        return "UseCaseManager<" + this.j + '>';
    }
}
