package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yn5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tl5 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ tl5 X;
    public final /* synthetic */ int Y;

    public /* synthetic */ yn5(tl5 tl5Var, int i, tl5 tl5Var2, int i2, int i3) {
        this.U = i3;
        this.V = tl5Var;
        this.W = i;
        this.X = tl5Var2;
        this.Y = i2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        tl5 tl5Var = this.X;
        int i3 = this.W;
        tl5 tl5Var2 = this.V;
        sl5 sl5Var = (sl5) obj;
        switch (i) {
            case 0:
                sl5Var.getClass();
                sl5Var.i(tl5Var2, 0, i3, 0.0f);
                sl5Var.i(tl5Var, 0, i3 + i2, 0.0f);
                break;
            default:
                sl5Var.getClass();
                sl5.l(sl5Var, tl5Var2, 0, 0);
                sl5.l(sl5Var, tl5Var, (i3 - tl5Var.U) / 2, (i2 - tl5Var.V) / 2);
                break;
        }
        return mm7Var;
    }
}
