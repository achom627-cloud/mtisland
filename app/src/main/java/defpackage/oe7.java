package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oe7 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ lu4 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ float Z;

    public /* synthetic */ oe7(boolean z, lu4 lu4Var, long j, boolean z2, float f, int i, int i2) {
        this.U = i2;
        this.V = z;
        this.W = lu4Var;
        this.X = j;
        this.Y = z2;
        this.Z = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(49);
                waa.a(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(49);
                xaa.b(this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
