package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tc4 extends z63 {
    public final long V;
    public final boolean W;
    public long X;

    public tc4(ix6 ix6Var, long j, boolean z) {
        super(ix6Var);
        this.V = j;
        this.W = z;
        if (j >= 0) {
            return;
        }
        ev2.g(j33.n(j, "byteCount < 0: "));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.z63, defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        long jK;
        long j2;
        c90Var.getClass();
        long j3 = this.X;
        long j4 = this.V;
        long j5 = j4 - j3;
        if (j5 < 0) {
            StringBuilder sbS = kq5.s(j4, "expected ", " bytes but got ");
            sbS.append(this.X);
            throw new IOException(sbS.toString());
        }
        if (this.W) {
            j5++;
            if (j <= j5) {
                j5 = j;
            }
            jK = this.U.K(j5, c90Var);
            if (jK == -1) {
                long j6 = this.X + jK;
                this.X = j6;
                j2 = j6 - j4;
                if (j2 <= 0) {
                    return jK;
                }
                long j7 = c90Var.V - j2;
                c90 c90Var2 = new c90();
                c90Var2.Z(c90Var);
                c90Var.a0(j7, c90Var2);
                c90Var2.g();
                StringBuilder sbS2 = kq5.s(j4, "expected ", " bytes but got ");
                sbS2.append(this.X);
                throw new IOException(sbS2.toString());
            }
            if (j5 != 0) {
                StringBuilder sbS3 = kq5.s(j4, "expected ", " bytes but got ");
                sbS3.append(this.X);
                throw new EOFException(sbS3.toString());
            }
        } else if (j5 != 0) {
            if (j <= j5) {
                j5 = j;
            }
            jK = this.U.K(j5, c90Var);
            if (jK == -1) {
                long j8 = this.X + jK;
                this.X = j8;
                j2 = j8 - j4;
                if (j2 <= 0) {
                    return jK;
                }
                long j9 = c90Var.V - j2;
                c90 c90Var3 = new c90();
                c90Var3.Z(c90Var);
                c90Var.a0(j9, c90Var3);
                c90Var3.g();
                StringBuilder sbS4 = kq5.s(j4, "expected ", " bytes but got ");
                sbS4.append(this.X);
                throw new IOException(sbS4.toString());
            }
            if (j5 != 0) {
                StringBuilder sbS5 = kq5.s(j4, "expected ", " bytes but got ");
                sbS5.append(this.X);
                throw new EOFException(sbS5.toString());
            }
        }
        return -1L;
    }
}
