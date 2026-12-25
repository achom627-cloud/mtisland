package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rp8 extends wo8 implements ListIterator {
    public final /* synthetic */ up8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp8(up8 up8Var, int i) {
        super(up8Var, ((List) up8Var.V).listIterator(i));
        this.Y = up8Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        up8 up8Var = this.Y;
        boolean zIsEmpty = up8Var.isEmpty();
        a();
        ((ListIterator) this.V).add(obj);
        if (zIsEmpty) {
            up8Var.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.V).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.V).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.V).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.V).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.V).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp8(up8 up8Var) {
        super(up8Var);
        this.Y = up8Var;
    }
}
