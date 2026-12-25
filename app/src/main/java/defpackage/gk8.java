package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gk8 extends nc8 {
    public bh8 a;
    public final /* synthetic */ rk8 b;

    public /* synthetic */ gk8(rk8 rk8Var) {
        this.b = rk8Var;
    }

    @Override // defpackage.nc8
    public final /* synthetic */ tc8 a(uu4 uu4Var) {
        rk8 rk8Var = this.b;
        rk8Var.o.c();
        c89.k("Channel is being terminated", !rk8Var.F);
        return new qk8(rk8Var, uu4Var);
    }

    @Override // defpackage.nc8
    public final void b(db8 db8Var, uc8 uc8Var) {
        rk8 rk8Var = this.b;
        rk8Var.o.c();
        c89.n(db8Var, "newState");
        c89.n(uc8Var, "newPicker");
        if (this != rk8Var.x || rk8Var.y) {
            return;
        }
        rk8Var.C.g(uc8Var);
        if (db8Var != db8.Y) {
            rk8Var.L.b(2, "Entering {0} state with picker: {1}", db8Var, uc8Var);
            rk8Var.s.a(db8Var);
        }
    }

    @Override // defpackage.nc8
    public final void c() {
        we8 we8Var = this.b.o;
        we8Var.c();
        we8Var.b(new rc(24, this));
        we8Var.a();
    }

    @Override // defpackage.nc8
    public final we8 d() {
        return this.b.o;
    }

    @Override // defpackage.nc8
    public final ScheduledExecutorService e() {
        return this.b.i;
    }
}
