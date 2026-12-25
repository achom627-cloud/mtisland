package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f76 extends l0 implements RandomAccess {
    public final Object[] U;
    public final int V;
    public int W;
    public int X;

    public f76(int i, Object[] objArr) {
        this.U = objArr;
        if (i < 0) {
            ev2.g(kq5.n("ring buffer filled size should not be negative but it is ", i));
            throw null;
        }
        if (i <= objArr.length) {
            this.V = objArr.length;
            this.X = i;
        } else {
            ev2.f(objArr.length, hi0.o(i, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
            throw null;
        }
    }

    @Override // defpackage.y
    public final int b() {
        return this.X;
    }

    public final void c(int i) {
        if (i < 0) {
            ev2.g(kq5.n("n shouldn't be negative but it is ", i));
            return;
        }
        if (i > this.X) {
            ev2.f(this.X, hi0.o(i, "n shouldn't be greater than the buffer size: n = ", ", size = "));
            return;
        }
        if (i > 0) {
            int i2 = this.W;
            int i3 = this.V;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.U;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.W = i4;
            this.X -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.X;
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.U[(this.W + i) % this.V];
    }

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new ac2(this);
    }

    @Override // defpackage.y, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.X;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.X;
        int i3 = this.W;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.U;
            if (i5 >= i2 || i3 >= this.V) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.y, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }
}
