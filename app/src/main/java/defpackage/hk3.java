package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk3 implements ListIterator, h34 {
    public final /* synthetic */ int U;
    public int V;
    public int W;
    public int X;
    public final Object Y;

    public hk3(tw6 tw6Var, int i) {
        this.U = 3;
        this.Y = tw6Var;
        this.V = i - 1;
        this.W = -1;
        this.X = os9.f(tw6Var);
    }

    public void a() {
        if (((AbstractList) ((od4) this.Y).Y).modCount == this.X) {
            return;
        }
        ev2.b();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i = this.U;
        Object obj2 = this.Y;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                od4 od4Var = (od4) obj2;
                int i2 = this.V;
                this.V = i2 + 1;
                od4Var.add(i2, obj);
                this.W = -1;
                this.X = ((AbstractList) od4Var).modCount;
                return;
            case 2:
                b();
                pd4 pd4Var = (pd4) obj2;
                int i3 = this.V;
                this.V = i3 + 1;
                pd4Var.add(i3, obj);
                this.W = -1;
                this.X = ((AbstractList) pd4Var).modCount;
                return;
            default:
                c();
                tw6 tw6Var = (tw6) obj2;
                tw6Var.add(this.V + 1, obj);
                this.W = -1;
                this.V++;
                this.X = os9.f(tw6Var);
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((pd4) this.Y)).modCount == this.X) {
            return;
        }
        ev2.b();
    }

    public void c() {
        if (os9.f((tw6) this.Y) == this.X) {
            return;
        }
        ev2.b();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        Object obj = this.Y;
        switch (i) {
            case 0:
                return this.V < this.X;
            case 1:
                return this.V < ((od4) obj).W;
            case 2:
                return this.V < ((pd4) obj).V;
            default:
                return this.V < ((tw6) obj).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.U) {
            case 0:
                return this.V > this.W;
            case 1:
                return this.V > 0;
            case 2:
                return this.V > 0;
            default:
                return this.V >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.U;
        Object obj = this.Y;
        switch (i) {
            case 0:
                yx4 yx4Var = ((jk3) obj).U;
                int i2 = this.V;
                this.V = i2 + 1;
                Object objG = yx4Var.g(i2);
                objG.getClass();
                return (ku4) objG;
            case 1:
                a();
                int i3 = this.V;
                od4 od4Var = (od4) obj;
                if (i3 >= od4Var.W) {
                    e83.b();
                    return null;
                }
                this.V = i3 + 1;
                this.W = i3;
                return od4Var.U[od4Var.V + i3];
            case 2:
                b();
                int i4 = this.V;
                pd4 pd4Var = (pd4) obj;
                if (i4 >= pd4Var.V) {
                    e83.b();
                    return null;
                }
                this.V = i4 + 1;
                this.W = i4;
                return pd4Var.U[i4];
            default:
                c();
                int i5 = this.V + 1;
                this.W = i5;
                tw6 tw6Var = (tw6) obj;
                os9.c(i5, tw6Var.size());
                Object obj2 = tw6Var.get(i5);
                this.V = i5;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.U) {
            case 0:
                return this.V - this.W;
            case 1:
                return this.V;
            case 2:
                return this.V;
            default:
                return this.V + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.U;
        Object obj = this.Y;
        switch (i) {
            case 0:
                yx4 yx4Var = ((jk3) obj).U;
                int i2 = this.V - 1;
                this.V = i2;
                Object objG = yx4Var.g(i2);
                objG.getClass();
                return (ku4) objG;
            case 1:
                a();
                int i3 = this.V;
                if (i3 <= 0) {
                    e83.b();
                    return null;
                }
                int i4 = i3 - 1;
                this.V = i4;
                this.W = i4;
                od4 od4Var = (od4) obj;
                return od4Var.U[od4Var.V + i4];
            case 2:
                b();
                int i5 = this.V;
                if (i5 <= 0) {
                    e83.b();
                    return null;
                }
                int i6 = i5 - 1;
                this.V = i6;
                this.W = i6;
                return ((pd4) obj).U[i6];
            default:
                c();
                tw6 tw6Var = (tw6) obj;
                os9.c(this.V, tw6Var.size());
                int i7 = this.V;
                this.W = i7;
                Object obj2 = tw6Var.get(i7);
                this.V--;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.U) {
            case 0:
                return (this.V - this.W) - 1;
            case 1:
                i = this.V;
                break;
            case 2:
                i = this.V;
                break;
            default:
                return this.V;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.U;
        Object obj = this.Y;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                od4 od4Var = (od4) obj;
                a();
                int i2 = this.W;
                if (i2 == -1) {
                    ev2.r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                od4Var.c(i2);
                this.V = this.W;
                this.W = -1;
                this.X = ((AbstractList) od4Var).modCount;
                return;
            case 2:
                pd4 pd4Var = (pd4) obj;
                b();
                int i3 = this.W;
                if (i3 == -1) {
                    ev2.r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                pd4Var.c(i3);
                this.V = this.W;
                this.W = -1;
                this.X = ((AbstractList) pd4Var).modCount;
                return;
            default:
                c();
                tw6 tw6Var = (tw6) obj;
                tw6Var.remove(this.W);
                this.V--;
                this.W = -1;
                this.X = os9.f(tw6Var);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.U;
        Object obj2 = this.Y;
        switch (i) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i2 = this.W;
                if (i2 != -1) {
                    ((od4) obj2).set(i2, obj);
                    return;
                } else {
                    ev2.r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            case 2:
                b();
                int i3 = this.W;
                if (i3 != -1) {
                    ((pd4) obj2).set(i3, obj);
                    return;
                } else {
                    ev2.r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                tw6 tw6Var = (tw6) obj2;
                c();
                int i4 = this.W;
                if (i4 < 0) {
                    ev2.r("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    tw6Var.set(i4, obj);
                    this.X = os9.f(tw6Var);
                    return;
                }
        }
    }

    public hk3(pd4 pd4Var, int i) {
        this.U = 2;
        this.Y = pd4Var;
        this.V = i;
        this.W = -1;
        this.X = ((AbstractList) pd4Var).modCount;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hk3(jk3 jk3Var, int i, int i2) {
        this(jk3Var, (i2 & 1) != 0 ? 0 : i, 0, jk3Var.U.b);
        this.U = 0;
    }

    public hk3(jk3 jk3Var, int i, int i2, int i3) {
        this.U = 0;
        this.Y = jk3Var;
        this.V = i;
        this.W = i2;
        this.X = i3;
    }

    public hk3(od4 od4Var, int i) {
        this.U = 1;
        this.Y = od4Var;
        this.V = i;
        this.W = -1;
        this.X = ((AbstractList) od4Var).modCount;
    }
}
