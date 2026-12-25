package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mv5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ yv5 V;

    public /* synthetic */ mv5(yv5 yv5Var, int i) {
        this.U = i;
        this.V = yv5Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        yv5 yv5Var = this.V;
        switch (i) {
            case 0:
                xq7.I(yv5Var, new xi5(yv5Var, new jl7("guide_profile/"), (rp1) null, 2));
                break;
            case 1:
                yv5Var.e(new sn5(15));
                break;
            default:
                yv5Var.e(new j81(7, false));
                break;
        }
        return mm7Var;
    }
}
