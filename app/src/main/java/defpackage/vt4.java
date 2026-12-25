package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vt4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ qz6 W;

    public /* synthetic */ vt4(long j, qz6 qz6Var, int i) {
        this.U = i;
        this.V = j;
        this.W = qz6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.W;
        switch (i) {
            case 0:
                lj2.x0((lj2) obj, this.V, 0L, 0L, xu9.b(((Number) qz6Var.getValue()).floatValue(), 0.0f, 1.0f), null, 0, 118);
                break;
            case 1:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                lj2.x(lj2Var, ef1.b((xu9.b((((Number) qz6Var.getValue()).floatValue() - 0.72f) / 0.28f, 0.0f, 1.0f) * 0.3f) + 0.7f, this.V), ((Number) qz6Var.getValue()).floatValue() * ht6.d(lj2Var.d()) * 0.3f, 0L, null, 0, 124);
                break;
            default:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                float fD = ht6.d(lj2Var2.d()) * 0.22f;
                float fD2 = ht6.d(lj2Var2.d()) * 0.5f;
                float[] fArr = {0.0f, 0.5f};
                int i2 = 0;
                while (true) {
                    long j = this.V;
                    if (i2 >= 2) {
                        lj2.x(lj2Var2, j, fD, 0L, null, 0, 124);
                    } else {
                        float fFloatValue = (((Number) qz6Var.getValue()).floatValue() + fArr[i2]) % 1.0f;
                        float fA = (iv7.b.a(fFloatValue) * (fD2 - fD)) + fD;
                        float f = 1.0f - fFloatValue;
                        lj2.x(lj2Var2, ef1.b(0.32f * f * f, j), fA, 0L, null, 0, 124);
                        i2++;
                        fArr = fArr;
                    }
                    break;
                }
                break;
        }
        return mm7Var;
    }
}
