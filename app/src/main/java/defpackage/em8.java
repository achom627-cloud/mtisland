package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class em8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ fm8 V;

    public /* synthetic */ em8(fm8 fm8Var, int i) {
        this.U = i;
        switch (i) {
            case 1:
                Objects.requireNonNull(fm8Var);
                this.V = fm8Var;
                break;
            default:
                Objects.requireNonNull(fm8Var);
                this.V = fm8Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        int i2 = 0;
        fm8 fm8Var = this.V;
        switch (i) {
            case 0:
                if (!fm8Var.f) {
                    fm8Var.g = null;
                } else {
                    long j = fm8Var.e;
                    lv8 lv8Var = fm8Var.d;
                    long jNanoTime = lv8Var.a ? System.nanoTime() - lv8Var.b : 0L;
                    if (j - jNanoTime <= 0) {
                        fm8Var.f = false;
                        fm8Var.g = null;
                        fm8Var.c.run();
                    } else {
                        fm8Var.g = fm8Var.a.schedule(new em8(fm8Var, 1), fm8Var.e - jNanoTime, TimeUnit.NANOSECONDS);
                    }
                }
                break;
            default:
                em8 em8Var = new em8(fm8Var, i2);
                we8 we8Var = (we8) fm8Var.b;
                we8Var.b(em8Var);
                we8Var.a();
                break;
        }
    }
}
