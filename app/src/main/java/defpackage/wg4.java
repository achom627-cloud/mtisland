package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wg4 implements Cloneable {
    public /* synthetic */ boolean U;
    public /* synthetic */ long[] V;
    public /* synthetic */ Object[] W;
    public /* synthetic */ int X;

    public wg4(int i) {
        if (i == 0) {
            this.V = e69.b;
            this.W = e69.c;
            return;
        }
        int i2 = i * 8;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.V = new long[i5];
        this.W = new Object[i5];
    }

    public final void a() {
        int i = this.X;
        Object[] objArr = this.W;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.X = 0;
        this.U = false;
    }

    public final boolean b(long j) {
        if (this.U) {
            int i = this.X;
            long[] jArr = this.V;
            Object[] objArr = this.W;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != xa9.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.U = false;
            this.X = i2;
        }
        return e69.b(this.V, this.X, j) >= 0;
    }

    public final Object c(long j) {
        Object obj;
        int iB = e69.b(this.V, this.X, j);
        if (iB < 0 || (obj = this.W[iB]) == xa9.a) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        wg4 wg4Var = (wg4) objClone;
        wg4Var.V = (long[]) this.V.clone();
        wg4Var.W = (Object[]) this.W.clone();
        return wg4Var;
    }

    public final long d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.X)) {
            ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
            return 0L;
        }
        if (this.U) {
            long[] jArr = this.V;
            Object[] objArr = this.W;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != xa9.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.U = false;
            this.X = i3;
        }
        return this.V[i];
    }

    public final void e(long j, Object obj) {
        int iB = e69.b(this.V, this.X, j);
        if (iB >= 0) {
            this.W[iB] = obj;
            return;
        }
        int i = ~iB;
        int i2 = this.X;
        Object obj2 = xa9.a;
        if (i < i2) {
            Object[] objArr = this.W;
            if (objArr[i] == obj2) {
                this.V[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.U) {
            long[] jArr = this.V;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.W;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.U = false;
                this.X = i3;
                i = ~e69.b(this.V, i3, j);
            }
        }
        int i5 = this.X;
        if (i5 >= this.V.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.V = Arrays.copyOf(this.V, i9);
            this.W = Arrays.copyOf(this.W, i9);
        }
        int i10 = this.X;
        if (i10 - i != 0) {
            long[] jArr2 = this.V;
            int i11 = i + 1;
            bt.m(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.W;
            bt.k(i11, i, this.X, objArr3, objArr3);
        }
        this.V[i] = j;
        this.W[i] = obj;
        this.X++;
    }

    public final void f(long j) {
        int iB = e69.b(this.V, this.X, j);
        if (iB >= 0) {
            Object[] objArr = this.W;
            Object obj = objArr[iB];
            Object obj2 = xa9.a;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.U = true;
            }
        }
    }

    public final int g() {
        if (this.U) {
            int i = this.X;
            long[] jArr = this.V;
            Object[] objArr = this.W;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != xa9.a) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.U = false;
            this.X = i2;
        }
        return this.X;
    }

    public final Object h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.X)) {
            ev2.o(kq5.n("Expected index to be within 0..size()-1, but was ", i));
            return null;
        }
        if (this.U) {
            long[] jArr = this.V;
            Object[] objArr = this.W;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != xa9.a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.U = false;
            this.X = i3;
        }
        return this.W[i];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.X * 28);
        sb.append('{');
        int i = this.X;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(d(i2));
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ wg4(Object obj) {
        this(10);
    }
}
