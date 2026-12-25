package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i37 implements List, j34 {
    public final tw6 U;
    public final int V;
    public int W;
    public int X;

    public i37(tw6 tw6Var, int i, int i2) {
        this.U = tw6Var;
        this.V = i;
        this.W = os9.f(tw6Var);
        this.X = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i = this.V + this.X;
        tw6 tw6Var = this.U;
        tw6Var.add(i, obj);
        this.X++;
        this.W = os9.f(tw6Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        b();
        int i2 = i + this.V;
        tw6 tw6Var = this.U;
        boolean zAddAll = tw6Var.addAll(i2, collection);
        if (zAddAll) {
            this.X = collection.size() + this.X;
            this.W = os9.f(tw6Var);
        }
        return zAddAll;
    }

    public final void b() {
        if (os9.f(this.U) == this.W) {
            return;
        }
        ev2.b();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.X > 0) {
            b();
            int i = this.X;
            int i2 = this.V;
            tw6 tw6Var = this.U;
            tw6Var.h(i2, i + i2);
            this.X = 0;
            this.W = os9.f(tw6Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        os9.c(i, this.X);
        return this.U.get(this.V + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        b();
        int i = this.X;
        int i2 = this.V;
        Iterator it = xu9.i(i2, i + i2).iterator();
        while (((nx3) it).X) {
            int iNextInt = ((m91) it).nextInt();
            if (oz3.d(obj, this.U.get(iNextInt))) {
                return iNextInt - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.X == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i = this.X;
        int i2 = this.V;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (oz3.d(obj, this.U.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        h26 h26Var = new h26();
        h26Var.U = i - 1;
        return new x66(h26Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        int i2 = this.V + i;
        tw6 tw6Var = this.U;
        Object objRemove = tw6Var.remove(i2);
        this.X--;
        this.W = os9.f(tw6Var);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        s0 s0Var;
        dw6 dw6VarJ;
        boolean zD;
        b();
        tw6 tw6Var = this.U;
        int i2 = this.V;
        int i3 = this.X + i2;
        int size = tw6Var.size();
        do {
            synchronized (os9.a) {
                xz6 xz6Var = tw6Var.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            cl5 cl5VarI = s0Var.i();
            cl5VarI.subList(i2, i3).retainAll(collection);
            s0 s0VarE = cl5VarI.e();
            if (oz3.d(s0VarE, s0Var)) {
                break;
            }
            xz6 xz6Var3 = tw6Var.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = os9.d((xz6) iw6.w(xz6Var3, tw6Var, dw6VarJ), i, s0VarE, true);
            }
            iw6.n(dw6VarJ, tw6Var);
        } while (!zD);
        int size2 = size - tw6Var.size();
        if (size2 > 0) {
            this.W = os9.f(this.U);
            this.X -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        os9.c(i, this.X);
        b();
        int i2 = i + this.V;
        tw6 tw6Var = this.U;
        Object obj2 = tw6Var.set(i2, obj);
        this.W = os9.f(tw6Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.X;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.X) {
            wr5.a("fromIndex or toIndex are out of bounds");
        }
        b();
        int i3 = this.V;
        return new i37(this.U, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return x58.d(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return x58.e(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        int i2 = this.V + i;
        tw6 tw6Var = this.U;
        tw6Var.add(i2, obj);
        this.X++;
        this.W = os9.f(tw6Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.X, collection);
    }
}
