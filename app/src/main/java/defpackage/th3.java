package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class th3 implements ix6 {
    public byte U;
    public final k06 V;
    public final Inflater W;
    public final mv3 X;
    public final CRC32 Y;

    public th3(s90 s90Var) {
        s90Var.getClass();
        k06 k06Var = new k06(s90Var);
        this.V = k06Var;
        Inflater inflater = new Inflater(true);
        this.W = inflater;
        this.X = new mv3(k06Var, inflater);
        this.Y = new CRC32();
    }

    public static void g(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbM = uq1.m(str, ": actual 0x");
        sbM.append(r27.M(fy9.f(i2), 8));
        sbM.append(" != expected 0x");
        sbM.append(r27.M(fy9.f(i), 8));
        throw new IOException(sbM.toString());
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        th3 th3Var = this;
        c90Var.getClass();
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b = th3Var.U;
        CRC32 crc32 = th3Var.Y;
        k06 k06Var = th3Var.V;
        if (b == 0) {
            k06Var.n(10L);
            c90 c90Var2 = k06Var.V;
            byte bR = c90Var2.r(3L);
            boolean z = ((bR >> 1) & 1) == 1;
            if (z) {
                th3Var.h(c90Var2, 0L, 10L);
            }
            g(8075, k06Var.readShort(), "ID1ID2");
            k06Var.skip(8L);
            if (((bR >> 2) & 1) == 1) {
                k06Var.n(2L);
                if (z) {
                    h(c90Var2, 0L, 2L);
                }
                long jI = c90Var2.I() & 65535;
                k06Var.n(jI);
                if (z) {
                    h(c90Var2, 0L, jI);
                }
                k06Var.skip(jI);
            }
            if (((bR >> 3) & 1) == 1) {
                long jG = k06Var.g((byte) 0, 0L, Long.MAX_VALUE);
                if (jG == -1) {
                    throw new EOFException();
                }
                if (z) {
                    h(c90Var2, 0L, jG + 1);
                }
                k06Var.skip(jG + 1);
            }
            if (((bR >> 4) & 1) == 1) {
                long jG2 = k06Var.g((byte) 0, 0L, Long.MAX_VALUE);
                if (jG2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    th3Var = this;
                    th3Var.h(c90Var2, 0L, jG2 + 1);
                } else {
                    th3Var = this;
                }
                k06Var.skip(jG2 + 1);
            } else {
                th3Var = this;
            }
            if (z) {
                g(k06Var.v(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            th3Var.U = (byte) 1;
        }
        if (th3Var.U == 1) {
            long j2 = c90Var.V;
            long jK = th3Var.X.K(j, c90Var);
            if (jK != -1) {
                th3Var.h(c90Var, j2, jK);
                return jK;
            }
            th3Var.U = (byte) 2;
        }
        if (th3Var.U == 2) {
            g(k06Var.m(), (int) crc32.getValue(), "CRC");
            g(k06Var.m(), (int) th3Var.W.getBytesWritten(), "ISIZE");
            th3Var.U = (byte) 3;
            if (!k06Var.J()) {
                e83.i("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.X.close();
    }

    public final void h(c90 c90Var, long j, long j2) {
        ng6 ng6Var = c90Var.U;
        ng6Var.getClass();
        while (true) {
            int i = ng6Var.c;
            int i2 = ng6Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            ng6Var = ng6Var.f;
            ng6Var.getClass();
        }
        while (j2 > 0) {
            int i3 = (int) (((long) ng6Var.b) + j);
            int iMin = (int) Math.min(ng6Var.c - i3, j2);
            this.Y.update(ng6Var.a, i3, iMin);
            j2 -= (long) iMin;
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.V.U.j();
    }
}
