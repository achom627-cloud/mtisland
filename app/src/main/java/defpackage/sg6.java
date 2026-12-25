package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sg6 extends ic0 {
    public final transient byte[][] Y;
    public final transient int[] Z;

    public sg6(byte[][] bArr, int[] iArr) {
        super(ic0.X.U);
        this.Y = bArr;
        this.Z = iArr;
    }

    @Override // defpackage.ic0
    public final String a() {
        return u().a();
    }

    @Override // defpackage.ic0
    public final ic0 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.Y;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.Z;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new ic0(bArrDigest);
    }

    @Override // defpackage.ic0
    public final int d() {
        return this.Z[this.Y.length - 1];
    }

    @Override // defpackage.ic0
    public final String e() {
        return u().e();
    }

    @Override // defpackage.ic0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ic0) {
            ic0 ic0Var = (ic0) obj;
            if (ic0Var.d() == d() && l(0, ic0Var, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ic0
    public final int f(int i, byte[] bArr) {
        bArr.getClass();
        return u().f(i, bArr);
    }

    @Override // defpackage.ic0
    public final byte[] h() {
        return r();
    }

    @Override // defpackage.ic0
    public final int hashCode() {
        int i = this.V;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.Y;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.Z;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.V = i3;
        return i3;
    }

    @Override // defpackage.ic0
    public final byte i(int i) {
        byte[][] bArr = this.Y;
        int length = bArr.length - 1;
        int[] iArr = this.Z;
        fy9.b(iArr[length], i, 1L);
        int iD = dy9.d(this, i);
        return bArr[iD][(i - (iD == 0 ? 0 : iArr[iD - 1])) + iArr[bArr.length + iD]];
    }

    @Override // defpackage.ic0
    public final int j(int i, byte[] bArr) {
        bArr.getClass();
        return u().j(i, bArr);
    }

    @Override // defpackage.ic0
    public final boolean l(int i, ic0 ic0Var, int i2) {
        ic0Var.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iD = dy9.d(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.Z;
                int i5 = iD == 0 ? 0 : iArr[iD - 1];
                int i6 = iArr[iD] - i5;
                byte[][] bArr = this.Y;
                int i7 = iArr[bArr.length + iD];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (ic0Var.m(i4, bArr[iD], (i - i5) + i7, iMin)) {
                    i4 += iMin;
                    i += iMin;
                    iD++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ic0
    public final boolean m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i < 0 || i > d() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iD = dy9.d(this, i);
        while (i < i4) {
            int[] iArr = this.Z;
            int i5 = iD == 0 ? 0 : iArr[iD - 1];
            int i6 = iArr[iD] - i5;
            byte[][] bArr2 = this.Y;
            int i7 = iArr[bArr2.length + iD];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!fy9.a((i - i5) + i7, i2, iMin, bArr2[iD], bArr)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iD++;
        }
        return true;
    }

    @Override // defpackage.ic0
    public final String n(Charset charset) {
        charset.getClass();
        return u().n(charset);
    }

    @Override // defpackage.ic0
    public final ic0 o(int i, int i2) {
        if (i < 0) {
            ev2.g(j33.m(i, "beginIndex=", " < 0"));
            return null;
        }
        if (i2 > d()) {
            StringBuilder sbO = hi0.o(i2, "endIndex=", " > length(");
            sbO.append(d());
            sbO.append(')');
            throw new IllegalArgumentException(sbO.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            ev2.g(hi0.i(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return ic0.X;
        }
        int iD = dy9.d(this, i);
        int iD2 = dy9.d(this, i2 - 1);
        byte[][] bArr = this.Y;
        byte[][] bArr2 = (byte[][]) bt.r(bArr, iD, iD2 + 1);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.Z;
        if (iD <= iD2) {
            int i4 = iD;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iD2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iD != 0 ? iArr2[iD - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new sg6(bArr2, iArr);
    }

    @Override // defpackage.ic0
    public final ic0 q() {
        return u().q();
    }

    @Override // defpackage.ic0
    public final byte[] r() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.Y;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.Z;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            bt.i(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.ic0
    public final void t(c90 c90Var, int i) {
        int iD = dy9.d(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.Z;
            int i3 = iD == 0 ? 0 : iArr[iD - 1];
            int i4 = iArr[iD] - i3;
            byte[][] bArr = this.Y;
            int i5 = iArr[bArr.length + iD];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            ng6 ng6Var = new ng6(bArr[iD], i6, i6 + iMin, true, false);
            ng6 ng6Var2 = c90Var.U;
            if (ng6Var2 == null) {
                ng6Var.g = ng6Var;
                ng6Var.f = ng6Var;
                c90Var.U = ng6Var;
            } else {
                ng6 ng6Var3 = ng6Var2.g;
                ng6Var3.getClass();
                ng6Var3.b(ng6Var);
            }
            i2 += iMin;
            iD++;
        }
        c90Var.V += (long) i;
    }

    @Override // defpackage.ic0
    public final String toString() {
        return u().toString();
    }

    public final ic0 u() {
        return new ic0(r());
    }
}
