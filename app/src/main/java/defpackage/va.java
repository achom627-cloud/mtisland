package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class va implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ gb V;

    public /* synthetic */ va(gb gbVar, int i) {
        this.U = i;
        this.V = gbVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    @Override // defpackage.x83
    public final Object c() {
        float fM;
        int i = this.U;
        gb gbVar = this.V;
        switch (i) {
            case 0:
                Object value = ((ji5) gbVar.f).getValue();
                if (value != null) {
                    return value;
                }
                float fI = ((fi5) gbVar.i).i();
                ji5 ji5Var = (ji5) gbVar.d;
                if (Float.isNaN(fI)) {
                    return ji5Var.getValue();
                }
                float f = gbVar.g().f(ji5Var.getValue());
                if (Float.isNaN(f) || fI == f) {
                    return ji5Var.getValue();
                }
                Object objA = gbVar.g().a(fI);
                return objA == null ? ji5Var.getValue() : objA;
            case 1:
                float f2 = gbVar.g().f(((ji5) gbVar.e).getValue());
                float f3 = gbVar.g().f(((mc2) gbVar.h).getValue()) - f2;
                float fAbs = Math.abs(f3);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fM = 1.0f;
                } else {
                    fM = (gbVar.m() - f2) / f3;
                    if (fM < 1.0E-6f) {
                        fM = 0.0f;
                    } else if (fM > 0.999999f) {
                        fM = 1.0f;
                    }
                }
                return Float.valueOf(fM);
            case 2:
                return gbVar.g();
            default:
                return new ch5(gbVar.g(), ((mc2) gbVar.h).getValue());
        }
    }
}
