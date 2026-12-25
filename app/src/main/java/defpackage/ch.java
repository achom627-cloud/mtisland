package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ch implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ ch(lu4 lu4Var, x83 x83Var, boolean z, int i) {
        this.U = 0;
        this.V = lu4Var;
        this.X = x83Var;
        this.W = z;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        x83 x83Var = this.X;
        boolean z = this.W;
        lu4 lu4Var = this.V;
        ra3 ra3Var = (ra3) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                l2a.c(hv9.j(i2 | 1), x83Var, ra3Var, lu4Var, z);
                break;
            case 1:
                num.getClass();
                r58.a(hv9.j(i2 | 1), x83Var, ra3Var, lu4Var, z);
                break;
            case 2:
                num.intValue();
                is9.a(hv9.j(i2 | 1), x83Var, ra3Var, lu4Var, z);
                break;
            default:
                num.intValue();
                rc9.p(hv9.j(i2 | 1), x83Var, ra3Var, lu4Var, z);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ch(lu4 lu4Var, boolean z, x83 x83Var, int i, int i2) {
        this.U = i2;
        this.V = lu4Var;
        this.W = z;
        this.X = x83Var;
        this.Y = i;
    }
}
