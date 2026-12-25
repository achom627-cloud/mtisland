package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q29 extends jy8 implements RandomAccess, z29 {
    public static final int[] X;
    public static final q29 Y;
    public int[] V;
    public int W;

    static {
        int[] iArr = new int[0];
        X = iArr;
        Y = new q29(iArr, 0, false);
    }

    public q29(int[] iArr, int i, boolean z) {
        super(z);
        this.V = iArr;
        this.W = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i < 0 || i > (i2 = this.W)) {
            ev2.j(hi0.i(i, this.W, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        int[] iArr = this.V;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[kq5.e(length, 3, 2, 1, 10)];
            System.arraycopy(this.V, 0, iArr2, 0, i);
            System.arraycopy(this.V, i, iArr2, i3, this.W - i);
            this.V = iArr2;
        }
        this.V[i] = iIntValue;
        this.W++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.jy8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof q29)) {
            return super.addAll(collection);
        }
        q29 q29Var = (q29) collection;
        int i = q29Var.W;
        if (i == 0) {
            return false;
        }
        int i2 = this.W;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.V;
        if (i3 > iArr.length) {
            this.V = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(q29Var.V, 0, this.V, this.W, q29Var.W);
        this.W = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i) {
        i(i);
        return this.V[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.c39
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final q29 a(int i) {
        if (i >= this.W) {
            return new q29(i == 0 ? X : Arrays.copyOf(this.V, i), this.W, true);
        }
        b66.j();
        return null;
    }

    @Override // defpackage.jy8, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q29)) {
            return super.equals(obj);
        }
        q29 q29Var = (q29) obj;
        if (this.W != q29Var.W) {
            return false;
        }
        int[] iArr = q29Var.V;
        for (int i = 0; i < this.W; i++) {
            if (this.V[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Integer.valueOf(this.V[i]);
    }

    public final void h(int i) {
        b();
        int i2 = this.W;
        int length = this.V.length;
        if (i2 == length) {
            int[] iArr = new int[kq5.e(length, 3, 2, 1, 10)];
            System.arraycopy(this.V, 0, iArr, 0, this.W);
            this.V = iArr;
        }
        int[] iArr2 = this.V;
        int i3 = this.W;
        this.W = i3 + 1;
        iArr2[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.W; i2++) {
            i = (i * 31) + this.V[i2];
        }
        return i;
    }

    public final void i(int i) {
        if (i < 0 || i >= this.W) {
            ev2.j(hi0.i(i, this.W, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.V[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.jy8, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        i(i);
        int[] iArr = this.V;
        int i2 = iArr[i];
        int i3 = this.W;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.W--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            ev2.j("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.V;
        System.arraycopy(iArr, i2, iArr, i, this.W - i2);
        this.W -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        i(i);
        int[] iArr = this.V;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
