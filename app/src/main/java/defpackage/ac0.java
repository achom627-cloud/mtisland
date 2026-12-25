package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ac0 extends ec0 {
    public final byte[] X;
    public final int Y;
    public final int Z;

    public ac0(byte[] bArr, int i, int i2) {
        ec0.c(i, i + i2, bArr.length);
        this.X = bArr;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.ec0
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.X, this.Y, bArr, 0, i);
    }

    @Override // defpackage.ec0
    public final boolean j(ec0 ec0Var) {
        if (!(ec0Var instanceof fc0) && !(ec0Var instanceof ac0)) {
            return ec0Var.j(this);
        }
        int size = ec0Var.size();
        int i = this.Z;
        if (i > size) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > ec0Var.size()) {
            StringBuilder sbO = hi0.o(i, "Ran off end of other: 0, ", ", ");
            sbO.append(ec0Var.size());
            throw new IllegalArgumentException(sbO.toString());
        }
        boolean z = ec0Var instanceof fc0;
        byte[] bArr = this.X;
        int i2 = this.Y;
        if (z) {
            return ec0.b(i2, 0, i, bArr, ((fc0) ec0Var).X);
        }
        if (!(ec0Var instanceof ac0)) {
            return ec0Var.m(0, i).equals(m(i2, i + i2));
        }
        ac0 ac0Var = (ac0) ec0Var;
        return ec0.b(i2, ac0Var.Y, i, bArr, ac0Var.X);
    }

    @Override // defpackage.ec0
    public final byte k(int i) {
        return this.X[this.Y + i];
    }

    @Override // defpackage.ec0
    public final int l(int i, int i2) {
        return xy3.b(i, this.X, this.Y, i2);
    }

    @Override // defpackage.ec0
    public final ec0 m(int i, int i2) {
        int iC = ec0.c(i, i2, this.Z);
        if (iC == 0) {
            return ec0.V;
        }
        return new ac0(this.X, this.Y + i, iC);
    }

    @Override // defpackage.ec0
    public final void n(se1 se1Var) {
        se1Var.p(this.X, this.Y, this.Z);
    }

    @Override // defpackage.ec0
    public final int size() {
        return this.Z;
    }
}
