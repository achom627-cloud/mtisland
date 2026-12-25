package defpackage;

import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps0 extends ku4 implements kj2 {
    public x83 i0;
    public x83 j0;
    public of3 k0;
    public final RuntimeShader l0;
    public final y80 m0;
    public dy2 n0;

    public ps0(x83 x83Var, x83 x83Var2, of3 of3Var) {
        x83Var.getClass();
        this.i0 = x83Var;
        this.j0 = x83Var2;
        this.k0 = of3Var;
        vl2.g();
        RuntimeShader runtimeShaderB = vl2.b(pt0.a);
        this.l0 = runtimeShaderB;
        this.m0 = new y80(runtimeShaderB);
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        if (z2a.a(w64Var)) {
            rs1 rs1Var = (rs1) this.i0.c();
            rs1 rs1Var2 = (rs1) this.j0.c();
            if (pt0.e(rs1Var)) {
                boolean zE = pt0.e(rs1Var2);
                float f = rs1Var2.c;
                if (zE) {
                    float fC = w64Var.C(32.0f) + (w64Var.C(8.0f) / 2.0f);
                    float fC2 = (w64Var.C(80.0f) + f) / 2.2f;
                    float f2 = rs1Var2.d;
                    float f3 = f2 / 1.0f;
                    float f4 = (f / 2.0f) + rs1Var2.a;
                    float f5 = (f2 / 2.0f) + rs1Var2.b;
                    ay0.c(this.l0, rs1Var);
                    this.l0.setFloatUniform("in_gCenter", f4, f5);
                    float f6 = fC2 / 2.0f;
                    float f7 = f3 / 2.0f;
                    this.l0.setFloatUniform("in_gHalfSize", f6, f7);
                    this.l0.setFloatUniform("in_gRadius", Math.min(rs1Var2.e, Math.min(f6, f7)));
                    this.l0.setFloatUniform("in_verticalFactor", 1.0f);
                    this.l0.setFloatUniform("in_horizontalFactor", 2.2f);
                    this.l0.setFloatUniform("in_spread", w64Var.C(320.0f));
                    this.l0.setFloatUniform("in_coreSpread", w64Var.C(150.0f));
                    this.l0.setFloatUniform("in_tailIntensity", xu9.b(0.35f, 0.0f, 1.0f));
                    this.l0.setFloatUniform("in_shadowStrength", xu9.b(0.35f, 0.0f, 1.0f));
                    this.l0.setFloatUniform("in_shadowDepth", fC);
                    x16 x16VarA = pt0.a(rs1Var);
                    float f8 = x16VarA.b;
                    float f9 = x16VarA.a;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9 - 1.0f)) << 32) | (((long) Float.floatToRawIntBits(f8 - 1.0f)) & 4294967295L);
                    float f10 = (x16VarA.c - f9) + 2.0f;
                    float f11 = (x16VarA.d - f8) + 2.0f;
                    long jFloatToRawIntBits2 = Float.floatToRawIntBits(f10);
                    lj2.h0(w64Var, this.m0, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (jFloatToRawIntBits2 << 32), 0.0f, null, 0, 120);
                }
            }
        } else {
            dy2 dy2Var = this.n0;
            if (dy2Var == null) {
                dy2Var = new dy2();
                this.n0 = dy2Var;
            }
            dy2Var.a(w64Var, (rs1) this.i0.c(), (rs1) this.j0.c(), this.k0);
        }
        w64Var.a();
    }
}
