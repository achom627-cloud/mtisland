package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wa1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ya1 V;

    public /* synthetic */ wa1(ya1 ya1Var, int i) {
        this.U = i;
        this.V = ya1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ya1 ya1Var = this.V;
        switch (i) {
            case 0:
                xq7.I(ya1Var, new p5(ya1Var, "", null, 29));
                xq7.I(ya1Var, new o5(ya1Var, false, null, 7));
                break;
            default:
                xq7.I(ya1Var, new o5(ya1Var, true, null, 7));
                break;
        }
        return mm7Var;
    }
}
