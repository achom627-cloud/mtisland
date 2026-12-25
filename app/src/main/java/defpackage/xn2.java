package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xn2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ eo2 V;

    public /* synthetic */ xn2(eo2 eo2Var, int i) {
        this.U = i;
        this.V = eo2Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        eo2 eo2Var = this.V;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                xq7.I(eo2Var, new bo2(eo2Var, fFloatValue, null, 2));
                break;
            case 1:
                xq7.I(eo2Var, new bo2(eo2Var, fFloatValue, null, 3));
                break;
            case 2:
                xq7.I(eo2Var, new bo2(eo2Var, fFloatValue, null, 1));
                break;
            default:
                xq7.I(eo2Var, new bo2(eo2Var, fFloatValue, null, 0));
                break;
        }
        return mm7Var;
    }
}
