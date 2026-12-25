package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x68 extends i68 implements RandomAccess {
    public static final float[] X;
    public float[] V;
    public int W;

    static {
        float[] fArr = new float[0];
        X = fArr;
        new x68(fArr, 0, false);
    }

    public x68(float[] fArr, int i, boolean z) {
        super(z);
        this.V = fArr;
        this.W = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i < 0 || i > (i2 = this.W)) {
            ev2.j(vp.r(this.W, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        float[] fArr = this.V;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[kq5.e(length, 3, 2, 1, 10)];
            System.arraycopy(this.V, 0, fArr2, 0, i);
            System.arraycopy(this.V, i, fArr2, i3, this.W - i);
            this.V = fArr2;
        }
        this.V[i] = fFloatValue;
        this.W++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.i68, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof x68)) {
            return super.addAll(collection);
        }
        x68 x68Var = (x68) collection;
        int i = x68Var.W;
        if (i == 0) {
            return false;
        }
        int i2 = this.W;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        float[] fArr = this.V;
        int length = fArr.length;
        if (i3 > length) {
            if (i2 == 0) {
                this.V = new float[i3];
            } else {
                this.V = Arrays.copyOf(fArr, Math.max(i3, kq5.e(length, 3, 2, 1, 10)));
            }
        }
        System.arraycopy(x68Var.V, 0, this.V, this.W, x68Var.W);
        this.W = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(float f) {
        b();
        int i = this.W;
        int length = this.V.length;
        if (i == length) {
            float[] fArr = new float[kq5.e(length, 3, 2, 1, 10)];
            System.arraycopy(this.V, 0, fArr, 0, this.W);
            this.V = fArr;
        }
        float[] fArr2 = this.V;
        int i2 = this.W;
        this.W = i2 + 1;
        fArr2[i2] = f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.W) {
            ev2.j(vp.r(this.W, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.i68, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x68)) {
            return super.equals(obj);
        }
        x68 x68Var = (x68) obj;
        if (this.W != x68Var.W) {
            return false;
        }
        float[] fArr = x68Var.V;
        for (int i = 0; i < this.W; i++) {
            if (Float.floatToIntBits(this.V[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.h78
    public final h78 f(int i) {
        if (i >= this.W) {
            return new x68(i == 0 ? X : Arrays.copyOf(this.V, i), this.W, true);
        }
        b66.j();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        e(i);
        return Float.valueOf(this.V[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.W; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.V[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.V[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i68, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        e(i);
        float[] fArr = this.V;
        float f = fArr[i];
        int i2 = this.W;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.W--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            ev2.j("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.V;
        System.arraycopy(fArr, i2, fArr, i, this.W - i2);
        this.W -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        e(i);
        float[] fArr = this.V;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Float) obj).floatValue());
        return true;
    }
}
