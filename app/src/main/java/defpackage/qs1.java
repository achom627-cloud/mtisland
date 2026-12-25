package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qs1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ rs1 V;

    public /* synthetic */ qs1(rs1 rs1Var, int i) {
        this.U = i;
        this.V = rs1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        rs1 rs1Var = this.V;
        switch (i) {
            case 0:
                float f = rs1Var.d;
                float f2 = rs1Var.c;
                if (f2 <= 0.0f || f <= 0.0f) {
                    return bg.a();
                }
                if (!rs1Var.h) {
                    float f3 = rs1Var.a;
                    float f4 = rs1Var.b;
                    return e3a.b((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), rs1Var.e, rs1Var.f);
                }
                zf zfVarA = bg.a();
                float f5 = rs1Var.a;
                float f6 = rs1Var.b;
                float f7 = f6 + f;
                float f8 = rs1Var.e;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L);
                zf.c(zfVarA, py9.a(f5, f6, f5 + f2, f7, Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))));
                return zfVarA;
            default:
                return rs1Var;
        }
    }
}
