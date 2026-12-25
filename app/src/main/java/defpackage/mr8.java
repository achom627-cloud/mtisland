package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mr8 extends fn7 {
    public final Object V;
    public boolean W;

    public mr8(Object obj) {
        super(4);
        this.V = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.W;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.W) {
            e83.b();
            return null;
        }
        this.W = true;
        return this.V;
    }
}
