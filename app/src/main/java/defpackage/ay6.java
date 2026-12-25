package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ay6 {
    public static final String a = uq1.k(ok7.b(), (String) ok7.q.getValue());
    public static final String b = uq1.k(ok7.b(), (String) ok7.i.getValue());
    public static final ns1 c = new ns1(0.25f, 0.45f, 0.35f, 1.0f);
    public static final float d = 16.0f;
    public static final float e = 52.0f;
    public static final List f = qz8.l(new ef1(hw4.c(4294937304L)), new ef1(hw4.c(4288515327L)), new ef1(hw4.c(4285518847L)), new ef1(hw4.c(4286382020L)), new ef1(hw4.c(4294963338L)), new ef1(hw4.c(4294944634L)), new ef1(hw4.c(4294937304L)));

    public static final void a(lj2 lj2Var, zf zfVar, long j, float f2, float f3, long j2, um2 um2Var, float f4) {
        float fB = xu9.b(ef1.e(j2) * um2Var.a * f4, 0.0f, 1.0f);
        if (fB <= 0.0f || f3 < 1.0f) {
            return;
        }
        float f5 = f2 + f3;
        if (f5 < 1.0f) {
            return;
        }
        float fC = kq5.c(f2, f3, f5, 0.0f, 1.0f);
        float fB2 = xu9.b(f2 / f5, fC, 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        long j3 = ef1.i;
        lj2.w(lj2Var, zfVar, k6a.v(new ch5[]{new ch5(fValueOf, new ef1(j3)), new ch5(Float.valueOf(fC), new ef1(j3)), new ch5(Float.valueOf(fB2), new ef1(ef1.b(fB, j2))), new ch5(Float.valueOf(1.0f), new ef1(j3))}, j, f5), 0.0f, new a37(um2Var.b, 0.0f, 0, 0, 30), 52);
    }

    public static final void b(lj2 lj2Var, zf zfVar, long j, float f2, long j2, um2 um2Var, float f3) {
        float fB = xu9.b(ef1.e(j2) * um2Var.a * f3, 0.0f, 1.0f);
        if (fB <= 0.0f || f2 < 1.0f) {
            return;
        }
        lj2.w(lj2Var, zfVar, k6a.v(new ch5[]{new ch5(Float.valueOf(0.0f), new ef1(ef1.b(fB, j2))), new ch5(Float.valueOf(0.5f), new ef1(ef1.b(fB * 0.45f, j2))), new ch5(Float.valueOf(1.0f), new ef1(ef1.i))}, j, f2), 0.0f, new a37(um2Var.b, 0.0f, 0, 0, 30), 52);
    }

    public static final void c(lj2 lj2Var, long j, float f2, long j2, float f3) {
        float fB = xu9.b(ef1.e(j2) * f3, 0.0f, 1.0f);
        if (fB <= 0.0f || f2 < 1.0f) {
            return;
        }
        lj2.R(lj2Var, k6a.v(new ch5[]{new ch5(Float.valueOf(0.0f), new ef1(ef1.b(fB, j2))), new ch5(Float.valueOf(0.45f), new ef1(ef1.b(fB * 0.5f, j2))), new ch5(Float.valueOf(1.0f), new ef1(ef1.i))}, j, f2), f2, j, 0, 120);
    }

    public static final float d(x16 x16Var, long j) {
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f2 = x16Var.a;
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        float f3 = x16Var.b;
        float fHypot = (float) Math.hypot(fIntBitsToFloat - f2, fIntBitsToFloat2 - f3);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
        float f4 = x16Var.c;
        float fMax = Math.max(fHypot, (float) Math.hypot(fIntBitsToFloat3 - f4, Float.intBitsToFloat(i2) - f3));
        float fIntBitsToFloat4 = Float.intBitsToFloat(i) - f2;
        float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
        float f5 = x16Var.d;
        return Math.max(fMax, Math.max((float) Math.hypot(fIntBitsToFloat4, fIntBitsToFloat5 - f5), (float) Math.hypot(Float.intBitsToFloat(i) - f4, Float.intBitsToFloat(i2) - f5)));
    }

    public static final void e(lj2 lj2Var, fy6 fy6Var, rs1 rs1Var, jw7 jw7Var, float f2, gy6 gy6Var) {
        long j;
        long jA;
        float f3;
        gy4 gy4Var;
        RuntimeShader runtimeShaderA;
        float fExp;
        gy6 gy6Var2 = gy6Var;
        float f4 = jw7Var.o;
        long j2 = jw7Var.n;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        x16 x16VarA = pt0.a(rs1Var);
        float f5 = x16VarA.b;
        float f6 = x16VarA.d;
        float f7 = x16VarA.a;
        float f8 = x16VarA.c;
        if (gy6Var2 != null) {
            j = 9205357640488583168L;
            jA = gy6Var2.a;
        } else {
            j = 9205357640488583168L;
            jA = (fy6Var.a() & 9223372034707292159L) != 9205357640488583168L ? fy6Var.a() : fy6Var.b();
        }
        long jA2 = ay0.a(rs1Var, jA, 1.0f);
        go6 go6Var = null;
        if (gy6Var2 != null) {
            float fG = g(rs1Var, jA2);
            float fFloatValue = ((Number) gy6Var2.e.e()).floatValue();
            float fB = xu9.b(jw7Var.u * fG, lj2Var.C(d), lj2Var.C(e));
            float f9 = fFloatValue / 0.8f;
            float fPow = (1.0f - ((float) Math.pow(xu9.b(1.0f - xu9.b(f9, 0.0f, 1.0f), 0.0f, 1.0f), 2.0999999046325684d))) * ((fB * 1.5f) + fG);
            float f10 = gy6Var2.d * 0.475f;
            f3 = f7;
            float fC = kq5.c(fFloatValue, 0.0f, 0.04f, 0.0f, 1.0f);
            float fC2 = kq5.c(fFloatValue, 0.5f, 0.5f, 0.0f, 1.0f);
            gy4Var = new gy4(fPow, fB, (1.0f - ((3.0f - (fC2 * 2.0f)) * (fC2 * fC2))) * (3.0f - (fC * 2.0f)) * fC * fC * f10, xu9.b(1.0f - f9, 0.0f, 1.0f) * 0.3f);
        } else {
            f3 = f7;
            gy4Var = null;
        }
        if (gy6Var2 != null) {
            ArrayList arrayList = fy6Var.e;
            runtimeShaderA = arrayList != null ? vl2.a(df1.I(gy6Var2.b, arrayList)) : null;
        } else {
            runtimeShaderA = fy6Var.p;
        }
        if (gy6Var2 != null) {
            ArrayList arrayList2 = fy6Var.f;
            if (arrayList2 != null) {
                go6Var = (go6) df1.I(gy6Var2.b, arrayList2);
            }
        } else {
            go6Var = fy6Var.q;
        }
        if (Build.VERSION.SDK_INT < 33 || runtimeShaderA == null || !z2a.a(lj2Var)) {
            if (gy4Var == null) {
                float f11 = f4 * 1.6f;
                lj2.R(lj2Var, k6a.v(new ch5[]{new ch5(fValueOf2, new ef1(ef1.b(ef1.e(j2) * f2, j2))), new ch5(fValueOf, new ef1(ef1.i))}, jA2, f11), f11, jA2, 0, 120);
                return;
            }
            float f12 = gy4Var.b;
            float f13 = gy4Var.c;
            float fB2 = xu9.b(ef1.e(j2) * gy4Var.d * 1.3f * 1.5f, 0.0f, 1.0f);
            float f14 = (f13 / 2.5f) + f12;
            if (fB2 <= 0.0f || f14 < 1.0f) {
                return;
            }
            float fC3 = kq5.c(f12, f13, f14, 0.0f, 1.0f);
            float fB3 = xu9.b(f12 / f14, fC3, 1.0f);
            long j3 = ef1.i;
            lj2.R(lj2Var, k6a.v(new ch5[]{new ch5(fValueOf2, new ef1(j3)), new ch5(Float.valueOf(fC3), new ef1(j3)), new ch5(Float.valueOf(fB3), new ef1(ef1.b(fB2, j2))), new ch5(fValueOf, new ef1(j3))}, jA2, f14), f14, jA2, 0, 120);
            return;
        }
        rq1 rq1Var = jw7Var.h;
        runtimeShaderA.setFloatUniform("in_touch", Float.intBitsToFloat((int) (jA2 >> 32)), Float.intBitsToFloat((int) (jA2 & 4294967295L)));
        float f15 = f3;
        runtimeShaderA.setFloatUniform("in_rect", f15, f5, f8, f6);
        ay0.e(runtimeShaderA, rq1Var);
        runtimeShaderA.setFloatUniform("in_strength", f2);
        runtimeShaderA.setFloatUniform("in_glowRadius", f4);
        runtimeShaderA.setFloatUniform("in_glowColor", ef1.i(j2), ef1.h(j2), ef1.f(j2), ef1.e(j2));
        runtimeShaderA.setFloatUniform("in_edgeWidth", jw7Var.j);
        runtimeShaderA.setFloatUniform("in_edgeReach", jw7Var.q);
        long j4 = jw7Var.p;
        runtimeShaderA.setFloatUniform("in_edgeColor", ef1.i(j4), ef1.h(j4), ef1.f(j4), ef1.e(j4));
        runtimeShaderA.setFloatUniform("in_phase", fy6Var.o.i());
        float f16 = f8 - f15;
        float f17 = f6 - f5;
        runtimeShaderA.setFloatUniform("in_resolutionScale", 1.0f / f16, 1.0f / f17);
        float f18 = jw7Var.c;
        runtimeShaderA.setFloatUniform("in_noiseScale", f18 / f16, f18 / f17);
        long jLongValue = ((Number) fy6Var.A.getValue()).longValue();
        int i = 0;
        while (i < 4) {
            long j5 = fy6Var.x[i].a;
            if (gy6Var2 != null || p95.c(j5, j) || jLongValue == 0) {
                fExp = 0.0f;
            } else {
                long j6 = jLongValue - fy6Var.y[i];
                fExp = (float) Math.exp((-(j6 < 0 ? 0L : j6)) / jw7Var.t);
            }
            runtimeShaderA.setFloatUniform(kq5.n("in_trail", i), fExp > 0.0f ? Float.intBitsToFloat((int) (j5 >> 32)) : 0.0f, fExp > 0.0f ? Float.intBitsToFloat((int) (j5 & 4294967295L)) : 0.0f, fExp);
            i++;
            gy6Var2 = gy6Var;
            j = 9205357640488583168L;
        }
        runtimeShaderA.setFloatUniform("in_sparkleRadius", jw7Var.s);
        long j7 = jw7Var.r;
        runtimeShaderA.setFloatUniform("in_sparkleColor", ef1.i(j7), ef1.h(j7), ef1.f(j7), ef1.e(j7));
        if (gy4Var != null) {
            runtimeShaderA.setFloatUniform("in_ringR", gy4Var.b);
            runtimeShaderA.setFloatUniform("in_lead", 1.5f);
            runtimeShaderA.setFloatUniform("in_strength", gy4Var.d);
            float f19 = gy4Var.c;
            if (f4 < 1.0f) {
                f4 = 1.0f;
            }
            runtimeShaderA.setFloatUniform("in_widthScale", f19 / f4);
            runtimeShaderA.setFloatUniform("in_boost", gy4Var.e);
            float fI = ef1.i(j2);
            float fH = ef1.h(j2);
            float f20 = ef1.f(j2);
            float fE = ef1.e(j2) * 1.3f;
            runtimeShaderA.setFloatUniform("in_glowColor", fI, fH, f20, fE > 1.0f ? 1.0f : fE);
        } else {
            runtimeShaderA.setFloatUniform("in_ringR", 0.0f);
            runtimeShaderA.setFloatUniform("in_lead", 0.0f);
            runtimeShaderA.setFloatUniform("in_widthScale", 1.0f);
            runtimeShaderA.setFloatUniform("in_boost", ((Number) fy6Var.v.e()).floatValue() * f2 * 0.5f);
        }
        lj2.h0(lj2Var, go6Var == null ? new y80(runtimeShaderA) : go6Var, x16VarA.e(), x16VarA.d(), 0.0f, null, 0, 120);
    }

    public static final void f(lj2 lj2Var, long j, float f2, float f3, float f4, float f5) {
        float fB = xu9.b(f4, 0.0f, 1.0f);
        float f6 = f2 + f3;
        if (fB <= 0.0f || f6 < 1.0f) {
            return;
        }
        float fC = kq5.c(f2, f3, f6, 0.0f, 1.0f);
        float fB2 = xu9.b(f2 / f6, fC, 1.0f);
        lj2Var.J().q().p(nv9.c(0L, lj2Var.d()), j2a.b());
        ic1 ic1VarJ = lj2Var.J();
        long jY = ic1VarJ.y();
        ic1VarJ.q().m();
        try {
            ((i36) ic1VarJ.V).R(f5, j);
            lj2.R(lj2Var, new m67(j, f), f6, j, 0, 120);
            ic1VarJ.q().j();
            ic1VarJ.H(jY);
            Float fValueOf = Float.valueOf(0.0f);
            long j2 = ef1.i;
            lj2.R(lj2Var, k6a.v(new ch5[]{new ch5(fValueOf, new ef1(j2)), new ch5(Float.valueOf(fC), new ef1(j2)), new ch5(Float.valueOf(fB2), new ef1(ef1.b(fB, ef1.b))), new ch5(Float.valueOf(1.0f), new ef1(j2))}, j, f6), f6, j, 6, 56);
            lj2Var.J().q().j();
        } catch (Throwable th) {
            uq1.r(ic1VarJ, jY);
            throw th;
        }
    }

    public static final float g(rs1 rs1Var, long j) {
        x16 x16VarA = pt0.a(rs1Var);
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float f2 = x16VarA.a;
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        float f3 = x16VarA.b;
        float fHypot = (float) Math.hypot(fIntBitsToFloat - f2, fIntBitsToFloat2 - f3);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
        float f4 = x16VarA.c;
        float fMax = Math.max(fHypot, (float) Math.hypot(fIntBitsToFloat3 - f4, Float.intBitsToFloat(i2) - f3));
        float fIntBitsToFloat4 = Float.intBitsToFloat(i) - f2;
        float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
        float f5 = x16VarA.d;
        return Math.max(fMax, Math.max((float) Math.hypot(fIntBitsToFloat4, fIntBitsToFloat5 - f5), (float) Math.hypot(Float.intBitsToFloat(i) - f4, Float.intBitsToFloat(i2) - f5)));
    }

    public static final void h(w64 w64Var, fy6 fy6Var, x83 x83Var, long j, float f2, float f3, um2 um2Var) throws Throwable {
        ic1 ic1Var;
        long j2;
        long j3;
        long j4;
        um2 um2Var2 = um2Var;
        float f4 = um2Var2.c;
        tw6 tw6Var = fy6Var.b;
        lj ljVar = fy6Var.n;
        tw6 tw6Var2 = fy6Var.c;
        if (tw6Var.isEmpty() && tw6Var2.isEmpty() && ((Number) ljVar.e()).floatValue() <= 0.0f) {
            return;
        }
        rs1 rs1Var = (rs1) x83Var.c();
        if (!pt0.e(rs1Var)) {
            return;
        }
        zf zfVarA = rs1Var.a();
        float fFloatValue = ((Number) ljVar.e()).floatValue();
        tw6 tw6Var3 = fy6Var.b;
        if (zfVarA == null) {
            return;
        }
        if (tw6Var3.isEmpty() && tw6Var2.isEmpty() && fFloatValue <= 0.0f) {
            return;
        }
        x16 x16VarA = pt0.a(rs1Var);
        w64 w64Var2 = w64Var;
        ic1 ic1Var2 = w64Var2.U.V;
        long jY = ic1Var2.y();
        ic1Var2.q().m();
        try {
            ((i36) ic1Var2.V).E(zfVarA, 1);
            ListIterator listIterator = tw6Var2.listIterator();
            while (true) {
                hk3 hk3Var = (hk3) listIterator;
                j3 = jY;
                if (!hk3Var.hasNext()) {
                    break;
                }
                try {
                    gy6 gy6Var = (gy6) hk3Var.next();
                    tw6 tw6Var4 = tw6Var3;
                    zf zfVar = zfVarA;
                    long jA = ay0.a(rs1Var, gy6Var.a, 1.0f);
                    float fN = n(gy6Var);
                    float fO = o(gy6Var);
                    float fD = d(x16VarA, jA) - f3;
                    if (fD < 0.0f) {
                        fD = 0.0f;
                    }
                    c(w64Var2, jA, (fD * fN) + f3, j, f2 * fO);
                    j4 = j3;
                    float f5 = fFloatValue;
                    ic1Var = ic1Var2;
                    zfVarA = zfVar;
                    ListIterator listIterator2 = listIterator;
                    x16 x16Var = x16VarA;
                    try {
                        a(w64Var, zfVarA, jA, d(x16VarA, jA) * fN, 0.5f * f4, j, um2Var2, fO);
                        w64Var2 = w64Var;
                        um2Var2 = um2Var;
                        x16VarA = x16Var;
                        ic1Var2 = ic1Var;
                        tw6Var3 = tw6Var4;
                        fFloatValue = f5;
                        jY = j4;
                        listIterator = listIterator2;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ic1Var = ic1Var2;
                    j4 = j3;
                }
                th = th;
                j2 = j4;
                uq1.r(ic1Var, j2);
                throw th;
            }
            x16 x16Var2 = x16VarA;
            j4 = j3;
            tw6 tw6Var5 = tw6Var3;
            float f6 = fFloatValue;
            ic1Var = ic1Var2;
            if (f6 > 0.0f && (fy6Var.b() & 9223372034707292159L) != 9205357640488583168L) {
                long jA2 = ay0.a(rs1Var, fy6Var.b(), 1.0f);
                float fFloatValue2 = ((Number) fy6Var.v.e()).floatValue();
                float fZ = uq1.z(fFloatValue2, 0.5f, 1.0f, f2 * f6);
                float fZ2 = uq1.z(fFloatValue2, 0.4f, 1.0f, f3);
                long jA3 = (fy6Var.a() & 9223372034707292159L) != 9205357640488583168L ? ay0.a(rs1Var, fy6Var.a(), 1.0f) : jA2;
                c(w64Var, jA3, fZ2, j, fZ * 0.6f);
                c(w64Var, jA2, fZ2 * 0.55f, j, fZ * 0.7f);
                b(w64Var, zfVarA, jA3, uq1.z(fFloatValue2, 0.6f, 1.0f, f4), j, um2Var, f6);
            }
            ListIterator listIterator3 = tw6Var5.listIterator();
            while (true) {
                hk3 hk3Var2 = (hk3) listIterator3;
                if (!hk3Var2.hasNext()) {
                    uq1.r(ic1Var, j4);
                    return;
                } else {
                    gy6 gy6Var2 = (gy6) hk3Var2.next();
                    float fFloatValue3 = ((Number) gy6Var2.e.e()).floatValue();
                    c(w64Var, gy6Var2.a, d(x16Var2, gy6Var2.a) * fFloatValue3, j, (1.0f - fFloatValue3) * gy6Var2.d * f2);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            ic1Var = ic1Var2;
            j2 = jY;
        }
    }

    public static final void i(w64 w64Var, fy6 fy6Var, x83 x83Var, long j, float f2, float f3, float f4, um2 um2Var) throws Throwable {
        ic1 ic1Var;
        long j2;
        tw6 tw6Var = fy6Var.b;
        tw6 tw6Var2 = fy6Var.c;
        if (tw6Var.isEmpty() && tw6Var2.isEmpty()) {
            return;
        }
        rs1 rs1Var = (rs1) x83Var.c();
        if (!pt0.e(rs1Var)) {
            return;
        }
        zf zfVarA = rs1Var.a();
        float fI = fy6Var.o.i() * 30.0f;
        float fE = ef1.e(j);
        long jB = ef1.b(fE, ef1.e);
        w64 w64Var2 = w64Var;
        ic1 ic1Var2 = w64Var2.U.V;
        long jY = ic1Var2.y();
        ic1Var2.q().m();
        try {
            ((i36) ic1Var2.V).E(zfVarA, 1);
            ListIterator listIterator = tw6Var2.listIterator();
            while (true) {
                hk3 hk3Var = (hk3) listIterator;
                if (!hk3Var.hasNext()) {
                    break;
                }
                gy6 gy6Var = (gy6) hk3Var.next();
                ListIterator listIterator2 = listIterator;
                float f5 = fE;
                long jA = ay0.a(rs1Var, gy6Var.a, 1.0f);
                float fO = o(gy6Var);
                float fN = n(gy6Var);
                float fG = g(rs1Var, jA);
                float f6 = f2 * 0.4f;
                float fB = uq1.b(fG, f6, fN, f6);
                try {
                    j2 = jY;
                    try {
                        f(w64Var2, jA, fB, uq1.z(fN, 0.6f, 1.0f, f3), 0.6f * fO * f5, fI);
                        float f7 = fI;
                        lj2.x(w64Var, ef1.b(xu9.b(0.5f * fO * f5, 0.0f, 1.0f), jB), fB, jA, new a37(f4, 0.0f, 0, 0, 30), 0, 104);
                        float f8 = fG * fN;
                        long j3 = jB;
                        ic1Var = ic1Var2;
                        try {
                            a(w64Var, zfVarA, jA, f8, f3, j3, um2Var, fO);
                            w64Var2 = w64Var;
                            jY = j2;
                            ic1Var2 = ic1Var;
                            fI = f7;
                            fE = f5;
                            listIterator = listIterator2;
                            jB = j3;
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ic1Var = ic1Var2;
                        uq1.r(ic1Var, j2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j2 = jY;
                }
                th = th;
                uq1.r(ic1Var, j2);
                throw th;
            }
            float f9 = fE;
            ic1Var = ic1Var2;
            j2 = jY;
            float f10 = fI;
            ListIterator listIterator3 = fy6Var.b.listIterator();
            while (true) {
                hk3 hk3Var2 = (hk3) listIterator3;
                if (!hk3Var2.hasNext()) {
                    uq1.r(ic1Var, j2);
                    return;
                }
                gy6 gy6Var2 = (gy6) hk3Var2.next();
                float fFloatValue = ((Number) gy6Var2.e.e()).floatValue();
                float f11 = f10;
                f(w64Var, gy6Var2.a, g(rs1Var, gy6Var2.a) * fFloatValue, f3, (1.0f - fFloatValue) * gy6Var2.d * 0.6f * f9, f11);
                f10 = f11;
            }
        } catch (Throwable th4) {
            th = th4;
            ic1Var = ic1Var2;
            j2 = jY;
        }
    }

    public static final void j(lj2 lj2Var, float f2, float f3, long j, long j2, float f4, float f5) {
        float fB = xu9.b(ef1.e(j) * f5, 0.0f, 1.0f);
        if (fB <= 0.0f || f4 < 1.0f) {
            return;
        }
        float f6 = f4 + f3;
        float fC = kq5.c(f4, f3, f6, 0.0f, 1.0f);
        float fB2 = xu9.b(f4 / f6, fC, 1.0f);
        Float fValueOf = Float.valueOf(0.0f);
        long j3 = ef1.i;
        lj2.R(lj2Var, k6a.v(new ch5[]{new ch5(fValueOf, new ef1(j3)), new ch5(Float.valueOf(fC), new ef1(j3)), new ch5(Float.valueOf(fB2), new ef1(ef1.b(0.35f * fB, j))), new ch5(Float.valueOf(1.0f), new ef1(j3))}, j2, f6), f6, j2, 0, 120);
        lj2.x(lj2Var, ef1.b(fB, j), f4, j2, new a37(f2, 0.0f, 0, 0, 30), 0, 104);
    }

    public static final void k(w64 w64Var, fy6 fy6Var, x83 x83Var, float f2, long j, float f3, float f4) {
        tw6 tw6Var = fy6Var.b;
        tw6 tw6Var2 = fy6Var.c;
        if (tw6Var.isEmpty() && tw6Var2.isEmpty()) {
            return;
        }
        rs1 rs1Var = (rs1) x83Var.c();
        if (!pt0.e(rs1Var)) {
            return;
        }
        zf zfVarA = rs1Var.a();
        w64 w64Var2 = w64Var;
        ic1 ic1Var = w64Var2.U.V;
        long jY = ic1Var.y();
        ic1Var.q().m();
        try {
            ((i36) ic1Var.V).E(zfVarA, 1);
            ListIterator listIterator = tw6Var2.listIterator();
            while (true) {
                hk3 hk3Var = (hk3) listIterator;
                if (!hk3Var.hasNext()) {
                    break;
                }
                gy6 gy6Var = (gy6) hk3Var.next();
                long jA = ay0.a(rs1Var, gy6Var.a, 1.0f);
                float fO = o(gy6Var);
                float fN = n(gy6Var);
                float f5 = f2 * 0.5f;
                float fG = g(rs1Var, jA) - f5;
                j(w64Var2, f3, f4, j, jA, (fG * fN) + f5, fO * 0.85f);
                j(w64Var, f3, f4, j, jA, (0.7f * fN * fG) + f5, 0.4f * fO * fN);
                c(w64Var, jA, f2, j, (1.0f - fN) * fO * 0.1f);
                w64Var2 = w64Var;
            }
            ListIterator listIterator2 = fy6Var.b.listIterator();
            while (true) {
                hk3 hk3Var2 = (hk3) listIterator2;
                if (!hk3Var2.hasNext()) {
                    return;
                }
                gy6 gy6Var2 = (gy6) hk3Var2.next();
                float fFloatValue = ((Number) gy6Var2.e.e()).floatValue();
                long j2 = gy6Var2.a;
                j(w64Var, f3, f4, j, j2, g(rs1Var, j2) * fFloatValue, (1.0f - fFloatValue) * gy6Var2.d * 0.85f);
            }
        } finally {
            uq1.r(ic1Var, jY);
        }
    }

    public static lu4 l(long j, x83 x83Var, fy6 fy6Var) {
        fy6Var.getClass();
        x83Var.getClass();
        return d79.c(iu4.b, new vx6(j, x83Var, fy6Var));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0132  */
    public static final void m(w64 w64Var, fy6 fy6Var, x83 x83Var, jw7 jw7Var) {
        ic1 ic1Var;
        long j;
        long j2;
        ic1 ic1Var2;
        rs1 rs1Var;
        float f2;
        jw7 jw7Var2;
        rq1 rq1Var;
        x80 y80Var;
        tw6 tw6Var = fy6Var.b;
        lj ljVar = fy6Var.n;
        tw6 tw6Var2 = fy6Var.c;
        if (tw6Var.isEmpty() && tw6Var2.isEmpty() && ((Number) ljVar.e()).floatValue() <= 0.0f) {
            return;
        }
        rs1 rs1Var2 = (rs1) x83Var.c();
        if (!pt0.e(rs1Var2)) {
            return;
        }
        float f3 = rs1Var2.h ? 0.0f : jw7Var.f;
        rq1 rq1VarB = ay0.b(rs1Var2);
        long j3 = jw7Var.a;
        long j4 = jw7Var.b;
        float f4 = jw7Var.c;
        float f5 = jw7Var.d;
        float f6 = jw7Var.e;
        float f7 = 0.0f;
        jw7 jw7Var3 = new jw7(j3, j4, f4, f5, f6, f3, jw7Var.g, rq1VarB, jw7Var.i, jw7Var.j, jw7Var.k, jw7Var.l, jw7Var.m, jw7Var.n, jw7Var.o, jw7Var.p, jw7Var.q, jw7Var.r, jw7Var.s, jw7Var.t, jw7Var.u);
        float f8 = f3;
        rq1 rq1Var2 = rq1VarB;
        zf zfVarA = rs1Var2.a();
        tw6 tw6Var3 = fy6Var.b;
        float fFloatValue = ((Number) ljVar.e()).floatValue();
        if (zfVarA == null) {
            return;
        }
        if (tw6Var3.isEmpty() && tw6Var2.isEmpty() && fFloatValue <= 0.0f) {
            return;
        }
        x16 x16VarA = pt0.a(rs1Var2);
        float f9 = x16VarA.a;
        float f10 = x16VarA.b;
        float f11 = x16VarA.c;
        float f12 = x16VarA.d;
        long jC = x16VarA.c();
        ArrayList arrayList = fy6Var.h;
        float f13 = f9;
        ic1 ic1Var3 = w64Var.U.V;
        long jY = ic1Var3.y();
        ic1Var3.q().m();
        try {
            try {
                ((i36) ic1Var3.V).E(zfVarA, 1);
                if (fFloatValue > 0.0f) {
                    try {
                        if ((fy6Var.b() & 9223372034707292159L) != 9205357640488583168L) {
                            j2 = jY;
                            ic1Var2 = ic1Var3;
                            rs1Var = rs1Var2;
                            try {
                                e(w64Var, fy6Var, rs1Var, jw7Var3, fFloatValue, null);
                            } catch (Throwable th) {
                                th = th;
                                ic1Var = ic1Var2;
                                j = j2;
                                uq1.r(ic1Var, j);
                                throw th;
                            }
                        } else {
                            rs1Var = rs1Var2;
                            j2 = jY;
                            ic1Var2 = ic1Var3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = jY;
                        ic1Var2 = ic1Var3;
                        ic1Var = ic1Var2;
                        j = j2;
                        uq1.r(ic1Var, j);
                        throw th;
                    }
                } else {
                    rs1Var = rs1Var2;
                    j2 = jY;
                    ic1Var2 = ic1Var3;
                }
                ListIterator listIterator = tw6Var2.listIterator();
                while (true) {
                    hk3 hk3Var = (hk3) listIterator;
                    if (!hk3Var.hasNext()) {
                        break;
                    } else {
                        e(w64Var, fy6Var, rs1Var, jw7Var3, 1.0f, (gy6) hk3Var.next());
                    }
                }
                ListIterator listIterator2 = tw6Var3.listIterator();
                while (true) {
                    hk3 hk3Var2 = (hk3) listIterator2;
                    if (!hk3Var2.hasNext()) {
                        uq1.r(ic1Var2, j2);
                        return;
                    }
                    gy6 gy6Var = (gy6) hk3Var2.next();
                    lj ljVar2 = gy6Var.e;
                    int i = gy6Var.b;
                    float fFloatValue2 = ((Number) ljVar2.e()).floatValue();
                    long j5 = j3;
                    long j6 = gy6Var.a;
                    int i2 = (int) (j6 >> 32);
                    ListIterator listIterator3 = listIterator2;
                    int i3 = (int) (j6 & 4294967295L);
                    float f14 = f8;
                    rq1 rq1Var3 = rq1Var2;
                    float f15 = f10;
                    float fMax = Math.max(Math.max((float) Math.hypot(Float.intBitsToFloat(i2) - f13, Float.intBitsToFloat(i3) - f10), (float) Math.hypot(Float.intBitsToFloat(i2) - f11, Float.intBitsToFloat(i3) - f10)), Math.max((float) Math.hypot(Float.intBitsToFloat(i2) - f13, Float.intBitsToFloat(i3) - r20), (float) Math.hypot(Float.intBitsToFloat(i2) - f11, Float.intBitsToFloat(i3) - r20))) * jw7Var3.d;
                    float f16 = gy6Var.d;
                    if (Build.VERSION.SDK_INT < 33 || r23 == 0 || !z2a.a(w64Var)) {
                        float f17 = f7;
                        float fE = ef1.e(j5) * f16 * Math.min(xu9.b(fFloatValue2 / 0.13f, f17, 1.0f), 1.0f - kq5.c(fFloatValue2, 0.4f, 0.6f, f17, 1.0f));
                        float f18 = 2.0f * fFloatValue2;
                        if (f18 > 1.0f) {
                            f18 = 1.0f;
                        }
                        float f19 = f18 * f6;
                        float f20 = f11;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(uq1.b(Float.intBitsToFloat((int) (jC & 4294967295L)), Float.intBitsToFloat(i3), f19, Float.intBitsToFloat(i3)))) & 4294967295L) | (((long) Float.floatToRawIntBits(uq1.b(Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat(i2), f19, Float.intBitsToFloat(i2)))) << 32);
                        float f21 = fFloatValue2 * fMax * 1.5f;
                        if (f21 < 1.0f) {
                            f21 = 1.0f;
                        }
                        f7 = 0.0f;
                        f2 = f15;
                        f11 = f20;
                        j3 = j5;
                        jw7Var2 = jw7Var3;
                        rq1Var = rq1Var3;
                        lj2.R(w64Var, k6a.v(new ch5[]{new ch5(Float.valueOf(0.0f), new ef1(ef1.b(fE, j3))), new ch5(Float.valueOf(0.66f), new ef1(ef1.b(fE, j3))), new ch5(Float.valueOf(1.0f), new ef1(ef1.i))}, jFloatToRawIntBits, f21), f21, jFloatToRawIntBits, 0, 120);
                    } else {
                        RuntimeShader runtimeShaderA = vl2.a(arrayList.get(i));
                        runtimeShaderA.setFloatUniform("in_origin", Float.intBitsToFloat((int) (jC >> 32)), Float.intBitsToFloat((int) (jC & 4294967295L)));
                        runtimeShaderA.setFloatUniform("in_touch", Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                        runtimeShaderA.setFloatUniform("in_progress", fFloatValue2);
                        runtimeShaderA.setFloatUniform("in_maxRadius", fMax);
                        float f22 = f11 - f13;
                        float f23 = r20 - f15;
                        runtimeShaderA.setFloatUniform("in_resolutionScale", 1.0f / f22, 1.0f / f23);
                        float f24 = jw7Var3.c;
                        runtimeShaderA.setFloatUniform("in_noiseScale", f24 / f22, f24 / f23);
                        runtimeShaderA.setFloatUniform("in_noisePhase", ((fFloatValue2 * gy6Var.c) / 1000.0f) * 3.0f);
                        runtimeShaderA.setFloatUniform("in_drift", f6);
                        runtimeShaderA.setFloatUniform("in_rect", f13, f15, f11, f12);
                        ay0.e(runtimeShaderA, rq1Var3);
                        runtimeShaderA.setFloatUniform("in_reflect", f14);
                        runtimeShaderA.setFloatUniform("in_frontGlow", jw7Var3.g);
                        if (f14 > f7) {
                            runtimeShaderA.setFloatUniform("in_sparkleFade", 0.6f, 0.95f);
                        } else {
                            runtimeShaderA.setFloatUniform("in_sparkleFade", 0.4f, 0.5f);
                        }
                        runtimeShaderA.setFloatUniform("in_ringWidth", jw7Var3.l);
                        runtimeShaderA.setFloatUniform("in_softness", jw7Var3.m);
                        runtimeShaderA.setFloatUniform("in_edgeWidth", jw7Var3.j);
                        runtimeShaderA.setFloatUniform("in_edgeGlow", jw7Var3.i * f16);
                        long j7 = jw7Var3.k;
                        runtimeShaderA.setFloatUniform("in_edgeColor", ef1.i(j7), ef1.h(j7), ef1.f(j7), ef1.e(j7));
                        runtimeShaderA.setFloatUniform("in_color", ef1.i(j5), ef1.h(j5), ef1.f(j5), ef1.e(j5) * f16);
                        runtimeShaderA.setFloatUniform("in_sparkleColor", ef1.i(j4), ef1.h(j4), ef1.f(j4), ef1.e(j4) * f16);
                        ArrayList arrayList2 = fy6Var.i;
                        if (arrayList2 == null || (y80Var = (go6) arrayList2.get(i)) == null) {
                            y80Var = new y80(runtimeShaderA);
                        }
                        lj2.h0(w64Var, y80Var, x16VarA.e(), x16VarA.d(), 0.0f, null, 0, 120);
                        f2 = f15;
                        jw7Var2 = jw7Var3;
                        rq1Var = rq1Var3;
                        j3 = j5;
                    }
                    f13 = f13;
                    f10 = f2;
                    rq1Var2 = rq1Var;
                    jw7Var3 = jw7Var2;
                    listIterator2 = listIterator3;
                    f8 = f14;
                }
            } catch (Throwable th3) {
                th = th3;
                j = jY;
                ic1Var = ic1Var3;
            }
        } catch (Throwable th4) {
            th = th4;
            ic1Var = ic1Var3;
            j = jY;
        }
    }

    public static final float n(gy6 gy6Var) {
        return c.a(((Number) gy6Var.e.e()).floatValue());
    }

    public static final float o(gy6 gy6Var) {
        float f2 = gy6Var.d;
        float fFloatValue = ((Number) gy6Var.e.e()).floatValue();
        int i = gy6Var.c;
        float f3 = fFloatValue * i;
        if (f3 < 80.0f) {
            return nm2.a.a(f3 / 80.0f) * f2;
        }
        int i2 = i - 80;
        if (i2 < 120) {
            i2 = 120;
        }
        return (1.0f - nm2.b.a(xu9.b((f3 - 80.0f) / i2, 0.0f, 1.0f))) * f2;
    }

    public static final long p(float f2, long j) {
        return ef1.b(xu9.b(ef1.e(j) * f2, 0.0f, 1.0f), j);
    }
}
