package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ju6 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ bv6 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ nx4 Y;
    public final /* synthetic */ ij1 Z;
    public final /* synthetic */ ij1 a0;
    public final /* synthetic */ int b0;

    public /* synthetic */ ju6(lu4 lu4Var, bv6 bv6Var, boolean z, nx4 nx4Var, ij1 ij1Var, ij1 ij1Var2, int i) {
        this.X = lu4Var;
        this.V = bv6Var;
        this.W = z;
        this.Y = nx4Var;
        this.Z = ij1Var;
        this.a0 = ij1Var2;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.b0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                ru6.d(hv9.j(i2 | 1), this.Z, this.a0, (ra3) obj, this.X, this.Y, this.V, this.W);
                break;
            default:
                ((Integer) obj2).getClass();
                xw7.d(hv9.j(i2 | 1), this.Z, this.a0, (ra3) obj, this.X, this.Y, this.V, this.W);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ju6(bv6 bv6Var, boolean z, lu4 lu4Var, nx4 nx4Var, ij1 ij1Var, ij1 ij1Var2, int i) {
        this.V = bv6Var;
        this.W = z;
        this.X = lu4Var;
        this.Y = nx4Var;
        this.Z = ij1Var;
        this.a0 = ij1Var2;
        this.b0 = i;
    }
}
