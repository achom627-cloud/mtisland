package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zj8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ rk8 V;

    public /* synthetic */ zj8(rk8 rk8Var, int i) {
        this.U = i;
        this.V = rk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        rk8 rk8Var = this.V;
        switch (i) {
            case 0:
                fm8 fm8Var = rk8Var.Y;
                fm8Var.f = false;
                ScheduledFuture scheduledFuture = fm8Var.g;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    fm8Var.g = null;
                }
                break;
            case 1:
                rk8Var.L.a("Entering SHUTDOWN state", 2);
                rk8Var.s.a(db8.Y);
                break;
            default:
                if (rk8Var.x != null) {
                    rk8Var.h(true);
                    fi8 fi8Var = rk8Var.C;
                    fi8Var.g(null);
                    rk8Var.N.g(rk8.f0);
                    rk8Var.L.a("Entering IDLE state", 2);
                    rk8Var.s.a(db8.X);
                    Object[] objArr = {rk8Var.B, fi8Var};
                    ij8 ij8Var = rk8Var.W;
                    ij8Var.getClass();
                    for (int i2 = 0; i2 < 2; i2++) {
                        if (ij8Var.a.contains(objArr[i2])) {
                            rk8Var.j();
                        }
                        break;
                    }
                    break;
                }
                break;
        }
    }
}
