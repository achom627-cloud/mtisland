package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pz implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qx0 V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ y31 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ pz(qx0 qx0Var, lu4 lu4Var, y31 y31Var, int i, int i2) {
        this.U = i2;
        this.V = qx0Var;
        this.W = lu4Var;
        this.X = y31Var;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        y31 y31Var = this.X;
        lu4 lu4Var = this.W;
        qx0 qx0Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                t48.a(qx0Var, lu4Var, y31Var, ra3Var, hv9.j(i2 | 1));
                break;
            default:
                num.intValue();
                gs9.j(qx0Var, lu4Var, y31Var, ra3Var, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }
}
