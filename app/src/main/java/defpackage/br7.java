package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class br7 implements Comparable, Serializable {
    public static final br7 W = new br7(0, 0);
    public final long U;
    public final long V;

    public br7(long j, long j2) {
        this.U = j;
        this.V = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        br7 br7Var = (br7) obj;
        br7Var.getClass();
        long j = br7Var.U;
        long j2 = this.U;
        return j2 != j ? Long.compareUnsigned(j2, j) : Long.compareUnsigned(this.V, br7Var.V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br7)) {
            return false;
        }
        br7 br7Var = (br7) obj;
        return this.U == br7Var.U && this.V == br7Var.V;
    }

    public final int hashCode() {
        return Long.hashCode(this.U ^ this.V);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        wm8.b(this.U, bArr, 0, 0, 4);
        bArr[8] = 45;
        wm8.b(this.U, bArr, 9, 4, 6);
        bArr[13] = 45;
        wm8.b(this.U, bArr, 14, 6, 8);
        bArr[18] = 45;
        wm8.b(this.V, bArr, 19, 0, 2);
        bArr[23] = 45;
        wm8.b(this.V, bArr, 24, 2, 8);
        return new String(bArr, fa1.a);
    }
}
