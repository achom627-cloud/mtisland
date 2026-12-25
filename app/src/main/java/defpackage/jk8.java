package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jk8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ nk8 V;

    public jk8(nk8 nk8Var, int i) {
        this.U = i;
        switch (i) {
            case 1:
                this.V = nk8Var;
                break;
            default:
                Objects.requireNonNull(nk8Var);
                this.V = nk8Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        nk8 nk8Var = this.V;
        switch (i) {
            case 0:
                rk8 rk8Var = nk8Var.d;
                AtomicReference atomicReference = nk8Var.a;
                if (rk8Var.A == null) {
                    if (atomicReference.get() == rk8.f0) {
                        atomicReference.set(null);
                    }
                    rk8Var.D.J(rk8.c0);
                }
                break;
            default:
                nk8Var.d.j();
                break;
        }
    }
}
