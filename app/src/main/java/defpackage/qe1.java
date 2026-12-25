package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe1 extends se1 {
    public final byte[] c;
    public final int d;
    public int e;
    public final OutputStream f;

    public qe1(OutputStream outputStream, int i) {
        if (outputStream == null) {
            b66.d("out");
            throw null;
        }
        this.f = outputStream;
        if (i < 0) {
            ev2.o("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.c = bArr;
        this.d = bArr.length;
    }

    public final void A(long j) {
        boolean z = se1.b;
        byte[] bArr = this.c;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.e;
                if (j2 == 0) {
                    this.e = i + 1;
                    tn7.k(bArr, i, (byte) j);
                    return;
                } else {
                    this.e = i + 1;
                    tn7.k(bArr, i, (byte) (((int) j) | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.e;
                if (j3 == 0) {
                    this.e = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.e = i2 + 1;
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void B() {
        this.f.write(this.c, 0, this.e);
        this.e = 0;
    }

    public final void C(int i) {
        if (this.d - this.e < i) {
            B();
        }
    }

    public final void D(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.e;
        int i4 = this.d;
        int i5 = i4 - i3;
        byte[] bArr2 = this.c;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.e = i4;
        B();
        if (i7 > i4) {
            this.f.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.e = i7;
        }
    }

    @Override // defpackage.se1
    public final void g(byte b) {
        if (this.e == this.d) {
            B();
        }
        int i = this.e;
        this.c[i] = b;
        this.e = i + 1;
    }

    @Override // defpackage.se1
    public final void h(int i, boolean z) {
        C(11);
        y(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.e;
        this.c[i2] = b;
        this.e = i2 + 1;
    }

    @Override // defpackage.se1
    public final void i(int i, ec0 ec0Var) {
        r(i, 2);
        t(ec0Var.size());
        ec0Var.n(this);
    }

    @Override // defpackage.se1
    public final void j(int i, int i2) {
        C(14);
        y(i, 5);
        w(i2);
    }

    @Override // defpackage.se1
    public final void k(int i) {
        C(4);
        w(i);
    }

    @Override // defpackage.se1
    public final void l(int i, long j) {
        C(18);
        y(i, 1);
        x(j);
    }

    @Override // defpackage.se1
    public final void m(long j) {
        C(8);
        x(j);
    }

    @Override // defpackage.se1
    public final void n(int i, int i2) {
        C(20);
        y(i, 0);
        if (i2 >= 0) {
            z(i2);
        } else {
            A(i2);
        }
    }

    @Override // defpackage.se1
    public final void o(int i) {
        if (i >= 0) {
            t(i);
        } else {
            v(i);
        }
    }

    @Override // defpackage.se1
    public final void p(byte[] bArr, int i, int i2) throws IOException {
        D(bArr, i, i2);
    }

    @Override // defpackage.se1
    public final void q(String str, int i) throws IOException {
        r(i, 2);
        int length = str.length() * 3;
        int iE = se1.e(length);
        int i2 = iE + length;
        int i3 = this.d;
        if (i2 > i3) {
            byte[] bArr = new byte[length];
            int iB = nq7.a.b(str, bArr, 0, length);
            t(iB);
            D(bArr, 0, iB);
            return;
        }
        if (i2 > i3 - this.e) {
            B();
        }
        int iE2 = se1.e(str.length());
        int i4 = this.e;
        byte[] bArr2 = this.c;
        try {
            if (iE2 != iE) {
                int iA = nq7.a(str);
                z(iA);
                this.e = nq7.a.b(str, bArr2, this.e, iA);
                return;
            }
            int i5 = i4 + iE2;
            this.e = i5;
            int iB2 = nq7.a.b(str, bArr2, i5, i3 - i5);
            this.e = i4;
            z((iB2 - i4) - iE2);
            this.e = iB2;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ae1((IndexOutOfBoundsException) e);
        }
    }

    @Override // defpackage.se1
    public final void r(int i, int i2) {
        t((i << 3) | i2);
    }

    @Override // defpackage.se1
    public final void s(int i, int i2) {
        C(20);
        y(i, 0);
        z(i2);
    }

    @Override // defpackage.se1
    public final void t(int i) {
        C(5);
        z(i);
    }

    @Override // defpackage.se1
    public final void u(int i, long j) {
        C(20);
        y(i, 0);
        A(j);
    }

    @Override // defpackage.se1
    public final void v(long j) {
        C(10);
        A(j);
    }

    public final void w(int i) {
        int i2 = this.e;
        byte[] bArr = this.c;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.e = i2 + 4;
    }

    public final void x(long j) {
        int i = this.e;
        byte[] bArr = this.c;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.e = i + 8;
    }

    public final void y(int i, int i2) {
        z((i << 3) | i2);
    }

    public final void z(int i) {
        boolean z = se1.b;
        byte[] bArr = this.c;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.e;
                if (i2 == 0) {
                    this.e = i3 + 1;
                    tn7.k(bArr, i3, (byte) i);
                    return;
                } else {
                    this.e = i3 + 1;
                    tn7.k(bArr, i3, (byte) (i | 128));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.e;
                if (i4 == 0) {
                    this.e = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.e = i5 + 1;
                    bArr[i5] = (byte) (i | 128);
                    i >>>= 7;
                }
            }
        }
    }
}
