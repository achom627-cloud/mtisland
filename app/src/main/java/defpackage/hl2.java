package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hl2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sl2 V;
    public final /* synthetic */ long W;

    public /* synthetic */ hl2(sl2 sl2Var, long j, int i) {
        this.U = i;
        this.V = sl2Var;
        this.W = j;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                sl2 sl2Var = this.V;
                xq7.I(sl2Var, new k8(sl2Var, this.W, -1, (rp1) null));
                sl2Var.l.k(null);
                return mm7Var;
            case 1:
                sl2 sl2Var2 = this.V;
                xq7.I(sl2Var2, new k8(sl2Var2, this.W, -1, (rp1) null));
                break;
            case 2:
                sl2 sl2Var3 = this.V;
                xq7.I(sl2Var3, new k8(sl2Var3, this.W, 1, (rp1) null));
                break;
            default:
                sl2 sl2Var4 = this.V;
                xq7.I(sl2Var4, new k8(sl2Var4, this.W, 1, (rp1) null));
                sl2Var4.l.k(null);
                return mm7Var;
        }
        return Boolean.TRUE;
    }
}
