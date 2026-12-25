package defpackage;

import android.graphics.BlendMode;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tf2 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tf2(lj ljVar, lj ljVar2, lj ljVar3, long j, lj ljVar4) {
        this.W = ljVar;
        this.X = ljVar2;
        this.Y = ljVar3;
        this.V = j;
        this.Z = ljVar4;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        tw6 tw6Var;
        float fCos;
        float f;
        float f2;
        double dSin;
        float f3;
        float f4;
        float f5;
        double dCos;
        int i2;
        tf2 tf2Var = this;
        int i3 = tf2Var.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = tf2Var.Z;
        Object obj3 = tf2Var.Y;
        Object obj4 = tf2Var.X;
        Object obj5 = tf2Var.W;
        switch (i3) {
            case 0:
                fy6 fy6Var = (fy6) obj5;
                x83 x83Var = (x83) obj4;
                x83 x83Var2 = (x83) obj3;
                sf2 sf2Var = (sf2) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                tw6 tw6Var2 = fy6Var.c;
                float fFloatValue = ((Boolean) fy6Var.w.getValue()).booleanValue() ? 0.0f : ((Number) fy6Var.n.e()).floatValue();
                float fB = xu9.b(((Number) x83Var.c()).floatValue(), 0.0f, 1.0f);
                rs1 rs1Var = (rs1) x83Var2.c();
                if (fB <= 0.0f || !pt0.e(rs1Var) || (tw6Var2.isEmpty() && fFloatValue <= 0.0f)) {
                    v66Var.k(null);
                } else {
                    x16 x16VarA = pt0.a(rs1Var);
                    float fMin = Math.min(rs1Var.c, rs1Var.d);
                    float f6 = 0.5f;
                    float fB2 = xu9.b(0.11f * fMin, v66Var.n0.b() * uf2.i, v66Var.n0.b() * uf2.j);
                    rq1 rq1VarB = ay0.b(rs1Var);
                    pe0 pe0Var = sf2Var.g;
                    float[] fArr4 = sf2Var.h;
                    float[] fArr5 = sf2Var.j;
                    float[] fArr6 = sf2Var.i;
                    float f7 = x16VarA.a;
                    float f8 = x16VarA.b;
                    float f9 = x16VarA.c;
                    float f10 = x16VarA.d;
                    float fMax = Math.max(rq1VarB.c, fB2 * 2.6f);
                    pe0Var.a = (f7 + f9) / 2.0f;
                    pe0Var.b = (f8 + f10) / 2.0f;
                    pe0Var.c = Math.max((f9 - f7) / 2.0f, 1.0f);
                    float fMax2 = Math.max((f10 - f8) / 2.0f, 1.0f);
                    pe0Var.d = fMax2;
                    float fB3 = xu9.b(fMax, 0.0f, Math.min(pe0Var.c, fMax2));
                    pe0Var.e = fB3;
                    float f11 = (fB3 * 6.2831855f) + (((pe0Var.d - fB3) + (pe0Var.c - fB3)) * 4.0f);
                    if (f11 < 1.0f) {
                        f11 = 1.0f;
                    }
                    pe0Var.f = f11;
                    cf cfVar = sf2Var.c;
                    float[] fArr7 = (float[]) cfVar.X;
                    float[] fArr8 = (float[]) cfVar.W;
                    float[] fArr9 = rq1VarB.e;
                    float[] fArr10 = fArr6;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        int i6 = 3;
                        if (i4 >= 12) {
                            int i7 = i5;
                            for (int i8 = 12; i7 < i8; i8 = 12) {
                                if (i5 > 0) {
                                    i2 = i7;
                                    bt.l(fArr8, fArr8, i7 * 4, (i5 - 1) * 4, i5 * 4);
                                } else {
                                    i2 = i7;
                                    int i9 = i2 * 4;
                                    Arrays.fill(fArr8, i9, i9 + 4, 0.0f);
                                }
                                fArr7[i2] = i5 > 0 ? fArr7[i5 - 1] : 1.0f;
                                i7 = i2 + 1;
                                fB = fB;
                            }
                            float f12 = fB;
                            float f13 = 0.0f;
                            cfVar.V = i5;
                            ay0.d(sf2Var.a, rs1Var, rq1VarB, cfVar);
                            ay0.d(sf2Var.b, rs1Var, rq1VarB, cfVar);
                            int i10 = 0;
                            while (true) {
                                long j = tf2Var.V;
                                if (i10 >= i6) {
                                    sf2Var.a.setFloatUniform("in_za", fArr4);
                                    sf2Var.a.setFloatUniform("in_zb", fArr10);
                                    sf2Var.a.setFloatUniform("in_zk", fArr5);
                                    sf2Var.a.setFloatUniform("in_perimR", pe0Var.e);
                                    if (fFloatValue > 0.0f) {
                                        long jA = (fy6Var.a() & 9223372034707292159L) != 9205357640488583168L ? fy6Var.a() : fy6Var.b();
                                        long jA2 = (9223372034707292159L & jA) != 9205357640488583168L ? ay0.a(rs1Var, jA, 1.0f) : pt0.a(rs1Var).c();
                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA2 >> 32));
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jA2 & 4294967295L));
                                        float fB4 = v66Var.n0.b() * uf2.m;
                                        float f14 = fFloatValue * f12;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (v66Var.l0 >> 32));
                                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L));
                                        RuntimeShader runtimeShader = sf2Var.a;
                                        runtimeShader.setFloatUniform("in_invEase", 0.33333334f);
                                        runtimeShader.setFloatUniform("in_invFrostLife", 3.5714285f);
                                        runtimeShader.setFloatUniform("in_hold", fIntBitsToFloat, fIntBitsToFloat2, fB4, f14);
                                        runtimeShader.setFloatUniform("in_layer", fIntBitsToFloat3, fIntBitsToFloat4);
                                        RuntimeShader runtimeShader2 = sf2Var.b;
                                        runtimeShader2.setFloatUniform("in_invEase", 0.33333334f);
                                        runtimeShader2.setFloatUniform("in_invFrostLife", 3.5714285f);
                                        runtimeShader2.setFloatUniform("in_hold", fIntBitsToFloat, fIntBitsToFloat2, fB4, f14);
                                        runtimeShader2.setFloatUniform("in_layer", fIntBitsToFloat3, fIntBitsToFloat4);
                                    } else {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (v66Var.l0 >> 32));
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L));
                                        RuntimeShader runtimeShader3 = sf2Var.a;
                                        runtimeShader3.setFloatUniform("in_invEase", 0.33333334f);
                                        runtimeShader3.setFloatUniform("in_invFrostLife", 3.5714285f);
                                        runtimeShader3.setFloatUniform("in_hold", 0.0f, 0.0f, 1.0f, 0.0f);
                                        runtimeShader3.setFloatUniform("in_layer", fIntBitsToFloat5, fIntBitsToFloat6);
                                        RuntimeShader runtimeShader4 = sf2Var.b;
                                        runtimeShader4.setFloatUniform("in_invEase", 0.33333334f);
                                        runtimeShader4.setFloatUniform("in_invFrostLife", 3.5714285f);
                                        runtimeShader4.setFloatUniform("in_hold", 0.0f, 0.0f, 1.0f, 0.0f);
                                        runtimeShader4.setFloatUniform("in_layer", fIntBitsToFloat5, fIntBitsToFloat6);
                                    }
                                    RuntimeShader runtimeShader5 = sf2Var.b;
                                    runtimeShader5.setFloatUniform("in_tint", ef1.i(j), ef1.h(j), ef1.f(j), 0.15f);
                                    RuntimeShader runtimeShader6 = sf2Var.a;
                                    runtimeShader6.setFloatUniform("in_rimWidth", fB2);
                                    runtimeShader6.setFloatUniform("in_shift", v66Var.n0.b() * 2.5f);
                                    runtimeShader6.setFloatUniform("in_chroma", v66Var.n0.b() * 2.0f);
                                    runtimeShader6.setFloatUniform("in_color", ef1.i(j), ef1.h(j), ef1.f(j), xu9.b(ef1.e(j), 0.0f, 1.0f));
                                    runtimeShader6.setFloatUniform("in_phase", fy6Var.o.i());
                                    runtimeShader6.setFloatUniform("in_noise", 1.0f / (v66Var.n0.b() * uf2.k));
                                    float fB5 = v66Var.n0.b() * uf2.l;
                                    runtimeShader6.setFloatUniform("in_line", fB5 < 1.0f ? 1.0f : fB5);
                                    runtimeShader6.setFloatUniform("in_sparkle", v66Var.n0.b() * 8.0f);
                                    float fB6 = v66Var.n0.b() * 0.8f;
                                    runtimeShader6.setFloatUniform("in_dot", fB6 < 1.2f ? 1.2f : fB6);
                                    float fB7 = v66Var.n0.b() * uf2.h;
                                    RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader5, "content");
                                    RenderEffect renderEffectCreateBlurEffect = sf2Var.f;
                                    if (renderEffectCreateBlurEffect == null || fB7 != sf2Var.e) {
                                        renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(fB7, fB7, Shader.TileMode.DECAL);
                                        sf2Var.f = renderEffectCreateBlurEffect;
                                        sf2Var.e = fB7;
                                        renderEffectCreateBlurEffect.getClass();
                                    }
                                    RenderEffect renderEffectCreateChainEffect = RenderEffect.createChainEffect(renderEffectCreateRuntimeShaderEffect, renderEffectCreateBlurEffect);
                                    renderEffectCreateChainEffect.getClass();
                                    RenderEffect renderEffectCreateBlendModeEffect = RenderEffect.createBlendModeEffect(sf2Var.d, renderEffectCreateChainEffect, BlendMode.SRC_OVER);
                                    renderEffectCreateBlendModeEffect.getClass();
                                    RenderEffect renderEffectCreateChainEffect2 = RenderEffect.createChainEffect(RenderEffect.createRuntimeShaderEffect(runtimeShader6, "content"), renderEffectCreateBlendModeEffect);
                                    renderEffectCreateChainEffect2.getClass();
                                    v66Var.k(new tg(renderEffectCreateChainEffect2));
                                } else {
                                    gy6 gy6Var = (gy6) df1.I(i10, tw6Var2);
                                    if (gy6Var == null) {
                                        float f15 = f13;
                                        fArr2 = fArr5;
                                        fArr3 = fArr10;
                                        i = 3;
                                        sf2Var.a(i10, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f);
                                        for (int i11 = 0; i11 < 5; i11++) {
                                            int i12 = (i10 * 5) + i11;
                                            fArr3[(i12 * 4) + 3] = f15;
                                            fArr2[i12] = f15;
                                        }
                                        fArr = fArr4;
                                    } else {
                                        i = 3;
                                        float fFloatValue2 = ((Number) gy6Var.e.e()).floatValue();
                                        fArr = fArr4;
                                        long jA3 = ay0.a(rs1Var, gy6Var.a, 1.0f);
                                        float fG = ay6.g(rs1Var, jA3);
                                        float fB8 = xu9.b(fG * 0.25f, v66Var.n0.b() * uf2.f, v66Var.n0.b() * uf2.g);
                                        float f16 = (fB8 * 2.0f) + fG;
                                        float f17 = gy6Var.d * f12;
                                        int i13 = (int) (jA3 >> 32);
                                        float fIntBitsToFloat7 = Float.intBitsToFloat(i13);
                                        int i14 = (int) (jA3 & 4294967295L);
                                        float[] fArr11 = fArr5;
                                        float fIntBitsToFloat8 = Float.intBitsToFloat(i14);
                                        float fPow = (1.0f - ((float) Math.pow(1.0f - fFloatValue2, 3.0d))) * f16;
                                        float fB9 = (1.0f - uf2.b(0.38f, 0.72f, fFloatValue2)) * uf2.b(0.0f, 0.06f, fFloatValue2) * f17;
                                        float fB10 = (1.0f - uf2.b(0.8f, 1.0f, fFloatValue2)) * f17;
                                        float fB11 = (uf2.b(1.2f, 4.0f, fMin / fB8) * 0.75f) + 0.25f;
                                        fArr2 = fArr11;
                                        fArr3 = fArr10;
                                        sf2Var.a(i10, fIntBitsToFloat7, fIntBitsToFloat8, f16, fFloatValue2, fPow, fB8, fB9, fB10, fB11);
                                        float fIntBitsToFloat9 = Float.intBitsToFloat(i13);
                                        float fIntBitsToFloat10 = Float.intBitsToFloat(i14);
                                        float fI = ef1.i(j);
                                        float fH = ef1.h(j);
                                        float f18 = ef1.f(j);
                                        float f19 = pe0Var.f;
                                        float f20 = 0.0f;
                                        float fA = uf2.a(((float) Math.floor(fIntBitsToFloat9 * 0.37f)) + f6, ((float) Math.floor(fIntBitsToFloat10 * 0.37f)) + f6);
                                        int i15 = 0;
                                        while (i15 < 5) {
                                            int i16 = (i10 * 5) + i15;
                                            float f21 = i15;
                                            float f22 = fIntBitsToFloat9;
                                            float f23 = fA;
                                            float fA2 = uf2.a((31.7f * fA) + (7.13f * f21), 1.37f);
                                            float fA3 = uf2.a((17.3f * f23) + (3.71f * f21), 8.21f);
                                            float fA4 = uf2.a((23.9f * f23) + (5.29f * f21), 4.63f);
                                            float f24 = (((0.7f * fA2) + (f21 + 0.15f)) * f19) / 5.0f;
                                            float f25 = fA3 - f6;
                                            float f26 = ((((f25 * f19) * 0.18f) * fFloatValue2) + f24) % f19;
                                            if (f26 != f20 && Math.signum(f26) != Math.signum(f19)) {
                                                f26 += f19;
                                            }
                                            int i17 = i15;
                                            float fZ = uq1.z(fA4, 0.028f, 0.024f, f19);
                                            float f27 = pe0Var.c;
                                            float f28 = pe0Var.e;
                                            float f29 = f27 - f28;
                                            float f30 = pe0Var.d - f28;
                                            float f31 = f29 * 2.0f;
                                            float f32 = f30 * 2.0f;
                                            float f33 = 1.5707964f * f28;
                                            float fMax3 = Math.max(f28, 0.001f);
                                            if (f26 < f31) {
                                                fCos = f26 - f29;
                                                f4 = -pe0Var.d;
                                                tw6Var = tw6Var2;
                                            } else {
                                                float f34 = f26 - f31;
                                                if (f34 < f33) {
                                                    tw6Var = tw6Var2;
                                                    double d = f34 / fMax3;
                                                    fCos = (pe0Var.e * ((float) Math.sin(d))) + f29;
                                                    f = -f30;
                                                    f2 = pe0Var.e;
                                                    dSin = Math.cos(d);
                                                } else {
                                                    tw6Var = tw6Var2;
                                                    float f35 = f34 - f33;
                                                    if (f35 < f32) {
                                                        f3 = pe0Var.c;
                                                        f4 = (f26 - (f31 + f33)) - f30;
                                                    } else {
                                                        if (f35 - f32 < f33) {
                                                            double d2 = (f26 - ((f31 + f33) + f32)) / fMax3;
                                                            fCos = (pe0Var.e * ((float) Math.cos(d2))) + f29;
                                                            f5 = pe0Var.e;
                                                            dCos = Math.sin(d2);
                                                        } else {
                                                            float f36 = f33 * 2.0f;
                                                            if ((f34 - f36) - f32 < f31) {
                                                                fCos = f29 - (f26 - ((f31 + f36) + f32));
                                                                f4 = pe0Var.d;
                                                            } else {
                                                                float f37 = f31 * 2.0f;
                                                                float f38 = f26 - f37;
                                                                if ((f38 - f36) - f32 < f33) {
                                                                    float f39 = -f29;
                                                                    double d3 = (f26 - ((f37 + f36) + f32)) / fMax3;
                                                                    fCos = f39 - (pe0Var.e * ((float) Math.sin(d3)));
                                                                    f5 = pe0Var.e;
                                                                    dCos = Math.cos(d3);
                                                                } else {
                                                                    float f40 = f33 * 3.0f;
                                                                    if ((f38 - f40) - f32 < f32) {
                                                                        f3 = -pe0Var.c;
                                                                        f4 = f30 - (f26 - ((f37 + f40) + f32));
                                                                    } else {
                                                                        float f41 = -f29;
                                                                        double d4 = (f26 - ((f32 * 2.0f) + (f37 + f40))) / fMax3;
                                                                        fCos = f41 - (pe0Var.e * ((float) Math.cos(d4)));
                                                                        f = -f30;
                                                                        f2 = pe0Var.e;
                                                                        dSin = Math.sin(d4);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        f4 = f30 + (f5 * ((float) dCos));
                                                    }
                                                    fCos = f3;
                                                }
                                                f4 = f - (f2 * ((float) dSin));
                                            }
                                            double d5 = (pe0Var.a + fCos) - f22;
                                            float f42 = (pe0Var.b + f4) - fIntBitsToFloat10;
                                            int i18 = i10;
                                            float f43 = fH;
                                            float fHypot = 1.0f - (((float) Math.hypot(d5, f42)) / f16);
                                            float fPow2 = (0.12f * fA4) + (fHypot <= f20 ? 2.0f : 1.0f - ((float) Math.pow(fHypot, 0.3333333432674408d)));
                                            float fMax4 = (fFloatValue2 - fPow2) / Math.max(Math.min((fA3 * 0.18f) + (0.32f + fPow2), 0.8f) - fPow2, 0.05f);
                                            float f44 = f20;
                                            float fB12 = (1.0f - uf2.b(0.3f, 1.0f, fMax4)) * uf2.b(f44, 0.22f, fMax4);
                                            if (fB12 <= 0.002f) {
                                                fArr3[(i16 * 4) + 3] = f44;
                                                fArr2[i16] = f44;
                                            } else {
                                                float fZ2 = uq1.z(fB12, 0.4f, 0.6f, (0.9f * fA2) + 0.45f);
                                                int i19 = i16 * 4;
                                                fArr[i19] = f26;
                                                int i20 = i19 + 1;
                                                fArr[i20] = 1.0f / (((0.65f * fB12) + 0.35f) * fZ);
                                                int i21 = i19 + 2;
                                                fArr[i21] = 1.0f / (Math.max(fB12, 0.02f) * fZ);
                                                int i22 = i19 + 3;
                                                fArr[i22] = 1.0f / Math.max((((fA3 * 1.3f) + f6) * fB2) * fB12, f6);
                                                double d6 = 3.1415927f * ((fFloatValue2 * 0.05f) + (0.2f * f25)) * 2.0f;
                                                float fCos2 = (float) Math.cos(d6);
                                                float fSin = ((float) Math.sin(d6)) * 0.57735f;
                                                float f45 = (1.0f - fCos2) * (((fI + f43) + f18) / 3.0f);
                                                float f46 = (0.18f * fA4) + 0.08f;
                                                float fMax5 = Math.max(((f18 - f43) * fSin) + (fI * fCos2) + f45, 0.0f);
                                                fArr3[i19] = uq1.b(1.0f, fMax5, f46, fMax5);
                                                float fMax6 = Math.max(((fI - f18) * fSin) + (f43 * fCos2) + f45, 0.0f);
                                                fArr3[i20] = uq1.b(1.0f, fMax6, f46, fMax6);
                                                float fMax7 = Math.max(((f43 - fI) * fSin) + (f18 * fCos2) + f45, 0.0f);
                                                fArr3[i21] = uq1.b(1.0f, fMax7, f46, fMax7);
                                                fArr3[i22] = fZ2;
                                                fArr2[i16] = uf2.b(0.04f, 0.3f, fB12) * fZ2;
                                            }
                                            i15 = i17 + 1;
                                            fH = f43;
                                            fA = f23;
                                            i10 = i18;
                                            fIntBitsToFloat9 = f22;
                                            tw6Var2 = tw6Var;
                                            f20 = 0.0f;
                                            f6 = 0.5f;
                                        }
                                    }
                                    i10++;
                                    tf2Var = this;
                                    fArr5 = fArr2;
                                    fArr10 = fArr3;
                                    i6 = i;
                                    fArr4 = fArr;
                                    tw6Var2 = tw6Var2;
                                    f13 = 0.0f;
                                    f6 = 0.5f;
                                }
                            }
                        } else {
                            int i23 = i4 * 2;
                            float f47 = fArr9[i23];
                            float f48 = fArr9[i23 + 1];
                            float f49 = fArr9[i23 + 2];
                            float f50 = fArr9[i23 + 3];
                            float f51 = f49 - f47;
                            float f52 = f50 - f48;
                            int i24 = i4;
                            float f53 = (f52 * f52) + (f51 * f51);
                            if (f53 > 1.0E-12f) {
                                int i25 = i5 * 4;
                                fArr8[i25] = f47;
                                fArr8[i25 + 1] = f48;
                                fArr8[i25 + 2] = f49;
                                fArr8[i25 + 3] = f50;
                                fArr7[i5] = 1.0f / Math.max(f53, 1.0E-6f);
                                i5++;
                            }
                            i4 = i24 + 1;
                        }
                    }
                }
                break;
            default:
                lj ljVar = (lj) obj4;
                lj ljVar2 = (lj) obj3;
                lj ljVar3 = (lj) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fFloatValue3 = ((Number) ((lj) obj5).e()).floatValue();
                if (fFloatValue3 >= 0.01f) {
                    float fC = lj2Var.C(rk3.u);
                    float fFloatValue4 = ((Number) ljVar.e()).floatValue();
                    float fIntBitsToFloat11 = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) * fFloatValue4;
                    float fFloatValue5 = (((fFloatValue4 - 1.0f) * 0.5f) + 1.0f) * ((Number) ljVar2.e()).floatValue();
                    lj2.K(lj2Var, tf2Var.V, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fIntBitsToFloat11) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(((((Number) ljVar2.e()).floatValue() - fFloatValue5) / 2.0f) + ((Number) ljVar3.e()).floatValue())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat11)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue5)) & 4294967295L), (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L), null, fFloatValue3, 208);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ tf2(fy6 fy6Var, x83 x83Var, x83 x83Var2, sf2 sf2Var, long j) {
        this.W = fy6Var;
        this.X = x83Var;
        this.Y = x83Var2;
        this.Z = sf2Var;
        this.V = j;
    }
}
