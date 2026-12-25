package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nf1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ qz6 X;

    public /* synthetic */ nf1(float f, float f2, qz6 qz6Var, int i) {
        this.U = i;
        this.V = f;
        this.W = f2;
        this.X = qz6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.X;
        float f = this.W;
        float f2 = this.V;
        switch (i) {
            case 0:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fC = lj2Var.C(f2);
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - fC) / 2.0f;
                float f3 = fC / 2.0f;
                lj2.K0(lj2Var, k6a.q(vf1.b, f3, Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - f3, 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() >> 32))) << 32), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 240);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - (f3 * 2.0f)) * (f / 360.0f)) + f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / 2.0f)) & 4294967295L);
                int i2 = ef1.k;
                vf1.c(lj2Var, jFloatToRawIntBits, hu4.C(f % 360.0f, 1.0f, 1.0f), ((Number) qz6Var.getValue()).floatValue());
                break;
            default:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.p(((Number) qz6Var.getValue()).floatValue());
                v66Var.r(f2);
                v66Var.s(f2);
                v66Var.F(f);
                break;
        }
        return mm7Var;
    }
}
