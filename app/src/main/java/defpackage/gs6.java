package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gs6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;

    public /* synthetic */ gs6(qz6 qz6Var, int i) {
        this.U = i;
        this.V = qz6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                return (rs1) qz6Var.getValue();
            case 1:
                return (rs1) qz6Var.getValue();
            case 2:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 3:
                return Float.valueOf(qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 0.0f);
            case 4:
                return Float.valueOf(qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 0.0f);
            case 5:
                return Boolean.valueOf((qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 0.0f) > 0.0f);
            case 6:
                return Boolean.valueOf((qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 0.0f) > 0.0f);
            default:
                return Float.valueOf(qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 1.0f);
        }
    }
}
