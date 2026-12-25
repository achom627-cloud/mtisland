package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cy8 extends xw8 {
    public final transient Object b0;

    public cy8(Object obj) {
        super(2);
        this.b0 = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.b0.equals(obj);
    }

    @Override // defpackage.xw8, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.b0.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new ax8(this.b0);
    }

    @Override // defpackage.vt3
    public final boolean m() {
        return false;
    }

    @Override // defpackage.vt3
    public final int n(Object[] objArr) {
        objArr[0] = this.b0;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.b0.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }
}
