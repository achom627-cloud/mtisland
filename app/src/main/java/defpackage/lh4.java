package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lh4 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ lh4(int i, int i2, int i3, x83 x83Var, boolean z) {
        this.V = z;
        this.W = i;
        this.X = i2;
        this.Z = x83Var;
        this.Y = i3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(this.X | 1);
                qj7.b(this.W, (lu4) obj3, this.V, (ra3) obj, iJ, this.Y);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ2 = hv9.j(this.Y | 1);
                ia9.a(this.V, this.W, this.X, (x83) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ lh4(int i, lu4 lu4Var, boolean z, int i2, int i3) {
        this.W = i;
        this.Z = lu4Var;
        this.V = z;
        this.X = i2;
        this.Y = i3;
    }
}
