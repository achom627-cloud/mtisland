package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pp5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;
    public final /* synthetic */ x83 W;

    public /* synthetic */ pp5(x83 x83Var, x83 x83Var2, int i) {
        this.U = i;
        this.V = x83Var;
        this.W = x83Var2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        x83 x83Var2 = this.V;
        switch (i) {
            case 0:
                x83Var2.c();
                x83Var.c();
                break;
            default:
                ca7 ca7Var = (ca7) obj;
                x83Var2.c();
                if (x83Var != null ? ((Boolean) x83Var.c()).booleanValue() : true) {
                    ca7Var.close();
                }
                break;
        }
        return mm7Var;
    }
}
