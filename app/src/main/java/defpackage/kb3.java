package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb3 implements Iterator, h34 {
    public final /* synthetic */ int U;
    public int V;
    public Object W;
    public final Object X;

    public kb3(ky4 ky4Var) {
        this.U = 2;
        this.X = ky4Var;
        this.V = -1;
        this.W = ol6.a(new jy4(ky4Var, this, null));
    }

    public void a() {
        Object objN;
        int i = this.V;
        bc2 bc2Var = (bc2) this.X;
        if (i == -2) {
            objN = ((x83) bc2Var.b).c();
        } else {
            z83 z83Var = (z83) bc2Var.c;
            Object obj = this.W;
            obj.getClass();
            objN = z83Var.n(obj);
        }
        this.W = objN;
        this.V = objN == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                if (this.V < 0) {
                    a();
                }
                return this.V == 1;
            case 1:
                return ((ml6) this.W).hasNext();
            case 2:
                return ((ml6) this.W).hasNext();
            default:
                return this.V < ((Map) this.X).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = null;
        switch (this.U) {
            case 0:
                if (this.V < 0) {
                    a();
                }
                if (this.V == 0) {
                    e83.b();
                    return null;
                }
                Object obj2 = this.W;
                obj2.getClass();
                this.V = -1;
                return obj2;
            case 1:
                return ((ml6) this.W).next();
            case 2:
                return ((ml6) this.W).next();
            default:
                if (hasNext()) {
                    obj = this.W;
                    this.V++;
                    Object obj3 = ((Map) this.X).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                    }
                    this.W = ((md4) obj3).b;
                } else {
                    e83.b();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.U;
        Object obj = this.X;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i2 = this.V;
                if (i2 != -1) {
                    ((cy4) obj).V.h(i2);
                    this.V = -1;
                    return;
                }
                return;
            case 2:
                int i3 = this.V;
                if (i3 != -1) {
                    ((ky4) obj).V.m(i3);
                    this.V = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public kb3(bc2 bc2Var) {
        this.U = 0;
        this.X = bc2Var;
        this.V = -2;
    }

    public kb3(Object obj, Map map) {
        this.U = 3;
        this.W = obj;
        this.X = map;
    }

    public kb3(cy4 cy4Var) {
        this.U = 1;
        this.X = cy4Var;
        this.V = -1;
        this.W = ol6.a(new by4(cy4Var, this, null));
    }
}
