package defpackage;

import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kj0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ pj0 V;

    public /* synthetic */ kj0(pj0 pj0Var, kk0 kk0Var) {
        this.U = 1;
        this.V = pj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        pj0 pj0Var = this.V;
        switch (i) {
            case 0:
                Iterator it = pj0Var.k.iterator();
                while (it.hasNext()) {
                    pj0Var.a(((ji0) it.next()).a());
                }
                return;
            case 1:
                df1.r0(pj0Var.k).isEmpty();
                return;
            default:
                synchronized (pj0Var.d) {
                    try {
                        ScheduledFuture scheduledFuture = pj0Var.e;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        cba.b("CameraPresencePrvdr", "Starting new refresh-with-retries sequence.");
                        pj0Var.d(3, pj0Var.k);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public /* synthetic */ kj0(pj0 pj0Var, int i) {
        this.U = i;
        this.V = pj0Var;
    }
}
