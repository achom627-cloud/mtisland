package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wk5 implements Iterator, h34 {
    public final /* synthetic */ int U = 0;
    public final Iterator V;

    public wk5(tk5 tk5Var) {
        vi7[] vi7VarArr = new vi7[8];
        for (int i = 0; i < 8; i++) {
            vi7VarArr[i] = new xi7(this);
        }
        this.V = new uk5(tk5Var, vi7VarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                return ((uk5) this.V).W;
            default:
                return this.V.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.U) {
            case 0:
                return (Map.Entry) ((uk5) this.V).next();
            default:
                return (bs7) this.V.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                ((uk5) this.V).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public wk5(zr7 zr7Var) {
        this.V = zr7Var.d0.iterator();
    }
}
