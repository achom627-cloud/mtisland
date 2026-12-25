package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g78 extends i68 implements RandomAccess {
    public static final int[] X;
    public int[] V;
    public int W;

    static {
        int[] iArr = new int[0];
        X = iArr;
        new g78(iArr, 0, false);
    }

    public g78(int[] iArr, int i, boolean z) {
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
            ev2.j(vp.r(this.W, i, (byte) 13, "Index:", ", Size:"));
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

    @Override // defpackage.i68, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof g78)) {
            return super.addAll(collection);
        }
        g78 g78Var = (g78) collection;
        int i = g78Var.W;
        if (i == 0) {
            return false;
        }
        int i2 = this.W;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        int[] iArr = this.V;
        int length = iArr.length;
        if (i3 > length) {
            if (i2 == 0) {
                this.V = new int[i3];
            } else {
                this.V = Arrays.copyOf(iArr, Math.max(i3, kq5.e(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(g78Var.V, 0, this.V, this.W, g78Var.W);
        this.W = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final int c(int i) {
        h(i);
        return this.V[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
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

    @Override // defpackage.i68, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g78)) {
            return super.equals(obj);
        }
        g78 g78Var = (g78) obj;
        if (this.W != g78Var.W) {
            return false;
        }
        int[] iArr = g78Var.V;
        for (int i = 0; i < this.W; i++) {
            if (this.V[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.h78
    public final h78 f(int i) {
        if (i >= this.W) {
            return new g78(i == 0 ? X : Arrays.copyOf(this.V, i), this.W, true);
        }
        b66.j();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Integer.valueOf(this.V[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.W) {
            ev2.j(vp.r(this.W, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.W; i2++) {
            i = (i * 31) + this.V[i2];
        }
        return i;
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

    @Override // defpackage.i68, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        h(i);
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
        h(i);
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
        e(((Integer) obj).intValue());
        return true;
    }
}
