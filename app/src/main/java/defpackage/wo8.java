package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class wo8 implements Iterator {
    public final /* synthetic */ int U = 1;
    public final Iterator V;
    public Collection W;
    public final /* synthetic */ Object X;

    public wo8(up8 up8Var) {
        this.X = up8Var;
        Collection collection = up8Var.V;
        this.W = collection;
        this.V = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        up8 up8Var = (up8) this.X;
        up8Var.c();
        if (up8Var.V == this.W) {
            return;
        }
        ev2.b();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                break;
            default:
                a();
                break;
        }
        return this.V.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        Iterator it = this.V;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) it.next();
                this.W = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                dq8 dq8Var = ((zo8) this.X).X;
                dq8Var.getClass();
                List list = (List) collection;
                return new gs8(key, list instanceof RandomAccess ? new hp8(dq8Var, key, list, null) : new up8(dq8Var, key, list, null));
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.U;
        Object obj = this.X;
        Iterator it = this.V;
        switch (i) {
            case 0:
                z69.e("no calls to next() since the last call to remove()", this.W != null);
                it.remove();
                ((zo8) obj).X.getClass();
                this.W.size();
                this.W.clear();
                this.W = null;
                break;
            default:
                it.remove();
                ((up8) obj).e();
                break;
        }
    }

    public wo8(zo8 zo8Var) {
        this.X = zo8Var;
        this.V = zo8Var.W.entrySet().iterator();
    }

    public wo8(up8 up8Var, ListIterator listIterator) {
        this.X = up8Var;
        this.W = up8Var.V;
        this.V = listIterator;
    }
}
