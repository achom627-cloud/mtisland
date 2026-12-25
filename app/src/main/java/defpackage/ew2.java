package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ew2 extends z63 {
    public final long V;
    public final boolean W;
    public long X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public final /* synthetic */ fw2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew2(fw2 fw2Var, ix6 ix6Var, long j, boolean z) {
        super(ix6Var);
        ix6Var.getClass();
        this.b0 = fw2Var;
        this.V = j;
        this.W = z;
        this.Y = true;
        if (j == 0) {
            g(null);
        }
    }

    @Override // defpackage.z63, defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        c90Var.getClass();
        if (this.a0) {
            ev2.r("closed");
            return 0L;
        }
        try {
            long jK = this.U.K(j, c90Var);
            if (this.Y) {
                this.Y = false;
                this.b0.a.Y.getClass();
            }
            if (jK == -1) {
                g(null);
                return -1L;
            }
            long j2 = this.X + jK;
            long j3 = this.V;
            if (j3 != -1 && j2 > j3) {
                throw new ProtocolException("expected " + this.V + " bytes but received " + j2);
            }
            this.X = j2;
            if (this.b0.c.d()) {
                g(null);
            }
            return jK;
        } catch (IOException e) {
            IOException iOExceptionG = g(e);
            iOExceptionG.getClass();
            throw iOExceptionG;
        }
    }

    @Override // defpackage.z63, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        try {
            super.close();
            g(null);
        } catch (IOException e) {
            IOException iOExceptionG = g(e);
            iOExceptionG.getClass();
            throw iOExceptionG;
        }
    }

    public final IOException g(IOException iOException) {
        if (this.Z) {
            return iOException;
        }
        this.Z = true;
        if (iOException == null && this.Y) {
            this.Y = false;
            this.b0.a.Y.getClass();
        }
        return fw2.a(this.b0, this.W, iOException, 8);
    }
}
