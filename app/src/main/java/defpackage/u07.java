package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u07 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ s70 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ x83 X;
    public final /* synthetic */ x83 Y;
    public final /* synthetic */ int Z;

    public /* synthetic */ u07(s70 s70Var, boolean z, x83 x83Var, x83 x83Var2, int i, int i2) {
        this.U = i2;
        this.V = s70Var;
        this.W = z;
        this.X = x83Var;
        this.Y = x83Var2;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).intValue();
                int iJ = hv9.j(i2 | 1);
                u5a.a(this.V, this.W, this.X, this.Y, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                d9a.c(this.V, this.W, this.X, this.Y, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }
}
