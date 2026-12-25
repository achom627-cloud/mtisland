package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ga2 implements xe6 {
    public final /* synthetic */ ha2 a;

    public ga2(ha2 ha2Var) {
        this.a = ha2Var;
    }

    @Override // defpackage.xe6
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        ha2 ha2Var = this.a;
        float fFloatValue = ((Number) ha2Var.a.n(Float.valueOf(f))).floatValue();
        ha2Var.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        ha2Var.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
