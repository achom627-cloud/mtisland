package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p70 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ tl5 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ p70(tl5 tl5Var, int i, int i2, tl5 tl5Var2, h26 h26Var, h26 h26Var2) {
        this.V = tl5Var;
        this.W = i;
        this.X = i2;
        this.Y = tl5Var2;
        this.Z = h26Var;
        this.a0 = h26Var2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                d64 layoutDirection = ((vn4) obj3).getLayoutDirection();
                o9 o9Var = ((r70) obj2).a;
                o70.b((sl5) obj, this.V, (nn4) obj4, layoutDirection, this.W, this.X, o9Var);
                break;
            default:
                sl5 sl5Var = (sl5) obj;
                sl5.l(sl5Var, this.V, this.W, this.X);
                sl5.l(sl5Var, (tl5) obj4, ((h26) obj3).U, ((h26) obj2).U);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ p70(tl5 tl5Var, nn4 nn4Var, vn4 vn4Var, int i, int i2, r70 r70Var) {
        this.V = tl5Var;
        this.Y = nn4Var;
        this.Z = vn4Var;
        this.W = i;
        this.X = i2;
        this.a0 = r70Var;
    }
}
