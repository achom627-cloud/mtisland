package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qv6 implements Iterator {
    public int U = -1;
    public boolean V;
    public Iterator W;
    public final /* synthetic */ ov6 X;

    public qv6(ov6 ov6Var) {
        this.X = ov6Var;
    }

    public final Iterator a() {
        if (this.W == null) {
            this.W = this.X.V.entrySet().iterator();
        }
        return this.W;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.U + 1;
        ov6 ov6Var = this.X;
        return i < ov6Var.U.size() || (!ov6Var.V.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.V = true;
        int i = this.U + 1;
        this.U = i;
        ov6 ov6Var = this.X;
        return i < ov6Var.U.size() ? (Map.Entry) ov6Var.U.get(this.U) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.V) {
            ev2.r("remove() was called before next()");
            return;
        }
        this.V = false;
        int i = ov6.Z;
        ov6 ov6Var = this.X;
        ov6Var.b();
        if (this.U >= ov6Var.U.size()) {
            a().remove();
            return;
        }
        int i2 = this.U;
        this.U = i2 - 1;
        ov6Var.h(i2);
    }
}
