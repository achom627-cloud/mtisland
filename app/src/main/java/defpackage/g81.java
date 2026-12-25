package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g81 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ g81(float f, z83 z83Var, int i) {
        this.U = i;
        this.V = f;
        this.W = z83Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        float f = this.V;
        z83 z83Var = this.W;
        switch (i) {
            case 0:
                float f2 = f - 0.1f;
                if (f2 >= 0.0f && z83Var != null) {
                    z83Var.n(Float.valueOf(f2));
                }
                break;
            case 1:
                float f3 = f + 0.1f;
                if (f3 <= 1.0f && z83Var != null) {
                    z83Var.n(Float.valueOf(f3));
                }
                break;
            case 2:
                z83Var.n(Float.valueOf(f));
                break;
            default:
                z83Var.n(Float.valueOf(f));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ g81(z83 z83Var, float f, int i) {
        this.U = i;
        this.W = z83Var;
        this.V = f;
    }
}
