package defpackage;

import java.io.EOFException;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d90 implements jx6, AutoCloseable, Flushable {
    public mg6 U;
    public mg6 V;
    public long W;

    public final /* synthetic */ mg6 E(int i) {
        if (i < 1 || i > 8192) {
            ev2.g(j33.m(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        mg6 mg6Var = this.V;
        if (mg6Var == null) {
            mg6 mg6VarB = rg6.b();
            this.U = mg6VarB;
            this.V = mg6VarB;
            return mg6VarB;
        }
        if (mg6Var.c + i <= 8192 && mg6Var.e) {
            return mg6Var;
        }
        mg6 mg6VarB2 = rg6.b();
        mg6Var.e(mg6VarB2);
        this.V = mg6VarB2;
        return mg6VarB2;
    }

    public final void F(int i, byte[] bArr) {
        bArr.getClass();
        mw9.a(bArr.length, 0L, i);
        int i2 = 0;
        while (i2 < i) {
            mg6 mg6VarE = E(1);
            int iMin = Math.min(i - i2, mg6VarE.a()) + i2;
            bt.i(mg6VarE.c, i2, iMin, bArr, mg6VarE.a);
            mg6VarE.c = (iMin - i2) + mg6VarE.c;
            i2 = iMin;
        }
        this.W += (long) i;
    }

    public final void G(d90 d90Var, long j) {
        mg6 mg6VarB;
        if (d90Var == this) {
            ev2.o("source == this");
            return;
        }
        mw9.b(d90Var.W, j);
        while (j > 0) {
            mg6 mg6Var = d90Var.U;
            mg6Var.getClass();
            int i = 0;
            if (j < mg6Var.b()) {
                mg6 mg6Var2 = this.V;
                if (mg6Var2 != null && mg6Var2.e) {
                    long j2 = ((long) mg6Var2.c) + j;
                    k26 k26Var = mg6Var2.d;
                    if (j2 - ((long) ((k26Var == null || k26Var.a <= 0) ? mg6Var2.b : 0)) <= 8192) {
                        mg6 mg6Var3 = d90Var.U;
                        mg6Var3.getClass();
                        mg6Var3.g(mg6Var2, (int) j);
                        d90Var.W -= j;
                        this.W += j;
                        return;
                    }
                }
                mg6 mg6Var4 = d90Var.U;
                mg6Var4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > mg6Var4.c - mg6Var4.b) {
                    ev2.o("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    mg6VarB = mg6Var4.f();
                } else {
                    mg6VarB = rg6.b();
                    byte[] bArr = mg6Var4.a;
                    byte[] bArr2 = mg6VarB.a;
                    int i3 = mg6Var4.b;
                    bt.i(0, i3, i3 + i2, bArr, bArr2);
                }
                mg6VarB.c = mg6VarB.b + i2;
                mg6Var4.b += i2;
                mg6 mg6Var5 = mg6Var4.g;
                if (mg6Var5 != null) {
                    mg6Var5.e(mg6VarB);
                } else {
                    mg6VarB.f = mg6Var4;
                    mg6Var4.g = mg6VarB;
                }
                d90Var.U = mg6VarB;
            }
            mg6 mg6Var6 = d90Var.U;
            mg6Var6.getClass();
            long jB = mg6Var6.b();
            mg6 mg6VarD = mg6Var6.d();
            d90Var.U = mg6VarD;
            if (mg6VarD == null) {
                d90Var.V = null;
            }
            if (this.U == null) {
                this.U = mg6Var6;
                this.V = mg6Var6;
            } else {
                mg6 mg6Var7 = this.V;
                mg6Var7.getClass();
                mg6Var7.e(mg6Var6);
                mg6 mg6Var8 = mg6Var6.g;
                if (mg6Var8 == null) {
                    ev2.r("cannot compact");
                    return;
                }
                if (mg6Var8.e) {
                    int i4 = mg6Var6.c - mg6Var6.b;
                    int i5 = 8192 - mg6Var8.c;
                    mg6Var8.getClass();
                    k26 k26Var2 = mg6Var8.d;
                    if (k26Var2 == null || k26Var2.a <= 0) {
                        mg6 mg6Var9 = mg6Var6.g;
                        mg6Var9.getClass();
                        i = mg6Var9.b;
                    }
                    if (i4 <= i5 + i) {
                        mg6 mg6Var10 = mg6Var6.g;
                        mg6Var10.getClass();
                        mg6Var6.g(mg6Var10, i4);
                        if (mg6Var6.d() != null) {
                            ev2.r("Check failed.");
                            return;
                        } else {
                            rg6.a(mg6Var6);
                            mg6Var6 = mg6Var10;
                        }
                    }
                }
                this.V = mg6Var6;
                if (mg6Var6.g == null) {
                    this.U = mg6Var6;
                }
            }
            d90Var.W -= jB;
            this.W += jB;
            j -= jB;
        }
    }

    public final void I(byte b) {
        mg6 mg6VarE = E(1);
        byte[] bArr = mg6VarE.a;
        int i = mg6VarE.c;
        mg6VarE.c = i + 1;
        bArr[i] = b;
        this.W++;
    }

    @Override // defpackage.jx6
    public final boolean J() {
        return this.W == 0;
    }

    @Override // defpackage.vz5
    public final long L(d90 d90Var, long j) {
        d90Var.getClass();
        if (j < 0) {
            ev2.g(kq5.m(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.W;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        d90Var.G(this, j);
        return j;
    }

    @Override // defpackage.jx6
    public final boolean e(long j) {
        if (j >= 0) {
            return this.W >= j;
        }
        ev2.g(kq5.m(j, "byteCount: ", " < 0"));
        return false;
    }

    public final byte g(long j) {
        long j2 = 0;
        if (j < 0 || j >= this.W) {
            ev2.j(j33.p(kq5.s(j, "position (", ") is not within the range [0..size("), this.W, "))"));
            return (byte) 0;
        }
        mg6 mg6Var = this.U;
        if (j == 0) {
            mg6Var.getClass();
            return mg6Var.c(0);
        }
        mg6Var.getClass();
        long j3 = this.W;
        if (j3 - j < j) {
            mg6 mg6Var2 = this.V;
            while (mg6Var2 != null && j3 > j) {
                j3 -= (long) (mg6Var2.c - mg6Var2.b);
                if (j3 <= j) {
                    break;
                }
                mg6Var2 = mg6Var2.g;
            }
            mg6Var2.getClass();
            return mg6Var2.c((int) (j - j3));
        }
        mg6 mg6Var3 = this.U;
        while (mg6Var3 != null) {
            long j4 = ((long) (mg6Var3.c - mg6Var3.b)) + j2;
            if (j4 > j) {
                break;
            }
            mg6Var3 = mg6Var3.f;
            j2 = j4;
        }
        mg6Var3.getClass();
        return mg6Var3.c((int) (j - j2));
    }

    public final int h(byte[] bArr, int i, int i2) {
        mw9.a(bArr.length, i, i2);
        mg6 mg6Var = this.U;
        if (mg6Var == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, mg6Var.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = mg6Var.a;
        int i4 = mg6Var.b;
        bt.i(i, i4, i4 + i3, bArr2, bArr);
        mg6Var.b += i3;
        this.W -= (long) iMin;
        if (mg6Var.b() == 0) {
            r();
        }
        return iMin;
    }

    public final void m(d90 d90Var, long j) throws EOFException {
        d90Var.getClass();
        if (j < 0) {
            ev2.g(kq5.m(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.W;
        if (j2 >= j) {
            d90Var.G(this, j);
        } else {
            d90Var.G(this, j2);
            throw new EOFException(j33.p(kq5.s(j, "Buffer exhausted before writing ", " bytes. Only "), this.W, " bytes were written."));
        }
    }

    @Override // defpackage.jx6
    public final void n(long j) throws EOFException {
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount: "));
            return;
        }
        if (this.W >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.W + ", required: " + j + ')');
    }

    public final void r() {
        mg6 mg6Var = this.U;
        mg6Var.getClass();
        mg6 mg6Var2 = mg6Var.f;
        this.U = mg6Var2;
        if (mg6Var2 == null) {
            this.V = null;
        } else {
            mg6Var2.g = null;
        }
        mg6Var.f = null;
        rg6.a(mg6Var);
    }

    @Override // defpackage.jx6
    public final byte readByte() throws EOFException {
        mg6 mg6Var = this.U;
        if (mg6Var == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.W + ", required: 1)");
        }
        int iB = mg6Var.b();
        if (iB == 0) {
            r();
            return readByte();
        }
        byte[] bArr = mg6Var.a;
        int i = mg6Var.b;
        mg6Var.b = i + 1;
        byte b = bArr[i];
        this.W--;
        if (iB == 1) {
            r();
        }
        return b;
    }

    public final void skip(long j) throws EOFException {
        if (j < 0) {
            ev2.g(kq5.m(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            mg6 mg6Var = this.U;
            if (mg6Var == null) {
                throw new EOFException(kq5.m(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, mg6Var.c - mg6Var.b);
            long j3 = iMin;
            this.W -= j3;
            j2 -= j3;
            int i = mg6Var.b + iMin;
            mg6Var.b = i;
            if (i == mg6Var.c) {
                r();
            }
        }
    }

    public final String toString() {
        long j = this.W;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.W > 64 ? 1 : 0));
        int i = 0;
        for (mg6 mg6Var = this.U; mg6Var != null; mg6Var = mg6Var.f) {
            int i2 = 0;
            while (i < iMin && i2 < mg6Var.b()) {
                int i3 = i2 + 1;
                byte bC = mg6Var.c(i2);
                i++;
                char[] cArr = mw9.a;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.W > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.W + " hex=" + ((Object) sb) + ')';
    }

    public final /* synthetic */ void v() {
        mg6 mg6Var = this.V;
        mg6Var.getClass();
        mg6 mg6Var2 = mg6Var.g;
        this.V = mg6Var2;
        if (mg6Var2 == null) {
            this.U = null;
        } else {
            mg6Var2.f = null;
        }
        mg6Var.g = null;
        rg6.a(mg6Var);
    }

    public final long y(vz5 vz5Var) {
        vz5Var.getClass();
        long j = 0;
        while (true) {
            long jL = vz5Var.L(this, 8192L);
            if (jL == -1) {
                return j;
            }
            j += jL;
        }
    }

    public final long z(d90 d90Var) {
        d90Var.getClass();
        long j = this.W;
        if (j > 0) {
            d90Var.G(this, j);
        }
        return j;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.jx6
    public final d90 d() {
        return this;
    }

    @Override // java.io.Flushable
    public final void flush() {
    }
}
