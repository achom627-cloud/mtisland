package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x66 implements ListIterator, h34 {
    public final /* synthetic */ int U = 1;
    public final Object V;
    public final /* synthetic */ Object W;

    public x66(fm4 fm4Var, int i) {
        this.W = fm4Var;
        this.V = ((List) fm4Var.V).listIterator(df1.v(i, fm4Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.U) {
            case 0:
                ListIterator listIterator = (ListIterator) this.V;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            case 1:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((h26) obj).U < ((i37) this.W).X - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((ListIterator) obj).hasNext();
            case 1:
                return ((ListIterator) obj).hasNext();
            default:
                return ((h26) obj).U >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                h26 h26Var = (h26) obj;
                int i2 = h26Var.U + 1;
                i37 i37Var = (i37) this.W;
                os9.c(i2, i37Var.X);
                h26Var.U = i2;
                return i37Var.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((y66) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((fm4) obj).size();
                break;
            default:
                return ((h26) obj2).U + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                h26 h26Var = (h26) obj;
                int i2 = h26Var.U;
                i37 i37Var = (i37) this.W;
                os9.c(i2, i37Var.X);
                h26Var.U = i2 - 1;
                return i37Var.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((y66) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((fm4) obj).size();
                break;
            default:
                return ((h26) obj2).U;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                ((ListIterator) this.V).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.U) {
            case 0:
                ((ListIterator) this.V).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public x66(y66 y66Var, int i) {
        this.W = y66Var;
        this.V = y66Var.U.listIterator(df1.v(i, y66Var));
    }

    public x66(h26 h26Var, i37 i37Var) {
        this.V = h26Var;
        this.W = i37Var;
    }
}
