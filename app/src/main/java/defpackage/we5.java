package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class we5 implements ft6 {
    public final FileOutputStream U;
    public final cf7 V;

    public we5(FileOutputStream fileOutputStream, cf7 cf7Var) {
        this.U = fileOutputStream;
        this.V = cf7Var;
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) throws IOException {
        fy9.b(c90Var.V, 0L, j);
        while (j > 0) {
            this.V.f();
            ng6 ng6Var = c90Var.U;
            ng6Var.getClass();
            int iMin = (int) Math.min(j, ng6Var.c - ng6Var.b);
            this.U.write(ng6Var.a, ng6Var.b, iMin);
            int i = ng6Var.b + iMin;
            ng6Var.b = i;
            long j2 = iMin;
            j -= j2;
            c90Var.V -= j2;
            if (i == ng6Var.c) {
                c90Var.U = ng6Var.a();
                qg6.a(ng6Var);
            }
        }
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        this.U.close();
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() throws IOException {
        this.U.flush();
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.V;
    }

    public final String toString() {
        return "sink(" + this.U + ')';
    }
}
