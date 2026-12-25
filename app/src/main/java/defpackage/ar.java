package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ar implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qx0 V;
    public final /* synthetic */ lu4 W;

    public /* synthetic */ ar(qx0 qx0Var, lu4 lu4Var, int i, int i2) {
        this.U = i2;
        this.V = qx0Var;
        this.W = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lu4 lu4Var = this.W;
        qx0 qx0Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                or.b(qx0Var, lu4Var, ra3Var, hv9.j(9));
                break;
            case 1:
                vh9.a(qx0Var, lu4Var, ra3Var, hv9.j(9));
                break;
            default:
                rv9.a(qx0Var, lu4Var, ra3Var, hv9.j(9));
                break;
        }
        return mm7Var;
    }
}
