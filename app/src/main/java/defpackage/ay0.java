package defpackage;

import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ay0 {
    public static final String a;

    static {
        ok7.b();
        a = (String) ok7.o.getValue();
    }

    public static final long a(rs1 rs1Var, long j, float f) {
        rq1 rq1VarB = b(rs1Var);
        float f2 = f(rs1Var, j, rq1VarB);
        if (f2 <= 0.0f) {
            return j;
        }
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        float f3 = f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) + 0.5f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2))) & 4294967295L), rq1VarB) - f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) - 0.5f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2))) & 4294967295L), rq1VarB);
        float f4 = f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) + 0.5f)) & 4294967295L), rq1VarB);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f5 = f4 - f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) - 0.5f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), rq1VarB);
        float fHypot = (float) Math.hypot(f3, f5);
        if (fHypot < 1.0E-5f) {
            fHypot = 1.0E-5f;
        }
        float f6 = f2 + f;
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) - ((f3 / fHypot) * f6);
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) - ((f5 / fHypot) * f6))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
    }

    public static final rq1 b(rs1 rs1Var) {
        rs1Var.getClass();
        float f = 0.0f;
        float fMax = Math.max(Math.min(rs1Var.c, rs1Var.d) / 2.0f, 0.0f);
        float fB = xu9.b(rs1Var.e, 0.0f, fMax);
        if (!rs1Var.h && fB > 0.0f) {
            float fB2 = xu9.b(rs1Var.f, 0.0f, 1.0f);
            float f2 = (fMax / fB) - 1.0f;
            f = f2 >= 0.0f ? f2 : 0.0f;
            if (fB2 <= f) {
                f = fB2;
            }
        }
        return new rq1(fB, f);
    }

    public static void c(RuntimeShader runtimeShader, rs1 rs1Var) {
        runtimeShader.getClass();
        x16 x16VarA = pt0.a(rs1Var);
        runtimeShader.setFloatUniform("in_rect", x16VarA.a, x16VarA.b, x16VarA.c, x16VarA.d);
        rq1 rq1VarB = b(rs1Var);
        runtimeShader.setFloatUniform("in_corner", rq1VarB.a, rq1VarB.b, rq1VarB.c);
    }

    public static final void d(RuntimeShader runtimeShader, rs1 rs1Var, rq1 rq1Var, cf cfVar) {
        runtimeShader.getClass();
        cfVar.getClass();
        x16 x16VarA = pt0.a(rs1Var);
        runtimeShader.setFloatUniform("in_rect", x16VarA.a, x16VarA.b, x16VarA.c, x16VarA.d);
        e(runtimeShader, rq1Var);
        runtimeShader.setFloatUniform("in_seg", (float[]) cfVar.W);
        runtimeShader.setFloatUniform("in_segInv", (float[]) cfVar.X);
        runtimeShader.setFloatUniform("in_segCount", cfVar.V);
    }

    public static void e(RuntimeShader runtimeShader, rq1 rq1Var) {
        runtimeShader.getClass();
        runtimeShader.setFloatUniform("in_corner", rq1Var.a, rq1Var.b, rq1Var.c);
    }

    public static final float f(rs1 rs1Var, long j, rq1 rq1Var) {
        x16 x16VarA = pt0.a(rs1Var);
        float f = x16VarA.a;
        float f2 = x16VarA.c;
        float f3 = (f + f2) / 2.0f;
        float f4 = x16VarA.b;
        float f5 = x16VarA.d;
        float f6 = (f4 + f5) / 2.0f;
        float f7 = (f2 - f) / 2.0f;
        float f8 = (f5 - f4) / 2.0f;
        float fAbs = Math.abs(Float.intBitsToFloat((int) (j >> 32)) - f3);
        float fAbs2 = Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)) - f6);
        float f9 = f7 - fAbs;
        float f10 = f8 - fAbs2;
        float f11 = rq1Var.c;
        float f12 = 0.0f;
        if (f11 <= 0.0f || rq1Var.a <= 0.0f) {
            float f13 = fAbs - f7;
            float f14 = fAbs2 - f8;
            return Math.min(Math.max(f13, f14), 0.0f) + ((float) Math.hypot(Math.max(f13, 0.0f), Math.max(f14, 0.0f)));
        }
        float fMax = Math.max(f9, f10);
        float fMin = Math.min(f9, f10);
        float[] fArr = rq1Var.e;
        float f15 = fArr[0];
        int i = 1;
        float f16 = fArr[1];
        float f17 = -1.0f;
        int i2 = 1;
        float fMin2 = Float.MAX_VALUE;
        while (i2 < 13) {
            int i3 = i2 * 2;
            float f18 = fArr[i3];
            float f19 = fArr[i3 + i];
            float f20 = f18 - f15;
            float f21 = f19 - f16;
            float f22 = (f21 * f21) + (f20 * f20);
            if (f22 < 1.0E-6f) {
                f22 = 1.0E-6f;
            }
            float fB = xu9.b((((fMin - f16) * f21) + ((fMax - f15) * f20)) / f22, f12, 1.0f);
            float f23 = f12;
            double d = fMax - ((f20 * fB) + f15);
            float f24 = fMax;
            float f25 = fMin;
            fMin2 = Math.min(fMin2, (float) Math.hypot(d, fMin - ((fB * f21) + f16)));
            if (f24 <= f15 && f24 >= f18 && f15 > f18) {
                f17 = (((f15 - f24) / (f15 - f18)) * f21) + f16;
            }
            i2++;
            f12 = f23;
            f16 = f19;
            f15 = f18;
            fMax = f24;
            fMin = f25;
            i = 1;
        }
        float f26 = fMax;
        float f27 = fMin;
        float f28 = f12;
        float fMin3 = Math.min(fMin2, f26 >= f11 ? Math.abs(f27) : Float.MAX_VALUE);
        return (f27 < f28 || (f26 < f11 && (f26 < rq1Var.d || f27 < f17))) ? fMin3 : -fMin3;
    }
}
