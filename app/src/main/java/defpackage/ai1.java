package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ai1 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ rb7 V;
    public final /* synthetic */ ij1 W;
    public final /* synthetic */ int X;

    public /* synthetic */ ai1(rb7 rb7Var, ij1 ij1Var, int i, int i2) {
        this.U = i2;
        this.V = rb7Var;
        this.W = ij1Var;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        ij1 ij1Var = this.W;
        rb7 rb7Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                u19.a(rb7Var, ij1Var, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                q59.a(rb7Var, ij1Var, ra3Var, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
