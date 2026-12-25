package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rd implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ int W;

    public /* synthetic */ rd(int i, int i2, lu4 lu4Var) {
        this.U = 2;
        this.W = i;
        this.V = lu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        lu4 lu4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                td.b(hv9.j(1), i2, ra3Var, lu4Var);
                break;
            case 1:
                num.intValue();
                o70.a(lu4Var, ra3Var, hv9.j(i2 | 1));
                break;
            case 2:
                num.getClass();
                zh9.b(i2, hv9.j(1), ra3Var, lu4Var);
                break;
            default:
                num.getClass();
                m2a.a(hv9.j(1), i2, ra3Var, lu4Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rd(lu4 lu4Var, int i) {
        this.U = 1;
        this.V = lu4Var;
        this.W = i;
    }

    public /* synthetic */ rd(lu4 lu4Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = lu4Var;
        this.W = i2;
    }
}
