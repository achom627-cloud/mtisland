package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ea implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dc2 V;

    public /* synthetic */ ea(dc2 dc2Var, int i) {
        this.U = i;
        this.V = dc2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        float fC;
        int i = this.U;
        dc2 dc2Var = this.V;
        switch (i) {
            case 0:
                fC = dc2Var.C(125.0f);
                break;
            case 1:
                fC = dc2Var.C(125.0f);
                break;
            case 2:
                fC = dc2Var.C(56.0f);
                break;
            default:
                fC = dc2Var.C(125.0f);
                break;
        }
        return Float.valueOf(fC);
    }
}
