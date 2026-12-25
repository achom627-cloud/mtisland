package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class at1 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ j93 Y;

    public /* synthetic */ at1(int i, int i2, int i3, z83 z83Var, int i4) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        this.Y = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j93 j93Var = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(this.X | 1);
                s79.a(this.V, this.W, (x83) j93Var, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(1);
                mt9.f(this.V, this.W, this.X, (z83) j93Var, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ at1(int i, int i2, x83 x83Var, int i3) {
        this.V = i;
        this.W = i2;
        this.Y = x83Var;
        this.X = i3;
    }
}
