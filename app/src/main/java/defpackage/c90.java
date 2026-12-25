package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c90 implements s90, r90, Cloneable, ByteChannel {
    public ng6 U;
    public long V;

    public final boolean E(long j, ic0 ic0Var, int i) {
        ic0Var.getClass();
        if (i >= 0 && j >= 0 && ((long) i) + j <= this.V && i <= ic0Var.d()) {
            return i == 0 || b.a(this, ic0Var, j, j + 1, i) != -1;
        }
        return false;
    }

    public final byte[] F(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ev2.g(j33.n(j, "byteCount: "));
            return null;
        }
        if (this.V < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return bArr;
    }

    public final long G() throws EOFException {
        int i;
        if (this.V == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            ng6 ng6Var = this.U;
            ng6Var.getClass();
            byte[] bArr = ng6Var.a;
            int i3 = ng6Var.b;
            int i4 = ng6Var.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i2 != 0) {
                            break;
                        }
                        char[] cArr = hd.a;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    c90 c90Var = new c90();
                    c90Var.g0(j);
                    c90Var.b0(b);
                    throw new NumberFormatException("Number too large: ".concat(c90Var.R()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.U = ng6Var.a();
                qg6.a(ng6Var);
            } else {
                ng6Var.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.U != null);
        this.V -= (long) i2;
        return j;
    }

    public final short I() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final boolean J() {
        return this.V == 0;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) {
        c90Var.getClass();
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        long j2 = this.V;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c90Var.a0(j, this);
        return j;
    }

    public final String Q(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            ev2.g(j33.n(j, "byteCount: "));
            return null;
        }
        if (this.V < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        int i = ng6Var.b;
        if (((long) i) + j > ng6Var.c) {
            return new String(F(j), charset);
        }
        int i2 = (int) j;
        String str = new String(ng6Var.a, i, i2, charset);
        int i3 = ng6Var.b + i2;
        ng6Var.b = i3;
        this.V -= j;
        if (i3 == ng6Var.c) {
            this.U = ng6Var.a();
            qg6.a(ng6Var);
        }
        return str;
    }

    public final String R() {
        return Q(this.V, fa1.a);
    }

    public final ic0 T(int i) {
        if (i == 0) {
            return ic0.X;
        }
        fy9.b(this.V, 0L, i);
        ng6 ng6Var = this.U;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            ng6Var.getClass();
            int i5 = ng6Var.c;
            int i6 = ng6Var.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            ng6Var = ng6Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        ng6 ng6Var2 = this.U;
        int i7 = 0;
        while (i2 < i) {
            ng6Var2.getClass();
            bArr[i7] = ng6Var2.a;
            i2 += ng6Var2.c - ng6Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = ng6Var2.b;
            ng6Var2.d = true;
            i7++;
            ng6Var2 = ng6Var2.f;
        }
        return new sg6(bArr, iArr);
    }

    public final ng6 U(int i) {
        if (i < 1 || i > 8192) {
            ev2.o("unexpected capacity");
            return null;
        }
        ng6 ng6Var = this.U;
        if (ng6Var == null) {
            ng6 ng6VarB = qg6.b();
            this.U = ng6VarB;
            ng6VarB.g = ng6VarB;
            ng6VarB.f = ng6VarB;
            return ng6VarB;
        }
        ng6 ng6Var2 = ng6Var.g;
        ng6Var2.getClass();
        if (ng6Var2.c + i <= 8192 && ng6Var2.e) {
            return ng6Var2;
        }
        ng6 ng6VarB2 = qg6.b();
        ng6Var2.b(ng6VarB2);
        return ng6VarB2;
    }

    public final void V(ic0 ic0Var) {
        ic0Var.getClass();
        ic0Var.t(this, ic0Var.d());
    }

    @Override // defpackage.s90
    public final String W(long j) throws EOFException {
        if (j < 0) {
            ev2.g(j33.n(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jV = v((byte) 10, 0L, j2);
        if (jV != -1) {
            return b.c(jV, this);
        }
        if (j2 < this.V && r(j2 - 1) == 13 && r(j2) == 10) {
            return b.c(j2, this);
        }
        c90 c90Var = new c90();
        m(c90Var, 0L, Math.min(32L, this.V));
        throw new EOFException("\\n not found: limit=" + Math.min(this.V, j) + " content=" + c90Var.u(c90Var.V).e() + (char) 8230);
    }

    public final void Z(ix6 ix6Var) {
        ix6Var.getClass();
        while (ix6Var.K(8192L, this) != -1) {
        }
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) {
        ng6 ng6VarB;
        c90Var.getClass();
        if (c90Var == this) {
            ev2.o("source == this");
            return;
        }
        fy9.b(c90Var.V, 0L, j);
        while (j > 0) {
            ng6 ng6Var = c90Var.U;
            ng6Var.getClass();
            int i = ng6Var.c;
            ng6 ng6Var2 = c90Var.U;
            ng6Var2.getClass();
            long j2 = i - ng6Var2.b;
            int i2 = 0;
            if (j < j2) {
                ng6 ng6Var3 = this.U;
                ng6 ng6Var4 = ng6Var3 != null ? ng6Var3.g : null;
                if (ng6Var4 != null && ng6Var4.e) {
                    if ((((long) ng6Var4.c) + j) - ((long) (ng6Var4.d ? 0 : ng6Var4.b)) <= 8192) {
                        ng6 ng6Var5 = c90Var.U;
                        ng6Var5.getClass();
                        ng6Var5.d(ng6Var4, (int) j);
                        c90Var.V -= j;
                        this.V += j;
                        return;
                    }
                }
                ng6 ng6Var6 = c90Var.U;
                ng6Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > ng6Var6.c - ng6Var6.b) {
                    ev2.o("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    ng6VarB = ng6Var6.c();
                } else {
                    ng6VarB = qg6.b();
                    byte[] bArr = ng6Var6.a;
                    byte[] bArr2 = ng6VarB.a;
                    int i4 = ng6Var6.b;
                    bt.i(0, i4, i4 + i3, bArr, bArr2);
                }
                ng6VarB.c = ng6VarB.b + i3;
                ng6Var6.b += i3;
                ng6 ng6Var7 = ng6Var6.g;
                ng6Var7.getClass();
                ng6Var7.b(ng6VarB);
                c90Var.U = ng6VarB;
            }
            ng6 ng6Var8 = c90Var.U;
            ng6Var8.getClass();
            long j3 = ng6Var8.c - ng6Var8.b;
            c90Var.U = ng6Var8.a();
            ng6 ng6Var9 = this.U;
            if (ng6Var9 == null) {
                this.U = ng6Var8;
                ng6Var8.g = ng6Var8;
                ng6Var8.f = ng6Var8;
            } else {
                ng6 ng6Var10 = ng6Var9.g;
                ng6Var10.getClass();
                ng6Var10.b(ng6Var8);
                ng6 ng6Var11 = ng6Var8.g;
                if (ng6Var11 == ng6Var8) {
                    ev2.r("cannot compact");
                    return;
                }
                ng6Var11.getClass();
                if (ng6Var11.e) {
                    int i5 = ng6Var8.c - ng6Var8.b;
                    ng6 ng6Var12 = ng6Var8.g;
                    ng6Var12.getClass();
                    int i6 = 8192 - ng6Var12.c;
                    ng6 ng6Var13 = ng6Var8.g;
                    ng6Var13.getClass();
                    if (!ng6Var13.d) {
                        ng6 ng6Var14 = ng6Var8.g;
                        ng6Var14.getClass();
                        i2 = ng6Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        ng6 ng6Var15 = ng6Var8.g;
                        ng6Var15.getClass();
                        ng6Var8.d(ng6Var15, i5);
                        ng6Var8.a();
                        qg6.a(ng6Var8);
                    }
                }
            }
            c90Var.V -= j3;
            this.V += j3;
            j -= j3;
        }
    }

    public final void b0(int i) {
        ng6 ng6VarU = U(1);
        byte[] bArr = ng6VarU.a;
        int i2 = ng6VarU.c;
        ng6VarU.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.V++;
    }

    @Override // defpackage.s90
    public final long c0(r90 r90Var) {
        long j = this.V;
        if (j > 0) {
            r90Var.a0(j, this);
        }
        return j;
    }

    public final Object clone() {
        c90 c90Var = new c90();
        if (this.V == 0) {
            return c90Var;
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        ng6 ng6VarC = ng6Var.c();
        c90Var.U = ng6VarC;
        ng6VarC.g = ng6VarC;
        ng6VarC.f = ng6VarC;
        for (ng6 ng6Var2 = ng6Var.f; ng6Var2 != ng6Var; ng6Var2 = ng6Var2.f) {
            ng6 ng6Var3 = ng6VarC.g;
            ng6Var3.getClass();
            ng6Var2.getClass();
            ng6Var3.b(ng6Var2.c());
        }
        c90Var.V = this.V;
        return c90Var;
    }

    public final void d0(long j) {
        boolean z;
        if (j == 0) {
            b0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                u0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = b.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        ng6 ng6VarU = U(i);
        byte[] bArr2 = ng6VarU.a;
        int i2 = ng6VarU.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        ng6VarU.c += i;
        this.V += (long) i;
    }

    @Override // defpackage.s90
    public final boolean e(long j) {
        return this.V >= j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c90)) {
            return false;
        }
        long j = this.V;
        c90 c90Var = (c90) obj;
        if (j != c90Var.V) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        ng6 ng6Var2 = c90Var.U;
        ng6Var2.getClass();
        int i = ng6Var.b;
        int i2 = ng6Var2.b;
        long j2 = 0;
        while (j2 < this.V) {
            long jMin = Math.min(ng6Var.c - i, ng6Var2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (ng6Var.a[i] != ng6Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == ng6Var.c) {
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                i = ng6Var.b;
            }
            if (i2 == ng6Var2.c) {
                ng6Var2 = ng6Var2.f;
                ng6Var2.getClass();
                i2 = ng6Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.r90
    public final /* bridge */ /* synthetic */ r90 f0(ic0 ic0Var) {
        V(ic0Var);
        return this;
    }

    public final void g() throws EOFException {
        skip(this.V);
    }

    public final void g0(long j) {
        if (j == 0) {
            b0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        ng6 ng6VarU = U(i);
        byte[] bArr = ng6VarU.a;
        int i2 = ng6VarU.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        ng6VarU.c += i;
        this.V += (long) i;
    }

    public final long h() {
        long j = this.V;
        if (j == 0) {
            return 0L;
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        ng6 ng6Var2 = ng6Var.g;
        ng6Var2.getClass();
        int i = ng6Var2.c;
        return (i >= 8192 || !ng6Var2.e) ? j : j - ((long) (i - ng6Var2.b));
    }

    public final int hashCode() {
        ng6 ng6Var = this.U;
        if (ng6Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = ng6Var.c;
            for (int i3 = ng6Var.b; i3 < i2; i3++) {
                i = (i * 31) + ng6Var.a[i3];
            }
            ng6Var = ng6Var.f;
            ng6Var.getClass();
        } while (ng6Var != this.U);
        return i;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }

    public final void m(c90 c90Var, long j, long j2) {
        c90Var.getClass();
        long j3 = j;
        fy9.b(this.V, j3, j2);
        if (j2 == 0) {
            return;
        }
        c90Var.V += j2;
        ng6 ng6Var = this.U;
        while (true) {
            ng6Var.getClass();
            long j4 = ng6Var.c - ng6Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            ng6Var = ng6Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            ng6Var.getClass();
            ng6 ng6VarC = ng6Var.c();
            int i = ng6VarC.b + ((int) j3);
            ng6VarC.b = i;
            ng6VarC.c = Math.min(i + ((int) j5), ng6VarC.c);
            ng6 ng6Var2 = c90Var.U;
            if (ng6Var2 == null) {
                ng6VarC.g = ng6VarC;
                ng6VarC.f = ng6VarC;
                c90Var.U = ng6VarC;
            } else {
                ng6 ng6Var3 = ng6Var2.g;
                ng6Var3.getClass();
                ng6Var3.b(ng6VarC);
            }
            j5 -= (long) (ng6VarC.c - ng6VarC.b);
            ng6Var = ng6Var.f;
            j3 = 0;
        }
    }

    @Override // defpackage.s90
    public final void n(long j) throws EOFException {
        if (this.V < j) {
            throw new EOFException();
        }
    }

    @Override // defpackage.r90
    public final /* bridge */ /* synthetic */ r90 n0(String str) {
        u0(str);
        return this;
    }

    public final void o0(int i) {
        ng6 ng6VarU = U(4);
        byte[] bArr = ng6VarU.a;
        int i2 = ng6VarU.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        ng6VarU.c = i2 + 4;
        this.V += 4;
    }

    public final byte r(long j) {
        fy9.b(this.V, j, 1L);
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        long j2 = this.V;
        if (j2 - j < j) {
            while (j2 > j) {
                ng6Var = ng6Var.g;
                ng6Var.getClass();
                j2 -= (long) (ng6Var.c - ng6Var.b);
            }
            return ng6Var.a[(int) ((((long) ng6Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = ng6Var.c;
            int i2 = ng6Var.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return ng6Var.a[(int) ((((long) i2) + j) - j3)];
            }
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j3 = j4;
        }
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        fy9.b(bArr.length, i, i2);
        ng6 ng6Var = this.U;
        if (ng6Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, ng6Var.c - ng6Var.b);
        byte[] bArr2 = ng6Var.a;
        int i3 = ng6Var.b;
        bt.i(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = ng6Var.b + iMin;
        ng6Var.b = i4;
        this.V -= (long) iMin;
        if (i4 == ng6Var.c) {
            this.U = ng6Var.a();
            qg6.a(ng6Var);
        }
        return iMin;
    }

    @Override // defpackage.s90
    public final byte readByte() {
        if (this.V == 0) {
            throw new EOFException();
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        int i = ng6Var.b;
        int i2 = ng6Var.c;
        int i3 = i + 1;
        byte b = ng6Var.a[i];
        this.V--;
        if (i3 != i2) {
            ng6Var.b = i3;
            return b;
        }
        this.U = ng6Var.a();
        qg6.a(ng6Var);
        return b;
    }

    @Override // defpackage.s90
    public final int readInt() throws EOFException {
        if (this.V < 4) {
            throw new EOFException();
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        int i = ng6Var.b;
        int i2 = ng6Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = ng6Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.V -= 4;
        if (i5 != i2) {
            ng6Var.b = i5;
            return i6;
        }
        this.U = ng6Var.a();
        qg6.a(ng6Var);
        return i6;
    }

    @Override // defpackage.s90
    public final short readShort() throws EOFException {
        if (this.V < 2) {
            throw new EOFException();
        }
        ng6 ng6Var = this.U;
        ng6Var.getClass();
        int i = ng6Var.b;
        int i2 = ng6Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = ng6Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.V -= 2;
        if (i5 == i2) {
            this.U = ng6Var.a();
            qg6.a(ng6Var);
        } else {
            ng6Var.b = i5;
        }
        return (short) i6;
    }

    public final void s0(int i) {
        ng6 ng6VarU = U(2);
        byte[] bArr = ng6VarU.a;
        int i2 = ng6VarU.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        ng6VarU.c = i2 + 2;
        this.V += 2;
    }

    @Override // defpackage.s90
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            ng6 ng6Var = this.U;
            if (ng6Var == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, ng6Var.c - ng6Var.b);
            long j2 = iMin;
            this.V -= j2;
            j -= j2;
            int i = ng6Var.b + iMin;
            ng6Var.b = i;
            if (i == ng6Var.c) {
                this.U = ng6Var.a();
                qg6.a(ng6Var);
            }
        }
    }

    public final void t0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            ev2.g(kq5.n("beginIndex < 0: ", i));
            return;
        }
        if (i2 < i) {
            ev2.g(hi0.i(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            ev2.f(str.length(), hi0.o(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                ng6 ng6VarU = U(1);
                byte[] bArr = ng6VarU.a;
                int i3 = ng6VarU.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = ng6VarU.c;
                int i6 = (i3 + i) - i5;
                ng6VarU.c = i5 + i6;
                this.V += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    ng6 ng6VarU2 = U(2);
                    byte[] bArr2 = ng6VarU2.a;
                    int i7 = ng6VarU2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    ng6VarU2.c = i7 + 2;
                    this.V += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        b0(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + ShadeBlockUserService.DISABLE_EXPAND;
                        ng6 ng6VarU3 = U(4);
                        byte[] bArr3 = ng6VarU3.a;
                        int i10 = ng6VarU3.c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        ng6VarU3.c = i10 + 4;
                        this.V += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    ng6 ng6VarU4 = U(3);
                    byte[] bArr4 = ng6VarU4.a;
                    int i11 = ng6VarU4.c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    ng6VarU4.c = i11 + 3;
                    this.V += 3;
                } else {
                    b0(63);
                }
                i++;
            }
        }
    }

    public final String toString() {
        long j = this.V;
        if (j <= 2147483647L) {
            return T((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.V).toString());
    }

    @Override // defpackage.s90
    public final ic0 u(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ev2.g(j33.n(j, "byteCount: "));
            return null;
        }
        if (this.V < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new ic0(F(j));
        }
        ic0 ic0VarT = T((int) j);
        skip(j);
        return ic0VarT;
    }

    public final void u0(String str) {
        str.getClass();
        t0(0, str.length(), str);
    }

    public final long v(byte b, long j, long j2) {
        ng6 ng6Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.V);
            kq5.A(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.V;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (ng6Var = this.U) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                ng6Var = ng6Var.g;
                ng6Var.getClass();
                j4 -= (long) (ng6Var.c - ng6Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = ng6Var.a;
                int iMin = (int) Math.min(ng6Var.c, (((long) ng6Var.b) + j2) - j4);
                for (int i = (int) ((((long) ng6Var.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - ng6Var.b)) + j4;
                    }
                }
                j4 += (long) (ng6Var.c - ng6Var.b);
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (ng6Var.c - ng6Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = ng6Var.a;
            int iMin2 = (int) Math.min(ng6Var.c, (((long) ng6Var.b) + j2) - j3);
            for (int i2 = (int) ((((long) ng6Var.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - ng6Var.b)) + j3;
                }
            }
            j3 += (long) (ng6Var.c - ng6Var.b);
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j = j3;
        }
        return -1L;
    }

    public final void v0(int i) {
        if (i < 128) {
            b0(i);
            return;
        }
        if (i < 2048) {
            ng6 ng6VarU = U(2);
            byte[] bArr = ng6VarU.a;
            int i2 = ng6VarU.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            ng6VarU.c = i2 + 2;
            this.V += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            b0(63);
            return;
        }
        if (i < 65536) {
            ng6 ng6VarU2 = U(3);
            byte[] bArr2 = ng6VarU2.a;
            int i3 = ng6VarU2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            ng6VarU2.c = i3 + 3;
            this.V += 3;
            return;
        }
        if (i > 1114111) {
            ev2.o("Unexpected code point: 0x".concat(fy9.f(i)));
            return;
        }
        ng6 ng6VarU3 = U(4);
        byte[] bArr3 = ng6VarU3.a;
        int i4 = ng6VarU3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        ng6VarU3.c = i4 + 4;
        this.V += 4;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        fy9.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            ng6 ng6VarU = U(1);
            int iMin = Math.min(i3 - i, 8192 - ng6VarU.c);
            int i4 = i + iMin;
            bt.i(ng6VarU.c, i, i4, bArr, ng6VarU.a);
            ng6VarU.c += iMin;
            i = i4;
        }
        this.V += j;
    }

    @Override // defpackage.r90
    public final /* bridge */ /* synthetic */ r90 writeByte(int i) {
        b0(i);
        return this;
    }

    @Override // defpackage.r90
    public final /* bridge */ /* synthetic */ r90 writeInt(int i) {
        o0(i);
        return this;
    }

    @Override // defpackage.r90
    public final /* bridge */ /* synthetic */ r90 writeShort(int i) {
        s0(i);
        return this;
    }

    public final long y(ic0 ic0Var) {
        ic0Var.getClass();
        return z(ic0Var, 0L);
    }

    public final long z(ic0 ic0Var, long j) {
        ic0Var.getClass();
        long j2 = 0;
        if (j < 0) {
            ev2.g(j33.n(j, "fromIndex < 0: "));
            return 0L;
        }
        ng6 ng6Var = this.U;
        if (ng6Var == null) {
            return -1L;
        }
        long j3 = this.V;
        if (j3 - j < j) {
            while (j3 > j) {
                ng6Var = ng6Var.g;
                ng6Var.getClass();
                j3 -= (long) (ng6Var.c - ng6Var.b);
            }
            if (ic0Var.d() == 2) {
                byte bI = ic0Var.i(0);
                byte bI2 = ic0Var.i(1);
                while (j3 < this.V) {
                    byte[] bArr = ng6Var.a;
                    int i = ng6Var.c;
                    for (int i2 = (int) ((((long) ng6Var.b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bI || b == bI2) {
                            return ((long) (i2 - ng6Var.b)) + j3;
                        }
                    }
                    j3 += (long) (ng6Var.c - ng6Var.b);
                    ng6Var = ng6Var.f;
                    ng6Var.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrH = ic0Var.h();
                while (j3 < this.V) {
                    byte[] bArr2 = ng6Var.a;
                    int i3 = ng6Var.c;
                    for (int i4 = (int) ((((long) ng6Var.b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrH) {
                            if (b2 == b3) {
                                return ((long) (i4 - ng6Var.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (ng6Var.c - ng6Var.b);
                    ng6Var = ng6Var.f;
                    ng6Var.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (ng6Var.c - ng6Var.b)) + j2;
            if (j4 > j) {
                break;
            }
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j2 = j4;
        }
        if (ic0Var.d() == 2) {
            byte bI3 = ic0Var.i(0);
            byte bI4 = ic0Var.i(1);
            while (j2 < this.V) {
                byte[] bArr3 = ng6Var.a;
                int i5 = ng6Var.c;
                for (int i6 = (int) ((((long) ng6Var.b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bI3 || b4 == bI4) {
                        return ((long) (i6 - ng6Var.b)) + j2;
                    }
                }
                j2 += (long) (ng6Var.c - ng6Var.b);
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                j = j2;
            }
        } else {
            byte[] bArrH2 = ic0Var.h();
            while (j2 < this.V) {
                byte[] bArr4 = ng6Var.a;
                int i7 = ng6Var.c;
                for (int i8 = (int) ((((long) ng6Var.b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrH2) {
                        if (b5 == b6) {
                            return ((long) (i8 - ng6Var.b)) + j2;
                        }
                    }
                }
                j2 += (long) (ng6Var.c - ng6Var.b);
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // defpackage.r90
    public final r90 write(byte[] bArr) {
        write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            ng6 ng6VarU = U(1);
            int iMin = Math.min(i, 8192 - ng6VarU.c);
            byteBuffer.get(ng6VarU.a, ng6VarU.c, iMin);
            i -= iMin;
            ng6VarU.c += iMin;
        }
        this.V += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ng6 ng6Var = this.U;
        if (ng6Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), ng6Var.c - ng6Var.b);
        byteBuffer.put(ng6Var.a, ng6Var.b, iMin);
        int i = ng6Var.b + iMin;
        ng6Var.b = i;
        this.V -= (long) iMin;
        if (i == ng6Var.c) {
            this.U = ng6Var.a();
            qg6.a(ng6Var);
        }
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.ft6
    public final void close() {
    }

    @Override // defpackage.s90
    public final c90 d() {
        return this;
    }

    @Override // defpackage.r90, defpackage.ft6, java.io.Flushable
    public final void flush() {
    }
}
