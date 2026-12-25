package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ij8 extends fj8 {
    public final /* synthetic */ int b;
    public final /* synthetic */ hc8 c;

    public /* synthetic */ ij8(hc8 hc8Var, int i) {
        this.b = i;
        this.c = hc8Var;
    }

    @Override // defpackage.fj8
    public final void b() {
        int i = this.b;
        hc8 hc8Var = this.c;
        switch (i) {
            case 0:
                rj8 rj8Var = (rj8) hc8Var;
                rj8Var.c.b.i.W.a(rj8Var, true);
                break;
            default:
                ((rk8) hc8Var).j();
                break;
        }
    }

    @Override // defpackage.fj8
    public final void c() {
        int i = this.b;
        hc8 hc8Var = this.c;
        switch (i) {
            case 0:
                rj8 rj8Var = (rj8) hc8Var;
                rj8Var.c.b.i.W.a(rj8Var, false);
                break;
            default:
                rk8 rk8Var = (rk8) hc8Var;
                if (!rk8Var.E.get()) {
                    rk8Var.i();
                    break;
                }
                break;
        }
    }
}
