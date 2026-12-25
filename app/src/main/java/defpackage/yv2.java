package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yv2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;
    public final /* synthetic */ z83 W;
    public final /* synthetic */ boolean X;

    public /* synthetic */ yv2(z83 z83Var, boolean z, dt7 dt7Var) {
        this.U = 2;
        this.W = z83Var;
        this.X = z;
        this.V = dt7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.X;
        z83 z83Var = this.W;
        dt7 dt7Var = this.V;
        switch (i) {
            case 0:
                dt7Var.d();
                z83Var.n(Boolean.valueOf(!z));
                break;
            case 1:
                dt7Var.e();
                z83Var.n(Boolean.valueOf(!z));
                break;
            case 2:
                z83Var.n(Boolean.valueOf(!z));
                dt7Var.d();
                break;
            case 3:
                dt7Var.e();
                z83Var.n(Boolean.valueOf(!z));
                break;
            case 4:
                dt7Var.e();
                z83Var.n(Boolean.valueOf(!z));
                break;
            default:
                dt7Var.e();
                z83Var.n(Boolean.valueOf(!z));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ yv2(dt7 dt7Var, z83 z83Var, boolean z, int i) {
        this.U = i;
        this.V = dt7Var;
        this.W = z83Var;
        this.X = z;
    }
}
