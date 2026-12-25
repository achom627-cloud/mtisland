package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nz implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ oy4 Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ nz(int i, Object obj, int i2, int i3, oy4 oy4Var, int i4) {
        this.U = i4;
        this.V = i;
        this.Z = obj;
        this.W = i2;
        this.X = i3;
        this.Y = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        switch (i) {
            case 0:
                da2 da2Var = af2.a;
                lc0 lc0VarA = l69.a(o92.W);
                t7a.e(lc0VarA, null, null, new qz((tx3) obj, this.V, (y31) obj2, this.W, this.X, this.Y, null, 0), 3);
                break;
            default:
                da2 da2Var2 = af2.a;
                lc0 lc0VarA2 = l69.a(o92.W);
                t7a.e(lc0VarA2, null, null, new qz((tx3) obj, this.V, (k21) obj2, this.W, this.X, this.Y, null, 1), 3);
                break;
        }
        return mm7Var;
    }
}
