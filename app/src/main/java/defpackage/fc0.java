package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fc0 extends ec0 {
    public final byte[] X;

    public fc0(byte[] bArr) {
        bArr.getClass();
        this.X = bArr;
    }

    @Override // defpackage.ec0
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.X, 0, bArr, 0, i);
    }

    @Override // defpackage.ec0
    public final boolean j(ec0 ec0Var) {
        boolean z = ec0Var instanceof fc0;
        byte[] bArr = this.X;
        if (z) {
            return Arrays.equals(bArr, ((fc0) ec0Var).X);
        }
        if (!(ec0Var instanceof ac0)) {
            return ec0Var.j(this);
        }
        int length = bArr.length;
        ac0 ac0Var = (ac0) ec0Var;
        int i = ac0Var.Z;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > i) {
            ev2.o(hi0.i(length, i, "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (ec0Var instanceof fc0) {
            return ec0.b(0, 0, length, bArr, ((fc0) ec0Var).X);
        }
        return ec0.b(0, ac0Var.Y, length, bArr, ac0Var.X);
    }

    @Override // defpackage.ec0
    public final byte k(int i) {
        return this.X[i];
    }

    @Override // defpackage.ec0
    public final int l(int i, int i2) {
        return xy3.b(i, this.X, 0, i2);
    }

    @Override // defpackage.ec0
    public final ec0 m(int i, int i2) {
        byte[] bArr = this.X;
        int iC = ec0.c(0, i2, bArr.length);
        return iC == 0 ? ec0.V : new ac0(bArr, 0, iC);
    }

    @Override // defpackage.ec0
    public final void n(se1 se1Var) {
        byte[] bArr = this.X;
        se1Var.p(bArr, 0, bArr.length);
    }

    @Override // defpackage.ec0
    public final int size() {
        return this.X.length;
    }
}
