package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf8 extends InputStream {
    public byte[][] U = null;
    public byte[] V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;

    public uf8(byte[] bArr) {
        int length = bArr.length;
        this.V = length <= 0 ? null : bArr;
        this.Y = length;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.Y;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        byte[][] bArr = this.U;
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                vf8.b(bArr2);
            }
        } else {
            byte[] bArr3 = this.V;
            if (bArr3 != null) {
                vf8.b(bArr3);
            }
        }
        this.V = null;
        this.U = null;
    }

    public final void g() {
        int i;
        this.W++;
        this.X = 0;
        while (true) {
            byte[][] bArr = this.U;
            if (bArr == null || (i = this.W) >= bArr.length || this.Y <= 0) {
                break;
            }
            byte[] bArr2 = bArr[i];
            if (bArr2.length > 0) {
                this.V = bArr2;
                return;
            }
            this.W = i + 1;
        }
        this.V = null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        c89.q(i, i + i2, bArr.length);
        if (i2 == 0) {
            return 0;
        }
        int i3 = i2;
        while (true) {
            byte[] bArr2 = this.V;
            if (bArr2 == null) {
                break;
            }
            int[] iArr = {i3, bArr2.length - this.X, this.Y};
            int i4 = iArr[0];
            for (int i5 = 1; i5 < 3; i5++) {
                int i6 = iArr[i5];
                if (i6 < i4) {
                    i4 = i6;
                }
            }
            System.arraycopy(this.V, this.X, bArr, i, i4);
            i += i4;
            i3 -= i4;
            int i7 = this.Y - i4;
            this.Y = i7;
            if (i3 == 0) {
                int i8 = this.X + i4;
                this.X = i8;
                if (i8 != this.V.length && i7 != 0) {
                    break;
                }
                g();
                break;
            }
            g();
        }
        int i9 = i2 - i3;
        if (i9 > 0) {
            return i9;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.V;
        if (bArr == null) {
            return -1;
        }
        int i = this.X;
        int i2 = i + 1;
        this.X = i2;
        int i3 = bArr[i] & 255;
        int i4 = this.Y - 1;
        this.Y = i4;
        if (i2 != bArr.length && i4 != 0) {
            return i3;
        }
        g();
        return i3;
    }
}
