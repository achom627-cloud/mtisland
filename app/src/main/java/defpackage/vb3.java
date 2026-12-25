package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vb3 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q05 V;
    public final /* synthetic */ qc3 W;

    public /* synthetic */ vb3(q05 q05Var, qc3 qc3Var, int i) {
        this.U = i;
        this.V = q05Var;
        this.W = qc3Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        ra6 ra6VarA;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qc3 qc3Var = this.W;
        q05 q05Var = this.V;
        switch (i) {
            case 0:
                xq7.S(q05Var, lc6.b.e(-1L, qc3Var.h));
                break;
            case 1:
                xq7.S(q05Var, mc6.b.e(-1L, qc3Var.h));
                break;
            case 2:
                xq7.S(q05Var, dc6.b.e(-1L, qc3Var.h));
                break;
            default:
                i07 i07Var = xq7.a;
                q05Var.getClass();
                uz4 uz4VarG = q05Var.b.g();
                f00 f00Var = (uz4VarG == null || (ra6VarA = uz4VarG.a()) == null) ? null : (f00) ra6VarA.b("extra_barcode_result");
                if (f00Var != null) {
                    xq7.I(qc3Var, new hc3(qc3Var, f00Var.U, null, 0));
                }
                break;
        }
        return mm7Var;
    }
}
