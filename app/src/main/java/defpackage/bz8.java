package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bz8 extends kz8 {
    public final byte[] W;
    public final int X;
    public final int Y;

    public bz8(byte[] bArr, int i, int i2) {
        kz8.l(i, i + i2, bArr.length);
        this.W = bArr;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.kz8
    public final byte b(int i) {
        return this.W[this.X + i];
    }

    @Override // defpackage.kz8
    public final int c(int i, int i2) {
        return g39.a(i, this.W, this.X, i2);
    }

    @Override // defpackage.kz8
    public final int e() {
        return this.Y;
    }

    @Override // defpackage.kz8
    public final kz8 h(int i, int i2) {
        int iL = kz8.l(i, i2, this.Y);
        if (iL == 0) {
            return kz8.V;
        }
        return new bz8(this.W, this.X + i, iL);
    }

    @Override // defpackage.kz8
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.W, this.X, bArr, 0, i);
    }

    @Override // defpackage.kz8
    public final void j(vp vpVar) {
        vpVar.v(this.W, this.X, this.Y);
    }

    @Override // defpackage.kz8
    public final boolean k(kz8 kz8Var) {
        boolean z = kz8Var instanceof mz8;
        if (!z && !(kz8Var instanceof bz8)) {
            return kz8Var.k(this);
        }
        int iE = kz8Var.e();
        int i = this.Y;
        if (i > iE) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > kz8Var.e()) {
            ev2.o(hi0.i(i, kz8Var.e(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        byte[] bArr = this.W;
        int i2 = this.X;
        if (z) {
            return kz8.n(i2, 0, i, bArr, ((mz8) kz8Var).W);
        }
        if (!(kz8Var instanceof bz8)) {
            return kz8Var.h(0, i).equals(h(i2, i + i2));
        }
        bz8 bz8Var = (bz8) kz8Var;
        return kz8.n(i2, bz8Var.X, i, bArr, bz8Var.W);
    }
}
