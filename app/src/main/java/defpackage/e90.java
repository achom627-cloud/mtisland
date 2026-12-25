package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e90 extends m0 {
    public final /* synthetic */ int W = 1;
    public final Object X;

    public e90(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.X = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.W;
        Object obj = this.X;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    e83.b();
                    return null;
                }
                int i2 = this.U;
                this.U = i2 + 1;
                return ((Object[]) obj)[i2];
            default:
                if (hasNext()) {
                    this.U++;
                    return obj;
                }
                e83.b();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.W;
        Object obj = this.X;
        switch (i) {
            case 0:
                if (!hasPrevious()) {
                    e83.b();
                    return null;
                }
                int i2 = this.U - 1;
                this.U = i2;
                return ((Object[]) obj)[i2];
            default:
                if (hasPrevious()) {
                    this.U--;
                    return obj;
                }
                e83.b();
                return null;
        }
    }

    public e90(int i, Object obj) {
        super(i, 1);
        this.X = obj;
    }
}
