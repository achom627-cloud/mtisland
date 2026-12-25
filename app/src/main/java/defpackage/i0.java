package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class i0 implements Iterator, h34 {
    public final /* synthetic */ int U;
    public int V;
    public final Object W;

    public i0(dt2 dt2Var) {
        this.U = 2;
        this.W = dt2Var;
        this.V = dt2Var.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.U;
        Object obj = this.W;
        switch (i) {
            case 0:
                return this.V < ((l0) obj).b();
            case 1:
                return this.V < ((Object[]) obj).length;
            case 2:
                return this.V > 0;
            case 3:
                return this.V < ((hy6) obj).e();
            case 4:
                return this.V < ((byte[]) obj).length;
            case 5:
                return this.V < ((int[]) obj).length;
            case 6:
                return this.V < ((long[]) obj).length;
            default:
                return this.V < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        Object obj = this.W;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    e83.b();
                    return null;
                }
                int i2 = this.V;
                this.V = i2 + 1;
                return ((l0) obj).get(i2);
            case 1:
                try {
                    int i3 = this.V;
                    this.V = i3 + 1;
                    return ((Object[]) obj)[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.V--;
                    b66.l(e.getMessage());
                    return null;
                }
            case 2:
                dt2 dt2Var = (dt2) obj;
                int i4 = dt2Var.c;
                int i5 = this.V;
                this.V = i5 - 1;
                return dt2Var.e[i4 - i5];
            case 3:
                int i6 = this.V;
                this.V = i6 + 1;
                return ((hy6) obj).f(i6);
            case 4:
                int i7 = this.V;
                byte[] bArr = (byte[]) obj;
                if (i7 < bArr.length) {
                    this.V = i7 + 1;
                    return new ek7(bArr[i7]);
                }
                b66.l(String.valueOf(i7));
                return null;
            case 5:
                int i8 = this.V;
                int[] iArr = (int[]) obj;
                if (i8 < iArr.length) {
                    this.V = i8 + 1;
                    return new pk7(iArr[i8]);
                }
                b66.l(String.valueOf(i8));
                return null;
            case 6:
                int i9 = this.V;
                long[] jArr = (long[]) obj;
                if (i9 < jArr.length) {
                    this.V = i9 + 1;
                    return new uk7(jArr[i9]);
                }
                b66.l(String.valueOf(i9));
                return null;
            default:
                int i10 = this.V;
                short[] sArr = (short[]) obj;
                if (i10 < sArr.length) {
                    this.V = i10 + 1;
                    return new dl7(sArr[i10]);
                }
                b66.l(String.valueOf(i10));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.U) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public i0(Object[] objArr) {
        this.U = 1;
        objArr.getClass();
        this.W = objArr;
    }

    public /* synthetic */ i0(int i, Object obj) {
        this.U = i;
        this.W = obj;
    }
}
