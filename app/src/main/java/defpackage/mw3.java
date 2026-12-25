package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mw3 implements ix6 {
    public final InputStream U;
    public final cf7 V;

    public mw3(InputStream inputStream, cf7 cf7Var) {
        inputStream.getClass();
        this.U = inputStream;
        this.V = cf7Var;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        c90Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        try {
            this.V.f();
            ng6 ng6VarU = c90Var.U(1);
            int i = this.U.read(ng6VarU.a, ng6VarU.c, (int) Math.min(j, 8192 - ng6VarU.c));
            if (i != -1) {
                ng6VarU.c += i;
                long j2 = i;
                c90Var.V += j2;
                return j2;
            }
            if (ng6VarU.b != ng6VarU.c) {
                return -1L;
            }
            c90Var.U = ng6VarU.a();
            qg6.a(ng6VarU);
            return -1L;
        } catch (AssertionError e) {
            if (k18.a(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.V;
    }

    public final String toString() {
        return "source(" + this.U + ')';
    }
}
