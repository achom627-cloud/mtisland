package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tn6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ tn6(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 1:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 2:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 3:
                return Boolean.valueOf(((Number) ((x83) oy4Var.getValue()).c()).floatValue() > 0.6f);
            case 4:
                return Boolean.valueOf(((Number) ((x83) oy4Var.getValue()).c()).floatValue() > 0.6f);
            case 5:
                oy4Var.setValue(null);
                return mm7Var;
            default:
                return (c64) oy4Var.getValue();
        }
    }
}
