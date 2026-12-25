package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dd1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ dd1(ht0 ht0Var, a01 a01Var, int i, td1 td1Var, long j, boolean z) {
        this.a0 = ht0Var;
        this.V = a01Var;
        this.W = i;
        this.X = td1Var;
        this.Y = j;
        this.Z = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.V;
        Object obj5 = this.a0;
        switch (i) {
            case 0:
                ht0 ht0Var = (ht0) obj5;
                a01 a01Var = (a01) obj4;
                td1 td1Var = (td1) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    xo8.a(ht0Var.e, a01Var, this.W, td1Var, this.Y, this.Z, ra3Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                xo8.a((lu4) obj5, (a01) obj4, this.W, (td1) obj3, this.Y, this.Z, (ra3) obj, hv9.j(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ru6.e((nx4) obj5, (lu4) obj4, (xt6) obj3, this.Z, this.Y, (ra3) obj, hv9.j(this.W | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ dd1(lu4 lu4Var, a01 a01Var, int i, td1 td1Var, long j, boolean z, int i2) {
        this.a0 = lu4Var;
        this.V = a01Var;
        this.W = i;
        this.X = td1Var;
        this.Y = j;
        this.Z = z;
    }

    public /* synthetic */ dd1(nx4 nx4Var, lu4 lu4Var, xt6 xt6Var, boolean z, long j, int i) {
        this.a0 = nx4Var;
        this.V = lu4Var;
        this.X = xt6Var;
        this.Z = z;
        this.Y = j;
        this.W = i;
    }
}
