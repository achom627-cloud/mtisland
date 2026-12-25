package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cs7 extends zg5 {
    public final ji5 Z = a5a.k(new ht6(0));
    public final ji5 a0 = a5a.k(Boolean.FALSE);
    public final mr7 b0;
    public final ji5 c0;
    public float d0;
    public o40 e0;

    public cs7(zg3 zg3Var) {
        mr7 mr7Var = new mr7(zg3Var);
        mr7Var.f = new gc7(7, this);
        this.b0 = mr7Var;
        this.c0 = new ji5(mm7.a, lo8.Z);
        this.d0 = 1.0f;
    }

    @Override // defpackage.zg5
    public final boolean d(float f) {
        this.d0 = f;
        return true;
    }

    @Override // defpackage.zg5
    public final boolean e(o40 o40Var) {
        this.e0 = o40Var;
        return true;
    }

    @Override // defpackage.zg5
    public final long i() {
        return ((ht6) this.Z.getValue()).a;
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        o40 o40Var = this.e0;
        mr7 mr7Var = this.b0;
        if (o40Var == null) {
            o40Var = (o40) mr7Var.g.getValue();
        }
        if (((Boolean) this.a0.getValue()).booleanValue() && lj2Var.getLayoutDirection() == d64.V) {
            long jD0 = lj2Var.d0();
            ic1 ic1VarJ = lj2Var.J();
            long jY = ic1VarJ.y();
            ic1VarJ.q().m();
            try {
                ((i36) ic1VarJ.V).S(-1.0f, 1.0f, jD0);
                mr7Var.e(lj2Var, this.d0, o40Var);
                uq1.r(ic1VarJ, jY);
            } catch (Throwable th) {
                uq1.r(ic1VarJ, jY);
                throw th;
            }
        } else {
            mr7Var.e(lj2Var, this.d0, o40Var);
        }
        this.c0.getValue();
    }
}
