package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o05 implements Iterator, h34 {
    public int U = -1;
    public boolean V;
    public final /* synthetic */ p01 W;

    public o05(p01 p01Var) {
        this.W = p01Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.U + 1 < ((hy6) this.W.d).e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            e83.b();
            return null;
        }
        this.V = true;
        hy6 hy6Var = (hy6) this.W.d;
        int i = this.U + 1;
        this.U = i;
        return (j05) hy6Var.f(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.V) {
            ev2.r("You must call next() before you can remove an element");
            return;
        }
        hy6 hy6Var = (hy6) this.W.d;
        ((j05) hy6Var.f(this.U)).W = null;
        int i = this.U;
        Object[] objArr = hy6Var.W;
        Object obj = objArr[i];
        Object obj2 = us9.a;
        if (obj != obj2) {
            objArr[i] = obj2;
            hy6Var.U = true;
        }
        this.U = i - 1;
        this.V = false;
    }
}
