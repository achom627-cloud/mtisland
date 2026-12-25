package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz2 implements ft6 {
    public final d34 U;
    public long V;
    public boolean W;

    public hz2(d34 d34Var) {
        d34Var.getClass();
        this.U = d34Var;
        this.V = 0L;
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) {
        if (this.W) {
            ev2.r("closed");
            return;
        }
        d34 d34Var = this.U;
        long j2 = this.V;
        d34Var.getClass();
        fy9.b(c90Var.V, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            ng6 ng6Var = c90Var.U;
            ng6Var.getClass();
            int iMin = (int) Math.min(j3 - j2, ng6Var.c - ng6Var.b);
            byte[] bArr = ng6Var.a;
            int i = ng6Var.b;
            synchronized (d34Var) {
                bArr.getClass();
                d34Var.Y.seek(j2);
                d34Var.Y.write(bArr, i, iMin);
            }
            int i2 = ng6Var.b + iMin;
            ng6Var.b = i2;
            long j4 = iMin;
            j2 += j4;
            c90Var.V -= j4;
            if (i2 == ng6Var.c) {
                c90Var.U = ng6Var.a();
                qg6.a(ng6Var);
            }
        }
        this.V += j;
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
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

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() {
        if (this.W) {
            ev2.r("closed");
            return;
        }
        d34 d34Var = this.U;
        synchronized (d34Var) {
            d34Var.Y.getFD().sync();
        }
    }

    @Override // defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }
}
