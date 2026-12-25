package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i82 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zf V;
    public final /* synthetic */ long W;

    public /* synthetic */ i82(zf zfVar, long j, int i) {
        this.U = i;
        this.V = zfVar;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                lj2.G0(lj2Var, this.V, this.W, 0.0f, null, 60);
                return mm7Var;
            default:
                zf zfVar = this.V;
                long j = this.W;
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                ic1 ic1Var = w64Var.U.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).E(zfVar, 1);
                    lj2.G0(w64Var, zfVar, j, 0.0f, null, 60);
                    w64Var.a();
                    return mm7Var;
                } finally {
                    uq1.r(ic1Var, jY);
                }
        }
    }
}
