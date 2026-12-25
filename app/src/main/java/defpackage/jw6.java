package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jw6 implements Set, m34 {
    public final vw6 U;
    public final /* synthetic */ int V;

    public jw6(vw6 vw6Var, int i) {
        this.V = i;
        this.U = vw6Var;
    }

    private final boolean b(Collection collection) {
        rk5 rk5Var;
        int i;
        dw6 dw6VarJ;
        boolean zA;
        Set setR0 = df1.r0(collection);
        vw6 vw6Var = this.U;
        boolean z = false;
        do {
            synchronized (qs9.a) {
                uw6 uw6Var = vw6Var.U;
                uw6Var.getClass();
                uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                rk5Var = uw6Var2.c;
                i = uw6Var2.d;
            }
            rk5Var.getClass();
            tk5 tk5VarB = rk5Var.b();
            Object it = vw6Var.V.iterator();
            while (((h0) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((yz6) it).next();
                if (!setR0.contains(entry.getKey())) {
                    tk5VarB.remove(entry.getKey());
                    z = true;
                }
            }
            rk5 rk5VarB = tk5VarB.b();
            if (oz3.d(rk5VarB, rk5Var)) {
                break;
            }
            uw6 uw6Var3 = vw6Var.U;
            uw6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zA = vw6.a(vw6Var, (uw6) iw6.w(uw6Var3, vw6Var, dw6VarJ), i, rk5VarB);
            }
            iw6.n(dw6VarJ, vw6Var);
        } while (!zA);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.V) {
            case 0:
                qs9.c();
                throw null;
            case 1:
                qs9.c();
                throw null;
            default:
                qs9.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.V) {
            case 0:
                qs9.c();
                throw null;
            case 1:
                qs9.c();
                throw null;
            default:
                qs9.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.U.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.V;
        vw6 vw6Var = this.U;
        switch (i) {
            case 0:
                if (!qj7.i(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return oz3.d(vw6Var.get(entry.getKey()), entry.getValue());
            case 1:
                return vw6Var.containsKey(obj);
            default:
                return vw6Var.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.V;
        vw6 vw6Var = this.U;
        switch (i) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!vw6Var.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!vw6Var.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.U.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i = this.V;
        vw6 vw6Var = this.U;
        switch (i) {
            case 0:
                return new yz6(vw6Var, ((cu3) vw6Var.d().c.entrySet()).iterator(), 0);
            case 1:
                return new yz6(vw6Var, ((cu3) vw6Var.d().c.entrySet()).iterator(), 1);
            default:
                return new yz6(vw6Var, ((cu3) vw6Var.d().c.entrySet()).iterator(), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:27:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.V
            r1 = 0
            r2 = 1
            vw6 r5 = r5.U
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            jw6 r0 = r5.V
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            h0 r3 = (defpackage.h0) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            yz6 r3 = (defpackage.yz6) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = defpackage.oz3.d(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = defpackage.qj7.i(r6)
            if (r0 != 0) goto L4a
            goto L57
        L4a:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L57
            r1 = r2
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw6.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        rk5 rk5Var;
        int i;
        dw6 dw6VarJ;
        boolean zA;
        boolean z = false;
        switch (this.V) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.U.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.U.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setR0 = df1.r0(collection);
                vw6 vw6Var = this.U;
                do {
                    synchronized (qs9.a) {
                        uw6 uw6Var = vw6Var.U;
                        uw6Var.getClass();
                        uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                        rk5Var = uw6Var2.c;
                        i = uw6Var2.d;
                    }
                    rk5Var.getClass();
                    tk5 tk5VarB = rk5Var.b();
                    Object it3 = vw6Var.V.iterator();
                    while (((h0) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((yz6) it3).next();
                        if (setR0.contains(entry.getValue())) {
                            tk5VarB.remove(entry.getKey());
                            z = true;
                        }
                    }
                    rk5 rk5VarB = tk5VarB.b();
                    if (!oz3.d(rk5VarB, rk5Var)) {
                        uw6 uw6Var3 = vw6Var.U;
                        uw6Var3.getClass();
                        synchronized (iw6.c) {
                            dw6VarJ = iw6.j();
                            zA = vw6.a(vw6Var, (uw6) iw6.w(uw6Var3, vw6Var, dw6VarJ), i, rk5VarB);
                        }
                        iw6.n(dw6VarJ, vw6Var);
                    }
                    return z;
                } while (!zA);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        rk5 rk5Var;
        int i;
        dw6 dw6VarJ;
        boolean zA;
        rk5 rk5Var2;
        int i2;
        dw6 dw6VarJ2;
        boolean zA2;
        boolean z = false;
        switch (this.V) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iD = xl4.d(ye1.r(collection2, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                vw6 vw6Var = this.U;
                do {
                    synchronized (qs9.a) {
                        uw6 uw6Var = vw6Var.U;
                        uw6Var.getClass();
                        uw6 uw6Var2 = (uw6) iw6.h(uw6Var);
                        rk5Var = uw6Var2.c;
                        i = uw6Var2.d;
                    }
                    rk5Var.getClass();
                    tk5 tk5VarB = rk5Var.b();
                    Object it = vw6Var.V.iterator();
                    while (((h0) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((yz6) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !oz3.d(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            tk5VarB.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    rk5 rk5VarB = tk5VarB.b();
                    if (!oz3.d(rk5VarB, rk5Var)) {
                        uw6 uw6Var3 = vw6Var.U;
                        uw6Var3.getClass();
                        synchronized (iw6.c) {
                            dw6VarJ = iw6.j();
                            zA = vw6.a(vw6Var, (uw6) iw6.w(uw6Var3, vw6Var, dw6VarJ), i, rk5VarB);
                        }
                        iw6.n(dw6VarJ, vw6Var);
                    }
                    return z;
                } while (!zA);
                return z;
            case 1:
                return b(collection);
            default:
                Set setR0 = df1.r0(collection);
                vw6 vw6Var2 = this.U;
                do {
                    synchronized (qs9.a) {
                        uw6 uw6Var4 = vw6Var2.U;
                        uw6Var4.getClass();
                        uw6 uw6Var5 = (uw6) iw6.h(uw6Var4);
                        rk5Var2 = uw6Var5.c;
                        i2 = uw6Var5.d;
                    }
                    rk5Var2.getClass();
                    tk5 tk5VarB2 = rk5Var2.b();
                    Object it2 = vw6Var2.V.iterator();
                    while (((h0) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((yz6) it2).next();
                        if (!setR0.contains(entry3.getValue())) {
                            tk5VarB2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    rk5 rk5VarB2 = tk5VarB2.b();
                    if (!oz3.d(rk5VarB2, rk5Var2)) {
                        uw6 uw6Var6 = vw6Var2.U;
                        uw6Var6.getClass();
                        synchronized (iw6.c) {
                            dw6VarJ2 = iw6.j();
                            zA2 = vw6.a(vw6Var2, (uw6) iw6.w(uw6Var6, vw6Var2, dw6VarJ2), i2, rk5VarB2);
                        }
                        iw6.n(dw6VarJ2, vw6Var2);
                    }
                    return z;
                } while (!zA2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.U.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return x58.d(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return x58.e(this, objArr);
    }
}
