package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j19 extends AbstractOwnableSynchronizer implements Runnable {
    public final k29 U;

    public /* synthetic */ j19(k29 k29Var) {
        this.U = k29Var;
    }

    public final /* synthetic */ void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.U.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
