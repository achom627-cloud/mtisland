package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zz2 implements Iterator, h34 {
    public final /* synthetic */ int U;
    public final Iterator V;
    public int W;
    public Object X;
    public final /* synthetic */ ll6 Y;

    public zz2(bc2 bc2Var) {
        this.U = 1;
        this.Y = bc2Var;
        this.V = ((Iterable) ((cf1) bc2Var.b).b).iterator();
    }

    public void a() {
        Object next;
        a03 a03Var = (a03) this.Y;
        do {
            Iterator it = this.V;
            if (!it.hasNext()) {
                this.W = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) a03Var.c.n(next)).booleanValue() != a03Var.b);
        this.X = next;
        this.W = 1;
    }

    public void b() {
        Iterator it = this.V;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((y77) this.Y).c.n(next)).booleanValue()) {
                this.W = 1;
                this.X = next;
                return;
            }
        }
        this.W = 0;
    }

    public boolean c() {
        Iterator it;
        bc2 bc2Var = (bc2) this.Y;
        Iterator it2 = (Iterator) this.X;
        if (it2 != null && it2.hasNext()) {
            this.W = 1;
            return true;
        }
        do {
            Iterator it3 = this.V;
            if (!it3.hasNext()) {
                this.W = 2;
                this.X = null;
                return false;
            }
            it = (Iterator) pl6.b0.n(((ta1) bc2Var.c).n(it3.next()));
        } while (!it.hasNext());
        this.X = it;
        this.W = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.U) {
            case 0:
                if (this.W == -1) {
                    a();
                }
                return this.W == 1;
            case 1:
                int i = this.W;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return c();
            default:
                if (this.W == -1) {
                    b();
                }
                return this.W == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.U) {
            case 0:
                if (this.W == -1) {
                    a();
                }
                if (this.W == 0) {
                    e83.b();
                    return null;
                }
                Object obj = this.X;
                this.X = null;
                this.W = -1;
                return obj;
            case 1:
                int i = this.W;
                if (i == 2) {
                    e83.b();
                    return null;
                }
                if (i == 0 && !c()) {
                    e83.b();
                    return null;
                }
                this.W = 0;
                Iterator it = (Iterator) this.X;
                it.getClass();
                return it.next();
            default:
                if (this.W == -1) {
                    b();
                }
                if (this.W == 0) {
                    e83.b();
                    return null;
                }
                Object obj2 = this.X;
                this.X = null;
                this.W = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public zz2(a03 a03Var) {
        this.U = 0;
        this.Y = a03Var;
        this.V = a03Var.a.iterator();
        this.W = -1;
    }

    public zz2(y77 y77Var) {
        this.U = 2;
        this.Y = y77Var;
        this.V = y77Var.b.iterator();
        this.W = -1;
    }
}
