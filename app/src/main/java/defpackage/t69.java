package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t69 extends jy8 implements RandomAccess {
    public static final Object[] X;
    public static final t69 Y;
    public Object[] V;
    public int W;

    static {
        Object[] objArr = new Object[0];
        X = objArr;
        Y = new t69(objArr, 0, false);
    }

    public t69(Object[] objArr, int i, boolean z) {
        super(z);
        this.V = objArr;
        this.W = i;
    }

    @Override // defpackage.c39
    public final /* bridge */ /* synthetic */ c39 a(int i) {
        if (i >= this.W) {
            return new t69(i == 0 ? X : Arrays.copyOf(this.V, i), this.W, true);
        }
        b66.j();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        b();
        if (i < 0 || i > (i2 = this.W)) {
            ev2.j(hi0.i(i, this.W, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.V;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[kq5.e(length, 3, 2, 1, 10)];
            System.arraycopy(this.V, 0, objArr2, 0, i);
            System.arraycopy(this.V, i, objArr2, i3, this.W - i);
            this.V = objArr2;
        }
        this.V[i] = obj;
        this.W++;
        ((AbstractList) this).modCount++;
    }

    public final void c(int i) {
        if (i < 0 || i >= this.W) {
            ev2.j(hi0.i(i, this.W, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.jy8, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i = this.W;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof t69)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.V[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        t69 t69Var = (t69) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.V[i3].equals(t69Var.V[i3])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        c(i);
        return this.V[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.W;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.V[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // defpackage.jy8, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        b();
        c(i);
        Object[] objArr = this.V;
        Object obj = objArr[i];
        int i2 = this.W;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.W--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        b();
        c(i);
        Object[] objArr = this.V;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i = this.W;
        int length = this.V.length;
        if (i == length) {
            this.V = Arrays.copyOf(this.V, kq5.e(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.V;
        int i2 = this.W;
        this.W = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
