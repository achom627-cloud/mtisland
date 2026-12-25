package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ yp2 V;

    public /* synthetic */ tp2(yp2 yp2Var, int i) {
        this.U = i;
        this.V = yp2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        yp2 yp2Var = this.V;
        switch (i) {
            case 0:
                Boolean boolValueOf = Boolean.valueOf(yp2Var.a());
                Boolean bool = (Boolean) yp2Var.e.getValue();
                bool.booleanValue();
                return new ch5(boolValueOf, bool);
            default:
                return Boolean.valueOf(((Boolean) yp2Var.c.getValue()).booleanValue());
        }
    }
}
