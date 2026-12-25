package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lf2 implements mf2 {
    public final ScheduledFuture U;

    public lf2(ScheduledFuture scheduledFuture) {
        this.U = scheduledFuture;
    }

    @Override // defpackage.mf2
    public final void a() {
        this.U.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.U + ']';
    }
}
