package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kh8 extends xh8 {
    public final /* synthetic */ pe8 V;
    public final /* synthetic */ od8 W;
    public final /* synthetic */ uu4 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh8(uu4 uu4Var, pe8 pe8Var, od8 od8Var) {
        super(((mh8) uu4Var.X).e);
        this.V = pe8Var;
        this.W = od8Var;
        this.X = uu4Var;
    }

    @Override // defpackage.xh8
    public final void a() {
        uu4 uu4Var = this.X;
        int i = ko8.a;
        ih8 ih8Var = ((mh8) uu4Var.X).f;
        ih8Var.Y = true;
        ScheduledFuture scheduledFuture = ih8Var.X;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        pe8 pe8Var = this.V;
        od8 od8Var = this.W;
        pe8 pe8Var2 = (pe8) uu4Var.W;
        if (pe8Var2 != null) {
            od8Var = new od8();
        } else {
            pe8Var2 = pe8Var;
        }
        try {
            try {
                ((ra8) uu4Var.V).c(pe8Var2, od8Var);
            } catch (RuntimeException e) {
                mh8.o.logp(Level.WARNING, "io.grpc.internal.ClientCallImpl", "closeObserver", "Exception thrown by onClose() in ClientCall", (Throwable) e);
            }
            gh5 gh5Var = ((mh8) uu4Var.X).d;
            if (pe8Var2.f()) {
                ((xj8) gh5Var.X).zza();
            } else {
                ((xj8) gh5Var.Y).zza();
            }
        } catch (Throwable th) {
            gh5 gh5Var2 = ((mh8) uu4Var.X).d;
            if (pe8Var2.f()) {
                ((xj8) gh5Var2.X).zza();
                throw th;
            }
            ((xj8) gh5Var2.Y).zza();
            throw th;
        }
    }
}
