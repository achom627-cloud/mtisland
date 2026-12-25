package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ek2 implements Iterator, h34 {
    public final /* synthetic */ int U = 0;
    public final Iterator V;
    public int W;

    public ek2(fk2 fk2Var) {
        this.V = fk2Var.a.iterator();
        this.W = fk2Var.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        Iterator it = this.V;
        switch (i) {
            case 0:
                break;
            default:
                return it.hasNext();
        }
        while (this.W > 0 && it.hasNext()) {
            it.next();
            this.W--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        Iterator it = this.V;
        switch (i) {
            case 0:
                break;
            default:
                int i2 = this.W;
                this.W = i2 + 1;
                if (i2 >= 0) {
                    return new lu3(i2, it.next());
                }
                qz8.q();
                throw null;
        }
        while (this.W > 0 && it.hasNext()) {
            it.next();
            this.W--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ek2(Iterator it) {
        it.getClass();
        this.V = it;
    }
}
