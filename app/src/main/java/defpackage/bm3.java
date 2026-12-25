package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bm3 extends yl3 {
    public long Y;
    public final /* synthetic */ dm3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm3(dm3 dm3Var, op3 op3Var, long j) {
        super(dm3Var, op3Var);
        op3Var.getClass();
        this.Z = dm3Var;
        this.Y = j;
        if (j == 0) {
            g(gj3.V);
        }
    }

    @Override // defpackage.yl3, defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        c90Var.getClass();
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        long j2 = this.Y;
        if (j2 == 0) {
            return -1L;
        }
        long jK = super.K(Math.min(j2, j), c90Var);
        if (jK == -1) {
            this.Z.b.h();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            g(dm3.f);
            throw protocolException;
        }
        long j3 = this.Y - jK;
        this.Y = j3;
        if (j3 == 0) {
            g(gj3.V);
        }
        return jK;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zF;
        if (this.W) {
            return;
        }
        if (this.Y != 0) {
            TimeZone timeZone = n18.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zF = n18.f(this, 100);
            } catch (IOException unused) {
                zF = false;
            }
            if (!zF) {
                this.Z.b.h();
                g(dm3.f);
            }
        }
        this.W = true;
    }
}
