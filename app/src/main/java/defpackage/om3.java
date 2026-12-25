package defpackage;

import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class om3 implements ft6 {
    public final boolean U;
    public final c90 V = new c90();
    public boolean W;
    public final /* synthetic */ rm3 X;

    public om3(rm3 rm3Var, boolean z) {
        this.X = rm3Var;
        this.U = z;
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) {
        TimeZone timeZone = n18.a;
        c90 c90Var2 = this.V;
        c90Var2.a0(j, c90Var);
        while (c90Var2.V >= 16384) {
            g(false);
        }
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        rm3 rm3Var = this.X;
        TimeZone timeZone = n18.a;
        synchronized (rm3Var) {
            if (this.W) {
                return;
            }
            boolean z = rm3Var.h() == null;
            rm3 rm3Var2 = this.X;
            if (!rm3Var2.c0.U) {
                if (this.V.V > 0) {
                    while (this.V.V > 0) {
                        g(true);
                    }
                } else if (z) {
                    rm3Var2.V.y(rm3Var2.U, true, null, 0L);
                }
            }
            rm3 rm3Var3 = this.X;
            synchronized (rm3Var3) {
                this.W = true;
                rm3Var3.notifyAll();
            }
            this.X.V.q0.flush();
            this.X.a();
        }
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() {
        rm3 rm3Var = this.X;
        TimeZone timeZone = n18.a;
        synchronized (rm3Var) {
            rm3Var.b();
        }
        while (this.V.V > 0) {
            g(false);
            this.X.V.q0.flush();
        }
    }

    public final void g(boolean z) {
        long jMin;
        boolean z2;
        rm3 rm3Var = this.X;
        synchronized (rm3Var) {
            rm3Var.e0.h();
            while (rm3Var.X >= rm3Var.Y && !this.U && !this.W && rm3Var.h() == null) {
                try {
                    try {
                        rm3Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    rm3Var.e0.l();
                    throw th;
                }
            }
            rm3Var.e0.l();
            rm3Var.b();
            jMin = Math.min(rm3Var.Y - rm3Var.X, this.V.V);
            rm3Var.X += jMin;
            z2 = z && jMin == this.V.V;
        }
        this.X.e0.h();
        try {
            rm3 rm3Var2 = this.X;
            rm3Var2.V.y(rm3Var2.U, z2, this.V, jMin);
        } finally {
            this.X.e0.l();
        }
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.X.e0;
    }
}
