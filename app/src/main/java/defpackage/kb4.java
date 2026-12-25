package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb4 extends OutputStream {
    public final /* synthetic */ int U;
    public long V;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        int length;
        int i4;
        int length2;
        int i5;
        int length3;
        int i6;
        switch (this.U) {
            case 0:
                if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.V += (long) i2;
                return;
            case 1:
                if (i < 0 || i > (length = bArr.length) || i2 < 0 || (i4 = i + i2) > length || i4 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.V += (long) i2;
                return;
            case 2:
                if (i < 0 || i > (length2 = bArr.length) || i2 < 0 || (i5 = i + i2) > length2 || i5 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.V += (long) i2;
                return;
            default:
                if (i < 0 || i > (length3 = bArr.length) || i2 < 0 || (i6 = i + i2) > length3 || i6 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.V += (long) i2;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.U) {
            case 0:
                this.V += (long) bArr.length;
                break;
            case 1:
                this.V += (long) bArr.length;
                break;
            case 2:
                this.V += (long) bArr.length;
                break;
            default:
                this.V += (long) bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.U) {
            case 0:
                this.V++;
                break;
            case 1:
                this.V++;
                break;
            case 2:
                this.V++;
                break;
            default:
                this.V++;
                break;
        }
    }
}
