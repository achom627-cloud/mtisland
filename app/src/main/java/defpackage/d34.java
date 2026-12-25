package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d34 implements Closeable {
    public final boolean U;
    public boolean V;
    public int W;
    public final ReentrantLock X = new ReentrantLock();
    public final RandomAccessFile Y;

    public d34(boolean z, RandomAccessFile randomAccessFile) {
        this.U = z;
        this.Y = randomAccessFile;
    }

    public static hz2 g(d34 d34Var) {
        if (!d34Var.U) {
            ev2.r("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = d34Var.X;
        reentrantLock.lock();
        try {
            if (d34Var.V) {
                throw new IllegalStateException("closed");
            }
            d34Var.W++;
            reentrantLock.unlock();
            return new hz2(d34Var);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.X;
        reentrantLock.lock();
        try {
            if (this.V) {
                reentrantLock.unlock();
                return;
            }
            this.V = true;
            if (this.W != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.Y.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.U) {
            ev2.r("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.X;
        reentrantLock.lock();
        try {
            if (this.V) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.Y.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final iz2 h(long j) {
        ReentrantLock reentrantLock = this.X;
        reentrantLock.lock();
        try {
            if (this.V) {
                throw new IllegalStateException("closed");
            }
            this.W++;
            reentrantLock.unlock();
            return new iz2(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.X;
        reentrantLock.lock();
        try {
            if (this.V) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.Y.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
