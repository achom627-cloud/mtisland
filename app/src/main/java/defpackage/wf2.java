package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wf2 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ long X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ wf2(lu4 lu4Var, float f, long j, int i, int i2) {
        this.V = lu4Var;
        this.W = f;
        this.X = j;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                uc9.a(this.W, iJ, this.Z, this.X, (ra3) obj, this.V);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                rc9.b(this.W, iJ2, this.Z, this.X, (ra3) obj, this.V);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ wf2(lu4 lu4Var, long j, float f, int i, int i2) {
        this.V = lu4Var;
        this.X = j;
        this.W = f;
        this.Y = i;
        this.Z = i2;
    }
}
