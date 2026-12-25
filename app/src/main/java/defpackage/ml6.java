package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ml6 implements Iterator, rp1, h34 {
    public int U;
    public Object V;
    public rp1 W;

    public final RuntimeException b() {
        int i = this.U;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.U);
    }

    public final void c(rp1 rp1Var, Object obj) {
        this.V = obj;
        this.U = 3;
        this.W = rp1Var;
        rp1Var.getClass();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        while (true) {
            i = this.U;
            if (i != 0) {
                break;
            }
            this.U = 5;
            rp1 rp1Var = this.W;
            rp1Var.getClass();
            this.W = null;
            rp1Var.j(mm7.a);
        }
        if (i == 1) {
            throw null;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        throw b();
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return gr2.U;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        fy9.e(obj);
        this.U = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            e83.b();
            return null;
        }
        if (i == 2) {
            this.U = 1;
            throw null;
        }
        if (i != 3) {
            throw b();
        }
        this.U = 0;
        Object obj = this.V;
        this.V = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
