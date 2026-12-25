package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj1 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ gj1(ih1 ih1Var, uz4 uz4Var, cu4 cu4Var, ha6 ha6Var, z83 z83Var, z83 z83Var2, int i) {
        this.V = ih1Var;
        this.X = uz4Var;
        this.Y = cu4Var;
        this.Z = ha6Var;
        this.a0 = z83Var;
        this.b0 = z83Var2;
        this.W = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        Object obj7 = this.b0;
        Object obj8 = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2) | 1;
                ((ij1) obj8).f(this.X, (Boolean) obj7, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                e0a.c((lu4) obj6, (ks) obj5, (ms) obj4, (a30) obj3, (g68) obj7, (ij1) obj8, (ra3) obj, hv9.j(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                m3a.a((ih1) obj8, (uz4) obj6, (cu4) obj5, (ha6) obj4, (z83) obj3, (z83) obj7, (ra3) obj, hv9.j(i2 | 1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ gj1(ij1 ij1Var, Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, int i) {
        this.V = ij1Var;
        this.X = obj;
        this.b0 = bool;
        this.Y = obj2;
        this.Z = obj3;
        this.a0 = obj4;
        this.W = i;
    }

    public /* synthetic */ gj1(lu4 lu4Var, ks ksVar, ms msVar, a30 a30Var, g68 g68Var, ij1 ij1Var, int i) {
        this.X = lu4Var;
        this.Y = ksVar;
        this.Z = msVar;
        this.a0 = a30Var;
        this.b0 = g68Var;
        this.V = ij1Var;
        this.W = i;
    }
}
