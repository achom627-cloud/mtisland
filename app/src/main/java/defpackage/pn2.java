package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pn2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tn2 V;

    public /* synthetic */ pn2(tn2 tn2Var, int i) {
        this.U = i;
        this.V = tn2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        tn2 tn2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(tn2Var, new c6(tn2Var, false, null, 7));
                break;
            default:
                xq7.I(tn2Var, new r3(tn2Var, null, 18));
                break;
        }
        return mm7Var;
    }
}
