package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lr implements z83 {
    public final /* synthetic */ zf U;
    public final /* synthetic */ long V;
    public final /* synthetic */ qz6 W;

    public lr(zf zfVar, long j, qz6 qz6Var) {
        this.U = zfVar;
        this.V = j;
        this.W = qz6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        w64 w64Var = (w64) obj;
        w64Var.getClass();
        zf zfVar = this.U;
        long j = this.V;
        cm0 cm0Var = w64Var.U;
        ic1 ic1Var = cm0Var.V;
        long jY = ic1Var.y();
        ic1Var.q().m();
        try {
            ((i36) ic1Var.V).E(zfVar, 1);
            lj2.G0(w64Var, zfVar, j, 0.0f, null, 60);
            w64Var.a();
            ic1Var.q().j();
            ic1Var.H(jY);
            float fC = w64Var.C(4.0f);
            s86 s86Var = or.a;
            lj2.x(w64Var, ((ef1) this.W.getValue()).a, (ht6.d(cm0Var.d()) / 2.0f) - (fC / 2.0f), cm0Var.d0(), new a37(fC, 0.0f, 0, 0, 30), 0, 104);
            return mm7.a;
        } catch (Throwable th) {
            uq1.r(ic1Var, jY);
            throw th;
        }
    }
}
