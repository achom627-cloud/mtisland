package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kt0 extends ku4 implements kj2 {
    public x83 i0;
    public rc4 j0;
    public final RuntimeShader k0;
    public final y80 l0;

    public kt0(x83 x83Var, rc4 rc4Var) {
        RuntimeShader runtimeShaderB;
        x83Var.getClass();
        this.i0 = x83Var;
        this.j0 = rc4Var;
        int i = Build.VERSION.SDK_INT;
        y80 y80Var = null;
        if (i >= 33) {
            vl2.g();
            runtimeShaderB = vl2.b(jt0.a);
        } else {
            runtimeShaderB = null;
        }
        this.k0 = runtimeShaderB;
        if (i >= 33 && runtimeShaderB != null) {
            y80Var = new y80(runtimeShaderB);
        }
        this.l0 = y80Var;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) throws Throwable {
        long j;
        y80 y80Var;
        rc4 rc4Var = this.j0;
        w64Var.a();
        long j2 = rc4Var.b;
        long j3 = rc4Var.a;
        rs1 rs1Var = (rs1) this.i0.c();
        boolean zE = pt0.e(rs1Var);
        float f = rs1Var.b;
        if (!zE) {
            return;
        }
        float fC = w64Var.C(1.5f);
        float fC2 = w64Var.C(0.75f);
        RuntimeShader runtimeShader = this.k0;
        if (Build.VERSION.SDK_INT >= 33 && runtimeShader != null && (y80Var = this.l0) != null && z2a.a(w64Var)) {
            float fC3 = w64Var.C(28.0f);
            String str = jt0.a;
            x16 x16VarA = pt0.a(rs1Var);
            float f2 = x16VarA.b;
            float f3 = x16VarA.d;
            float f4 = x16VarA.a;
            float f5 = x16VarA.c;
            float fMin = Math.min(f5 - f4, f3 - f2) / 2.0f;
            rq1 rq1VarB = ay0.b(rs1Var);
            float f6 = rq1VarB.c;
            float fB = xu9.b(fC3, 1.0f, Math.max(fMin * 0.9f, 1.0f));
            float f7 = fC < 0.75f ? 0.75f : fC;
            if (fC2 < 0.5f) {
                fC2 = 0.5f;
            }
            runtimeShader.setFloatUniform("in_rect", f4, f2, f5, f3);
            ay0.e(runtimeShader, rq1VarB);
            runtimeShader.setFloatUniform("in_smoothNormal", (f6 > fB ? 1 : (f6 == fB ? 0 : -1)) < 0 ? 1.0f : 0.0f);
            float f8 = rq1VarB.b;
            float fMax = Math.max(f6, fB);
            if (fMax > fMin) {
                fMax = fMin;
            }
            runtimeShader.setFloatUniform("in_normalShape", fMax, (xu9.b(f8, 0.0f, 1.0f) * 1.6f) + 2.0f);
            runtimeShader.setFloatUniform("rimWidth", fB);
            runtimeShader.setFloatUniform("rimFalloff", xu9.b(3.0f, 0.5f, 20.0f));
            runtimeShader.setFloatUniform("edgeWidth", f7);
            double radians = Math.toRadians(xu9.b(25.0f, 0.0f, 60.0f));
            runtimeShader.setFloatUniform("lightDir", (float) Math.sin(radians), (float) Math.cos(radians));
            runtimeShader.setFloatUniform("lightFocus", xu9.b(0.8f, 0.3f, 16.0f));
            runtimeShader.setFloatUniform("intensity", xu9.b(0.87f, 0.0f, 2.0f));
            runtimeShader.setFloatUniform("lightColor", ef1.i(j3), ef1.h(j3), ef1.f(j3), ef1.e(j3));
            runtimeShader.setFloatUniform("topWidth", fC2);
            runtimeShader.setFloatUniform("topIntensity", xu9.b(0.3f, 0.0f, 2.0f));
            runtimeShader.setFloatUniform("topColor", ef1.i(j2), ef1.h(j2), ef1.f(j2), ef1.e(j2));
            runtimeShader.setFloatUniform("maxReach", Math.max(fB, Math.max(f7, fC2) * 2.0f));
            x16 x16VarA2 = pt0.a(rs1Var);
            float f9 = x16VarA2.b;
            float f10 = x16VarA2.a;
            lj2.h0(w64Var, y80Var, (((long) Float.floatToRawIntBits(f9 - 1.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10 - 1.0f)) << 32), (((long) Float.floatToRawIntBits((x16VarA2.c - f10) + 2.0f)) << 32) | (((long) Float.floatToRawIntBits((x16VarA2.d - f9) + 2.0f)) & 4294967295L), 0.0f, null, 0, 120);
            return;
        }
        String str2 = jt0.a;
        zf zfVarA = rs1Var.a();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(rs1Var.a)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        float f11 = rs1Var.c;
        float f12 = rs1Var.d;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32);
        Float fValueOf = Float.valueOf(0.0f);
        long j4 = ef1.i;
        ch5 ch5Var = new ch5(fValueOf, new ef1(j4));
        Float fValueOf2 = Float.valueOf(1.0f);
        ch5[] ch5VarArr = {ch5Var, new ch5(fValueOf2, new ef1(ef1.b(xu9.b(0.1305f, 0.0f, 1.0f), j3)))};
        float f13 = f12 * 0.5f;
        float f14 = f + f12;
        ed4 ed4VarY = k6a.y(ch5VarArr, f13 + f, f14, 8);
        ed4 ed4VarY2 = k6a.y(new ch5[]{new ch5(fValueOf, new ef1(j4)), new ch5(fValueOf2, new ef1(ef1.b(xu9.b(0.522f, 0.0f, 1.0f), j3)))}, (0.6f * f12) + f, f14, 8);
        ed4 ed4VarY3 = k6a.y(new ch5[]{new ch5(fValueOf, new ef1(ef1.b(xu9.b(0.3f, 0.0f, 1.0f), j2))), new ch5(fValueOf2, new ef1(j4))}, f, f13 + f, 8);
        a37 a37Var = new a37(fC * 2.0f, 0.0f, 0, 0, 30);
        a37 a37Var2 = new a37(fC2 * 2.0f, 0.0f, 0, 0, 30);
        ic1 ic1Var = w64Var.U.V;
        long jY = ic1Var.y();
        ic1Var.q().m();
        try {
            ((i36) ic1Var.V).E(zfVarA, 1);
            j = jY;
            try {
                lj2.h0(w64Var, ed4VarY, jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, 0, 120);
                lj2.w(w64Var, zfVarA, ed4VarY2, 0.0f, a37Var, 52);
                lj2.w(w64Var, zfVarA, ed4VarY3, 0.0f, a37Var2, 52);
                uq1.r(ic1Var, j);
            } catch (Throwable th) {
                th = th;
                uq1.r(ic1Var, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jY;
        }
    }
}
