package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bv implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ float V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ j93 c0;

    public /* synthetic */ bv(lu4 lu4Var, k21 k21Var, float f, long j, long j2, long j3, ij1 ij1Var, int i) {
        this.a0 = lu4Var;
        this.b0 = k21Var;
        this.V = f;
        this.W = j;
        this.X = j2;
        this.Y = j3;
        this.c0 = ij1Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Z;
        j93 j93Var = this.c0;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                dv.b((bv6) obj4, this.W, this.X, this.Y, this.V, (x83) obj3, (x83) j93Var, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                be9.d((lu4) obj4, (k21) obj3, this.V, this.W, this.X, this.Y, (ij1) j93Var, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ bv(bv6 bv6Var, long j, long j2, long j3, float f, x83 x83Var, x83 x83Var2, int i) {
        this.a0 = bv6Var;
        this.W = j;
        this.X = j2;
        this.Y = j3;
        this.V = f;
        this.b0 = x83Var;
        this.c0 = x83Var2;
        this.Z = i;
    }
}
