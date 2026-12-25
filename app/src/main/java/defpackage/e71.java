package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e71 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ch5 V;

    public /* synthetic */ e71(ch5 ch5Var, int i) {
        this.U = i;
        this.V = ch5Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        ch5 ch5Var = this.V;
        switch (i) {
            case 0:
                return (rs1) ch5Var.U;
            case 1:
                return (rs1) ch5Var.V;
            case 2:
                return qz8.k(ch5Var);
            default:
                ((x83) ch5Var.V).c();
                return mm7.a;
        }
    }
}
