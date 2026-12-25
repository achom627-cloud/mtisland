package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lr7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ mr7 V;

    public /* synthetic */ lr7(mr7 mr7Var, int i) {
        this.U = i;
        this.V = mr7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        mr7 mr7Var = this.V;
        switch (i) {
            case 0:
                mr7Var.d = true;
                mr7Var.f.c();
                return mm7Var;
            default:
                lj2 lj2Var = (lj2) obj;
                zg3 zg3Var = mr7Var.b;
                float f = mr7Var.k;
                float f2 = mr7Var.l;
                ic1 ic1VarJ = lj2Var.J();
                long jY = ic1VarJ.y();
                ic1VarJ.q().m();
                try {
                    ((i36) ic1VarJ.V).S(f, f2, 0L);
                    zg3Var.a(lj2Var);
                    return mm7Var;
                } finally {
                    uq1.r(ic1VarJ, jY);
                }
        }
    }
}
