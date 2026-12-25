package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r60 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;

    public /* synthetic */ r60(int i, float f) {
        this.U = i;
        this.V = f;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        float f;
        ch5 ch5Var;
        int i = this.U;
        float f2 = 1.0f;
        float f3 = 0.0f;
        mm7 mm7Var = mm7.a;
        float f4 = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                float fC = z6a.c(v66Var, f4);
                float fD = z6a.d(v66Var, f4);
                v66Var.s(fD == 0.0f ? 1.0f : fC / fD);
                v66Var.D(hz4.b(0.5f, 0.0f));
                return mm7Var;
            case 1:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.c(f4);
                return mm7Var;
            case 2:
                gp0 gp0Var = (gp0) obj;
                gp0Var.getClass();
                return gp0.a(gp0Var, 0L, false, 0.0f, false, xu9.b(f4, 0.5f, 3.0f), 0L, false, 0.0f, false, 0L, false, 0.0f, null, false, false, false, false, false, 262127);
            case 3:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                if (f4 > 0.0f) {
                    v66Var3.k(new y40(f4, f4, 3));
                } else {
                    v66Var3.k(null);
                }
                return mm7Var;
            case 4:
                v66 v66Var4 = (v66) obj;
                v66Var4.getClass();
                v66Var4.c(f4);
                v66Var4.j(1);
                return mm7Var;
            case 5:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                cm0 cm0Var = w64Var.U;
                w64Var.a();
                float fB = xu9.b(1.0f, 0.0f, 1.0f);
                if (fB != 0.0f) {
                    lj2.x0(w64Var, ef1.b(1.0f - (0.25f * fB), ef1.b), 0L, 0L, 0.0f, null, 6, 62);
                    float fB2 = xu9.b(f4, 0.0f, 1.0f);
                    float f5 = 2.0f;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) * fB2)) & 4294967295L);
                    float fMax = Math.max(fB2, 1.0f - fB2) * Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) * 0.89f;
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (cm0Var.d() >> 32)) / 2.0f) * 0.89f;
                    if (fMax > 0.0f && fIntBitsToFloat > 0.0f) {
                        float f6 = fIntBitsToFloat / fMax;
                        float fB3 = xu9.b(0.3f, 0.0f, 0.95f);
                        ch5[] ch5VarArr = new ch5[14];
                        int i2 = 0;
                        while (i2 < 14) {
                            if (i2 == 0) {
                                f = f2;
                                ch5Var = new ch5(Float.valueOf(f3), new ef1(ef1.b));
                            } else {
                                f = f2;
                                float f7 = (i2 - 1) / 12.0f;
                                ch5Var = new ch5(Float.valueOf(((f - fB3) * f7) + fB3), new ef1(ef1.b(f - ((f * fB) * j33.a(f7, f5, 3.0f, f7 * f7)), ef1.b)));
                            }
                            ch5VarArr[i2] = ch5Var;
                            i2++;
                            f6 = f6;
                            f3 = f3;
                            mm7Var = mm7Var;
                            f2 = f;
                            f5 = 2.0f;
                        }
                        float f8 = f2;
                        float f9 = f3;
                        mm7 mm7Var2 = mm7Var;
                        float f10 = f6;
                        lz5 lz5VarV = k6a.v((ch5[]) Arrays.copyOf(ch5VarArr, 14), jFloatToRawIntBits, fMax);
                        ic1 ic1Var = cm0Var.V;
                        long jY = ic1Var.y();
                        ic1Var.q().m();
                        try {
                            ((i36) ic1Var.V).S(f10, f8, jFloatToRawIntBits);
                            int i3 = (int) (jFloatToRawIntBits >> 32);
                            lj2.h0(w64Var, lz5VarV, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) - (Float.intBitsToFloat(i3) / f10))) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() >> 32)) / f10)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)))) & 4294967295L), 0.0f, null, 6, 56);
                            return mm7Var2;
                        } finally {
                            uq1.r(ic1Var, jY);
                        }
                    }
                }
                return mm7Var;
            case 6:
                v66 v66Var5 = (v66) obj;
                v66Var5.getClass();
                v66Var5.r(f4);
                v66Var5.s(f4);
                v66Var5.D(hz4.b(0.0f, 0.0f));
                return mm7Var;
            case 7:
                vd6 vd6Var = (vd6) obj;
                vd6Var.getClass();
                return vd6.b(vd6Var, null, false, 0, 0, null, 0, 0, 0, 0, this.V, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217215);
            case 8:
                vd6 vd6Var2 = (vd6) obj;
                vd6Var2.getClass();
                return vd6.b(vd6Var2, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, this.V, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134216703);
            case 9:
                vd6 vd6Var3 = (vd6) obj;
                vd6Var3.getClass();
                return vd6.b(vd6Var3, null, false, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, this.V, null, false, null, null, false, null, null, false, false, false, null, null, 134201343);
            case 10:
                v66 v66Var6 = (v66) obj;
                v66Var6.getClass();
                v66Var6.r(f4);
                v66Var6.s(f4);
                return mm7Var;
            default:
                v66 v66Var7 = (v66) obj;
                v66Var7.getClass();
                v66Var7.r(f4);
                v66Var7.s(f4);
                return mm7Var;
        }
    }
}
