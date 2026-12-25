package defpackage;

import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n01 {
    public static final String[] a;
    public static final long b;
    public static final ns1 c;
    public static final String d;

    static {
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = kq5.n("in_w", i);
        }
        a = strArr;
        b = 4000L;
        c = new ns1(0.05f, 0.7f, 0.1f, 1.0f);
        d = uq1.k(ok7.b(), (String) ok7.p.getValue());
    }

    public static final void a(lj2 lj2Var, lw7 lw7Var, zf zfVar, rs1 rs1Var, long j, float f, float f2, float[] fArr) {
        int i;
        int i2 = lw7Var.e;
        x16 x16VarA = pt0.a(rs1Var);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (x16VarA.c() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (x16VarA.c() & 4294967295L));
        int i3 = 0;
        while (i3 < 3) {
            int i4 = i3 * 4;
            float f3 = fArr[i4];
            float f4 = fArr[i4 + 1];
            float f5 = fArr[i4 + 2];
            float f6 = fArr[i4 + 3];
            if (f4 <= 0.002f || f3 <= 0.5f) {
                i = i3;
            } else {
                float f7 = (0.6f * f2) + f6;
                zfVar.k();
                int i5 = 0;
                while (i5 < i2) {
                    int i6 = i3;
                    float fAtan2 = (float) Math.atan2(lw7Var.g[i5] - fIntBitsToFloat2, lw7Var.f[i5] - fIntBitsToFloat);
                    float fSin = f3 - (((((float) Math.sin((f6 * 3.0f) + ((0.7f * f7) + (fAtan2 * 2.0f)))) * 0.15f) + ((((float) Math.sin((f6 * 2.0f) + ((5.0f * fAtan2) - (1.1f * f7)))) * 0.3f) + (((float) Math.sin((1.6f * f7) + (fAtan2 * 3.0f))) * 0.55f))) * f5);
                    if (fSin < 0.0f) {
                        fSin = 0.0f;
                    }
                    float f8 = (lw7Var.h[i5] * fSin) + lw7Var.f[i5];
                    float f9 = (lw7Var.i[i5] * fSin) + lw7Var.g[i5];
                    if (i5 == 0) {
                        zfVar.i(f8, f9);
                    } else {
                        zfVar.h(f8, f9);
                    }
                    i5++;
                    i3 = i6;
                }
                i = i3;
                zfVar.e();
                lj2.G0(lj2Var, zfVar, j, f4 * f, null, 56);
            }
            i3 = i + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0071  */
    public static final boolean b(float[] fArr, float f, boolean z, float f2, float f3) {
        float fC;
        float fC2;
        boolean z2 = false;
        for (int i = 0; i < 3; i++) {
            float f4 = 0.0f;
            if (!z) {
                float f5 = (f - (i * 0.7f)) / 2.6f;
                if (f5 <= 0.0f || f5 >= 1.0f) {
                    fC2 = 0.0f;
                    fC = 0.0f;
                } else {
                    float fPow = (float) Math.pow(0.6200000047683716d, i);
                    float fA = c.a(f5) * f2 * fPow;
                    fC = (1.0f - c(0.3f, 1.0f, f5)) * c(0.0f, 0.08f, f5) * 0.32f;
                    fC2 = ((c(0.0f, 0.6f, f5) * 0.75f) + 0.25f) * fPow * f3;
                    f4 = fA;
                }
            } else if (i == 0) {
                fC = (1.0f - c(0.8f, 1.2f, f)) * c(0.0f, 0.3f, f) * 0.32f;
                fC2 = 0.0f;
                f4 = 0.6f * f2;
            } else {
                fC2 = 0.0f;
                fC = 0.0f;
            }
            int i2 = i * 4;
            fArr[i2] = f4;
            fArr[i2 + 1] = fC;
            fArr[i2 + 2] = fC2;
            fArr[i2 + 3] = i * 1.9f;
            if (fC > 0.002f && f4 > 0.5f) {
                z2 = true;
            }
        }
        return z2;
    }

    public static final float c(float f, float f2, float f3) {
        float fB = xu9.b((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return j33.a(fB, 2.0f, 3.0f, fB * fB);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:119:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x0305  */
    /* JADX WARN: Code duplicated, block: B:123:0x030f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0332  */
    /* JADX WARN: Code duplicated, block: B:133:0x0334  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:98:0x0276  */
    public static final lu4 d(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        int i3;
        kw7 kw7Var;
        float[] fArr;
        lj ljVar;
        boolean z2;
        fi5 fi5Var;
        int i4;
        boolean z3;
        boolean zC;
        Object objO;
        Object objO2;
        Object y80Var;
        RuntimeShader runtimeShaderA;
        boolean zF;
        Object objO3;
        go6 go6Var;
        Object objO4;
        lw7 lw7Var;
        Object objO5;
        zf zfVar;
        Object objO6;
        float[] fArr2;
        lj ljVar2;
        boolean z4;
        boolean zH;
        Object objO7;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        boolean z5 = (i2 & 8) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        oy4 oy4VarN2 = a5a.n(x83Var, ra3Var);
        float fB = ((dc2) ra3Var.j(ol1.h)).b();
        Object objO8 = ra3Var.O();
        Object obj = wk1.a;
        if (objO8 == obj) {
            objO8 = a5a.k(vz0.e(j, true));
            ra3Var.k0(objO8);
        }
        oy4 oy4Var = (oy4) objO8;
        Object objO9 = ra3Var.O();
        if (objO9 == obj) {
            objO9 = pk4.a(0.0f);
            ra3Var.k0(objO9);
        }
        lj ljVar3 = (lj) objO9;
        Object objO10 = ra3Var.O();
        if (objO10 == obj) {
            objO10 = j33.g(0.0f, ra3Var);
        }
        fi5 fi5Var2 = (fi5) objO10;
        Object objO11 = ra3Var.O();
        if (objO11 == obj) {
            objO11 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO11);
        }
        oy4 oy4Var2 = (oy4) objO11;
        Object objO12 = ra3Var.O();
        Object obj2 = objO12;
        if (objO12 == obj) {
            kw7 kw7Var2 = new kw7();
            kw7Var2.a = -1L;
            ra3Var.k0(kw7Var2);
            obj2 = kw7Var2;
        }
        kw7 kw7Var3 = (kw7) obj2;
        Object objO13 = ra3Var.O();
        if (objO13 == obj) {
            objO13 = j33.g(1.0f, ra3Var);
        }
        fi5 fi5Var3 = (fi5) objO13;
        Object objO14 = ra3Var.O();
        if (objO14 == obj) {
            objO14 = new zh3(260);
            ra3Var.k0(objO14);
        }
        zh3 zh3Var = (zh3) objO14;
        Object objO15 = ra3Var.O();
        if (objO15 == obj) {
            objO15 = new hi5(0L);
            ra3Var.k0(objO15);
        }
        hi5 hi5Var = (hi5) objO15;
        Object objO16 = ra3Var.O();
        if (objO16 == obj) {
            objO16 = new float[3];
            ra3Var.k0(objO16);
        }
        float[] fArr3 = (float[]) objO16;
        Object objO17 = ra3Var.O();
        if (objO17 == obj) {
            objO17 = vu9.b(System.nanoTime());
            ra3Var.k0(objO17);
        }
        rz5 rz5Var = (rz5) objO17;
        Object objO18 = ra3Var.O();
        if (objO18 == obj) {
            objO18 = new float[6];
            ra3Var.k0(objO18);
        }
        float[] fArr4 = (float[]) objO18;
        Object objO19 = ra3Var.O();
        if (objO19 == obj) {
            objO19 = new float[12];
            ra3Var.k0(objO19);
        }
        float[] fArr5 = (float[]) objO19;
        Object objO20 = ra3Var.O();
        if (objO20 == obj) {
            objO20 = new float[12];
            ra3Var.k0(objO20);
        }
        float[] fArr6 = (float[]) objO20;
        Boolean boolValueOf = Boolean.valueOf(z5);
        int i5 = (57344 & i) ^ 24576;
        boolean zH2 = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar3) | ra3Var.f(oy4VarN) | ((i5 > 16384 && ra3Var.g(z5)) || (i & 24576) == 16384) | ra3Var.h(kw7Var3) | ra3Var.h(fArr3);
        Object objO21 = ra3Var.O();
        if (zH2 || objO21 == obj) {
            i3 = i5;
            kw7Var = kw7Var3;
            fArr = fArr3;
            boolean z6 = z5;
            Object l01Var = new l01(t13Var, ljVar3, z6, kw7Var, fArr, oy4Var2, oy4VarN, oy4Var, fi5Var3, fi5Var2, null);
            ljVar = ljVar3;
            z2 = z6;
            fi5Var = fi5Var2;
            ra3Var.k0(l01Var);
            objO21 = l01Var;
        } else {
            kw7Var = kw7Var3;
            i3 = i5;
            fi5Var = fi5Var2;
            z2 = z5;
            fArr = fArr3;
            ljVar = ljVar3;
        }
        f79.d(t13Var, boolValueOf, (n93) objO21, ra3Var);
        boolean zH3 = ra3Var.h(ljVar) | ra3Var.h(zh3Var) | ra3Var.h(kw7Var) | ra3Var.f(oy4VarN2);
        int i6 = i3;
        if (i6 <= 16384 || !ra3Var.g(z2)) {
            i4 = i;
            if ((i4 & 24576) != 16384) {
                z3 = false;
            }
            boolean z7 = zH3 | z3;
            int i7 = (458752 & i4) ^ 196608;
            zC = z7 | ((i7 <= 131072 && ra3Var.c(34.0f)) || (i4 & 196608) == 131072) | ra3Var.c(fB) | ra3Var.h(fArr5) | ra3Var.h(fArr6) | ra3Var.h(fArr) | ((((i4 & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(110.0f)) || (i4 & 12582912) == 8388608) | ra3Var.h(rz5Var) | ra3Var.h(fArr4);
            objO = ra3Var.O();
            if (zC || objO == obj) {
                objO = new gu0(ljVar, zh3Var, oy4Var2, kw7Var, z2, fB, fArr5, fArr6, fArr, fi5Var3, fi5Var, oy4VarN2, rz5Var, fArr4, hi5Var, (rp1) null);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            objO2 = ra3Var.O();
            y80Var = null;
            if (objO2 == obj) {
                if (Build.VERSION.SDK_INT >= 33) {
                    vl2.g();
                    objO2 = vl2.b(d);
                } else {
                    objO2 = null;
                }
                ra3Var.k0(objO2);
            }
            runtimeShaderA = vl2.a(objO2);
            zF = ra3Var.f(runtimeShaderA);
            objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                if (Build.VERSION.SDK_INT >= 33 && runtimeShaderA != null) {
                    y80Var = new y80(runtimeShaderA);
                }
                ra3Var.k0(y80Var);
                objO3 = y80Var;
            }
            go6Var = (go6) objO3;
            objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = new lw7();
                ra3Var.k0(objO4);
            }
            lw7Var = (lw7) objO4;
            objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = bg.a();
                ra3Var.k0(objO5);
            }
            zfVar = (zf) objO5;
            objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = new float[12];
                ra3Var.k0(objO6);
            }
            fArr2 = (float[]) objO6;
            boolean zH4 = ra3Var.h(ljVar);
            ljVar2 = ljVar;
            if (((i4 & 112) ^ 48) <= 32 && ra3Var.f(x83Var)) {
                z4 = true;
            } else if ((i4 & 48) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            zH = ((i6 <= 16384 && ra3Var.g(z2)) || (i4 & 24576) == 16384) | zH4 | z4 | ra3Var.h(zh3Var) | ra3Var.h(fArr2) | ((i7 <= 131072 && ra3Var.c(34.0f)) || (i4 & 196608) == 131072) | ((((3670016 & i4) ^ 1572864) <= 1048576 && ra3Var.c(6.0f)) || (i4 & 1572864) == 1048576) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(lw7Var) | ra3Var.h(zfVar);
            objO7 = ra3Var.O();
            if (zH || objO7 == obj) {
                Object ss0Var = new ss0(ljVar2, x83Var, zh3Var, fArr2, z2, runtimeShaderA, go6Var, lw7Var, hi5Var, fi5Var, oy4Var, zfVar);
                ra3Var.k0(ss0Var);
                objO7 = ss0Var;
            }
            return d79.b(lu4Var, (z83) objO7);
        }
        i4 = i;
        z3 = true;
        boolean z8 = zH3 | z3;
        int i8 = (458752 & i4) ^ 196608;
        zC = z8 | ((i8 <= 131072 && ra3Var.c(34.0f)) || (i4 & 196608) == 131072) | ra3Var.c(fB) | ra3Var.h(fArr5) | ra3Var.h(fArr6) | ra3Var.h(fArr) | ((((i4 & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(110.0f)) || (i4 & 12582912) == 8388608) | ra3Var.h(rz5Var) | ra3Var.h(fArr4);
        objO = ra3Var.O();
        if (zC) {
            objO = new gu0(ljVar, zh3Var, oy4Var2, kw7Var, z2, fB, fArr5, fArr6, fArr, fi5Var3, fi5Var, oy4VarN2, rz5Var, fArr4, hi5Var, (rp1) null);
            ra3Var.k0(objO);
        } else {
            objO = new gu0(ljVar, zh3Var, oy4Var2, kw7Var, z2, fB, fArr5, fArr6, fArr, fi5Var3, fi5Var, oy4VarN2, rz5Var, fArr4, hi5Var, (rp1) null);
            ra3Var.k0(objO);
        }
        f79.c((n93) objO, ra3Var, mm7.a);
        objO2 = ra3Var.O();
        y80Var = null;
        if (objO2 == obj) {
            if (Build.VERSION.SDK_INT >= 33) {
                vl2.g();
                objO2 = vl2.b(d);
            } else {
                objO2 = null;
            }
            ra3Var.k0(objO2);
        }
        runtimeShaderA = vl2.a(objO2);
        zF = ra3Var.f(runtimeShaderA);
        objO3 = ra3Var.O();
        if (zF) {
            if (Build.VERSION.SDK_INT >= 33) {
                y80Var = new y80(runtimeShaderA);
            }
            ra3Var.k0(y80Var);
            objO3 = y80Var;
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                y80Var = new y80(runtimeShaderA);
            }
            ra3Var.k0(y80Var);
            objO3 = y80Var;
        }
        go6Var = (go6) objO3;
        objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = new lw7();
            ra3Var.k0(objO4);
        }
        lw7Var = (lw7) objO4;
        objO5 = ra3Var.O();
        if (objO5 == obj) {
            objO5 = bg.a();
            ra3Var.k0(objO5);
        }
        zfVar = (zf) objO5;
        objO6 = ra3Var.O();
        if (objO6 == obj) {
            objO6 = new float[12];
            ra3Var.k0(objO6);
        }
        fArr2 = (float[]) objO6;
        boolean zH5 = ra3Var.h(ljVar);
        ljVar2 = ljVar;
        if (((i4 & 112) ^ 48) <= 32) {
        }
        if ((i4 & 48) == 32) {
            z4 = true;
        } else {
            z4 = false;
        }
        zH = ((i6 <= 16384 && ra3Var.g(z2)) || (i4 & 24576) == 16384) | zH5 | z4 | ra3Var.h(zh3Var) | ra3Var.h(fArr2) | ((i8 <= 131072 && ra3Var.c(34.0f)) || (i4 & 196608) == 131072) | ((((3670016 & i4) ^ 1572864) <= 1048576 && ra3Var.c(6.0f)) || (i4 & 1572864) == 1048576) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(lw7Var) | ra3Var.h(zfVar);
        objO7 = ra3Var.O();
        if (zH) {
            Object ss0Var2 = new ss0(ljVar2, x83Var, zh3Var, fArr2, z2, runtimeShaderA, go6Var, lw7Var, hi5Var, fi5Var, oy4Var, zfVar);
            ra3Var.k0(ss0Var2);
            objO7 = ss0Var2;
        } else {
            Object ss0Var3 = new ss0(ljVar2, x83Var, zh3Var, fArr2, z2, runtimeShaderA, go6Var, lw7Var, hi5Var, fi5Var, oy4Var, zfVar);
            ra3Var.k0(ss0Var3);
            objO7 = ss0Var3;
        }
        return d79.b(lu4Var, (z83) objO7);
    }
}
