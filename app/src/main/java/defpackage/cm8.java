package defpackage;

import java.net.SocketAddress;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm8 implements th8 {
    public final sf8 U;
    public final AtomicInteger V = new AtomicInteger(1);

    public cm8(sf8 sf8Var) {
        this.U = sf8Var;
    }

    @Override // defpackage.th8
    public final vh8 O(SocketAddress socketAddress, sh8 sh8Var, qj8 qj8Var) {
        return this.U.O(socketAddress, sh8Var, qj8Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int iDecrementAndGet = this.V.decrementAndGet();
        if (iDecrementAndGet < 0) {
            ev2.r(d89.j("Reference count has gone negative: %s", Integer.valueOf(iDecrementAndGet)));
        } else if (iDecrementAndGet == 0) {
            this.U.close();
        }
    }
}
