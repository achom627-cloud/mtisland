package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sn1 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;
    public final /* synthetic */ lu4 X;
    public final /* synthetic */ ij1 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ sn1(lu4 lu4Var, float f, boolean z, x83 x83Var, ij1 ij1Var, int i) {
        this.X = lu4Var;
        this.W = f;
        this.V = z;
        this.a0 = x83Var;
        this.Y = ij1Var;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Z;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                e49.a(this.X, this.W, this.V, (x83) obj3, this.Y, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                dj6.e(this.V, this.W, this.X, (ch2) obj3, this.Y, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ sn1(boolean z, float f, lu4 lu4Var, ch2 ch2Var, ij1 ij1Var, int i) {
        this.V = z;
        this.W = f;
        this.X = lu4Var;
        this.a0 = ch2Var;
        this.Y = ij1Var;
        this.Z = i;
    }
}
