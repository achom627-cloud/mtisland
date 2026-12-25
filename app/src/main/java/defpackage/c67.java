package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c67 implements rp1, ir1 {
    public int U = Integer.MIN_VALUE;
    public final /* synthetic */ d67 V;

    public c67(d67 d67Var) {
        this.V = d67Var;
    }

    @Override // defpackage.ir1
    public final ir1 f() {
        rp1 rp1Var = az6.U;
        int i = this.U;
        d67 d67Var = this.V;
        if (i == Integer.MIN_VALUE) {
            this.U = d67Var.Z;
        }
        int i2 = this.U;
        if (i2 < 0) {
            this.U = Integer.MIN_VALUE;
            rp1Var = null;
        } else {
            try {
                rp1 rp1Var2 = d67Var.Y[i2];
                if (rp1Var2 != null) {
                    this.U = i2 - 1;
                    rp1Var = rp1Var2;
                }
            } catch (Throwable unused) {
            }
        }
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        d67 d67Var = this.V;
        for (int i = d67Var.Z; -1 < i; i--) {
            rp1 rp1Var = d67Var.Y[i];
            if (rp1Var != this && rp1Var != null) {
                return rp1Var.i();
            }
        }
        ev2.r("Not started");
        return null;
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        Throwable thA = j66.a(obj);
        d67 d67Var = this.V;
        if (thA != null) {
            d67Var.f(new g66(thA));
        } else {
            d67Var.e(false);
        }
    }
}
