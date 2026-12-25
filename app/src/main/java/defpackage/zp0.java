package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zp0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ oy4 W;
    public final /* synthetic */ oy4 X;

    public /* synthetic */ zp0(oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = oy4Var2;
        this.X = oy4Var3;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        oy4 oy4Var = this.X;
        oy4 oy4Var2 = this.W;
        oy4 oy4Var3 = this.V;
        switch (i) {
            case 0:
                return Boolean.valueOf(aba.g((g21) oy4Var3.getValue()) == null && (aba.f((zz0) oy4Var2.getValue()) || ((oy4Var3.getValue() instanceof w11) && ((Boolean) ((x83) oy4Var.getValue()).c()).booleanValue())));
            case 1:
                return Float.valueOf(((Boolean) oy4Var3.getValue()).booleanValue() ? ((Number) oy4Var2.getValue()).floatValue() : ((Number) oy4Var.getValue()).floatValue());
            default:
                if (((Boolean) oy4Var3.getValue()).booleanValue()) {
                    oy4Var3.setValue(Boolean.FALSE);
                } else {
                    ((x83) oy4Var2.getValue()).c();
                    ((x83) oy4Var.getValue()).c();
                }
                return mm7.a;
        }
    }
}
