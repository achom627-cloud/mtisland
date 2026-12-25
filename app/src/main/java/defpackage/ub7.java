package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub7 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ dc2 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ ub7(dc2 dc2Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = dc2Var;
        this.W = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        oy4 oy4Var = this.W;
        dc2 dc2Var = this.V;
        switch (i) {
            case 0:
                tm9 tm9Var = tm9.a0;
                cq0 cq0Var = new cq0(9, (x83) obj);
                ub7 ub7Var = new ub7(dc2Var, oy4Var, 1);
                yk6 yk6Var = tj4.a;
                return new qj4(cq0Var, ub7Var, tm9Var);
            default:
                fh2 fh2Var = (fh2) obj;
                int iW = dc2Var.W(fh2.b(fh2Var.a));
                oy4Var.setValue(new tx3((((long) dc2Var.W(fh2.a(fh2Var.a))) & 4294967295L) | (((long) iW) << 32)));
                return mm7.a;
        }
    }
}
