package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gt4 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ int V;
    public final /* synthetic */ float W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ gt4(float f, int i, lu4 lu4Var, a01 a01Var, int i2) {
        this.W = f;
        this.V = i;
        this.X = lu4Var;
        this.Z = a01Var;
        this.Y = i2;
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
                sb9.a(this.W, this.V, this.X, (a01) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                l59.a((u65) obj3, this.V, this.W, this.X, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ gt4(u65 u65Var, int i, float f, lu4 lu4Var, int i2) {
        this.Z = u65Var;
        this.V = i;
        this.W = f;
        this.X = lu4Var;
        this.Y = i2;
    }
}
