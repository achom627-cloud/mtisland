package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q30 implements fe0, hb5 {
    public final /* synthetic */ wl0 U;

    public /* synthetic */ q30(wl0 wl0Var) {
        this.U = wl0Var;
    }

    @Override // defpackage.fe0
    public void a(o06 o06Var, w56 w56Var) {
        this.U.l(w56Var, oe0.V);
    }

    @Override // defpackage.hb5
    public void b(w5a w5aVar) {
        Exception excC = w5aVar.c();
        if (excC != null) {
            this.U.j(new g66(excC));
            return;
        }
        boolean z = w5aVar.d;
        wl0 wl0Var = this.U;
        if (z) {
            wl0Var.a(null);
        } else {
            wl0Var.j(w5aVar.d());
        }
    }

    public void d(z30 z30Var) {
        z30Var.getClass();
        wl0 wl0Var = this.U;
        if (wl0Var.w() instanceof p45) {
            if (z30Var.a == 0) {
                wl0Var.j(mm7.a);
            } else {
                wl0Var.j(new g66(new IllegalStateException("Connecting error")));
            }
        }
    }

    @Override // defpackage.fe0
    public void m(o06 o06Var, IOException iOException) {
        this.U.j(new g66(iOException));
    }

    public void c() {
    }
}
