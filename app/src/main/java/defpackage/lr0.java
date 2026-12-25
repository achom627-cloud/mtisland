package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lr0 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ lr0(int i, int i2, boolean z, x83 x83Var, q93 q93Var, int i3) {
        this.W = i;
        this.X = i2;
        this.V = z;
        this.Y = x83Var;
        this.Z = q93Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(this.X | 1);
                tr0.d((dm1) obj4, this.V, this.W, (lu4) obj3, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(this.W | 1);
                ln8.b((u10) obj4, this.V, (o93) obj3, (ra3) obj, iJ2, this.X);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(3073);
                x6a.c(this.W, this.X, this.V, (x83) obj4, (q93) obj3, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ lr0(u10 u10Var, boolean z, o93 o93Var, int i, int i2) {
        this.Y = u10Var;
        this.V = z;
        this.Z = o93Var;
        this.W = i;
        this.X = i2;
    }

    public /* synthetic */ lr0(dm1 dm1Var, boolean z, int i, lu4 lu4Var, int i2) {
        this.Y = dm1Var;
        this.V = z;
        this.W = i;
        this.Z = lu4Var;
        this.X = i2;
    }
}
