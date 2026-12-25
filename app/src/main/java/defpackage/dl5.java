package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dl5 extends m0 {
    public final Object[] W;
    public final ti7 X;

    public dl5(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.W = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.X = new ti7(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            e83.b();
            return null;
        }
        ti7 ti7Var = this.X;
        if (ti7Var.hasNext()) {
            this.U++;
            return ti7Var.next();
        }
        int i = this.U;
        this.U = i + 1;
        return this.W[i - ti7Var.V];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            e83.b();
            return null;
        }
        int i = this.U;
        ti7 ti7Var = this.X;
        int i2 = ti7Var.V;
        if (i <= i2) {
            this.U = i - 1;
            return ti7Var.previous();
        }
        int i3 = i - 1;
        this.U = i3;
        return this.W[i3 - i2];
    }
}
