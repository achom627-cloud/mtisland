package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b05 {
    public final q05 a;
    public final ak4 b;
    public m05 c;
    public Bundle d;
    public Bundle[] e;
    public final rs f = new rs();
    public final tz6 g;
    public final tz6 h;
    public final g06 i;
    public final LinkedHashMap j;
    public final LinkedHashMap k;
    public final LinkedHashMap l;
    public final LinkedHashMap m;
    public fc4 n;
    public c05 o;
    public final ArrayList p;
    public sb4 q;
    public final zz4 r;
    public final t15 s;
    public final LinkedHashMap t;
    public z83 u;
    public qp2 v;
    public final LinkedHashMap w;
    public int x;
    public final ArrayList y;
    public final dq6 z;

    public b05(q05 q05Var, ak4 ak4Var) {
        this.a = q05Var;
        this.b = ak4Var;
        kr2 kr2Var = kr2.U;
        this.g = ws9.a(kr2Var);
        tz6 tz6VarA = ws9.a(kr2Var);
        this.h = tz6VarA;
        this.i = pz9.b(tz6VarA);
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.p = new ArrayList();
        this.q = sb4.V;
        this.r = new zz4(0, this);
        this.s = new t15();
        this.t = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.y = new ArrayList();
        this.z = es9.b(0, 2, f90.V);
    }

    public static j05 e(int i, j05 j05Var, j05 j05Var2, boolean z) {
        if (j05Var.V.a == i && (j05Var2 == null || (j05Var.equals(j05Var2) && oz3.d(j05Var.W, j05Var2.W)))) {
            return j05Var;
        }
        m05 m05Var = j05Var instanceof m05 ? (m05) j05Var : null;
        if (m05Var == null) {
            m05Var = j05Var.W;
            m05Var.getClass();
        }
        return m05Var.Z.j(i, m05Var, j05Var2, z);
    }

    public static /* synthetic */ void r(b05 b05Var, uz4 uz4Var) {
        b05Var.q(uz4Var, false, new rs());
    }

    public final void a(j05 j05Var, Bundle bundle, uz4 uz4Var, List list) {
        Object objPrevious;
        Object objPrevious2;
        xr xrVar = this.a.c;
        j05 j05Var2 = uz4Var.V;
        boolean z = j05Var2 instanceof s13;
        rs rsVar = this.f;
        if (!z) {
            while (!rsVar.isEmpty() && (((uz4) rsVar.last()).V instanceof s13) && o(((uz4) rsVar.last()).V.V.a, true, false)) {
            }
        }
        rs<uz4> rsVar2 = new rs();
        Object obj = null;
        if (j05Var instanceof m05) {
            j05 j05Var3 = j05Var2;
            do {
                j05Var3.getClass();
                j05Var3 = j05Var3.W;
                if (j05Var3 != null) {
                    ListIterator listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!oz3.d(((uz4) objPrevious2).V, j05Var3));
                    uz4 uz4VarB = (uz4) objPrevious2;
                    if (uz4VarB == null) {
                        uz4VarB = lo8.b(xrVar, j05Var3, bundle, j(), this.o);
                    }
                    rsVar2.addFirst(uz4VarB);
                    if (!rsVar.isEmpty() && ((uz4) rsVar.last()).V == j05Var3) {
                        r(this, (uz4) rsVar.last());
                    }
                }
                if (j05Var3 == null) {
                    break;
                }
            } while (j05Var3 != j05Var);
        }
        j05 j05Var4 = rsVar2.isEmpty() ? j05Var2 : ((uz4) rsVar2.first()).V;
        while (j05Var4 != null && d(j05Var4.V.a, j05Var4) != j05Var4) {
            j05Var4 = j05Var4.W;
            if (j05Var4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!oz3.d(((uz4) objPrevious).V, j05Var4));
                uz4 uz4VarB2 = (uz4) objPrevious;
                if (uz4VarB2 == null) {
                    uz4VarB2 = lo8.b(xrVar, j05Var4, j05Var4.b(bundle2), j(), this.o);
                }
                rsVar2.addFirst(uz4VarB2);
            }
        }
        if (!rsVar2.isEmpty()) {
            j05Var2 = ((uz4) rsVar2.first()).V;
        }
        while (!rsVar.isEmpty() && (((uz4) rsVar.last()).V instanceof m05)) {
            j05 j05Var5 = ((uz4) rsVar.last()).V;
            j05Var5.getClass();
            if (((hy6) ((m05) j05Var5).Z.d).b(j05Var2.V.a) != null) {
                break;
            } else {
                r(this, (uz4) rsVar.last());
            }
        }
        uz4 uz4Var2 = (uz4) rsVar.i();
        if (uz4Var2 == null) {
            uz4Var2 = (uz4) rsVar2.i();
        }
        if (!oz3.d(uz4Var2 != null ? uz4Var2.V : null, this.c)) {
            ListIterator listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                j05 j05Var6 = ((uz4) objPrevious3).V;
                m05 m05Var = this.c;
                m05Var.getClass();
                if (oz3.d(j05Var6, m05Var)) {
                    obj = objPrevious3;
                    break;
                }
            }
            uz4 uz4VarB3 = (uz4) obj;
            if (uz4VarB3 == null) {
                m05 m05Var2 = this.c;
                m05Var2.getClass();
                m05 m05Var3 = this.c;
                m05Var3.getClass();
                uz4VarB3 = lo8.b(xrVar, m05Var2, m05Var3.b(bundle), j(), this.o);
            }
            rsVar2.addFirst(uz4VarB3);
        }
        for (uz4 uz4Var3 : rsVar2) {
            Object obj2 = this.t.get(this.s.b(uz4Var3.V.U));
            if (obj2 == null) {
                e83.f(kq5.q(new StringBuilder("NavigatorBackStack for "), j05Var.U, " should already be created"));
                return;
            }
            ((yz4) obj2).a(uz4Var3);
        }
        rsVar.addAll(rsVar2);
        rsVar.addLast(uz4Var);
        ArrayList arrayListV = df1.V(rsVar2, uz4Var);
        int size = arrayListV.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayListV.get(i);
            i++;
            uz4 uz4Var4 = (uz4) obj3;
            m05 m05Var4 = uz4Var4.V.W;
            if (m05Var4 != null) {
                l(uz4Var4, f(m05Var4.V.a));
            }
        }
    }

    public final boolean b() {
        rs rsVar;
        while (true) {
            rsVar = this.f;
            if (rsVar.isEmpty() || !(((uz4) rsVar.last()).V instanceof m05)) {
                break;
            }
            r(this, (uz4) rsVar.last());
        }
        uz4 uz4Var = (uz4) rsVar.k();
        ArrayList arrayList = this.y;
        if (uz4Var != null) {
            arrayList.add(uz4Var);
        }
        this.x++;
        v();
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList arrayListO0 = df1.o0(arrayList);
            arrayList.clear();
            int size = arrayListO0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListO0.get(i2);
                i2++;
                uz4 uz4Var2 = (uz4) obj;
                for (nn nnVar : df1.m0(this.p)) {
                    j05 j05Var = uz4Var2.V;
                    uz4Var2.b0.a();
                    nnVar.a(j05Var);
                }
                this.z.r(uz4Var2);
            }
            ArrayList arrayList2 = new ArrayList(rsVar);
            tz6 tz6Var = this.g;
            tz6Var.getClass();
            tz6Var.l(null, arrayList2);
            ArrayList arrayListS = s();
            tz6 tz6Var2 = this.h;
            tz6Var2.getClass();
            tz6Var2.l(null, arrayListS);
        }
        return uz4Var != null;
    }

    public final boolean c(ArrayList arrayList, j05 j05Var, boolean z, boolean z2) {
        boolean z3;
        f26 f26Var = new f26();
        rs rsVar = new rs();
        int size = arrayList.size();
        final int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z3 = z2;
                break;
            }
            int i3 = i2 + 1;
            s15 s15Var = (s15) arrayList.get(i2);
            f26 f26Var2 = new f26();
            uz4 uz4Var = (uz4) this.f.last();
            z3 = z2;
            qp2 qp2Var = new qp2(f26Var2, f26Var, this, z3, rsVar);
            s15Var.getClass();
            uz4Var.getClass();
            this.v = qp2Var;
            s15Var.f(uz4Var, z3);
            this.v = null;
            if (!f26Var2.U) {
                break;
            }
            i2 = i3;
        }
        if (z3) {
            LinkedHashMap linkedHashMap = this.l;
            if (!z) {
                zz2 zz2Var = new zz2(new y77(nl6.d(j05Var, new ib4(21)), new z83(this) { // from class: a05
                    public final /* synthetic */ b05 V;

                    {
                        this.V = this;
                    }

                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        boolean zContainsKey;
                        int i4 = i;
                        b05 b05Var = this.V;
                        j05 j05Var2 = (j05) obj;
                        switch (i4) {
                            case 0:
                                j05Var2.getClass();
                                zContainsKey = b05Var.l.containsKey(Integer.valueOf(j05Var2.V.a));
                                break;
                            default:
                                j05Var2.getClass();
                                zContainsKey = b05Var.l.containsKey(Integer.valueOf(j05Var2.V.a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, 0));
                while (zz2Var.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((j05) zz2Var.next()).V.a);
                    xz4 xz4Var = (xz4) rsVar.i();
                    linkedHashMap.put(numValueOf, xz4Var != null ? (String) xz4Var.a.c : null);
                }
            }
            if (!rsVar.isEmpty()) {
                sf sfVar = ((xz4) rsVar.first()).a;
                final int i4 = 1;
                zz2 zz2Var2 = new zz2(new y77(nl6.d(d(sfVar.b, null), new ib4(22)), new z83(this) { // from class: a05
                    public final /* synthetic */ b05 V;

                    {
                        this.V = this;
                    }

                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        boolean zContainsKey;
                        int i5 = i4;
                        b05 b05Var = this.V;
                        j05 j05Var2 = (j05) obj;
                        switch (i5) {
                            case 0:
                                j05Var2.getClass();
                                zContainsKey = b05Var.l.containsKey(Integer.valueOf(j05Var2.V.a));
                                break;
                            default:
                                j05Var2.getClass();
                                zContainsKey = b05Var.l.containsKey(Integer.valueOf(j05Var2.V.a));
                                break;
                        }
                        return Boolean.valueOf(!zContainsKey);
                    }
                }, 0));
                while (zz2Var2.hasNext()) {
                    linkedHashMap.put(Integer.valueOf(((j05) zz2Var2.next()).V.a), (String) sfVar.c);
                }
                if (linkedHashMap.values().contains((String) sfVar.c)) {
                    this.m.put((String) sfVar.c, rsVar);
                }
            }
        }
        this.b.c();
        return f26Var.U;
    }

    public final j05 d(int i, j05 j05Var) {
        j05 j05Var2;
        m05 m05Var = this.c;
        if (m05Var == null) {
            return null;
        }
        if (m05Var.V.a == i) {
            if (j05Var == null) {
                return m05Var;
            }
            if (oz3.d(m05Var, j05Var) && j05Var.W == null) {
                return this.c;
            }
        }
        uz4 uz4Var = (uz4) this.f.k();
        if (uz4Var == null || (j05Var2 = uz4Var.V) == null) {
            j05Var2 = this.c;
            j05Var2.getClass();
        }
        return e(i, j05Var2, j05Var, false);
    }

    public final uz4 f(int i) {
        Object objPrevious;
        rs rsVar = this.f;
        ListIterator<E> listIterator = rsVar.listIterator(rsVar.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((uz4) objPrevious).V.V.a != i);
        uz4 uz4Var = (uz4) objPrevious;
        if (uz4Var != null) {
            return uz4Var;
        }
        StringBuilder sbO = hi0.o(i, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbO.append(h());
        throw new IllegalArgumentException(sbO.toString().toString());
    }

    public final uz4 g() {
        return (uz4) this.f.k();
    }

    public final j05 h() {
        uz4 uz4VarG = g();
        if (uz4VarG != null) {
            return uz4VarG.V;
        }
        return null;
    }

    public final m05 i() {
        m05 m05Var = this.c;
        if (m05Var != null) {
            m05Var.getClass();
            return m05Var;
        }
        ev2.r("You must call setGraph() before calling getGraph()");
        return null;
    }

    public final sb4 j() {
        return this.n == null ? sb4.W : this.q;
    }

    public final m05 k() {
        j05 j05Var;
        uz4 uz4Var = (uz4) this.f.k();
        if (uz4Var == null || (j05Var = uz4Var.V) == null) {
            j05Var = this.c;
            j05Var.getClass();
        }
        m05 m05Var = j05Var instanceof m05 ? (m05) j05Var : null;
        if (m05Var != null) {
            return m05Var;
        }
        m05 m05Var2 = j05Var.W;
        m05Var2.getClass();
        return m05Var2;
    }

    public final void l(uz4 uz4Var, uz4 uz4Var2) {
        this.j.put(uz4Var, uz4Var2);
        LinkedHashMap linkedHashMap = this.k;
        if (linkedHashMap.get(uz4Var2) == null) {
            linkedHashMap.put(uz4Var2, new ku());
        }
        Object obj = linkedHashMap.get(uz4Var2);
        obj.getClass();
        ((ku) obj).a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[LOOP:7: B:71:0x01d2->B:120:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0119 A[LOOP:4: B:49:0x0111->B:51:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0172  */
    /* JADX WARN: Code duplicated, block: B:57:0x017e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d8 A[Catch: all -> 0x01ed, TryCatch #0 {all -> 0x01ed, blocks: (B:70:0x01bc, B:71:0x01d2, B:73:0x01d8, B:75:0x01e8, B:79:0x01f0), top: B:101:0x01bc }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0203  */
    public final void m(j05 j05Var, Bundle bundle, y05 y05Var) {
        boolean z;
        int iNextIndex;
        j05 j05Var2;
        rs<uz4> rsVar;
        s15 s15VarB;
        j05 j05Var3;
        yz4 yz4VarB;
        ListIterator listIterator;
        int iNextIndex2;
        m05 m05Var;
        int i;
        j05Var.getClass();
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            ((yz4) it.next()).d = true;
        }
        f26 f26Var = new f26();
        boolean zO = (y05Var == null || (i = y05Var.c) == -1) ? false : o(i, y05Var.d, y05Var.e);
        Bundle bundleB = j05Var.b(bundle);
        if (y05Var != null && y05Var.b && this.l.containsKey(Integer.valueOf(j05Var.V.a))) {
            f26Var.U = t(j05Var.V.a, bundleB, y05Var);
            z = false;
        } else {
            if (y05Var == null || !y05Var.a) {
                z = false;
            } else {
                uz4 uz4VarG = g();
                rs rsVar2 = this.f;
                ListIterator listIterator2 = rsVar2.listIterator(rsVar2.b());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (((uz4) listIterator2.previous()).V == j05Var) {
                            iNextIndex = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    z = false;
                } else if (j05Var instanceof m05) {
                    int i2 = m05.a0;
                    List listF = nl6.f(new y77(nl6.d((m05) j05Var, new ib4(26)), new ib4(23), 1));
                    if (this.f.W - iNextIndex == listF.size()) {
                        rs rsVar3 = this.f;
                        List listSubList = rsVar3.subList(iNextIndex, rsVar3.W);
                        ArrayList arrayList = new ArrayList(ye1.r(listSubList, 10));
                        Iterator it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((uz4) it2.next()).V.V.a));
                        }
                        if (arrayList.equals(listF)) {
                            rsVar = new rs();
                            while (qz8.i(this.f) >= iNextIndex) {
                                uz4 uz4Var = (uz4) df1.a0(this.f);
                                u(uz4Var);
                                uz4 uz4Var2 = new uz4(uz4Var.U, uz4Var.V, uz4Var.V.b(bundle), uz4Var.X, uz4Var.Y, uz4Var.Z, uz4Var.a0);
                                wz4 wz4Var = uz4Var2.b0;
                                sb4 sb4Var = uz4Var.X;
                                wz4Var.getClass();
                                sb4Var.getClass();
                                wz4Var.d = sb4Var;
                                wz4 wz4Var2 = uz4Var2.b0;
                                sb4 sb4Var2 = uz4Var.b0.k;
                                wz4Var2.getClass();
                                sb4Var2.getClass();
                                wz4Var2.k = sb4Var2;
                                wz4Var2.b();
                                rsVar.addFirst(uz4Var2);
                            }
                            for (uz4 uz4Var3 : rsVar) {
                                m05Var = uz4Var3.V.W;
                                if (m05Var != null) {
                                    l(uz4Var3, f(m05Var.V.a));
                                }
                                this.f.addLast(uz4Var3);
                            }
                            for (uz4 uz4Var4 : rsVar) {
                                s15VarB = this.s.b(uz4Var4.V.U);
                                j05Var3 = uz4Var4.V;
                                if (j05Var3 == null) {
                                    j05Var3 = null;
                                }
                                if (j05Var3 == null) {
                                    s15VarB.c(j05Var3);
                                    yz4VarB = s15VarB.b();
                                    synchronized (yz4VarB.a) {
                                        try {
                                            ArrayList arrayListO0 = df1.o0((Collection) yz4VarB.e.U.getValue());
                                            listIterator = arrayListO0.listIterator(arrayListO0.size());
                                            while (true) {
                                                if (listIterator.hasPrevious()) {
                                                    if (oz3.d(((uz4) listIterator.previous()).Z, uz4Var4.Z)) {
                                                        iNextIndex2 = listIterator.nextIndex();
                                                        break;
                                                    }
                                                } else {
                                                    iNextIndex2 = -1;
                                                    break;
                                                }
                                            }
                                            arrayListO0.set(iNextIndex2, uz4Var4);
                                            tz6 tz6Var = yz4VarB.b;
                                            tz6Var.getClass();
                                            tz6Var.l(null, arrayListO0);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                    z = false;
                } else if (uz4VarG == null || (j05Var2 = uz4VarG.V) == null || j05Var.V.a != j05Var2.V.a) {
                    z = false;
                } else {
                    rsVar = new rs();
                    while (qz8.i(this.f) >= iNextIndex) {
                        uz4 uz4Var5 = (uz4) df1.a0(this.f);
                        u(uz4Var5);
                        uz4 uz4Var6 = new uz4(uz4Var5.U, uz4Var5.V, uz4Var5.V.b(bundle), uz4Var5.X, uz4Var5.Y, uz4Var5.Z, uz4Var5.a0);
                        wz4 wz4Var3 = uz4Var6.b0;
                        sb4 sb4Var3 = uz4Var5.X;
                        wz4Var3.getClass();
                        sb4Var3.getClass();
                        wz4Var3.d = sb4Var3;
                        wz4 wz4Var4 = uz4Var6.b0;
                        sb4 sb4Var4 = uz4Var5.b0.k;
                        wz4Var4.getClass();
                        sb4Var4.getClass();
                        wz4Var4.k = sb4Var4;
                        wz4Var4.b();
                        rsVar.addFirst(uz4Var6);
                    }
                    while (r0.hasNext()) {
                        m05Var = uz4Var3.V.W;
                        if (m05Var != null) {
                            l(uz4Var3, f(m05Var.V.a));
                        }
                        this.f.addLast(uz4Var3);
                    }
                    while (r0.hasNext()) {
                        s15VarB = this.s.b(uz4Var4.V.U);
                        j05Var3 = uz4Var4.V;
                        if (j05Var3 == null) {
                            j05Var3 = null;
                        }
                        if (j05Var3 == null) {
                            s15VarB.c(j05Var3);
                            yz4VarB = s15VarB.b();
                            synchronized (yz4VarB.a) {
                                ArrayList arrayListO1 = df1.o0((Collection) yz4VarB.e.U.getValue());
                                listIterator = arrayListO1.listIterator(arrayListO1.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (oz3.d(((uz4) listIterator.previous()).Z, uz4Var4.Z)) {
                                            iNextIndex2 = listIterator.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex2 = -1;
                                        break;
                                    }
                                }
                                arrayListO1.set(iNextIndex2, uz4Var4);
                                tz6 tz6Var2 = yz4VarB.b;
                                tz6Var2.getClass();
                                tz6Var2.l(null, arrayListO1);
                            }
                        }
                    }
                    z = true;
                }
            }
            if (!z) {
                uz4 uz4VarB = lo8.b(this.a.c, j05Var, bundleB, j(), this.o);
                s15 s15VarB2 = this.s.b(j05Var.U);
                List listK = qz8.k(uz4VarB);
                this.u = new n7(f26Var, this, j05Var, bundleB, 16);
                s15VarB2.d(listK, y05Var);
                this.u = null;
            }
        }
        this.b.c();
        Iterator it3 = this.t.values().iterator();
        while (it3.hasNext()) {
            ((yz4) it3.next()).d = false;
        }
        if (zO || f26Var.U || z) {
            b();
        } else {
            v();
        }
    }

    public final void n(String str, y05 y05Var) {
        str.getClass();
        if (this.c == null) {
            e83.n("Cannot navigate to ", str, ". Navigation graph has not been set for NavController ", this, 46);
            return;
        }
        m05 m05VarK = k();
        i05 i05VarI = m05VarK.i(str, true, m05VarK);
        if (i05VarI == null) {
            StringBuilder sbN = uq1.n("Navigation destination that matches route ", str, " cannot be found in the navigation graph ");
            sbN.append(this.c);
            throw new IllegalArgumentException(sbN.toString());
        }
        j05 j05Var = i05VarI.U;
        Bundle bundleB = j05Var.b(i05VarI.V);
        if (bundleB == null) {
            bundleB = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
        }
        int i = j05.Y;
        String str2 = (String) j05Var.V.e;
        Uri uri = Uri.parse(str2 != null ? "android-app://androidx.navigation/".concat(str2) : "");
        uri.getClass();
        Intent intent = new Intent();
        intent.setDataAndType(uri, null);
        intent.setAction(null);
        bundleB.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        m(j05Var, bundleB, y05Var);
    }

    public final boolean o(int i, boolean z, boolean z2) {
        j05 j05Var;
        xn xnVar;
        rs rsVar = this.f;
        if (rsVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = df1.c0(rsVar).iterator();
        do {
            if (!it.hasNext()) {
                j05Var = null;
                break;
            }
            j05Var = ((uz4) it.next()).V;
            String str = j05Var.U;
            xnVar = j05Var.V;
            s15 s15VarB = this.s.b(str);
            if (z || xnVar.a != i) {
                arrayList.add(s15VarB);
            }
        } while (xnVar.a != i);
        if (j05Var != null) {
            return c(arrayList, j05Var, z, z2);
        }
        int i2 = j05.Y;
        Log.i("NavController", "Ignoring popBackStack to destination " + x19.b(this.a.c, i) + " as it was not found on the current back stack");
        return false;
    }

    public final boolean p(String str, boolean z, boolean z2) {
        Object objPrevious;
        boolean z3;
        str.getClass();
        rs rsVar = this.f;
        if (rsVar.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = rsVar.listIterator(rsVar.b());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            uz4 uz4Var = (uz4) objPrevious;
            j05 j05Var = uz4Var.V;
            Bundle bundleA = uz4Var.b0.a();
            j05Var.getClass();
            xn xnVar = j05Var.V;
            xnVar.getClass();
            if (oz3.d((String) xnVar.e, str)) {
                z3 = true;
            } else {
                i05 i05VarE = xnVar.e(str);
                if (((j05) xnVar.b).equals(i05VarE != null ? i05VarE.U : null)) {
                    Bundle bundle = i05VarE.V;
                    if (bundleA != null && bundle != null) {
                        Set<String> setKeySet = bundle.keySet();
                        setKeySet.getClass();
                        Iterator<T> it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str2 = (String) it.next();
                                str2.getClass();
                                if (bundleA.containsKey(str2)) {
                                    sz4 sz4Var = (sz4) i05VarE.U.c().get(str2);
                                    f15 f15Var = sz4Var != null ? sz4Var.a : null;
                                    Object objA = f15Var != null ? f15Var.a(str2, bundle) : null;
                                    Object objA2 = f15Var != null ? f15Var.a(str2, bundleA) : null;
                                    if (f15Var == null || f15Var.f(objA, objA2)) {
                                    }
                                }
                            } else {
                                z3 = true;
                            }
                        }
                    }
                }
                z3 = false;
            }
            if (z || !z3) {
                arrayList.add(this.s.b(uz4Var.V.U));
            }
        } while (!z3);
        uz4 uz4Var2 = (uz4) objPrevious;
        j05 j05Var2 = uz4Var2 != null ? uz4Var2.V : null;
        if (j05Var2 != null) {
            return c(arrayList, j05Var2, z, z2);
        }
        Log.i("NavController", "Ignoring popBackStack to route " + str + " as it was not found on the current back stack");
        return false;
    }

    public final void q(uz4 uz4Var, boolean z, rs rsVar) {
        c05 c05Var;
        g06 g06Var;
        Set set;
        uz4Var.getClass();
        rs rsVar2 = this.f;
        uz4 uz4Var2 = (uz4) rsVar2.last();
        if (!oz3.d(uz4Var2, uz4Var)) {
            StringBuilder sb = new StringBuilder("Attempted to pop ");
            sb.append(uz4Var.V);
            j05 j05Var = uz4Var2.V;
            sb.append(", which is not the top of the back stack (");
            sb.append(j05Var);
            sb.append(')');
            throw new IllegalStateException(sb.toString().toString());
        }
        df1.a0(rsVar2);
        yz4 yz4Var = (yz4) this.t.get(this.s.b(uz4Var2.V.U));
        boolean z2 = true;
        if ((yz4Var == null || (g06Var = yz4Var.f) == null || (set = (Set) g06Var.U.getValue()) == null || !set.contains(uz4Var2)) && !this.k.containsKey(uz4Var2)) {
            z2 = false;
        }
        sb4 sb4Var = uz4Var2.b0.j.h;
        sb4 sb4Var2 = sb4.W;
        if (sb4Var.compareTo(sb4Var2) >= 0) {
            if (z) {
                uz4Var2.d(sb4Var2);
                rsVar.addFirst(new xz4(uz4Var2));
            }
            if (z2) {
                uz4Var2.d(sb4Var2);
            } else {
                uz4Var2.d(sb4.U);
                u(uz4Var2);
            }
        }
        if (z || z2 || (c05Var = this.o) == null) {
            return;
        }
        String str = uz4Var2.Z;
        str.getClass();
        iu7 iu7Var = (iu7) c05Var.b.remove(str);
        if (iu7Var != null) {
            iu7Var.a();
        }
    }

    public final ArrayList s() {
        sb4 sb4Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.t.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            sb4Var = sb4.X;
            if (!zHasNext) {
                break;
            }
            Iterable iterable = (Iterable) ((yz4) it.next()).f.U.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                uz4 uz4Var = (uz4) obj;
                if (!arrayList.contains(uz4Var) && uz4Var.b0.k.compareTo(sb4Var) < 0) {
                    arrayList2.add(obj);
                }
            }
            df1.w(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : this.f) {
            uz4 uz4Var2 = (uz4) obj2;
            if (!arrayList.contains(uz4Var2) && uz4Var2.b0.k.compareTo(sb4Var) >= 0) {
                arrayList3.add(obj2);
            }
        }
        df1.w(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            if (!(((uz4) obj3).V instanceof m05)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final boolean t(int i, Bundle bundle, y05 y05Var) {
        j05 j05VarI;
        uz4 uz4Var;
        j05 j05Var;
        Bundle bundle2;
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.l;
        int i2 = 0;
        if (!linkedHashMap.containsKey(numValueOf)) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i));
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (oz3.d((String) it.next(), str)) {
                it.remove();
            }
        }
        rs<xz4> rsVar = (rs) qj7.e(this.m).remove(str);
        xr xrVar = this.a.c;
        ArrayList arrayList = new ArrayList();
        uz4 uz4Var2 = (uz4) this.f.k();
        if (uz4Var2 == null || (j05VarI = uz4Var2.V) == null) {
            j05VarI = i();
        }
        if (rsVar != null) {
            for (xz4 xz4Var : rsVar) {
                sf sfVar = xz4Var.a;
                sf sfVar2 = xz4Var.a;
                j05 j05VarE = e(sfVar.b, j05VarI, null, true);
                if (j05VarE == null) {
                    int i3 = j05.Y;
                    e83.m("Restore State failed: destination ", x19.b(xrVar, sfVar2.b), " cannot be found from the current destination ", j05VarI);
                    return false;
                }
                sb4 sb4VarJ = j();
                c05 c05Var = this.o;
                xrVar.getClass();
                sb4VarJ.getClass();
                Bundle bundle3 = (Bundle) sfVar2.d;
                if (bundle3 != null) {
                    Context context = xrVar.U;
                    bundle3.setClassLoader(context != null ? context.getClassLoader() : null);
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                String str2 = (String) sfVar2.c;
                Bundle bundle4 = (Bundle) sfVar2.e;
                str2.getClass();
                arrayList.add(new uz4(xrVar, j05VarE, bundle2, sb4VarJ, c05Var, str2, bundle4));
                j05VarI = j05VarE;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (!(((uz4) obj).V instanceof m05)) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            uz4 uz4Var3 = (uz4) obj2;
            List list = (List) df1.Q(arrayList2);
            if (oz3.d((list == null || (uz4Var = (uz4) df1.P(list)) == null || (j05Var = uz4Var.V) == null) ? null : j05Var.U, uz4Var3.V.U)) {
                list.add(uz4Var3);
            } else {
                arrayList2.add(qz8.m(uz4Var3));
            }
        }
        f26 f26Var = new f26();
        int size3 = arrayList2.size();
        while (i2 < size3) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            List list2 = (List) obj3;
            s15 s15VarB = this.s.b(((uz4) df1.F(list2)).V.U);
            ArrayList arrayList4 = arrayList;
            this.u = new i4(f26Var, arrayList4, new h26(), this, bundle, 8);
            s15VarB.d(list2, y05Var);
            this.u = null;
            arrayList = arrayList4;
        }
        return f26Var.U;
    }

    public final void u(uz4 uz4Var) {
        uz4Var.getClass();
        uz4 uz4Var2 = (uz4) this.j.remove(uz4Var);
        if (uz4Var2 == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.k;
        ku kuVar = (ku) linkedHashMap.get(uz4Var2);
        Integer numValueOf = kuVar != null ? Integer.valueOf(kuVar.a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            yz4 yz4Var = (yz4) this.t.get(this.s.b(uz4Var2.V.U));
            if (yz4Var != null) {
                yz4Var.c(uz4Var2);
            }
            linkedHashMap.remove(uz4Var2);
        }
    }

    public final void v() {
        ku kuVar;
        g06 g06Var;
        Set set;
        ArrayList arrayListO0 = df1.o0(this.f);
        if (arrayListO0.isEmpty()) {
            return;
        }
        ArrayList arrayListM = qz8.m(((uz4) df1.P(arrayListO0)).V);
        ArrayList arrayList = new ArrayList();
        if (df1.P(arrayListM) instanceof s13) {
            Iterator it = df1.c0(arrayListO0).iterator();
            while (it.hasNext()) {
                j05 j05Var = ((uz4) it.next()).V;
                arrayList.add(j05Var);
                if (!(j05Var instanceof s13) && !(j05Var instanceof m05)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (uz4 uz4Var : df1.c0(arrayListO0)) {
            sb4 sb4Var = uz4Var.b0.k;
            j05 j05Var2 = uz4Var.V;
            j05 j05Var3 = (j05) df1.H(arrayListM);
            sb4 sb4Var2 = sb4.Y;
            sb4 sb4Var3 = sb4.X;
            if (j05Var3 != null && j05Var3.V.a == j05Var2.V.a) {
                if (sb4Var != sb4Var2) {
                    yz4 yz4Var = (yz4) this.t.get(this.s.b(uz4Var.V.U));
                    if (oz3.d((yz4Var == null || (g06Var = yz4Var.f) == null || (set = (Set) g06Var.U.getValue()) == null) ? null : Boolean.valueOf(set.contains(uz4Var)), Boolean.TRUE) || ((kuVar = (ku) this.k.get(uz4Var)) != null && kuVar.a.get() == 0)) {
                        map.put(uz4Var, sb4Var3);
                    } else {
                        map.put(uz4Var, sb4Var2);
                    }
                }
                j05 j05Var4 = (j05) df1.H(arrayList);
                if (j05Var4 != null && j05Var4.V.a == j05Var2.V.a) {
                    df1.Z(arrayList);
                }
                df1.Z(arrayListM);
                m05 m05Var = j05Var2.W;
                if (m05Var != null) {
                    arrayListM.add(m05Var);
                }
            } else if (arrayList.isEmpty() || j05Var2.V.a != ((j05) df1.F(arrayList)).V.a) {
                uz4Var.d(sb4.W);
            } else {
                j05 j05Var5 = (j05) df1.Z(arrayList);
                if (sb4Var == sb4Var2) {
                    uz4Var.d(sb4Var3);
                } else if (sb4Var != sb4Var3) {
                    map.put(uz4Var, sb4Var3);
                }
                m05 m05Var2 = j05Var5.W;
                if (m05Var2 != null && !arrayList.contains(m05Var2)) {
                    arrayList.add(m05Var2);
                }
            }
        }
        int size = arrayListO0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListO0.get(i);
            i++;
            uz4 uz4Var2 = (uz4) obj;
            sb4 sb4Var4 = (sb4) map.get(uz4Var2);
            if (sb4Var4 != null) {
                uz4Var2.d(sb4Var4);
            } else {
                uz4Var2.b0.b();
            }
        }
    }
}
