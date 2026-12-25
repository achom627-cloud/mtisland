package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n60 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sq6 V;
    public final /* synthetic */ gr1 W;
    public final /* synthetic */ x83 X;

    public /* synthetic */ n60(sq6 sq6Var, x83 x83Var, gr1 gr1Var) {
        this.U = 0;
        this.V = sq6Var;
        this.X = x83Var;
        this.W = gr1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        tq6 tq6Var = tq6.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.X;
        gr1 gr1Var = this.W;
        sq6 sq6Var = this.V;
        switch (i) {
            case 0:
                int iOrdinal = sq6Var.c().ordinal();
                if (iOrdinal == 1) {
                    x83Var.c();
                } else if (iOrdinal == 2) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 2), 3);
                } else {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 3), 3);
                }
                break;
            case 1:
                if (((Boolean) sq6Var.c.n(tq6Var)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 6), 3).b0(new p60(sq6Var, x83Var, 0));
                }
                break;
            case 2:
                if (((Boolean) sq6Var.c.n(tq6Var)).booleanValue()) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 8), 3).b0(new p60(sq6Var, x83Var, 2));
                }
                break;
            default:
                if (sq6Var.c() == tq6.V && sq6Var.e.g().c(tq6.W)) {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 9), 3);
                } else {
                    t7a.e(gr1Var, null, null, new w60(sq6Var, null, 10), 3).b0(new cq0(4, x83Var));
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ n60(sq6 sq6Var, gr1 gr1Var, x83 x83Var, int i) {
        this.U = i;
        this.V = sq6Var;
        this.W = gr1Var;
        this.X = x83Var;
    }
}
