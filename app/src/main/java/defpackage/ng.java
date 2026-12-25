package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ng implements z83 {
    public final /* synthetic */ int U;
    public Object V;

    public /* synthetic */ ng(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                sl5.l((sl5) obj, (tl5) this.V, 0, 0);
                break;
            case 1:
                ((xl0) this.V).cancel();
                break;
            case 2:
                ((wl0) this.V).j(mm7Var);
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rq5 rq5Var = (rq5) this.V;
                if (rq5Var != null) {
                    rq5Var.d = zBooleanValue;
                }
                break;
            case 4:
                Throwable th = (Throwable) obj;
                k67 k67Var = (k67) this.V;
                wl0 wl0Var = k67Var.W;
                if (wl0Var != null) {
                    wl0Var.a(th);
                }
                k67Var.W = null;
                break;
            case 5:
                float[] fArr = ((mn4) obj).a;
                c64 c64Var = (c64) this.V;
                if (c64Var.F()) {
                    g8a.d(c64Var).O(c64Var, fArr);
                }
                break;
            case 6:
                ((mf2) this.V).a();
                break;
            default:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    CancellationException cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException(th2.getMessage());
                    }
                    ((v04) this.V).w(cancellationException);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ng() {
        this.U = 3;
    }
}
