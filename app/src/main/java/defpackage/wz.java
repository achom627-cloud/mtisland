package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wz implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ k21 V;
    public final /* synthetic */ pg1 W;
    public final /* synthetic */ boolean X;

    public /* synthetic */ wz(k21 k21Var, pg1 pg1Var, boolean z) {
        this.U = 0;
        this.V = k21Var;
        this.W = pg1Var;
        this.X = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        boolean z = this.X;
        pg1 pg1Var = this.W;
        k21 k21Var = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    g77 g77Var = k21.h1;
                    u48.a(this.V, this.W, null, this.X, ra3Var, 392);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ms9.d(k21Var, pg1Var, z, (ra3) obj, hv9.j(9));
                break;
            default:
                ((Integer) obj2).getClass();
                ms9.a(k21Var, pg1Var, z, (ra3) obj, hv9.j(9));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ wz(k21 k21Var, pg1 pg1Var, boolean z, int i, int i2) {
        this.U = i2;
        this.V = k21Var;
        this.W = pg1Var;
        this.X = z;
    }
}
