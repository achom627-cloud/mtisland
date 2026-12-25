package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ql0 implements rl0 {
    public final /* synthetic */ int U;
    public final Object V;

    public /* synthetic */ ql0(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.rl0
    public final void a(Throwable th) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((z83) obj).n(th);
                break;
            default:
                ((mf2) obj).a();
                break;
        }
    }

    public final String toString() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((z83) obj).getClass().getSimpleName() + '@' + o82.c(this) + ']';
            default:
                return "DisposeOnCancel[" + ((mf2) obj) + ']';
        }
    }
}
