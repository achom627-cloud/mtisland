package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c40 implements Cloneable {
    public int U;
    public int V;
    public int W;
    public int[] X;

    public c40(int i, int i2) {
        if (i < 1 || i2 < 1) {
            ev2.o("Both dimensions must be greater than 0");
            throw null;
        }
        this.U = i;
        this.V = i2;
        int i3 = (i + 31) / 32;
        this.W = i3;
        this.X = new int[i3 * i2];
    }

    public final boolean a(int i, int i2) {
        return ((this.X[(i / 32) + (i2 * this.W)] >>> (i & 31)) & 1) != 0;
    }

    public final void b(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.W);
        int[] iArr = this.X;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final void c(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            ev2.o("Left and top must be nonnegative");
            return;
        }
        if (i4 < 1 || i3 < 1) {
            ev2.o("Height and width must be at least 1");
            return;
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.V || i5 > this.U) {
            ev2.o("The region must fit inside the matrix");
            return;
        }
        while (i2 < i6) {
            int i7 = this.W * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int[] iArr = this.X;
                int i9 = (i8 / 32) + i7;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public final Object clone() {
        int i = this.U;
        int i2 = this.V;
        int i3 = this.W;
        int[] iArr = (int[]) this.X.clone();
        c40 c40Var = new c40();
        c40Var.U = i;
        c40Var.V = i2;
        c40Var.W = i3;
        c40Var.X = iArr;
        return c40Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c40)) {
            return false;
        }
        c40 c40Var = (c40) obj;
        return this.U == c40Var.U && this.V == c40Var.V && this.W == c40Var.W && Arrays.equals(this.X, c40Var.X);
    }

    public final int hashCode() {
        int i = this.U;
        return Arrays.hashCode(this.X) + (((((((i * 31) + i) * 31) + this.V) * 31) + this.W) * 31);
    }

    public final String toString() {
        int i = this.V;
        int i2 = this.U;
        StringBuilder sb = new StringBuilder((i2 + 1) * i);
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                sb.append(a(i4, i3) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
