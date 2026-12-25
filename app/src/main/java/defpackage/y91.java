package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y91 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ hs4 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ a01 X;
    public final /* synthetic */ ht0 Y;

    public /* synthetic */ y91(hs4 hs4Var, int i, a01 a01Var, ht0 ht0Var) {
        this.V = hs4Var;
        this.W = i;
        this.X = a01Var;
        this.Y = ht0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    m58.b(this.V, this.W, this.X, this.Y, ra3Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                m58.b(this.V, this.W, this.X, this.Y, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ y91(hs4 hs4Var, int i, a01 a01Var, ht0 ht0Var, int i2) {
        this.V = hs4Var;
        this.W = i;
        this.X = a01Var;
        this.Y = ht0Var;
    }
}
