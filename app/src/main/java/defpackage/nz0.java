package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nz0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lj V;

    public /* synthetic */ nz0(lj ljVar, int i) {
        this.U = i;
        this.V = ljVar;
    }

    @Override // defpackage.x83
    public final Object c() {
        float fFloatValue;
        int i = this.U;
        boolean z = false;
        lj ljVar = this.V;
        switch (i) {
            case 0:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 3:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 4:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 5:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
            case 6:
                float fFloatValue2 = ((((Number) ljVar.e()).floatValue() % 360.0f) + 360.0f) % 360.0f;
                if (fFloatValue2 > 90.0f && fFloatValue2 < 270.0f) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                return Boolean.valueOf(((Number) ljVar.e()).floatValue() <= 0.0f);
            default:
                fFloatValue = ((Number) ljVar.e()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
