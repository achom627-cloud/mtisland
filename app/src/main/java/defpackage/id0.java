package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ hs4 V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ a01 X;

    public /* synthetic */ id0(hs4 hs4Var, a01 a01Var, lu4 lu4Var, int i) {
        this.U = 2;
        this.V = hs4Var;
        this.X = a01Var;
        this.W = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lu4 lu4Var = this.W;
        a01 a01Var = this.X;
        hs4 hs4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                w8a.b(hv9.j(1), a01Var, ra3Var, hs4Var, lu4Var);
                break;
            case 1:
                l81.b(hv9.j(1), a01Var, ra3Var, hs4Var, lu4Var);
                break;
            default:
                s48.c(hv9.j(1), a01Var, ra3Var, hs4Var, lu4Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ id0(hs4 hs4Var, lu4 lu4Var, a01 a01Var, int i, int i2) {
        this.U = i2;
        this.V = hs4Var;
        this.W = lu4Var;
        this.X = a01Var;
    }
}
