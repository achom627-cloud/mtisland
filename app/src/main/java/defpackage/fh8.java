package defpackage;

import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fh8 implements th8 {
    public final cm8 U;

    public fh8(cm8 cm8Var, fk8 fk8Var) {
        this.U = cm8Var;
    }

    @Override // defpackage.th8
    public final vh8 O(SocketAddress socketAddress, sh8 sh8Var, qj8 qj8Var) {
        return new eh8(this, this.U.U.O(socketAddress, sh8Var, qj8Var), sh8Var.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.U.close();
    }

    public final ScheduledExecutorService g() {
        return this.U.U.b0;
    }
}
