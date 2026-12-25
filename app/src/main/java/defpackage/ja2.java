package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ja2 implements ix6 {
    public final InputStream U;
    public final ax6 V;
    public final /* synthetic */ gh5 W;

    public ja2(gh5 gh5Var) {
        this.W = gh5Var;
        Socket socket = (Socket) gh5Var.V;
        this.U = socket.getInputStream();
        this.V = new ax6(socket);
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) throws IOException {
        c90Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            ev2.g(j33.n(j, "byteCount < 0: "));
            return 0L;
        }
        ax6 ax6Var = this.V;
        ax6Var.f();
        ng6 ng6VarU = c90Var.U(1);
        int iMin = (int) Math.min(j, 8192 - ng6VarU.c);
        try {
            ax6Var.h();
            try {
                try {
                    int i = this.U.read(ng6VarU.a, ng6VarU.c, iMin);
                    if (ax6Var.i()) {
                        throw ax6Var.j(null);
                    }
                    if (i != -1) {
                        ng6VarU.c += i;
                        long j2 = i;
                        c90Var.V += j2;
                        return j2;
                    }
                    if (ng6VarU.b != ng6VarU.c) {
                        return -1L;
                    }
                    c90Var.U = ng6VarU.a();
                    qg6.a(ng6VarU);
                    return -1L;
                } catch (IOException e) {
                    if (ax6Var.i()) {
                        throw ax6Var.j(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                ax6Var.i();
                throw th;
            }
        } catch (AssertionError e2) {
            if (k18.a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        gh5 gh5Var = this.W;
        ax6 ax6Var = this.V;
        ax6Var.h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) gh5Var.W;
                Socket socket = (Socket) gh5Var.V;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 2) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 2;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    ax6Var.i();
                    return;
                }
                if (i == 3) {
                    socket.close();
                } else if (socket.isClosed() || socket.isInputShutdown()) {
                    ax6Var.i();
                    return;
                } else {
                    try {
                        socket.shutdownInput();
                    } catch (UnsupportedOperationException unused) {
                        this.U.close();
                    }
                }
                if (ax6Var.i()) {
                    throw ax6Var.j(null);
                }
            } catch (IOException e) {
                if (!ax6Var.i()) {
                    throw e;
                }
                throw ax6Var.j(e);
            }
        } catch (Throwable th) {
            ax6Var.i();
            throw th;
        }
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return this.V;
    }

    public final String toString() {
        return "source(" + ((Socket) this.W.V) + ')';
    }
}
