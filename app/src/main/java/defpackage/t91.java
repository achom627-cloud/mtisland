package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t91 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ k21 V;
    public final /* synthetic */ lu4 W;

    public /* synthetic */ t91(k21 k21Var, lu4 lu4Var, int i, int i2) {
        this.U = i2;
        this.V = k21Var;
        this.W = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lu4 lu4Var = this.W;
        k21 k21Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                xl4.a(k21Var, lu4Var, ra3Var, hv9.j(9));
                break;
            case 1:
                n39.b(k21Var, lu4Var, ra3Var, hv9.j(9));
                break;
            case 2:
                od9.c(k21Var, lu4Var, ra3Var, hv9.j(9));
                break;
            default:
                iv7.e(k21Var, lu4Var, ra3Var, hv9.j(9));
                break;
        }
        return mm7Var;
    }
}
