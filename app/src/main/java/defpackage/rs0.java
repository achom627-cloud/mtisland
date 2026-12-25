package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rs0 extends ku4 implements kj2 {
    public x83 i0;
    public float j0;
    public float k0;
    public int l0;
    public float m0;
    public y80 n0;
    public y80 o0;

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        if (this.j0 > 0.0f || this.k0 > 0.0f) {
            rs1 rs1Var = (rs1) this.i0.c();
            if (pt0.e(rs1Var)) {
                float f = rs1Var.a;
                float f2 = rs1Var.b;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                float f3 = rs1Var.c;
                float f4 = rs1Var.d;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                zf zfVarA = rs1Var.a();
                ic1 ic1Var = w64Var.U.V;
                long jY = ic1Var.y();
                ic1Var.q().m();
                try {
                    ((i36) ic1Var.V).E(zfVarA, 1);
                    float f5 = this.j0;
                    if (f5 > 0.0f) {
                        lj2.h0(w64Var, this.n0, jFloatToRawIntBits, jFloatToRawIntBits2, xu9.b(f5, 0.0f, 1.0f), null, 0, 112);
                    }
                    float f6 = this.k0;
                    if (f6 > 0.0f) {
                        lj2.h0(w64Var, this.o0, jFloatToRawIntBits, jFloatToRawIntBits2, xu9.b(f6, 0.0f, 1.0f), null, 0, 112);
                    }
                    uq1.r(ic1Var, jY);
                } catch (Throwable th) {
                    uq1.r(ic1Var, jY);
                    throw th;
                }
            }
        }
        w64Var.a();
    }
}
