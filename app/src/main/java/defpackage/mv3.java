package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mv3 implements ix6 {
    public final k06 U;
    public final Inflater V;
    public int W;
    public boolean X;

    public mv3(k06 k06Var, Inflater inflater) {
        this.U = k06Var;
        this.V = inflater;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        long j2;
        c90Var.getClass();
        while (j >= 0) {
            if (this.X) {
                ev2.r("closed");
                return 0L;
            }
            k06 k06Var = this.U;
            Inflater inflater = this.V;
            if (j == 0) {
                j2 = 0;
            } else {
                try {
                    ng6 ng6VarU = c90Var.U(1);
                    int iMin = (int) Math.min(j, 8192 - ng6VarU.c);
                    if (inflater.needsInput() && !k06Var.J()) {
                        ng6 ng6Var = k06Var.V.U;
                        ng6Var.getClass();
                        int i = ng6Var.c;
                        int i2 = ng6Var.b;
                        int i3 = i - i2;
                        this.W = i3;
                        inflater.setInput(ng6Var.a, i2, i3);
                    }
                    int iInflate = inflater.inflate(ng6VarU.a, ng6VarU.c, iMin);
                    int i4 = this.W;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.W -= remaining;
                        k06Var.skip(remaining);
                    }
                    if (iInflate > 0) {
                        ng6VarU.c += iInflate;
                        j2 = iInflate;
                        c90Var.V += j2;
                    } else {
                        if (ng6VarU.b == ng6VarU.c) {
                            c90Var.U = ng6VarU.a();
                            qg6.a(ng6VarU);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (k06Var.J()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        ev2.g(j33.n(j, "byteCount < 0: "));
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.X) {
            return;
        }
        this.V.end();
        this.X = true;
        this.U.close();
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.U.U.j();
    }
}
