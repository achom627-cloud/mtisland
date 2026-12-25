package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class us4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ m85 V;
    public final /* synthetic */ q05 W;

    public /* synthetic */ us4(q05 q05Var, m85 m85Var, int i) {
        this.U = 2;
        this.W = q05Var;
        this.V = m85Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.W;
        m85 m85Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                do8.a(hv9.j(9), ra3Var, q05Var, m85Var);
                break;
            case 1:
                num.getClass();
                do8.a(hv9.j(9), ra3Var, q05Var, m85Var);
                break;
            case 2:
                num.getClass();
                q59.b(hv9.j(1), ra3Var, q05Var, m85Var);
                break;
            case 3:
                int iIntValue = num.intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    do8.a(8, ra3Var, q05Var, m85Var);
                }
                break;
            default:
                num.getClass();
                m69.b(hv9.j(1), ra3Var, q05Var, m85Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ us4(m85 m85Var, q05 q05Var) {
        this.U = 3;
        this.V = m85Var;
        this.W = q05Var;
    }

    public /* synthetic */ us4(m85 m85Var, q05 q05Var, int i, int i2) {
        this.U = i2;
        this.V = m85Var;
        this.W = q05Var;
    }
}
