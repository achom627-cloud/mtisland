package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mz8 extends kz8 {
    public final byte[] W;

    public mz8(byte[] bArr) {
        this.W = bArr;
    }

    @Override // defpackage.kz8
    public final byte b(int i) {
        return this.W[i];
    }

    @Override // defpackage.kz8
    public final int c(int i, int i2) {
        return g39.a(i, this.W, 0, i2);
    }

    @Override // defpackage.kz8
    public final int e() {
        return this.W.length;
    }

    @Override // defpackage.kz8
    public final kz8 h(int i, int i2) {
        byte[] bArr = this.W;
        int iL = kz8.l(0, i2, bArr.length);
        return iL == 0 ? kz8.V : new bz8(bArr, 0, iL);
    }

    @Override // defpackage.kz8
    public final void i(int i, byte[] bArr) {
        System.arraycopy(this.W, 0, bArr, 0, i);
    }

    @Override // defpackage.kz8
    public final void j(vp vpVar) {
        byte[] bArr = this.W;
        vpVar.v(bArr, 0, bArr.length);
    }

    @Override // defpackage.kz8
    public final boolean k(kz8 kz8Var) {
        boolean z = kz8Var instanceof mz8;
        byte[] bArr = this.W;
        if (z) {
            return Arrays.equals(bArr, ((mz8) kz8Var).W);
        }
        boolean z2 = kz8Var instanceof bz8;
        if (!z2) {
            return kz8Var.k(this);
        }
        bz8 bz8Var = (bz8) kz8Var;
        int i = bz8Var.Y;
        int length = bArr.length;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i) {
            ev2.o(hi0.i(length, i, "Ran off end of other: 0, ", ", "));
            return false;
        }
        if (z) {
            return kz8.n(0, 0, length, bArr, ((mz8) kz8Var).W);
        }
        if (!z2) {
            return kz8Var.h(0, length).equals(h(0, length));
        }
        return kz8.n(0, bz8Var.X, length, bArr, bz8Var.W);
    }
}
