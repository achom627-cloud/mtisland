package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends l0 {
    public abstract s0 c(int i, Object obj);

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.y, java.util.Collection, java.util.List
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

    public abstract s0 e(Object obj);

    public s0 h(Collection collection) {
        cl5 cl5VarI = i();
        cl5VarI.addAll(collection);
        return cl5VarI.e();
    }

    public abstract cl5 i();

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract s0 j(r0 r0Var);

    public abstract s0 k(int i);

    public abstract s0 l(int i, Object obj);

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        return new yt3(this, i, i2);
    }
}
