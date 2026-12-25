package defpackage;

import java.util.Collection;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hm8 implements Runnable {
    public final /* synthetic */ Collection U;
    public final /* synthetic */ cn8 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ Future X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ Future Z;
    public final /* synthetic */ dk8 a0;

    public hm8(dk8 dk8Var, Collection collection, cn8 cn8Var, boolean z, Future future, boolean z2, Future future2) {
        this.U = collection;
        this.V = cn8Var;
        this.W = z;
        this.X = future;
        this.Y = z2;
        this.Z = future2;
        this.a0 = dk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (cn8 cn8Var : this.U) {
            if (cn8Var != this.V) {
                cn8Var.a.v(dk8.A0);
            }
        }
        boolean z = this.W;
        dk8 dk8Var = this.a0;
        if (z) {
            Future future = this.X;
            if (future != null) {
                future.cancel(false);
            }
            if (!this.Y && dk8Var.l0.decrementAndGet() == Integer.MIN_VALUE) {
                we8 we8Var = dk8Var.W;
                we8Var.b(new rc(27, this));
                we8Var.a();
            }
        }
        Future future2 = this.Z;
        if (future2 != null) {
            future2.cancel(false);
        }
        dk8Var.u();
    }
}
