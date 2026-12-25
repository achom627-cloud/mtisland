package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q68 extends s68 {
    public final byte[] d;
    public final int e;
    public int f;
    public int h;
    public int i = Integer.MAX_VALUE;
    public int g = 0;

    public /* synthetic */ q68(int i, byte[] bArr) {
        this.d = bArr;
        this.e = i;
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[PHI: r5
      0x0072: PHI (r5v5 int) = (r5v4 int), (r5v9 int), (r5v11 int) binds: [B:17:0x0045, B:21:0x0051, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.s68
    public final int A() throws l78 {
        try {
            int i = this.g;
            byte[] bArr = this.d;
            int i2 = i + 1;
            int i3 = bArr[i];
            if (i3 < 0) {
                int i4 = i + 2;
                int i5 = (bArr[i2] << 7) ^ i3;
                if (i5 < 0) {
                    i3 = (i5 == true ? 1 : 0) ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (i5 == true ? 1 : 0) ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        int i8 = i7 ^ 16256;
                        i2 = i6;
                        i3 = i8;
                    } else {
                        i4 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            i3 = i9 ^ (-2080896);
                        } else {
                            int i10 = i + 5;
                            int i11 = bArr[i4];
                            int i12 = (i9 ^ (i11 << 28)) ^ 266354560;
                            if (i11 < 0) {
                                i4 = i + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i + 7;
                                    if (bArr[i4] < 0) {
                                        i4 = i + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i + 9;
                                            if (bArr[i4] < 0) {
                                                int i13 = i + 10;
                                                if (bArr[i10] < 0) {
                                                    throw new l78("CodedInputStream encountered a malformed varint.");
                                                }
                                                i3 = i12;
                                                i2 = i13;
                                            } else {
                                                int i14 = i10;
                                                i3 = i12;
                                                i2 = i14;
                                            }
                                        }
                                    } else {
                                        int i15 = i10;
                                        i3 = i12;
                                        i2 = i15;
                                    }
                                }
                                i3 = i12;
                            } else {
                                int i16 = i10;
                                i3 = i12;
                                i2 = i16;
                            }
                        }
                    }
                }
                i2 = i4;
            }
            this.g = i2;
            if (i2 <= this.f) {
                return i3;
            }
            throw new l78("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IndexOutOfBoundsException unused) {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (l78 e) {
            if (this.g <= this.f) {
                throw e;
            }
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    @Override // defpackage.s68
    public final int B(int i) throws l78 {
        if (i < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.g;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - i2) {
                b66.p("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i4 = this.i;
        if (i3 > i4) {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.i = i3;
        int i5 = this.e;
        if (i3 > i5) {
            i3 = i5;
        }
        this.f = i3;
        return i4;
    }

    @Override // defpackage.s68
    public final void C(int i) {
        this.i = i;
        int i2 = this.e;
        if (i > i2) {
            i = i2;
        }
        this.f = i;
    }

    public final void D(int i) throws l78 {
        if (i >= 0) {
            int i2 = this.f;
            int i3 = this.g;
            if (i <= i2 - i3) {
                this.g = i3 + i;
                return;
            }
        }
        if (i < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final long E() throws l78 {
        long j;
        long j2;
        long j3;
        int i = this.g;
        int i2 = this.f;
        byte[] bArr = this.d;
        if (i2 != i) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            i6 = i + 5;
                            long j4 = (((long) bArr[i8]) << 28) ^ ((long) i9);
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j5 = (((long) bArr[i6]) << 35) ^ j4;
                                if (j5 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j6 = j5 ^ (((long) bArr[i4]) << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j5 = j6 ^ (((long) bArr[i10]) << 49);
                                        if (j5 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j6 = j5 ^ (((long) bArr[i4]) << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i10];
                                                long j7 = j6 ^ (((long) b2) << 63);
                                                if (j7 >= 0) {
                                                    int i11 = i + 10;
                                                    if (b2 >= 0) {
                                                        j = j7 ^ (-9151873028817141888L);
                                                        i4 = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j = j6 ^ j2;
                                    i4 = i10;
                                }
                                j = j3 ^ j5;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.g = i4;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.g;
            if (i13 == this.f) {
                b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.g = i13 + 1;
            byte b3 = bArr[i13];
            j8 |= ((long) (b3 & 127)) << i12;
            if ((b3 & 128) == 0) {
                return j8;
            }
        }
        b66.p("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int F() throws l78 {
        int i = this.g;
        if (this.f - i < 4) {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.g = i + 4;
        byte[] bArr = this.d;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public final long G() throws l78 {
        int i = this.g;
        if (this.f - i < 8) {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.g = i + 8;
        byte[] bArr = this.d;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @Override // defpackage.s68
    public final int a() {
        int i = this.i;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.g;
    }

    @Override // defpackage.s68
    public final boolean b() {
        return this.g == this.f;
    }

    @Override // defpackage.s68
    public final int c() {
        return this.g;
    }

    @Override // defpackage.s68
    public final int g() throws l78 {
        if (b()) {
            this.h = 0;
            return 0;
        }
        int iA = A();
        this.h = iA;
        if ((iA >>> 3) != 0) {
            return iA;
        }
        b66.p("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.s68
    public final void h(int i) throws l78 {
        if (this.h == i) {
            return;
        }
        b66.p("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.s68
    public final boolean i(int i) throws l78 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                D(8);
                return true;
            }
            if (i2 == 2) {
                D(A());
                return true;
            }
            if (i2 == 3) {
                f();
                h(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    h(0);
                }
                return false;
            }
            if (i2 == 5) {
                D(4);
                return true;
            }
            b66.n();
            return false;
        }
        int i4 = this.f - this.g;
        byte[] bArr = this.d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.g;
                this.g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            b66.p("CodedInputStream encountered a malformed varint.");
            return false;
        }
        while (i3 < 10) {
            int i6 = this.g;
            if (i6 == this.f) {
                b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return false;
            }
            this.g = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        b66.p("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.s68
    public final double j() {
        return Double.longBitsToDouble(G());
    }

    @Override // defpackage.s68
    public final float k() {
        return Float.intBitsToFloat(F());
    }

    @Override // defpackage.s68
    public final long l() {
        return E();
    }

    @Override // defpackage.s68
    public final long m() {
        return E();
    }

    @Override // defpackage.s68
    public final int n() {
        return A();
    }

    @Override // defpackage.s68
    public final long o() {
        return G();
    }

    @Override // defpackage.s68
    public final int p() {
        return F();
    }

    @Override // defpackage.s68
    public final boolean q() {
        return E() != 0;
    }

    @Override // defpackage.s68
    public final String r() throws l78 {
        int iA = A();
        if (iA > 0) {
            int i = this.f;
            int i2 = this.g;
            if (iA <= i - i2) {
                String str = new String(this.d, i2, iA, StandardCharsets.UTF_8);
                this.g += iA;
                return str;
            }
        }
        if (iA == 0) {
            return "";
        }
        if (iA < 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.s68
    public final String s() throws l78 {
        int iA = A();
        if (iA > 0) {
            int i = this.f;
            int i2 = this.g;
            if (iA <= i - i2) {
                String strB = r88.b(this.d, i2, iA);
                this.g += iA;
                return strB;
            }
        }
        if (iA == 0) {
            return "";
        }
        if (iA <= 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.s68
    public final m68 t() throws l78 {
        int iA = A();
        byte[] bArr = this.d;
        if (iA > 0) {
            int i = this.f;
            int i2 = this.g;
            if (iA <= i - i2) {
                m68 m68Var = l68.V;
                l68.k(i2, i2 + iA, bArr.length);
                byte[] bArr2 = new byte[iA];
                System.arraycopy(bArr, i2, bArr2, 0, iA);
                m68 m68Var2 = new m68(bArr2);
                this.g += iA;
                return m68Var2;
            }
        }
        if (iA == 0) {
            return l68.V;
        }
        if (iA > 0) {
            int i3 = this.f;
            int i4 = this.g;
            if (iA <= i3 - i4) {
                int i5 = iA + i4;
                this.g = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                m68 m68Var3 = l68.V;
                return bArrCopyOfRange.length == 0 ? l68.V : new m68(bArrCopyOfRange);
            }
        }
        if (iA <= 0) {
            b66.p("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.s68
    public final int u() {
        return A();
    }

    @Override // defpackage.s68
    public final int v() {
        return A();
    }

    @Override // defpackage.s68
    public final int w() {
        return F();
    }

    @Override // defpackage.s68
    public final long x() {
        return G();
    }

    @Override // defpackage.s68
    public final int y() throws l78 {
        int iA = A();
        return (-(iA & 1)) ^ (iA >>> 1);
    }

    @Override // defpackage.s68
    public final long z() throws l78 {
        long jE = E();
        return (-(jE & 1)) ^ (jE >>> 1);
    }
}
