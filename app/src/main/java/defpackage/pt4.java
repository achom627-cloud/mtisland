package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pt4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cu4 V;
    public final /* synthetic */ gr1 W;

    public /* synthetic */ pt4(cu4 cu4Var, gr1 gr1Var, int i) {
        this.U = i;
        this.V = cu4Var;
        this.W = gr1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        du4 du4Var = du4.U;
        gr1 gr1Var = this.W;
        cu4 cu4Var = this.V;
        switch (i) {
            case 0:
                if (((Boolean) cu4Var.b.d.n(du4Var)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new zt4(cu4Var, null, 1), 3);
                }
                return Boolean.TRUE;
            case 1:
                if (((Boolean) cu4Var.b.d.n(du4.V)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new zt4(cu4Var, null, 2), 3);
                }
                return Boolean.TRUE;
            case 2:
                if (((Boolean) cu4Var.b.d.n(du4.W)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new zt4(cu4Var, null, 3), 3);
                }
                return Boolean.TRUE;
            default:
                if (((Boolean) cu4Var.b.d.n(du4Var)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new zt4(cu4Var, null, 0), 3);
                }
                return mm7.a;
        }
    }
}
