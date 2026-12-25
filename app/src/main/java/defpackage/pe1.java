package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pe1 extends se1 {
    public final byte[] c;
    public final int d;
    public int e;

    public pe1(int i, byte[] bArr) {
        if (((bArr.length - i) | i) < 0) {
            Locale locale = Locale.US;
            ev2.o(hi0.i(bArr.length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.c = bArr;
        this.e = 0;
        this.d = i;
    }

    @Override // defpackage.se1
    public final void g(byte b) throws ae1 {
        int i = this.e;
        try {
            int i2 = i + 1;
            try {
                this.c[i] = b;
                this.e = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new ae1(i, this.d, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // defpackage.se1
    public final void h(int i, boolean z) throws ae1 {
        r(i, 0);
        g(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.se1
    public final void i(int i, ec0 ec0Var) throws ae1 {
        r(i, 2);
        t(ec0Var.size());
        ec0Var.n(this);
    }

    @Override // defpackage.se1
    public final void j(int i, int i2) throws ae1 {
        r(i, 5);
        k(i2);
    }

    @Override // defpackage.se1
    public final void k(int i) throws ae1 {
        int i2 = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i2, this.d, 4, e);
        }
    }

    @Override // defpackage.se1
    public final void l(int i, long j) throws ae1 {
        r(i, 1);
        m(j);
    }

    @Override // defpackage.se1
    public final void m(long j) throws ae1 {
        int i = this.e;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(i, this.d, 8, e);
        }
    }

    @Override // defpackage.se1
    public final void n(int i, int i2) throws ae1 {
        r(i, 0);
        o(i2);
    }

    @Override // defpackage.se1
    public final void o(int i) throws ae1 {
        if (i >= 0) {
            t(i);
        } else {
            v(i);
        }
    }

    @Override // defpackage.se1
    public final void p(byte[] bArr, int i, int i2) throws ae1 {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(this.e, this.d, i2, e);
        }
    }

    @Override // defpackage.se1
    public final void q(String str, int i) throws ae1 {
        r(i, 2);
        int i2 = this.e;
        try {
            int iE = se1.e(str.length() * 3);
            int iE2 = se1.e(str.length());
            byte[] bArr = this.c;
            if (iE2 != iE) {
                t(nq7.a(str));
                int i3 = this.e;
                this.e = nq7.a.b(str, bArr, i3, bArr.length - i3);
                return;
            }
            int i4 = i2 + iE2;
            this.e = i4;
            int iB = nq7.a.b(str, bArr, i4, bArr.length - i4);
            this.e = i2;
            t((iB - i2) - iE2);
            this.e = iB;
        } catch (IndexOutOfBoundsException e) {
            throw new ae1(e);
        }
    }

    @Override // defpackage.se1
    public final void r(int i, int i2) throws ae1 {
        t((i << 3) | i2);
    }

    @Override // defpackage.se1
    public final void s(int i, int i2) throws ae1 {
        r(i, 0);
        t(i2);
    }

    @Override // defpackage.se1
    public final void t(int i) throws ae1 {
        int i2;
        int i3 = this.e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new ae1(i2, this.d, 1, e);
                }
            }
            throw new ae1(i2, this.d, 1, e);
        }
    }

    @Override // defpackage.se1
    public final void u(int i, long j) throws ae1 {
        r(i, 0);
        v(j);
    }

    @Override // defpackage.se1
    public final void v(long j) throws ae1 {
        int i;
        int i2 = this.e;
        boolean z = se1.b;
        byte[] bArr = this.c;
        if (!z || w() < 10) {
            while ((j & (-128)) != 0) {
                i = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i2 = i;
                } catch (IndexOutOfBoundsException e) {
                    throw new ae1(i, this.d, 1, e);
                }
            }
            i = i2 + 1;
            bArr[i2] = (byte) j;
        } else {
            while ((j & (-128)) != 0) {
                tn7.k(bArr, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            tn7.k(bArr, i2, (byte) j);
        }
        this.e = i;
    }

    public final int w() {
        return this.d - this.e;
    }
}
