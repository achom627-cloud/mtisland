package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a71 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ z83 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ a71(int i, int i2, int i3, boolean z, String str, z83 z83Var, int i4) {
        this.V = i;
        this.W = i2;
        this.Z = i3;
        this.X = z;
        this.a0 = str;
        this.Y = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(3073);
                s48.a(this.V, this.W, this.Z, this.X, (String) obj3, this.Y, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ2 = hv9.j(this.Z | 1);
                qaa.a((lu4) obj3, this.V, this.W, this.X, this.Y, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a71(lu4 lu4Var, int i, int i2, boolean z, z83 z83Var, int i3) {
        this.a0 = lu4Var;
        this.V = i;
        this.W = i2;
        this.X = z;
        this.Y = z83Var;
        this.Z = i3;
    }
}
