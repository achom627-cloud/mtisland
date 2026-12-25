package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xx4 implements List, j34 {
    public final /* synthetic */ int U;
    public final List V;
    public final int W;
    public int X;

    public /* synthetic */ xx4(int i, int i2, int i3, List list) {
        this.U = i3;
        this.V = list;
        this.W = i;
        this.X = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.U;
        int i3 = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                list.add(i + i3, obj);
                this.X++;
                break;
            default:
                list.add(i + i3, obj);
                this.X++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.U;
        int i3 = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                collection.getClass();
                list.addAll(i + i3, collection);
                this.X = collection.size() + this.X;
                return collection.size() > 0;
            default:
                list.addAll(i + i3, collection);
                int size = collection.size();
                this.X += size;
                return size > 0;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.U;
        List list = this.V;
        int i2 = this.W;
        switch (i) {
            case 0:
                int i3 = this.X - 1;
                if (i2 <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i2) {
                            i3--;
                        }
                    }
                }
                this.X = i2;
                break;
            default:
                int i4 = this.X - 1;
                if (i2 <= i4) {
                    while (true) {
                        list.remove(i4);
                        if (i4 != i2) {
                            i4--;
                        }
                    }
                }
                this.X = i2;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.U;
        List list = this.V;
        int i2 = this.W;
        switch (i) {
            case 0:
                int i3 = this.X;
                while (i2 < i3) {
                    if (oz3.d(list.get(i2), obj)) {
                        return true;
                    }
                    i2++;
                }
                return false;
            default:
                int i4 = this.X;
                while (i2 < i4) {
                    if (oz3.d(list.get(i2), obj)) {
                        return true;
                    }
                    i2++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.U) {
            case 0:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.U;
        int i3 = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                break;
            default:
                uy4.a(i, this);
                break;
        }
        return list.get(i + i3);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.U;
        List list = this.V;
        int i2 = this.W;
        switch (i) {
            case 0:
                int i3 = this.X;
                for (int i4 = i2; i4 < i3; i4++) {
                    if (oz3.d(list.get(i4), obj)) {
                        return i4 - i2;
                    }
                }
                return -1;
            default:
                int i5 = this.X;
                for (int i6 = i2; i6 < i5; i6++) {
                    if (oz3.d(list.get(i6), obj)) {
                        return i6 - i2;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.U) {
            case 0:
                return this.X == this.W;
            default:
                return this.X == this.W;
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
        int i = this.U;
        List list = this.V;
        int i2 = this.W;
        switch (i) {
            case 0:
                int i3 = this.X - 1;
                if (i2 > i3) {
                    return -1;
                }
                while (!oz3.d(list.get(i3), obj)) {
                    if (i3 == i2) {
                        return -1;
                    }
                    i3--;
                }
                return i3 - i2;
            default:
                int i4 = this.X - 1;
                if (i2 > i4) {
                    return -1;
                }
                while (!oz3.d(list.get(i4), obj)) {
                    if (i4 == i2) {
                        return -1;
                    }
                    i4--;
                }
                return i4 - i2;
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

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.U;
        int i2 = this.W;
        List list = this.V;
        switch (i) {
            case 0:
                int i3 = this.X;
                while (i2 < i3) {
                    if (oz3.d(list.get(i2), obj)) {
                        list.remove(i2);
                        this.X--;
                        return true;
                    }
                    i2++;
                }
                return false;
            default:
                int i4 = this.X;
                while (i2 < i4) {
                    if (oz3.d(list.get(i2), obj)) {
                        list.remove(i2);
                        this.X--;
                        return true;
                    }
                    i2++;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.U) {
            case 0:
                collection.getClass();
                int i = this.X;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                return i != this.X;
            default:
                int i2 = this.X;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                return i2 != this.X;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i = this.U;
        int i2 = this.W;
        List list = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                int i3 = this.X;
                int i4 = i3 - 1;
                if (i2 <= i4) {
                    while (true) {
                        if (!collection.contains(list.get(i4))) {
                            list.remove(i4);
                            this.X--;
                        }
                        if (i4 != i2) {
                            i4--;
                        }
                    }
                }
                return i3 != this.X;
            default:
                int i5 = this.X;
                int i6 = i5 - 1;
                if (i2 <= i6) {
                    while (true) {
                        if (!collection.contains(list.get(i6))) {
                            list.remove(i6);
                            this.X--;
                        }
                        if (i6 != i2) {
                            i6--;
                        }
                    }
                }
                return i5 != this.X;
        }
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.U;
        int i3 = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                break;
            default:
                uy4.a(i, this);
                break;
        }
        return list.set(i + i3, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.U) {
            case 0:
                i = this.X;
                i2 = this.W;
                break;
            default:
                i = this.X;
                i2 = this.W;
                break;
        }
        return i - i2;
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
    public final boolean add(Object obj) {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                int i2 = this.X;
                this.X = i2 + 1;
                list.add(i2, obj);
                break;
            default:
                int i3 = this.X;
                this.X = i3 + 1;
                list.add(i3, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i = this.U;
        List list = this.V;
        switch (i) {
            case 0:
                collection.getClass();
                list.addAll(this.X, collection);
                this.X = collection.size() + this.X;
                return collection.size() > 0;
            default:
                list.addAll(this.X, collection);
                int size = collection.size();
                this.X += size;
                return size > 0;
        }
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2 = this.U;
        int i3 = this.W;
        List list = this.V;
        switch (i2) {
            case 0:
                a95.a(i, this);
                Object objRemove = list.remove(i + i3);
                this.X--;
                return objRemove;
            default:
                uy4.a(i, this);
                Object objRemove2 = list.remove(i + i3);
                this.X--;
                return objRemove2;
        }
    }
}
