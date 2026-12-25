package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wx4 implements List, j34 {
    public final /* synthetic */ int U;
    public final Object V;

    public /* synthetic */ wx4(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int i3 = this.U;
        Object obj2 = this.V;
        switch (i3) {
            case 0:
                yx4 yx4Var = (yx4) obj2;
                if (i < 0 || i > (i2 = yx4Var.b)) {
                    yx4Var.q(i);
                    throw null;
                }
                int i4 = i2 + 1;
                Object[] objArr = yx4Var.a;
                if (objArr.length < i4) {
                    yx4Var.n(i4, objArr);
                }
                Object[] objArr2 = yx4Var.a;
                int i5 = yx4Var.b;
                if (i != i5) {
                    bt.k(i + 1, i, i5, objArr2, objArr2);
                }
                objArr2[i] = obj;
                yx4Var.b++;
                return;
            default:
                ((ty4) obj2).b(i, obj);
                return;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                collection.getClass();
                yx4 yx4Var = (yx4) obj;
                if (i < 0 || i > yx4Var.b) {
                    yx4Var.q(i);
                    throw null;
                }
                int i3 = 0;
                if (collection.isEmpty()) {
                    return false;
                }
                int size = collection.size() + yx4Var.b;
                Object[] objArr = yx4Var.a;
                if (objArr.length < size) {
                    yx4Var.n(size, objArr);
                }
                Object[] objArr2 = yx4Var.a;
                if (i != yx4Var.b) {
                    bt.k(collection.size() + i, i, yx4Var.b, objArr2, objArr2);
                }
                for (Object obj2 : collection) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        qz8.q();
                        throw null;
                    }
                    objArr2[i3 + i] = obj2;
                    i3 = i4;
                }
                yx4Var.b = collection.size() + yx4Var.b;
                return true;
            default:
                return ((ty4) obj).h(i, collection);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((yx4) obj).d();
                break;
            default:
                ((ty4) obj).j();
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return ((yx4) obj2).e(obj);
            default:
                return ((ty4) obj2).k(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                yx4 yx4Var = (yx4) obj;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!yx4Var.e(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                ty4 ty4Var = (ty4) obj;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!ty4Var.k(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                return ((yx4) obj).g(i);
            default:
                uy4.a(i, this);
                return ((ty4) obj).U[i];
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return ((yx4) obj2).h(obj);
            default:
                return ((ty4) obj2).l(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((yx4) obj).i();
            default:
                return ((ty4) obj).W == 0;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.U) {
            case 0:
                return new vx4(this, 0, 0);
            default:
                return new vx4(this, 0, 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        int i2 = this.U;
        Object obj2 = this.V;
        switch (i2) {
            case 0:
                yx4 yx4Var = (yx4) obj2;
                Object[] objArr = yx4Var.a;
                int i3 = yx4Var.b;
                if (obj == null) {
                    i = i3 - 1;
                    while (-1 < i) {
                        if (objArr[i] != null) {
                            i--;
                        }
                    }
                    return -1;
                }
                i = i3 - 1;
                while (-1 < i) {
                    if (!obj.equals(objArr[i])) {
                        i--;
                    }
                }
                return -1;
                return i;
            default:
                ty4 ty4Var = (ty4) obj2;
                Object[] objArr2 = ty4Var.U;
                for (int i4 = ty4Var.W - 1; i4 >= 0; i4--) {
                    if (oz3.d(obj, objArr2[i4])) {
                        return i4;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.U) {
            case 0:
                return new vx4(this, 0, 0);
            default:
                return new vx4(this, 0, 1);
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                return ((yx4) obj).l(i);
            default:
                uy4.a(i, this);
                return ((ty4) obj).n(i);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                yx4 yx4Var = (yx4) obj;
                int i2 = yx4Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    yx4Var.k(it.next());
                }
                return i2 != yx4Var.b;
            default:
                ty4 ty4Var = (ty4) obj;
                if (!collection.isEmpty()) {
                    int i3 = ty4Var.W;
                    Iterator it2 = collection.iterator();
                    while (it2.hasNext()) {
                        ty4Var.m(it2.next());
                    }
                    if (i3 != ty4Var.W) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                yx4 yx4Var = (yx4) obj;
                int i2 = yx4Var.b;
                Object[] objArr = yx4Var.a;
                for (int i3 = i2 - 1; -1 < i3; i3--) {
                    if (!collection.contains(objArr[i3])) {
                        yx4Var.l(i3);
                    }
                }
                return i2 != yx4Var.b;
            default:
                ty4 ty4Var = (ty4) obj;
                int i4 = ty4Var.W;
                for (int i5 = i4 - 1; -1 < i5; i5--) {
                    if (!collection.contains(ty4Var.U[i5])) {
                        ty4Var.n(i5);
                    }
                }
                return i4 != ty4Var.W;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.U;
        Object obj2 = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                return ((yx4) obj2).o(i, obj);
            default:
                uy4.a(i, this);
                Object[] objArr = ((ty4) obj2).U;
                Object obj3 = objArr[i];
                objArr[i] = obj;
                return obj3;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((yx4) obj).b;
            default:
                return ((ty4) obj).W;
        }
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.U) {
            case 0:
                a95.b(this, i, i2);
                return new xx4(i, i2, 0, this);
            default:
                uy4.b(this, i, i2);
                return new xx4(i, i2, 1, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.U) {
            case 0:
                objArr.getClass();
                break;
        }
        return x58.e(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.U) {
            case 0:
                break;
        }
        return x58.d(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.U) {
            case 0:
                return new vx4(this, i, 0);
            default:
                return new vx4(this, i, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                return ((yx4) obj2).k(obj);
            default:
                return ((ty4) obj2).m(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i = this.U;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ((yx4) obj2).a(obj);
                break;
            default:
                ((ty4) obj2).c(obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                yx4 yx4Var = (yx4) obj;
                int i2 = yx4Var.b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    yx4Var.a(it.next());
                }
                return i2 != yx4Var.b;
            default:
                ty4 ty4Var = (ty4) obj;
                return ty4Var.h(ty4Var.W, collection);
        }
    }
}
