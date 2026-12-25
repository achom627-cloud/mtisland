package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k06 implements s90 {
    public final ix6 U;
    public final c90 V;
    public boolean W;

    public k06(ix6 ix6Var) {
        ix6Var.getClass();
        this.U = ix6Var;
        this.V = new c90();
    }

    public final boolean J() {
        if (this.W) {
            ev2.r("closed");
            return false;
        }
        c90 c90Var = this.V;
        return c90Var.J() && this.U.K(8192L, c90Var) == -1;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) {
        c90Var.getClass();
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        c90 c90Var2 = this.V;
        if (c90Var2.V == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.U.K(8192L, c90Var2) == -1) {
                return -1L;
            }
        }
        return c90Var2.K(Math.min(j, c90Var2.V), c90Var);
    }

    @Override // defpackage.s90
    public final String W(long j) throws EOFException {
        if (j < 0) {
            ev2.g(j33.n(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jG = g((byte) 10, 0L, j2);
        c90 c90Var = this.V;
        if (jG != -1) {
            return b.c(jG, c90Var);
        }
        if (j2 < Long.MAX_VALUE && e(j2) && c90Var.r(j2 - 1) == 13 && e(j2 + 1) && c90Var.r(j2) == 10) {
            return b.c(j2, c90Var);
        }
        c90 c90Var2 = new c90();
        c90Var.m(c90Var2, 0L, Math.min(32L, c90Var.V));
        throw new EOFException("\\n not found: limit=" + Math.min(c90Var.V, j) + " content=" + c90Var2.u(c90Var2.V).e() + (char) 8230);
    }

    @Override // defpackage.s90
    public final long c0(r90 r90Var) {
        c90 c90Var;
        long j = 0;
        while (true) {
            ix6 ix6Var = this.U;
            c90Var = this.V;
            if (ix6Var.K(8192L, c90Var) == -1) {
                break;
            }
            long jH = c90Var.h();
            if (jH > 0) {
                j += jH;
                r90Var.a0(jH, c90Var);
            }
        }
        long j2 = c90Var.V;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        r90Var.a0(j2, c90Var);
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.W) {
            return;
        }
        this.W = true;
        this.U.close();
        this.V.g();
    }

    @Override // defpackage.s90
    public final c90 d() {
        return this.V;
    }

    @Override // defpackage.s90
    public final boolean e(long j) {
        c90 c90Var;
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return false;
        }
        if (this.W) {
            ev2.r("closed");
            return false;
        }
        do {
            c90Var = this.V;
            if (c90Var.V >= j) {
                return true;
            }
        } while (this.U.K(8192L, c90Var) != -1);
        return false;
    }

    public final long g(byte b, long j, long j2) {
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        if (0 > j2) {
            ev2.g(j33.n(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            c90 c90Var = this.V;
            byte b2 = b;
            long j3 = j2;
            long jV = c90Var.v(b2, jMax, j3);
            if (jV != -1) {
                return jV;
            }
            long j4 = c90Var.V;
            if (j4 >= j3 || this.U.K(8192L, c90Var) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public final long h(ic0 ic0Var) {
        ic0Var.getClass();
        long jMax = 0;
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        while (true) {
            c90 c90Var = this.V;
            long jZ = c90Var.z(ic0Var, jMax);
            if (jZ != -1) {
                return jZ;
            }
            long j = c90Var.V;
            if (this.U.K(8192L, c90Var) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.W;
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }

    public final int m() throws EOFException {
        n(4L);
        int i = this.V.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.s90
    public final void n(long j) throws EOFException {
        if (!e(j)) {
            throw new EOFException();
        }
    }

    public final long r() throws EOFException {
        char c;
        char c2;
        long j;
        n(8L);
        c90 c90Var = this.V;
        if (c90Var.V < 8) {
            throw new EOFException();
        }
        ng6 ng6Var = c90Var.U;
        ng6Var.getClass();
        int i = ng6Var.b;
        int i2 = ng6Var.c;
        if (i2 - i < 8) {
            j = ((((long) c90Var.readInt()) & 4294967295L) << 32) | (4294967295L & ((long) c90Var.readInt()));
            c = 24;
            c2 = '(';
        } else {
            byte[] bArr = ng6Var.a;
            c = 24;
            c2 = '(';
            int i3 = i + 7;
            long j2 = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            int i4 = i + 8;
            long j3 = j2 | (((long) bArr[i3]) & 255);
            c90Var.V -= 8;
            if (i4 == i2) {
                c90Var.U = ng6Var.a();
                qg6.a(ng6Var);
            } else {
                ng6Var.b = i4;
            }
            j = j3;
        }
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> c2) | ((280375465082880L & j) >>> c) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << c) | ((65280 & j) << c2);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        c90 c90Var = this.V;
        if (c90Var.V == 0 && this.U.K(8192L, c90Var) == -1) {
            return -1;
        }
        return c90Var.read(byteBuffer);
    }

    @Override // defpackage.s90
    public final byte readByte() throws EOFException {
        n(1L);
        return this.V.readByte();
    }

    @Override // defpackage.s90
    public final int readInt() throws EOFException {
        n(4L);
        return this.V.readInt();
    }

    @Override // defpackage.s90
    public final short readShort() throws EOFException {
        n(2L);
        return this.V.readShort();
    }

    @Override // defpackage.s90
    public final void skip(long j) throws EOFException {
        if (this.W) {
            ev2.r("closed");
            return;
        }
        while (j > 0) {
            c90 c90Var = this.V;
            if (c90Var.V == 0 && this.U.K(8192L, c90Var) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, c90Var.V);
            c90Var.skip(jMin);
            j -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.U + ')';
    }

    @Override // defpackage.s90
    public final ic0 u(long j) throws EOFException {
        n(j);
        return this.V.u(j);
    }

    public final short v() throws EOFException {
        n(2L);
        return this.V.I();
    }

    public final String y(long j) throws EOFException {
        n(j);
        return this.V.Q(j, fa1.a);
    }
}
