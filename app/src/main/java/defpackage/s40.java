package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s40 extends e0 {
    public final Thread Z;
    public final gv2 a0;

    public s40(xq1 xq1Var, Thread thread, gv2 gv2Var) {
        super(xq1Var, true);
        this.Z = thread;
        this.a0 = gv2Var;
    }

    @Override // defpackage.f14
    public final void d(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.Z;
        if (oz3.d(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
