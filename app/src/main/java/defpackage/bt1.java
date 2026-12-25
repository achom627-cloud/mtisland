package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bt1 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ bt1(int i, int i2, int i3, x83 x83Var, lu4 lu4Var) {
        this.Z = lu4Var;
        this.V = i;
        this.W = i2;
        this.X = x83Var;
        this.Y = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                s79.b(this.V, this.W, (nx4) obj3, this.X, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                naa.b((lu4) obj3, this.V, this.W, this.X, (ra3) obj, iJ2);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ3 = hv9.j(i2 | 1);
                q4a.a(this.V, this.W, this.X, (x83) obj3, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ bt1(int i, int i2, x83 x83Var, x83 x83Var2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = x83Var;
        this.Z = x83Var2;
        this.Y = i3;
    }

    public /* synthetic */ bt1(int i, int i2, nx4 nx4Var, x83 x83Var, int i3) {
        this.V = i;
        this.W = i2;
        this.Z = nx4Var;
        this.X = x83Var;
        this.Y = i3;
    }
}
