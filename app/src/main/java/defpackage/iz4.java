package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iz4 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float Y;

    public /* synthetic */ iz4(float f, z83 z83Var, float f2, float f3) {
        this.W = f;
        this.V = z83Var;
        this.X = f2;
        this.Y = f3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        float f = this.Y;
        float f2 = this.X;
        float f3 = this.W;
        z83 z83Var = this.V;
        float fFloatValue = ((Float) obj).floatValue();
        switch (i) {
            case 0:
                if (fFloatValue <= f3) {
                    z83Var.n(Float.valueOf(0.0f));
                } else if (fFloatValue < f2) {
                    z83Var.n(Float.valueOf(Math.abs((fFloatValue - f3) / f)));
                } else if (fFloatValue >= f2) {
                    z83Var.n(Float.valueOf(1.0f));
                }
                break;
            default:
                z83Var.n(Float.valueOf(xu9.b(ln4.i(fFloatValue / f3) * f3, f2, f)));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ iz4(z83 z83Var, float f, float f2, float f3) {
        this.V = z83Var;
        this.W = f;
        this.X = f2;
        this.Y = f3;
    }
}
