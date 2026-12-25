package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hq0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qx0 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ hq0(qx0 qx0Var, oy4 oy4Var) {
        this.U = 1;
        this.V = qx0Var;
        this.W = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qx0 qx0Var = this.V;
        oy4 oy4Var = this.W;
        switch (i) {
            case 0:
                g21 g21Var = (g21) oy4Var.getValue();
                if ((g21Var instanceof z11) && ((z11) g21Var).b.r == null) {
                    qx0Var.o();
                }
                break;
            case 1:
                qx0Var.v(false);
                qx0Var.b(fm0.p);
                oy4Var.setValue(Boolean.FALSE);
                break;
            default:
                oy4Var.setValue(Boolean.FALSE);
                qx0Var.v(false);
                qx0Var.b(fm0.o);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ hq0(oy4 oy4Var, qx0 qx0Var, int i) {
        this.U = i;
        this.W = oy4Var;
        this.V = qx0Var;
    }
}
