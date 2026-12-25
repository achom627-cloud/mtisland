package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm3 implements ix6 {
    public final long U;
    public boolean V;
    public final c90 W = new c90();
    public final c90 X = new c90();
    public boolean Y;
    public final /* synthetic */ rm3 Z;

    public pm3(rm3 rm3Var, long j, boolean z) {
        this.Z = rm3Var;
        this.U = j;
        this.V = z;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws Throwable {
        boolean z;
        Throwable w17Var;
        long j2;
        long jK;
        c90Var.getClass();
        long j3 = 0;
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        while (true) {
            rm3 rm3Var = this.Z;
            synchronized (rm3Var) {
                rm3Var.V.getClass();
                om3 om3Var = rm3Var.c0;
                z = true;
                boolean z2 = om3Var.W || om3Var.U;
                if (z2) {
                    rm3Var.d0.h();
                }
                try {
                    if (rm3Var.h() == null || this.V) {
                        w17Var = null;
                    } else {
                        w17Var = rm3Var.g0;
                        if (w17Var == null) {
                            pt2 pt2VarH = rm3Var.h();
                            pt2VarH.getClass();
                            w17Var = new w17(pt2VarH);
                        }
                    }
                    if (this.Y) {
                        throw new IOException("stream closed");
                    }
                    c90 c90Var2 = this.X;
                    long j4 = c90Var2.V;
                    if (j4 > j3) {
                        jK = c90Var2.K(Math.min(j, j4), c90Var);
                        mj7.c(rm3Var.W, jK, 0L, 2);
                        long jB = rm3Var.W.b();
                        if (w17Var == null) {
                            j2 = j3;
                            if (jB >= rm3Var.V.k0.a() / 2) {
                                rm3Var.V.E(rm3Var.U, jB);
                                mj7.c(rm3Var.W, 0L, jB, 1);
                            }
                        } else {
                            j2 = j3;
                        }
                        z = false;
                    } else {
                        j2 = j3;
                        if (this.V || w17Var != null) {
                            z = false;
                        } else {
                            try {
                                rm3Var.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        jK = -1;
                    }
                    if (z2) {
                        rm3Var.d0.l();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        rm3Var.d0.l();
                    }
                    throw th;
                }
            }
            this.Z.V.j0.getClass();
            if (!z) {
                if (jK != -1) {
                    return jK;
                }
                if (w17Var == null) {
                    return -1L;
                }
                throw w17Var;
            }
            j3 = j2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        rm3 rm3Var = this.Z;
        synchronized (rm3Var) {
            this.Y = true;
            c90 c90Var = this.X;
            j = c90Var.V;
            c90Var.g();
            rm3Var.notifyAll();
        }
        if (j > 0) {
            rm3 rm3Var2 = this.Z;
            TimeZone timeZone = n18.a;
            rm3Var2.V.v(j);
        }
        this.Z.a();
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.Z.d0;
    }
}
