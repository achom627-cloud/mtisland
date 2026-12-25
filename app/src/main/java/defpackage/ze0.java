package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ze0 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cf0 V;

    public /* synthetic */ ze0(cf0 cf0Var, int i) {
        this.U = i;
        this.V = cf0Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        cf0 cf0Var = this.V;
        switch (i) {
            case 0:
                qk0 qk0Var = (qk0) obj;
                uh0 uh0Var = cf0Var.d;
                if (qk0Var instanceof mk0) {
                    if (((mk0) qk0Var).a.equals(uh0Var.a)) {
                        cf0.a(cf0Var, qk0Var);
                        return mm7Var;
                    }
                    ev2.r("Check failed.");
                } else {
                    if (!(qk0Var instanceof ok0)) {
                        return mm7Var;
                    }
                    if (oz3.d(((ok0) qk0Var).a, uh0Var.a)) {
                        cf0.a(cf0Var, qk0Var);
                        return mm7Var;
                    }
                    ev2.r("Check failed.");
                }
                return null;
            default:
                cf0.a(cf0Var, nk0.a);
                return mm7Var;
        }
    }
}
