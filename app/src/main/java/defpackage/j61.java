package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j61 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;
    public final /* synthetic */ long W;

    public /* synthetic */ j61(z83 z83Var, long j, int i) {
        this.U = i;
        this.V = z83Var;
        this.W = j;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                z83Var.n(Integer.valueOf(hw4.j(j)));
                break;
            case 1:
                z83Var.n(Long.valueOf(j));
                break;
            case 2:
                z83Var.n(Long.valueOf(j));
                break;
            default:
                if (z83Var != null) {
                    z83Var.n(Long.valueOf(j));
                }
                break;
        }
        return mm7Var;
    }
}
