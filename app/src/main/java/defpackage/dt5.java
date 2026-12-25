package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dt5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ dt5(z83 z83Var) {
        this.U = 2;
        this.V = z83Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.V;
        switch (i) {
            case 0:
                z83Var.n(0);
                return mm7Var;
            case 1:
                z83Var.n(1);
                return mm7Var;
            case 2:
                z83Var.n(er3.W);
                return mm7Var;
            case 3:
                z83Var.n(Boolean.FALSE);
                return mm7Var;
            case 4:
                Boolean bool = (Boolean) z83Var.n(Float.valueOf(-1.0f));
                bool.booleanValue();
                return bool;
            default:
                Boolean bool2 = (Boolean) z83Var.n(Float.valueOf(1.0f));
                bool2.booleanValue();
                return bool2;
        }
    }

    public /* synthetic */ dt5(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }
}
