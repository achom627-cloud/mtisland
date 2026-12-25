package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pv5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ yv5 V;
    public final /* synthetic */ boolean W;

    public /* synthetic */ pv5(yv5 yv5Var, boolean z, int i) {
        this.U = i;
        this.V = yv5Var;
        this.W = z;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.W;
        yv5 yv5Var = this.V;
        switch (i) {
            case 0:
                yv5Var.e(new j81(10, z));
                break;
            default:
                yv5Var.e(new j81(9, z));
                break;
        }
        return mm7Var;
    }
}
