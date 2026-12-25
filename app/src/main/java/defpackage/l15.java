package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l15 {
    public final tz6 a;
    public final g06 b;
    public final tz6 c;
    public final g06 d;
    public final rs e;
    public final rs f;
    public i15 g;
    public int h;
    public k15 i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public final LinkedHashSet l;
    public boolean m;
    public boolean n;
    public boolean o;

    public l15() {
        tz6 tz6VarA = ws9.a(m15.a);
        this.a = tz6VarA;
        this.b = pz9.b(tz6VarA);
        tz6 tz6VarA2 = ws9.a(new j15());
        this.c = tz6VarA2;
        this.d = pz9.b(tz6VarA2);
        this.e = new rs();
        this.f = new rs();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.l = new LinkedHashSet();
    }

    public final void a(gh5 gh5Var, k15 k15Var, int i) {
        LinkedHashSet linkedHashSet;
        boolean z;
        gh5Var.getClass();
        if (k15Var.a != null) {
            StringBuilder sb = new StringBuilder("Input '");
            sb.append(k15Var);
            gh5 gh5Var2 = k15Var.a;
            sb.append("' is already added to dispatcher ");
            sb.append(gh5Var2);
            sb.append('.');
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i != 0) {
            linkedHashSet = i != 1 ? this.j : this.k;
        } else {
            linkedHashSet = this.l;
        }
        linkedHashSet.add(k15Var);
        k15Var.a = gh5Var;
        ((j15) this.d.U.getValue()).getClass();
        if (i != 0) {
            z = i != 1 ? this.o : this.m;
        } else {
            z = this.n;
        }
        k15Var.b(z);
    }

    public final void b() {
        boolean z;
        boolean z2;
        j15 j15Var;
        rs rsVar = this.e;
        if (rsVar != null && rsVar.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = rsVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((i15) it.next()).b) {
                z = true;
                break;
            }
        }
        rs rsVar2 = this.f;
        if (rsVar2 != null && rsVar2.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it2 = rsVar2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            } else if (((i15) it2.next()).b) {
                z2 = true;
                break;
            }
        }
        boolean z3 = z || z2;
        boolean z4 = this.n != z;
        boolean z5 = this.m != z2;
        boolean z6 = this.o != z3;
        LinkedHashSet linkedHashSet = this.l;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((k15) it3.next()).b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.k;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((k15) it4.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.j;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((k15) it5.next()).b(z3);
            }
        }
        this.n = z;
        this.m = z2;
        this.o = z3;
        i15 i15VarC = this.g;
        if (i15VarC == null) {
            i15VarC = c(0);
        }
        i15 i15VarC2 = this.g;
        if (i15VarC2 == null) {
            i15VarC2 = c(0);
        }
        if (oz3.d(i15VarC2, i15VarC)) {
            if (i15VarC2 == null) {
                j15Var = new j15();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = rsVar.iterator();
                while (it6.hasNext()) {
                    boolean z7 = ((i15) it6.next()).b;
                }
                Iterator<E> it7 = rsVar2.iterator();
                while (it7.hasNext()) {
                    boolean z8 = ((i15) it7.next()).b;
                }
                x29 x29Var = i15VarC2.a;
                pd4 pd4VarG = qz8.g();
                df1.w(pd4VarG, arrayList);
                pd4VarG.add(x29Var);
                df1.w(pd4VarG, kr2.U);
                j15Var = new j15(arrayList.size(), qz8.f(pd4VarG));
            }
            tz6 tz6Var = this.c;
            if (oz3.d((j15) tz6Var.getValue(), j15Var)) {
                return;
            }
            tz6Var.l(null, j15Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((k15) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((k15) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((k15) it10.next()).getClass();
            }
        }
    }

    public final i15 c(int i) {
        Object next;
        Object next2;
        rs rsVar = this.f;
        rs rsVar2 = this.e;
        Object obj = null;
        if (i == -1) {
            Iterator it = rsVar2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((i15) next).b);
            i15 i15Var = (i15) next;
            if (i15Var != null) {
                return i15Var;
            }
            for (Object obj2 : rsVar) {
                if (((i15) obj2).b) {
                    obj = obj2;
                    break;
                }
            }
            return (i15) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it2 = rsVar2.iterator();
            while (it2.hasNext()) {
                ((i15) it2.next()).getClass();
            }
            Iterator it3 = rsVar.iterator();
            while (it3.hasNext()) {
                ((i15) it3.next()).getClass();
            }
            return null;
        }
        Iterator it4 = rsVar2.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((i15) next2).b);
        i15 i15Var2 = (i15) next2;
        if (i15Var2 != null) {
            return i15Var2;
        }
        for (Object obj3 : rsVar) {
            if (((i15) obj3).b) {
                obj = obj3;
                break;
            }
        }
        return (i15) obj;
    }
}
