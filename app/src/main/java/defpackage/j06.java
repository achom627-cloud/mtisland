package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j06 extends InputStream {
    public final /* synthetic */ k06 U;

    public j06(k06 k06Var) {
        this.U = k06Var;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        k06 k06Var = this.U;
        if (!k06Var.W) {
            return (int) Math.min(k06Var.V.V, 2147483647L);
        }
        e83.i("closed");
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.U.close();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        bArr.getClass();
        k06 k06Var = this.U;
        c90 c90Var = k06Var.V;
        if (k06Var.W) {
            e83.i("closed");
            return 0;
        }
        fy9.b(bArr.length, i, i2);
        if (c90Var.V == 0 && k06Var.U.K(8192L, c90Var) == -1) {
            return -1;
        }
        return c90Var.read(bArr, i, i2);
    }

    public final String toString() {
        return this.U + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final long transferTo(OutputStream outputStream) throws IOException {
        outputStream.getClass();
        k06 k06Var = this.U;
        c90 c90Var = k06Var.V;
        if (k06Var.W) {
            e83.i("closed");
            return 0L;
        }
        long j = 0;
        while (true) {
            if (c90Var.V == 0 && k06Var.U.K(8192L, c90Var) == -1) {
                return j;
            }
            long j2 = c90Var.V;
            j += j2;
            fy9.b(j2, 0L, j2);
            ng6 ng6Var = c90Var.U;
            while (j2 > 0) {
                ng6Var.getClass();
                int iMin = (int) Math.min(j2, ng6Var.c - ng6Var.b);
                outputStream.write(ng6Var.a, ng6Var.b, iMin);
                int i = ng6Var.b + iMin;
                ng6Var.b = i;
                long j3 = iMin;
                c90Var.V -= j3;
                j2 -= j3;
                if (i == ng6Var.c) {
                    ng6 ng6VarA = ng6Var.a();
                    c90Var.U = ng6VarA;
                    qg6.a(ng6Var);
                    ng6Var = ng6VarA;
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        k06 k06Var = this.U;
        c90 c90Var = k06Var.V;
        if (k06Var.W) {
            e83.i("closed");
            return 0;
        }
        if (c90Var.V == 0 && k06Var.U.K(8192L, c90Var) == -1) {
            return -1;
        }
        return c90Var.readByte() & 255;
    }
}
