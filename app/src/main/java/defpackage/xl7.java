package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xl7 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ aq6 V;
    public final /* synthetic */ q05 W;
    public final /* synthetic */ int X;

    public /* synthetic */ xl7(aq6 aq6Var, q05 q05Var, int i, int i2) {
        this.U = i2;
        this.V = aq6Var;
        this.W = q05Var;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        q05 q05Var = this.W;
        aq6 aq6Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                xl4.b(aq6Var, q05Var, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                cn7.b(aq6Var, q05Var, ra3Var, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
