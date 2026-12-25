package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pw3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qw3 V;

    public /* synthetic */ pw3(qw3 qw3Var, int i) {
        this.U = i;
        this.V = qw3Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        qw3 qw3Var = this.V;
        oi7 oi7Var = (oi7) obj;
        switch (i) {
            case 0:
                oi7Var.getClass();
                qw3 qw3Var2 = (qw3) oi7Var;
                fy7 fy7Var = qw3Var.j0;
                if (!oz3.d(qw3Var2.i0, fy7Var)) {
                    qw3Var2.i0 = fy7Var;
                    qw3Var2.Y0();
                }
                return ni7.V;
            default:
                oi7Var.getClass();
                qw3Var.i0 = ((qw3) oi7Var).j0;
                return Boolean.FALSE;
        }
    }
}
