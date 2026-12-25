package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bc0 extends gc0 {
    public final int Y;
    public final int Z;

    public bc0(byte[] bArr, int i, int i2) {
        super(bArr);
        gc0.c(i, i + i2, bArr.length);
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.gc0
    public final byte b(int i) {
        int i2 = this.Z;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.V[this.Y + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(kq5.n("Index < 0: ", i));
        }
        throw new ArrayIndexOutOfBoundsException(hi0.i(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.gc0
    public final void h(int i, byte[] bArr) {
        System.arraycopy(this.V, this.Y, bArr, 0, i);
    }

    @Override // defpackage.gc0
    public final int i() {
        return this.Y;
    }

    @Override // defpackage.gc0
    public final byte j(int i) {
        return this.V[this.Y + i];
    }

    @Override // defpackage.gc0
    public final int size() {
        return this.Z;
    }
}
