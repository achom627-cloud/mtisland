package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lq1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ nq1 V;

    public /* synthetic */ lq1(nq1 nq1Var, int i) {
        this.U = i;
        this.V = nq1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        nq1 nq1Var = this.V;
        switch (i) {
            case 0:
                x99.e(nq1Var);
                return mm7Var;
            case 1:
                nq1Var.p0.h(true);
                break;
            case 2:
                nq1Var.p0.d(true);
                break;
            case 3:
                nq1Var.p0.f();
                break;
            case 4:
                x99.e(nq1Var);
                return mm7Var;
            case 5:
                nq1Var.p0.p();
                break;
            case 6:
                bq1 bq1Var = nq1Var.m0.w;
                bq1Var.V.r.b(nq1Var.q0.e);
                break;
            default:
                hb4 hb4Var = nq1Var.m0;
                r43 r43Var = nq1Var.r0;
                if (hb4Var.b()) {
                    bx6 bx6Var = hb4Var.c;
                    if (bx6Var != null) {
                        ((sb2) bx6Var).b();
                    }
                } else {
                    r43.a(r43Var);
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
