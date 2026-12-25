package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rd5 extends l0 implements RandomAccess {
    public final ic0[] U;
    public final int[] V;

    public rd5(ic0[] ic0VarArr, int[] iArr) {
        this.U = ic0VarArr;
        this.V = iArr;
    }

    @Override // defpackage.y
    public final int b() {
        return this.U.length;
    }

    @Override // defpackage.y, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ic0) {
            return super.contains((ic0) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.U[i];
    }

    @Override // defpackage.l0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ic0) {
            return super.indexOf((ic0) obj);
        }
        return -1;
    }

    @Override // defpackage.l0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ic0) {
            return super.lastIndexOf((ic0) obj);
        }
        return -1;
    }
}
