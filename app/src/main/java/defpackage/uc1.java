package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uc1 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ tc1 V;
    public final /* synthetic */ long W;

    public /* synthetic */ uc1(tc1 tc1Var, long j) {
        this.V = tc1Var;
        this.W = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        tc1 tc1Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                po8.c(tc1Var, j, ra3Var, hv9.j(71));
                break;
            default:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    po8.c(tc1Var, j, ra3Var, 70);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ uc1(tc1 tc1Var, long j, int i) {
        this.V = tc1Var;
        this.W = j;
    }
}
