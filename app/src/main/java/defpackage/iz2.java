package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iz2 implements ix6 {
    public final d34 U;
    public long V;
    public boolean W;

    public iz2(d34 d34Var, long j) {
        this.U = d34Var;
        this.V = j;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) {
        long j2;
        long j3;
        int i;
        c90Var.getClass();
        if (this.W) {
            ev2.r("closed");
            return 0L;
        }
        d34 d34Var = this.U;
        long j4 = this.V;
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                ng6 ng6VarU = c90Var.U(1);
                byte[] bArr = ng6VarU.a;
                int i2 = ng6VarU.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (d34Var) {
                    bArr.getClass();
                    d34Var.Y.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = d34Var.Y.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (ng6VarU.b == ng6VarU.c) {
                        c90Var.U = ng6VarU.a();
                        qg6.a(ng6VarU);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    ng6VarU.c += i;
                    long j7 = i;
                    j6 += j7;
                    c90Var.V += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.V += j3;
        }
        return j3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        d34 d34Var = this.U;
        if (this.W) {
            return;
        }
        this.W = true;
        ReentrantLock reentrantLock = d34Var.X;
        reentrantLock.lock();
        try {
            int i = d34Var.W - 1;
            d34Var.W = i;
            if (i == 0 && d34Var.V) {
                reentrantLock.unlock();
                synchronized (d34Var) {
                    d34Var.Y.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }
}
