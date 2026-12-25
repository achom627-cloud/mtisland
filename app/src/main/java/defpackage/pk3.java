package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pk3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tl5 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    public /* synthetic */ pk3(int i, int i2, tl5 tl5Var) {
        this.U = 2;
        this.W = i;
        this.V = tl5Var;
        this.X = i2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        int i3 = this.W;
        tl5 tl5Var = this.V;
        sl5 sl5Var = (sl5) obj;
        switch (i) {
            case 0:
                sl5Var.getClass();
                sl5Var.i(tl5Var, i3, i2, 0.0f);
                break;
            case 1:
                sl5Var.i(tl5Var, i3, i2, 0.0f);
                break;
            case 2:
                sl5Var.i(tl5Var, ln4.i((i3 - tl5Var.U) / 2.0f), ln4.i((i2 - tl5Var.V) / 2.0f), 0.0f);
                break;
            case 3:
                sl5Var.i(tl5Var, i3, i2, 0.0f);
                break;
            default:
                sl5Var.getClass();
                sl5Var.i(tl5Var, -i3, -i2, 0.0f);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ pk3(tl5 tl5Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = tl5Var;
        this.W = i;
        this.X = i2;
    }
}
