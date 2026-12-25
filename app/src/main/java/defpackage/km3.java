package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class km3 implements Closeable {
    public static final ym6 t0;
    public final jm3 U;
    public final LinkedHashMap V = new LinkedHashMap();
    public final String W;
    public int X;
    public int Y;
    public boolean Z;
    public final t87 a0;
    public final s87 b0;
    public final s87 c0;
    public final s87 d0;
    public final cn2 e0;
    public long f0;
    public long g0;
    public long h0;
    public long i0;
    public final v13 j0;
    public final ym6 k0;
    public ym6 l0;
    public final mj7 m0;
    public long n0;
    public long o0;
    public final ic1 p0;
    public final sm3 q0;
    public final jr r0;
    public final LinkedHashSet s0;

    static {
        ym6 ym6Var = new ym6();
        ym6Var.b(4, 65535);
        ym6Var.b(5, 16384);
        t0 = ym6Var;
    }

    public km3(kf1 kf1Var) {
        this.U = (jm3) kf1Var.Y;
        String str = (String) kf1Var.X;
        if (str == null) {
            oz3.i("connectionName");
            throw null;
        }
        this.W = str;
        this.Y = 3;
        t87 t87Var = (t87) kf1Var.V;
        this.a0 = t87Var;
        this.b0 = t87Var.d();
        this.c0 = t87Var.d();
        this.d0 = t87Var.d();
        this.e0 = cn2.b0;
        this.j0 = (v13) kf1Var.Z;
        ym6 ym6Var = new ym6();
        ym6Var.b(4, 16777216);
        this.k0 = ym6Var;
        ym6 ym6Var2 = t0;
        this.l0 = ym6Var2;
        this.m0 = new mj7(0);
        this.o0 = ym6Var2.a();
        ic1 ic1Var = (ic1) kf1Var.W;
        if (ic1Var == null) {
            oz3.i("socket");
            throw null;
        }
        this.p0 = ic1Var;
        this.q0 = new sm3((i06) ic1Var.X);
        this.r0 = new jr(this, new nm3((k06) ic1Var.W));
        this.s0 = new LinkedHashSet();
    }

    public final void E(final int i, final long j) {
        s87.c(this.b0, this.W + '[' + i + "] windowUpdate", 0L, new x83() { // from class: fm3
            @Override // defpackage.x83
            public final Object c() {
                km3 km3Var = this.U;
                try {
                    km3Var.q0.E(i, j);
                } catch (IOException e) {
                    pt2 pt2Var = pt2.X;
                    km3Var.g(pt2Var, pt2Var, e);
                }
                return mm7.a;
            }
        }, 6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        g(pt2.W, pt2.b0, null);
    }

    public final void g(pt2 pt2Var, pt2 pt2Var2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = n18.a;
        try {
            r(pt2Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.V.isEmpty()) {
                array = null;
            } else {
                array = this.V.values().toArray(new rm3[0]);
                this.V.clear();
            }
        }
        rm3[] rm3VarArr = (rm3[]) array;
        if (rm3VarArr != null) {
            for (rm3 rm3Var : rm3VarArr) {
                try {
                    rm3Var.c(pt2Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.q0.close();
        } catch (IOException unused3) {
        }
        try {
            this.p0.cancel();
        } catch (IOException unused4) {
        }
        this.b0.f();
        this.c0.f();
        this.d0.f();
    }

    public final rm3 h(int i) {
        rm3 rm3Var;
        synchronized (this) {
            rm3Var = (rm3) this.V.get(Integer.valueOf(i));
        }
        return rm3Var;
    }

    public final rm3 m(int i) {
        rm3 rm3Var;
        synchronized (this) {
            rm3Var = (rm3) this.V.remove(Integer.valueOf(i));
            notifyAll();
        }
        return rm3Var;
    }

    public final void r(pt2 pt2Var) {
        synchronized (this.q0) {
            synchronized (this) {
                if (this.Z) {
                    return;
                }
                this.Z = true;
                this.q0.r(this.X, pt2Var, l18.a);
            }
        }
    }

    public final void v(long j) {
        synchronized (this) {
            try {
                mj7.c(this.m0, j, 0L, 2);
                long jB = this.m0.b();
                if (jB >= this.k0.a() / 2) {
                    E(0, jB);
                    mj7.c(this.m0, 0L, jB, 1);
                }
                v13 v13Var = this.j0;
                mj7 mj7Var = this.m0;
                v13Var.getClass();
                mj7Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(int i, boolean z, c90 c90Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.q0.h(z, i, c90Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.n0;
                            j3 = this.o0;
                            if (j2 >= j3) {
                                if (!this.V.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.q0.W);
                j4 = iMin;
                this.n0 += j4;
            }
            j -= j4;
            this.q0.h(z && j == 0, i, c90Var, iMin);
        }
    }

    public final void z(int i, pt2 pt2Var) {
        s87.c(this.b0, this.W + '[' + i + "] writeSynReset", 0L, new ct2(this, i, pt2Var, 2), 6);
    }
}
