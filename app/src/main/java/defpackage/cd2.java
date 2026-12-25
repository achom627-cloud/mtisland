package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cd2 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ float V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ cd2(float f, a01 a01Var, ht0 ht0Var, boolean z, int i, int i2) {
        this.V = f;
        this.Z = a01Var;
        this.a0 = ht0Var;
        this.W = z;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                gb9.a((x83) obj4, this.V, this.W, (ij1) obj3, (ra3) obj, iJ, this.Y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                us9.a(this.V, (a01) obj4, (ht0) obj3, this.W, (ra3) obj, iJ2, this.Y);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ cd2(x83 x83Var, float f, boolean z, ij1 ij1Var, int i, int i2) {
        this.Z = x83Var;
        this.V = f;
        this.W = z;
        this.a0 = ij1Var;
        this.X = i;
        this.Y = i2;
    }
}
