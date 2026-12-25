package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sk1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ uk1 V;
    public final /* synthetic */ uc W;
    public final /* synthetic */ ij1 X;

    public /* synthetic */ sk1(uc ucVar, uk1 uk1Var, ij1 ij1Var) {
        this.W = ucVar;
        this.V = uk1Var;
        this.X = ij1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ij1 ij1Var = this.X;
        uc ucVar = this.W;
        uk1 uk1Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    ra3Var.a0(866651995);
                    ol1.a(ucVar, uk1Var.l, ij1Var, ra3Var, 0);
                    ra3Var.p(false);
                }
                break;
            default:
                num.getClass();
                uk1Var.a(ucVar, ij1Var, ra3Var, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ sk1(uk1 uk1Var, uc ucVar, ij1 ij1Var, int i) {
        this.V = uk1Var;
        this.W = ucVar;
        this.X = ij1Var;
    }
}
