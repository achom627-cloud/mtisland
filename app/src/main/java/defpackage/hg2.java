package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hg2 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ j93 c0;

    public /* synthetic */ hg2(lu4 lu4Var, long j, long j2, float f, be1 be1Var, z83 z83Var, x83 x83Var, int i) {
        this.V = lu4Var;
        this.X = j;
        this.Y = j2;
        this.W = f;
        this.a0 = be1Var;
        this.b0 = z83Var;
        this.c0 = x83Var;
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
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                ud9.a(this.V, this.X, this.Y, this.W, (be1) obj4, (z83) obj3, (x83) j93Var, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                ug7.a((wg7) obj4, this.V, this.W, (mo6) obj3, this.X, this.Y, (ij1) j93Var, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ hg2(wg7 wg7Var, lu4 lu4Var, float f, mo6 mo6Var, long j, long j2, ij1 ij1Var, int i) {
        this.a0 = wg7Var;
        this.V = lu4Var;
        this.W = f;
        this.b0 = mo6Var;
        this.X = j;
        this.Y = j2;
        this.c0 = ij1Var;
        this.Z = i;
    }
}
