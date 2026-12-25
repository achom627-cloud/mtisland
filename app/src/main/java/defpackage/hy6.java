package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hy6 implements Cloneable {
    public /* synthetic */ boolean U;
    public /* synthetic */ int[] V;
    public /* synthetic */ Object[] W;
    public /* synthetic */ int X;

    public hy6(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.V = new int[i5];
        this.W = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final hy6 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        hy6 hy6Var = (hy6) objClone;
        hy6Var.V = (int[]) this.V.clone();
        hy6Var.W = (Object[]) this.W.clone();
        return hy6Var;
    }

    public final Object b(int i) {
        Object obj;
        int iA = e69.a(this.X, i, this.V);
        if (iA < 0 || (obj = this.W[iA]) == us9.a) {
            return null;
        }
        return obj;
    }

    public final int c(int i) {
        if (this.U) {
            us9.b(this);
        }
        return this.V[i];
    }

    public final void d(int i, Object obj) {
        int iA = e69.a(this.X, i, this.V);
        if (iA >= 0) {
            this.W[iA] = obj;
            return;
        }
        int i2 = ~iA;
        int i3 = this.X;
        if (i2 < i3) {
            Object[] objArr = this.W;
            if (objArr[i2] == us9.a) {
                this.V[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.U && i3 >= this.V.length) {
            us9.b(this);
            i2 = ~e69.a(this.X, i, this.V);
        }
        int i4 = this.X;
        if (i4 >= this.V.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.V = Arrays.copyOf(this.V, i8);
            this.W = Arrays.copyOf(this.W, i8);
        }
        int i9 = this.X;
        if (i9 - i2 != 0) {
            int[] iArr = this.V;
            int i10 = i2 + 1;
            bt.j(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.W;
            bt.k(i10, i2, this.X, objArr2, objArr2);
        }
        this.V[i2] = i;
        this.W[i2] = obj;
        this.X++;
    }

    public final int e() {
        if (this.U) {
            us9.b(this);
        }
        return this.X;
    }

    public final Object f(int i) {
        if (this.U) {
            us9.b(this);
        }
        Object[] objArr = this.W;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.X * 28);
        sb.append('{');
        int i = this.X;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objF = f(i2);
            if (objF != this) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
