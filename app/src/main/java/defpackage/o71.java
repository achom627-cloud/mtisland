package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o71 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ k81 V;
    public final /* synthetic */ gp0 W;
    public final /* synthetic */ gp0 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ pg1 Z;
    public final /* synthetic */ int a0;

    public /* synthetic */ o71(k81 k81Var, gp0 gp0Var, gp0 gp0Var2, boolean z, pg1 pg1Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = k81Var;
        this.W = gp0Var;
        this.X = gp0Var2;
        this.Y = z;
        this.Z = pg1Var;
        this.a0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(71);
                w48.g(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(71);
                w48.i(this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
