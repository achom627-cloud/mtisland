package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dw2 implements ft6 {
    public final ft6 U;
    public final long V;
    public final boolean W;
    public boolean X;
    public long Y;
    public boolean Z;
    public boolean a0;
    public final /* synthetic */ fw2 b0;

    public dw2(fw2 fw2Var, ft6 ft6Var, long j, boolean z) {
        ft6Var.getClass();
        this.b0 = fw2Var;
        this.U = ft6Var;
        this.V = j;
        this.W = z;
        this.Z = z;
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) throws IOException {
        if (this.a0) {
            ev2.r("closed");
            return;
        }
        long j2 = this.V;
        if (j2 != -1 && this.Y + j > j2) {
            throw new ProtocolException("expected " + this.V + " bytes but received " + (this.Y + j));
        }
        try {
            if (this.Z) {
                this.Z = false;
                this.b0.a.Y.getClass();
            }
            this.U.a0(j, c90Var);
            this.Y += j;
        } catch (IOException e) {
            IOException iOExceptionH = h(e);
            iOExceptionH.getClass();
            throw iOExceptionH;
        }
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        long j = this.V;
        if (j != -1 && this.Y != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            g();
            h(null);
        } catch (IOException e) {
            IOException iOExceptionH = h(e);
            iOExceptionH.getClass();
            throw iOExceptionH;
        }
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() throws IOException {
        try {
            m();
        } catch (IOException e) {
            IOException iOExceptionH = h(e);
            iOExceptionH.getClass();
            throw iOExceptionH;
        }
    }

    public final void g() {
        this.U.close();
    }

    public final IOException h(IOException iOException) {
        if (this.X) {
            return iOException;
        }
        this.X = true;
        return fw2.a(this.b0, this.W, iOException, 4);
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.U.j();
    }

    public final void m() {
        this.U.flush();
    }

    public final String toString() {
        return dw2.class.getSimpleName() + '(' + this.U + ')';
    }
}
