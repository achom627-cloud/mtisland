package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d61 implements x83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ p61 V;
    public final /* synthetic */ q05 W;

    public /* synthetic */ d61(p61 p61Var, q05 q05Var) {
        this.V = p61Var;
        this.W = q05Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        q05 q05Var = this.W;
        p61 p61Var = this.V;
        switch (i) {
            case 0:
                Integer numA = xq7.A(q05Var);
                Boolean boolV = xq7.v(q05Var);
                if (numA != null && boolV != null) {
                    xq7.I(p61Var, new o61(p61Var, boolV.booleanValue(), numA.intValue(), null));
                }
                break;
            default:
                xq7.I(p61Var, new m61(p61Var, rp1Var, 1));
                xq7.U(q05Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ d61(q05 q05Var, p61 p61Var) {
        this.W = q05Var;
        this.V = p61Var;
    }
}
