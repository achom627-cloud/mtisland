package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ia2 implements ft6 {
    public final OutputStream U;
    public final ax6 V;
    public final /* synthetic */ gh5 W;

    public ia2(gh5 gh5Var) {
        this.W = gh5Var;
        Socket socket = (Socket) gh5Var.V;
        this.U = socket.getOutputStream();
        this.V = new ax6(socket);
    }

    @Override // defpackage.ft6
    public final void a0(long j, c90 c90Var) throws IOException {
        fy9.b(c90Var.V, 0L, j);
        while (j > 0) {
            ax6 ax6Var = this.V;
            ax6Var.f();
            ng6 ng6Var = c90Var.U;
            ng6Var.getClass();
            int iMin = (int) Math.min(j, ng6Var.c - ng6Var.b);
            ax6Var.h();
            try {
                try {
                    this.U.write(ng6Var.a, ng6Var.b, iMin);
                    if (ax6Var.i()) {
                        throw ax6Var.j(null);
                    }
                    int i = ng6Var.b + iMin;
                    ng6Var.b = i;
                    long j2 = iMin;
                    j -= j2;
                    c90Var.V -= j2;
                    if (i == ng6Var.c) {
                        c90Var.U = ng6Var.a();
                        qg6.a(ng6Var);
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
    }

    @Override // defpackage.ft6, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.U;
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
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    ax6Var.i();
                    return;
                }
                if (i != 3) {
                    if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    ax6Var.i();
                    return;
                }
                socket.close();
                if (ax6Var.i()) {
                    throw ax6Var.j(null);
                }
            } catch (Throwable th) {
                ax6Var.i();
                throw th;
            }
        } catch (IOException e) {
            if (!ax6Var.i()) {
                throw e;
            }
            throw ax6Var.j(e);
        }
    }

    @Override // defpackage.ft6, java.io.Flushable
    public final void flush() throws IOException {
        ax6 ax6Var = this.V;
        ax6Var.h();
        try {
            try {
                this.U.flush();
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

    @Override // defpackage.ft6
    public final cf7 j() {
        return this.V;
    }

    public final String toString() {
        return "sink(" + ((Socket) this.W.V) + ')';
    }
}
