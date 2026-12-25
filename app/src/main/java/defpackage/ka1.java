package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ka1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ ka1(lu4 lu4Var, x83 x83Var, boolean z, mo6 mo6Var, lq3 lq3Var, nx4 nx4Var, ij1 ij1Var, int i) {
        this.V = lu4Var;
        this.W = x83Var;
        this.X = z;
        this.Z = mo6Var;
        this.a0 = lq3Var;
        this.b0 = nx4Var;
        this.c0 = ij1Var;
        this.Y = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.c0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        Object obj6 = this.W;
        Object obj7 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                f68.c((bg7) obj7, (x83) obj6, (a37) obj5, (a37) obj4, this.V, this.X, (ha1) obj3, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                r4a.c(this.V, (x83) obj6, this.X, (mo6) obj7, (lq3) obj5, (nx4) obj4, (ij1) obj3, (ra3) obj, iJ2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                ru6.c((bv6) obj7, this.V, this.X, (xt6) obj6, (nx4) obj5, (ij1) obj4, (ij1) obj3, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ka1(bv6 bv6Var, lu4 lu4Var, boolean z, xt6 xt6Var, nx4 nx4Var, ij1 ij1Var, ij1 ij1Var2, int i) {
        this.Z = bv6Var;
        this.V = lu4Var;
        this.X = z;
        this.W = xt6Var;
        this.a0 = nx4Var;
        this.b0 = ij1Var;
        this.c0 = ij1Var2;
        this.Y = i;
    }

    public /* synthetic */ ka1(bg7 bg7Var, x83 x83Var, a37 a37Var, a37 a37Var2, lu4 lu4Var, boolean z, ha1 ha1Var, int i) {
        this.Z = bg7Var;
        this.W = x83Var;
        this.a0 = a37Var;
        this.b0 = a37Var2;
        this.V = lu4Var;
        this.X = z;
        this.c0 = ha1Var;
        this.Y = i;
    }
}
