package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wi3 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dt7 V;
    public final /* synthetic */ z83 W;
    public final /* synthetic */ boolean X;

    public /* synthetic */ wi3(dt7 dt7Var, z83 z83Var, boolean z, int i) {
        this.U = i;
        this.V = dt7Var;
        this.W = z83Var;
        this.X = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.X;
        z83 z83Var = this.W;
        dt7 dt7Var = this.V;
        ((Boolean) obj).booleanValue();
        switch (i) {
            case 0:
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
}
