package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xk implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ xk(int i, int i2, int i3, x83 x83Var, lu4 lu4Var) {
        this.V = lu4Var;
        this.W = i;
        this.Y = i2;
        this.X = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(1);
                s2a.a(this.V, this.W, this.Y, this.X, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(this.Y | 1);
                kk8.a(this.V, this.W, this.X, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xk(int i, int i2, x83 x83Var, lu4 lu4Var) {
        this.V = lu4Var;
        this.W = i;
        this.X = x83Var;
        this.Y = i2;
    }
}
