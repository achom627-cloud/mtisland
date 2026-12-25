package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o37 implements Collection, h34 {
    public final /* synthetic */ int U = 0;
    public final Object V;

    public o37() {
        int i = ud5.a;
        this.V = new ay4(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.U) {
            case 0:
                ((ay4) this.V).b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).c(obj);
            default:
                return ((hy4) this.V).d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((ay4) obj).c(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                collection.getClass();
                Collection collection2 = collection;
                if (!collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (it2.hasNext()) {
                        if (!((hy4) obj).d(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).g == 0;
            default:
                return ((hy4) this.V).i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.U) {
            case 0:
                ay4 ay4Var = (ay4) this.V;
                ay4Var.getClass();
                return new kb3(new cy4(ay4Var));
            default:
                return ol6.a(new zs2(this, null, 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).g(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).g(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).i(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.U) {
            case 0:
                return ((ay4) this.V).g;
            default:
                return ((hy4) this.V).e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.U) {
            case 0:
                break;
            default:
                objArr.getClass();
                break;
        }
        return x58.e(this, objArr);
    }

    public o37(hy4 hy4Var) {
        hy4Var.getClass();
        this.V = hy4Var;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.U) {
            case 0:
                break;
        }
        return x58.d(this);
    }
}
