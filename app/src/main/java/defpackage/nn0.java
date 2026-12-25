package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nn0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ an0 V;

    public /* synthetic */ nn0(an0 an0Var, int i) {
        this.U = i;
        this.V = an0Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        float fFloatValue;
        int i = this.U;
        an0 an0Var = this.V;
        switch (i) {
            case 0:
                fFloatValue = ((Number) an0Var.f.e()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) an0Var.j.e()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) an0Var.j.e()).floatValue();
                break;
            case 3:
                fFloatValue = ((Number) an0Var.e.e()).floatValue();
                break;
            case 4:
                fFloatValue = ((Number) an0Var.f.e()).floatValue();
                break;
            case 5:
                fFloatValue = ((Number) an0Var.j.e()).floatValue();
                break;
            case 6:
                return Boolean.valueOf(((Number) an0Var.j.e()).floatValue() < 0.01f);
            case 7:
                return Boolean.valueOf(((Number) an0Var.j.e()).floatValue() < 0.05f);
            default:
                fFloatValue = ((Number) an0Var.d.e()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
