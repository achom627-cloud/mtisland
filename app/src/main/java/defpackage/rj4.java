package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rj4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sj4 V;

    public /* synthetic */ rj4(sj4 sj4Var, int i) {
        this.U = i;
        this.V = sj4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        sj4 sj4Var = this.V;
        switch (i) {
            case 0:
                sj4Var.Z0();
                return mm7.a;
            case 1:
                return new p95(sj4Var.q0);
            default:
                c64 c64Var = (c64) sj4Var.o0.getValue();
                return new p95(c64Var != null ? c64Var.T(0L) : 9205357640488583168L);
        }
    }
}
