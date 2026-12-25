package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b40 implements Cloneable {
    public static final int[] W = new int[0];
    public int V = 0;
    public int[] U = W;

    public final void a(boolean z) {
        c(this.V + 1);
        if (z) {
            int[] iArr = this.U;
            int i = this.V;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.V++;
    }

    public final void b(int i, int i2) {
        if (i2 < 0 || i2 > 32) {
            ev2.o("Num bits must be between 0 and 32");
            return;
        }
        int i3 = this.V;
        c(i3 + i2);
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            if (((1 << i4) & i) != 0) {
                int[] iArr = this.U;
                int i5 = i3 / 32;
                iArr[i5] = iArr[i5] | (1 << (i3 & 31));
            }
            i3++;
        }
        this.V = i3;
    }

    public final void c(int i) {
        if (i > this.U.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i / 0.75f)) + 31) / 32];
            int[] iArr2 = this.U;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.U = iArr;
        }
    }

    public final Object clone() {
        int[] iArr = (int[]) this.U.clone();
        int i = this.V;
        b40 b40Var = new b40();
        b40Var.U = iArr;
        b40Var.V = i;
        return b40Var;
    }

    public final boolean d(int i) {
        return (this.U[i / 32] & (1 << (i & 31))) != 0;
    }

    public final int e() {
        return (this.V + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) obj;
        return this.V == b40Var.V && Arrays.equals(this.U, b40Var.U);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.U) + (this.V * 31);
    }

    public final String toString() {
        int i = this.V;
        StringBuilder sb = new StringBuilder((i / 8) + i + 1);
        for (int i2 = 0; i2 < this.V; i2++) {
            if ((i2 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(d(i2) ? 'X' : '.');
        }
        return sb.toString();
    }
}
