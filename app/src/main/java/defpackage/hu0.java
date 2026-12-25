package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hu0 {
    public static final String[] a;
    public static final String b;
    public static final ns1 c;

    static {
        String[] strArr = new String[3];
        for (int i = 0; i < 3; i++) {
            strArr[i] = kq5.n("in_wave", i);
        }
        a = strArr;
        b = uq1.k(ok7.b(), (String) ok7.n.getValue());
        c = new ns1(0.2f, 0.0f, 0.0f, 1.0f);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0223  */
    /* JADX WARN: Code duplicated, block: B:118:0x028c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0292 A[PHI: r12
      0x0292: PHI (r12v17 int) = (r12v14 int), (r12v19 int) binds: [B:119:0x0290, B:117:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02af  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:148:0x031e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0320  */
    /* JADX WARN: Code duplicated, block: B:154:0x035c  */
    /* JADX WARN: Code duplicated, block: B:157:0x036f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0373  */
    /* JADX WARN: Code duplicated, block: B:160:0x037d  */
    /* JADX WARN: Code duplicated, block: B:164:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0391  */
    /* JADX WARN: Code duplicated, block: B:167:0x0395 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:169:0x039d  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:176:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:179:0x03ca A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:182:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:186:0x03df  */
    /* JADX WARN: Code duplicated, block: B:188:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:194:0x0403  */
    /* JADX WARN: Code duplicated, block: B:196:0x0409  */
    /* JADX WARN: Code duplicated, block: B:202:0x0416  */
    /* JADX WARN: Code duplicated, block: B:204:0x041d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0439 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x043b  */
    public static final lu4 a(lu4 lu4Var, final x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        Object obj;
        boolean z2;
        lj ljVar;
        boolean z3;
        boolean zH;
        Object at0Var;
        oy4 oy4Var;
        int i3;
        t13 t13Var2;
        lj ljVar2;
        boolean z4;
        int i4;
        int i5;
        boolean z5;
        boolean zC;
        Object gu0Var;
        final zh3 zh3Var;
        Object objO;
        final kz5 kz5Var;
        Object objO2;
        final RuntimeShader runtimeShaderA;
        boolean zF;
        Object objO3;
        final go6 go6Var;
        Object objO4;
        final float[] fArr;
        final lj ljVar3;
        boolean z6;
        final float f;
        boolean zC2;
        Object objO5;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        ns1 ns1Var = mn1.a;
        boolean z7 = (i2 & 16) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        oy4 oy4VarN2 = a5a.n(x83Var, ra3Var);
        float fB = ((dc2) ra3Var.j(ol1.h)).b();
        Object objO6 = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO6 == obj2) {
            objO6 = a5a.k(vz0.e(j, true));
            ra3Var.k0(objO6);
        }
        final oy4 oy4Var2 = (oy4) objO6;
        Object objO7 = ra3Var.O();
        if (objO7 == obj2) {
            objO7 = pk4.a(0.0f);
            ra3Var.k0(objO7);
        }
        lj ljVar4 = (lj) objO7;
        Object objO8 = ra3Var.O();
        if (objO8 == obj2) {
            objO8 = j33.g(0.0f, ra3Var);
        }
        final fi5 fi5Var = (fi5) objO8;
        Object objO9 = ra3Var.O();
        if (objO9 == obj2) {
            objO9 = new zh3(320);
            ra3Var.k0(objO9);
        }
        zh3 zh3Var2 = (zh3) objO9;
        Object objO10 = ra3Var.O();
        if (objO10 == obj2) {
            objO10 = new hi5(0L);
            ra3Var.k0(objO10);
        }
        final hi5 hi5Var = (hi5) objO10;
        int i6 = (3670016 & i) ^ 1572864;
        boolean z8 = (i6 > 1048576 && ra3Var.d(3)) || (i & 1572864) == 1048576;
        Object objO11 = ra3Var.O();
        if (z8 || objO11 == obj2) {
            objO11 = new float[3];
            ra3Var.k0(objO11);
        }
        float[] fArr2 = (float[]) objO11;
        Object objO12 = ra3Var.O();
        if (objO12 == obj2) {
            objO12 = vu9.b(System.nanoTime());
            ra3Var.k0(objO12);
        }
        rz5 rz5Var = (rz5) objO12;
        Object objO13 = ra3Var.O();
        if (objO13 == obj2) {
            objO13 = new float[6];
            ra3Var.k0(objO13);
        }
        float[] fArr3 = (float[]) objO13;
        Object objO14 = ra3Var.O();
        if (objO14 == obj2) {
            objO14 = new float[4];
            ra3Var.k0(objO14);
        }
        float[] fArr4 = (float[]) objO14;
        Object objO15 = ra3Var.O();
        if (objO15 == obj2) {
            objO15 = new float[4];
            ra3Var.k0(objO15);
        }
        float[] fArr5 = (float[]) objO15;
        Object objO16 = ra3Var.O();
        if (objO16 == obj2) {
            objO16 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO16);
        }
        oy4 oy4Var3 = (oy4) objO16;
        Object objO17 = ra3Var.O();
        if (objO17 == obj2) {
            jz5 jz5Var = new jz5();
            jz5Var.a = -1L;
            ra3Var.k0(jz5Var);
            obj = jz5Var;
        } else {
            obj = objO17;
        }
        jz5 jz5Var2 = (jz5) obj;
        Object objO18 = ra3Var.O();
        if (objO18 == obj2) {
            objO18 = j33.g(1.0f, ra3Var);
        }
        fi5 fi5Var2 = (fi5) objO18;
        Boolean boolValueOf = Boolean.valueOf(z7);
        boolean zH2 = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar4) | ra3Var.f(oy4VarN);
        int i7 = (458752 & i) ^ 196608;
        if (i7 > 131072) {
            z2 = z7;
            if (ra3Var.g(z2)) {
                ljVar = ljVar4;
            }
            int i8 = (29360128 & i) ^ 12582912;
            z3 = z2;
            zH = ((((i & 234881024) ^ 100663296) <= 67108864 && ra3Var.e(0L)) || (i & 100663296) == 67108864) | z | zH2 | ((i6 <= 1048576 && ra3Var.d(3)) || (i & 1572864) == 1048576) | ((i8 <= 8388608 && ra3Var.e(540L)) || (i & 12582912) == 8388608) | ra3Var.h(jz5Var2) | ra3Var.h(fArr2);
            Object objO19 = ra3Var.O();
            if (!zH || objO19 == obj2) {
                oy4Var = oy4Var3;
                i3 = 131072;
                t13Var2 = t13Var;
                ljVar2 = ljVar;
                at0Var = new at0(t13Var2, ljVar2, z3, jz5Var2, fArr2, oy4Var, oy4VarN, oy4Var2, fi5Var2, (rp1) null);
                z4 = z3;
                ra3Var.k0(at0Var);
            } else {
                at0Var = objO19;
                oy4Var = oy4Var3;
                z4 = z3;
                i3 = 131072;
                t13Var2 = t13Var;
                ljVar2 = ljVar;
            }
            f79.d(t13Var2, boolValueOf, (n93) at0Var, ra3Var);
            boolean zH3 = ra3Var.h(ljVar2) | ra3Var.h(zh3Var2) | ra3Var.h(jz5Var2) | ra3Var.f(oy4VarN2) | ((i7 <= i3 && ra3Var.g(z4)) || (i & 196608) == i3);
            i4 = (i & 57344) ^ 24576;
            if (i4 > 16384 || !ra3Var.c(40.0f)) {
                i5 = i;
                if ((i5 & 24576) != 16384) {
                    z5 = false;
                }
                zC = ((((i5 & 1879048192) ^ 805306368) <= 536870912 && ra3Var.c(130.0f)) || (i5 & 805306368) == 536870912) | zH3 | z5 | ra3Var.c(fB) | ((i8 <= 8388608 && ra3Var.e(540L)) || (i5 & 12582912) == 8388608) | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.h(fArr4) | ra3Var.h(fArr2) | ra3Var.h(fArr5) | ra3Var.h(rz5Var) | ra3Var.h(fArr3);
                Object objO20 = ra3Var.O();
                if (!zC || objO20 == obj2) {
                    gu0Var = new gu0(ljVar2, zh3Var2, oy4Var, jz5Var2, z4, fB, fArr4, fArr2, fArr5, rz5Var, fArr3, fi5Var2, fi5Var, oy4VarN2, hi5Var, (rp1) null);
                    zh3Var = zh3Var2;
                    ra3Var.k0(gu0Var);
                } else {
                    gu0Var = objO20;
                    zh3Var = zh3Var2;
                }
                f79.c((n93) gu0Var, ra3Var, mm7.a);
                objO = ra3Var.O();
                if (objO == obj2) {
                    objO = new kz5();
                    ra3Var.k0(objO);
                }
                kz5Var = (kz5) objO;
                objO2 = ra3Var.O();
                if (objO2 == obj2) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        vl2.g();
                        objO2 = vl2.b(b);
                    } else {
                        objO2 = null;
                    }
                    ra3Var.k0(objO2);
                }
                runtimeShaderA = vl2.a(objO2);
                zF = ra3Var.f(runtimeShaderA);
                objO3 = ra3Var.O();
                if (zF || objO3 == obj2) {
                    if (Build.VERSION.SDK_INT >= 33 || runtimeShaderA == null) {
                        objO3 = null;
                    } else {
                        objO3 = new y80(runtimeShaderA);
                    }
                    ra3Var.k0(objO3);
                }
                go6Var = (go6) objO3;
                objO4 = ra3Var.O();
                if (objO4 == obj2) {
                    objO4 = new float[4];
                    ra3Var.k0(objO4);
                }
                fArr = (float[]) objO4;
                boolean zH4 = ra3Var.h(ljVar2);
                ljVar3 = ljVar2;
                if (((i5 & 112) ^ 48) <= 32 && ra3Var.f(x83Var)) {
                    z6 = true;
                } else if ((i5 & 48) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zH5 = zH4 | z6 | ra3Var.h(zh3Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(fArr);
                f = 0.54f;
                zC2 = ((i7 <= 131072 && ra3Var.g(z4)) || (i5 & 196608) == 131072) | zH5 | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.c(0.54f) | ra3Var.h(kz5Var);
                objO5 = ra3Var.O();
                if (zC2 || objO5 == obj2) {
                    final boolean z9 = z4;
                    Object obj3 = new z83() { // from class: cu0
                        /* JADX WARN: Code duplicated, block: B:52:0x016d  */
                        @Override // defpackage.z83
                        public final Object n(Object obj4) {
                            lj2 lj2Var;
                            rs1 rs1Var;
                            float f2;
                            zh3 zh3Var3;
                            int i9;
                            float f3;
                            int i10;
                            long j2;
                            go6 go6Var2;
                            float fB2;
                            go6 go6Var3;
                            float f4;
                            RuntimeShader runtimeShader = runtimeShaderA;
                            lj2 lj2Var2 = (lj2) obj4;
                            lj2Var2.getClass();
                            hi5Var.i();
                            float fFloatValue = ((Number) ljVar3.e()).floatValue();
                            rs1 rs1Var2 = (rs1) x83Var.c();
                            if (pt0.e(rs1Var2)) {
                                zh3 zh3Var4 = zh3Var;
                                if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                                    float fC = lj2Var2.C(40.0f);
                                    if (fC > 0.0f) {
                                        oy4 oy4Var4 = oy4Var2;
                                        if (fFloatValue > 0.001f) {
                                            int i11 = Build.VERSION.SDK_INT;
                                            boolean z10 = z9;
                                            float f5 = f;
                                            float f6 = 0.0f;
                                            fi5 fi5Var3 = fi5Var;
                                            float f7 = 1.0f;
                                            if (i11 < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var2)) {
                                                lj2Var = lj2Var2;
                                                float f8 = 1.0f;
                                                rs1Var = rs1Var2;
                                                int i12 = 0;
                                                tx6 tx6Var = (tx6) oy4Var4.getValue();
                                                float fI = fi5Var3.i();
                                                Canvas canvasA = zb.a(lj2Var.J().q());
                                                zf zfVarA = rs1Var.a();
                                                if (!(zfVarA instanceof zf)) {
                                                    b66.o("Unable to obtain android.graphics.Path");
                                                    return null;
                                                }
                                                Path path = zfVarA.a;
                                                x16 x16VarA = pt0.a(rs1Var);
                                                if (x16VarA.c - x16VarA.a <= 0.0f || x16VarA.d - x16VarA.b <= 0.0f) {
                                                    lj2Var = lj2Var;
                                                } else {
                                                    long j3 = tx6Var.a;
                                                    long j4 = tx6Var.d;
                                                    int iJ = hw4.j(j3);
                                                    int iJ2 = hw4.j(hw4.h(j3, j4, 0.35f));
                                                    int iJ3 = hw4.j(hw4.h(j3, j4, 0.6f));
                                                    long jH = hw4.h(j3, j4, 0.18f);
                                                    int iSave = canvasA.save();
                                                    canvasA.clipOutPath(path);
                                                    kz5 kz5Var2 = kz5Var;
                                                    float f9 = 0.4f;
                                                    if (!z10) {
                                                        Paint paint = kz5Var2.c;
                                                        paint.setColor(iJ);
                                                        int i13 = 0;
                                                        while (i13 < 3) {
                                                            float fC2 = (fI - (i13 * f5)) / hu0.c(i13);
                                                            zh3 zh3Var5 = zh3Var4;
                                                            if (fC2 <= 0.0f || fC2 >= f8) {
                                                                iJ3 = iJ3;
                                                                i9 = iSave;
                                                                iJ2 = iJ2;
                                                                f3 = fC;
                                                                i10 = i13;
                                                                j2 = jH;
                                                            } else {
                                                                f3 = fC;
                                                                float fB3 = hu0.b(0.0f, 0.2f, fC2);
                                                                float fB4 = f8 - hu0.b(0.21f, 0.62f, fC2);
                                                                i9 = iSave;
                                                                float fB5 = (f8 - (hu0.b(0.15f, 0.41f, fC2) * f9)) * fB3 * fB4;
                                                                if (fB5 > 0.002f) {
                                                                    Canvas canvas = canvasA;
                                                                    double d = i13;
                                                                    long j5 = jH;
                                                                    i10 = i13;
                                                                    float fPow = (float) Math.pow(0.699999988079071d, d);
                                                                    float fA = hu0.c.a(fC2) * f3 * fPow;
                                                                    float fZ = uq1.z(fB4, 0.5f, 0.5f, j33.a(fC2, 0.25f, 0.75f, f3 * fPow));
                                                                    if (fZ > fA) {
                                                                        fZ = fA;
                                                                    }
                                                                    if (fZ >= 0.5f) {
                                                                        float f10 = fA - fZ;
                                                                        float f11 = fZ;
                                                                        float f12 = f8;
                                                                        float fC3 = kq5.c(fC2, 0.15f, 0.19999999f, 0.0f, f12);
                                                                        float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), f9, 0.6f, fFloatValue * fB5 * (((f12 - ((3.0f - (fC3 * 2.0f)) * (fC3 * fC3))) * 0.3f) + f12) * 0.32f);
                                                                        float f13 = f3 * 0.03f;
                                                                        float f14 = f11 * 0.25f;
                                                                        if (f13 > f14) {
                                                                            f13 = f14;
                                                                        }
                                                                        if (f13 < 1.0f) {
                                                                            f13 = 1.0f;
                                                                        }
                                                                        float f15 = (f11 - f13) / 10.0f;
                                                                        if (f15 < 0.0f) {
                                                                            f15 = 0.0f;
                                                                        }
                                                                        canvasA = canvas;
                                                                        int iSaveLayer = canvasA.saveLayer(null, null);
                                                                        paint.setXfermode(null);
                                                                        paint.setColor(iJ);
                                                                        paint.setAlpha(xu9.c((int) (fZ2 * 0.35f * 255.0f), i12, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(0.08f * f3));
                                                                        paint.setStrokeWidth(((0.05f * f3) + fA) * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        float f16 = 0.012f * f3;
                                                                        if (f16 < 1.0f) {
                                                                            f16 = 1.0f;
                                                                        }
                                                                        if (f16 > f13) {
                                                                            f16 = f13;
                                                                        }
                                                                        paint.setColor(iJ2);
                                                                        float f17 = f16;
                                                                        paint.setAlpha(xu9.c((int) (0.55f * fZ2 * 255.0f), 0, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(2.5f * f13));
                                                                        paint.setStrokeWidth(((1.5f * f13) + fA) * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        paint.setXfermode(kz5Var2.d);
                                                                        paint.setColor(iJ3);
                                                                        paint.setAlpha(xu9.c((int) (1.3f * fZ2 * 255.0f), 0, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(f17 * 0.5f));
                                                                        paint.setStrokeWidth(fA * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        paint.setColor(iJ2);
                                                                        paint.setAlpha(xu9.c((int) (1.1f * fZ2 * 255.0f), 0, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(0.7f * f13));
                                                                        float f18 = fA - f17;
                                                                        paint.setStrokeWidth(f18 * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        int i14 = 0;
                                                                        while (i14 < 10) {
                                                                            float f19 = f18 - f13;
                                                                            float f20 = f18;
                                                                            float f21 = i14;
                                                                            float f22 = f19 - (f15 * f21);
                                                                            if (f22 <= 0.5f) {
                                                                                break;
                                                                            }
                                                                            float f23 = f21 / 9.0f;
                                                                            int i15 = iJ2;
                                                                            int i16 = i14;
                                                                            float fZ3 = uq1.z((float) Math.pow(1.0f - f23, 1.600000023841858d), 0.96f, 0.04f, fZ2);
                                                                            long j6 = j5;
                                                                            paint.setColor(hw4.j(hw4.h(j6, j3, f23)));
                                                                            paint.setAlpha(xu9.c((int) (fZ3 * 255.0f), 0, 255));
                                                                            paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                            paint.setStrokeWidth(f22 * 2.0f);
                                                                            canvasA.drawPath(path, paint);
                                                                            j5 = j6;
                                                                            iJ2 = i15;
                                                                            f13 = f13;
                                                                            i14 = i16 + 1;
                                                                            iSaveLayer = iSaveLayer;
                                                                            f18 = f20;
                                                                            iJ3 = iJ3;
                                                                        }
                                                                        iJ3 = iJ3;
                                                                        iJ2 = iJ2;
                                                                        int i17 = iSaveLayer;
                                                                        j2 = j5;
                                                                        f8 = 1.0f;
                                                                        paint.setColor(iJ);
                                                                        if (f10 > 0.5f) {
                                                                            paint.setXfermode(kz5Var2.e);
                                                                            paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                            paint.setAlpha(255);
                                                                            paint.setStrokeWidth(f10 * 2.0f);
                                                                            canvasA.drawPath(path, paint);
                                                                        }
                                                                        paint.setXfermode(null);
                                                                        canvasA.restoreToCount(i17);
                                                                    } else {
                                                                        canvasA = canvas;
                                                                        j2 = j5;
                                                                    }
                                                                } else {
                                                                    j2 = jH;
                                                                    i10 = i13;
                                                                }
                                                            }
                                                            i13 = i10 + 1;
                                                            jH = j2;
                                                            zh3Var4 = zh3Var5;
                                                            fC = f3;
                                                            iSave = i9;
                                                            iJ3 = iJ3;
                                                            iJ2 = iJ2;
                                                            i12 = 0;
                                                            f9 = 0.4f;
                                                        }
                                                    }
                                                    int i18 = iSave;
                                                    zh3Var3 = zh3Var4;
                                                    f2 = fC;
                                                    Paint paint2 = kz5Var2.a;
                                                    Paint paint3 = kz5Var2.b;
                                                    paint2.setShader(null);
                                                    paint2.setColor(iJ);
                                                    paint2.setStrokeWidth(f2 * 0.16f);
                                                    paint2.setMaskFilter(kz5Var2.a(f2 * 0.1f));
                                                    paint2.setAlpha(xu9.c((int) (fFloatValue * 0.2f * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint2);
                                                    paint3.setShader(null);
                                                    paint3.setColor(iJ);
                                                    paint3.setStrokeWidth(f2 * 0.06f);
                                                    paint3.setMaskFilter(kz5Var2.a(f2 * 0.03f));
                                                    paint3.setAlpha(xu9.c((int) (fFloatValue * 0.4f * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint3);
                                                    canvasA.restoreToCount(i18);
                                                }
                                                gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                            } else {
                                                tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                                float fI2 = fi5Var3.i();
                                                String[] strArr = hu0.a;
                                                ay0.c(runtimeShader, rs1Var2);
                                                float fI3 = ef1.i(tx6Var2.a);
                                                rs1Var = rs1Var2;
                                                long j7 = tx6Var2.a;
                                                runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j7), ef1.f(j7));
                                                long j8 = tx6Var2.b;
                                                runtimeShader.setFloatUniform("in_light", ef1.i(j8), ef1.h(j8), ef1.f(j8));
                                                long j9 = tx6Var2.c;
                                                runtimeShader.setFloatUniform("in_deep", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                                                runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                                runtimeShader.setFloatUniform("in_reach", fC);
                                                float f24 = 0.014f * fC;
                                                if (f24 < 1.0f) {
                                                    f24 = 1.0f;
                                                }
                                                runtimeShader.setFloatUniform("in_hair", f24);
                                                float f25 = 0.035f * fC;
                                                if (f25 < 1.0f) {
                                                    f25 = 1.0f;
                                                }
                                                runtimeShader.setFloatUniform("in_soft", f25);
                                                runtimeShader.setFloatUniform("in_gain", 1.7f);
                                                runtimeShader.setFloatUniform("in_bloom", 0.1f);
                                                runtimeShader.setFloatUniform("in_time", fI2);
                                                if (z10) {
                                                    fB2 = 0.0f;
                                                } else {
                                                    fB2 = 0.0f;
                                                    int i19 = 0;
                                                    while (i19 < 3) {
                                                        float f26 = fI2 - (i19 * f5);
                                                        if (f26 >= f6) {
                                                            fB2 = (hu0.b(f6, 0.14f, f26) * ((float) Math.pow(0.699999988079071d, i19)) * 0.8f * ((float) Math.exp((-f26) / 0.38f))) + fB2;
                                                        }
                                                        i19++;
                                                        f7 = f7;
                                                        f6 = 0.0f;
                                                    }
                                                }
                                                float f27 = f7;
                                                runtimeShader.setFloatUniform("in_pulse", fB2);
                                                runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? f27 : 0.0f);
                                                int i20 = 0;
                                                while (i20 < 3) {
                                                    if (z10 || i20 >= 3) {
                                                        go6Var3 = go6Var2;
                                                        f4 = f5;
                                                        runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                    } else {
                                                        float[] fArr6 = fArr;
                                                        if (hu0.d(fArr6, i20, fI2, f5, fC)) {
                                                            go6Var3 = go6Var2;
                                                            f4 = f5;
                                                            runtimeShader.setFloatUniform(strArr[i20], fArr6[0], fArr6[1], fArr6[2], fArr6[3]);
                                                        } else {
                                                            go6Var3 = go6Var2;
                                                            f4 = f5;
                                                            runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                        }
                                                    }
                                                    i20++;
                                                    fI2 = fI2;
                                                    go6Var2 = go6Var3;
                                                    f5 = f4;
                                                }
                                                lj2.h0(lj2Var2, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                                lj2Var = lj2Var2;
                                            }
                                        } else {
                                            lj2Var = lj2Var2;
                                            rs1Var = rs1Var2;
                                        }
                                        zh3Var3 = zh3Var4;
                                        f2 = fC;
                                        oy4Var4 = oy4Var4;
                                        gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                    }
                                }
                            }
                            return mm7.a;
                        }
                    };
                    ra3Var.k0(obj3);
                    objO5 = obj3;
                }
                return d79.b(lu4Var, (z83) objO5);
            }
            i5 = i;
            z5 = true;
            zC = ((((i5 & 1879048192) ^ 805306368) <= 536870912 && ra3Var.c(130.0f)) || (i5 & 805306368) == 536870912) | zH3 | z5 | ra3Var.c(fB) | ((i8 <= 8388608 && ra3Var.e(540L)) || (i5 & 12582912) == 8388608) | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.h(fArr4) | ra3Var.h(fArr2) | ra3Var.h(fArr5) | ra3Var.h(rz5Var) | ra3Var.h(fArr3);
            Object objO21 = ra3Var.O();
            if (zC) {
                gu0Var = new gu0(ljVar2, zh3Var2, oy4Var, jz5Var2, z4, fB, fArr4, fArr2, fArr5, rz5Var, fArr3, fi5Var2, fi5Var, oy4VarN2, hi5Var, (rp1) null);
                zh3Var = zh3Var2;
                ra3Var.k0(gu0Var);
            } else {
                gu0Var = new gu0(ljVar2, zh3Var2, oy4Var, jz5Var2, z4, fB, fArr4, fArr2, fArr5, rz5Var, fArr3, fi5Var2, fi5Var, oy4VarN2, hi5Var, (rp1) null);
                zh3Var = zh3Var2;
                ra3Var.k0(gu0Var);
            }
            f79.c((n93) gu0Var, ra3Var, mm7.a);
            objO = ra3Var.O();
            if (objO == obj2) {
                objO = new kz5();
                ra3Var.k0(objO);
            }
            kz5Var = (kz5) objO;
            objO2 = ra3Var.O();
            if (objO2 == obj2) {
                if (Build.VERSION.SDK_INT >= 33) {
                    vl2.g();
                    objO2 = vl2.b(b);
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
                    objO3 = null;
                } else {
                    objO3 = null;
                }
                ra3Var.k0(objO3);
            } else {
                if (Build.VERSION.SDK_INT >= 33) {
                    objO3 = null;
                } else {
                    objO3 = null;
                }
                ra3Var.k0(objO3);
            }
            go6Var = (go6) objO3;
            objO4 = ra3Var.O();
            if (objO4 == obj2) {
                objO4 = new float[4];
                ra3Var.k0(objO4);
            }
            fArr = (float[]) objO4;
            boolean zH6 = ra3Var.h(ljVar2);
            ljVar3 = ljVar2;
            if (((i5 & 112) ^ 48) <= 32) {
            }
            if ((i5 & 48) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zH7 = zH6 | z6 | ra3Var.h(zh3Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(fArr);
            f = 0.54f;
            zC2 = ((i7 <= 131072 && ra3Var.g(z4)) || (i5 & 196608) == 131072) | zH7 | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.c(0.54f) | ra3Var.h(kz5Var);
            objO5 = ra3Var.O();
            if (zC2) {
                final boolean z10 = z4;
                Object obj4 = new z83() { // from class: cu0
                    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
                    @Override // defpackage.z83
                    public final Object n(Object obj5) {
                        lj2 lj2Var;
                        rs1 rs1Var;
                        float f2;
                        zh3 zh3Var3;
                        int i9;
                        float f3;
                        int i10;
                        long j2;
                        go6 go6Var2;
                        float fB2;
                        go6 go6Var3;
                        float f4;
                        RuntimeShader runtimeShader = runtimeShaderA;
                        lj2 lj2Var2 = (lj2) obj5;
                        lj2Var2.getClass();
                        hi5Var.i();
                        float fFloatValue = ((Number) ljVar3.e()).floatValue();
                        rs1 rs1Var2 = (rs1) x83Var.c();
                        if (pt0.e(rs1Var2)) {
                            zh3 zh3Var4 = zh3Var;
                            if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                                float fC = lj2Var2.C(40.0f);
                                if (fC > 0.0f) {
                                    oy4 oy4Var4 = oy4Var2;
                                    if (fFloatValue > 0.001f) {
                                        int i11 = Build.VERSION.SDK_INT;
                                        boolean z11 = z10;
                                        float f5 = f;
                                        float f6 = 0.0f;
                                        fi5 fi5Var3 = fi5Var;
                                        float f7 = 1.0f;
                                        if (i11 < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var2)) {
                                            lj2Var = lj2Var2;
                                            float f8 = 1.0f;
                                            rs1Var = rs1Var2;
                                            int i12 = 0;
                                            tx6 tx6Var = (tx6) oy4Var4.getValue();
                                            float fI = fi5Var3.i();
                                            Canvas canvasA = zb.a(lj2Var.J().q());
                                            zf zfVarA = rs1Var.a();
                                            if (!(zfVarA instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            Path path = zfVarA.a;
                                            x16 x16VarA = pt0.a(rs1Var);
                                            if (x16VarA.c - x16VarA.a <= 0.0f || x16VarA.d - x16VarA.b <= 0.0f) {
                                                lj2Var = lj2Var;
                                            } else {
                                                long j3 = tx6Var.a;
                                                long j4 = tx6Var.d;
                                                int iJ = hw4.j(j3);
                                                int iJ2 = hw4.j(hw4.h(j3, j4, 0.35f));
                                                int iJ3 = hw4.j(hw4.h(j3, j4, 0.6f));
                                                long jH = hw4.h(j3, j4, 0.18f);
                                                int iSave = canvasA.save();
                                                canvasA.clipOutPath(path);
                                                kz5 kz5Var2 = kz5Var;
                                                float f9 = 0.4f;
                                                if (!z11) {
                                                    Paint paint = kz5Var2.c;
                                                    paint.setColor(iJ);
                                                    int i13 = 0;
                                                    while (i13 < 3) {
                                                        float fC2 = (fI - (i13 * f5)) / hu0.c(i13);
                                                        zh3 zh3Var5 = zh3Var4;
                                                        if (fC2 <= 0.0f || fC2 >= f8) {
                                                            iJ3 = iJ3;
                                                            i9 = iSave;
                                                            iJ2 = iJ2;
                                                            f3 = fC;
                                                            i10 = i13;
                                                            j2 = jH;
                                                        } else {
                                                            f3 = fC;
                                                            float fB3 = hu0.b(0.0f, 0.2f, fC2);
                                                            float fB4 = f8 - hu0.b(0.21f, 0.62f, fC2);
                                                            i9 = iSave;
                                                            float fB5 = (f8 - (hu0.b(0.15f, 0.41f, fC2) * f9)) * fB3 * fB4;
                                                            if (fB5 > 0.002f) {
                                                                Canvas canvas = canvasA;
                                                                double d = i13;
                                                                long j5 = jH;
                                                                i10 = i13;
                                                                float fPow = (float) Math.pow(0.699999988079071d, d);
                                                                float fA = hu0.c.a(fC2) * f3 * fPow;
                                                                float fZ = uq1.z(fB4, 0.5f, 0.5f, j33.a(fC2, 0.25f, 0.75f, f3 * fPow));
                                                                if (fZ > fA) {
                                                                    fZ = fA;
                                                                }
                                                                if (fZ >= 0.5f) {
                                                                    float f10 = fA - fZ;
                                                                    float f11 = fZ;
                                                                    float f12 = f8;
                                                                    float fC3 = kq5.c(fC2, 0.15f, 0.19999999f, 0.0f, f12);
                                                                    float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), f9, 0.6f, fFloatValue * fB5 * (((f12 - ((3.0f - (fC3 * 2.0f)) * (fC3 * fC3))) * 0.3f) + f12) * 0.32f);
                                                                    float f13 = f3 * 0.03f;
                                                                    float f14 = f11 * 0.25f;
                                                                    if (f13 > f14) {
                                                                        f13 = f14;
                                                                    }
                                                                    if (f13 < 1.0f) {
                                                                        f13 = 1.0f;
                                                                    }
                                                                    float f15 = (f11 - f13) / 10.0f;
                                                                    if (f15 < 0.0f) {
                                                                        f15 = 0.0f;
                                                                    }
                                                                    canvasA = canvas;
                                                                    int iSaveLayer = canvasA.saveLayer(null, null);
                                                                    paint.setXfermode(null);
                                                                    paint.setColor(iJ);
                                                                    paint.setAlpha(xu9.c((int) (fZ2 * 0.35f * 255.0f), i12, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(0.08f * f3));
                                                                    paint.setStrokeWidth(((0.05f * f3) + fA) * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    float f16 = 0.012f * f3;
                                                                    if (f16 < 1.0f) {
                                                                        f16 = 1.0f;
                                                                    }
                                                                    if (f16 > f13) {
                                                                        f16 = f13;
                                                                    }
                                                                    paint.setColor(iJ2);
                                                                    float f17 = f16;
                                                                    paint.setAlpha(xu9.c((int) (0.55f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(2.5f * f13));
                                                                    paint.setStrokeWidth(((1.5f * f13) + fA) * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    paint.setXfermode(kz5Var2.d);
                                                                    paint.setColor(iJ3);
                                                                    paint.setAlpha(xu9.c((int) (1.3f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(f17 * 0.5f));
                                                                    paint.setStrokeWidth(fA * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    paint.setColor(iJ2);
                                                                    paint.setAlpha(xu9.c((int) (1.1f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(0.7f * f13));
                                                                    float f18 = fA - f17;
                                                                    paint.setStrokeWidth(f18 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    int i14 = 0;
                                                                    while (i14 < 10) {
                                                                        float f19 = f18 - f13;
                                                                        float f20 = f18;
                                                                        float f21 = i14;
                                                                        float f22 = f19 - (f15 * f21);
                                                                        if (f22 <= 0.5f) {
                                                                            break;
                                                                        }
                                                                        float f23 = f21 / 9.0f;
                                                                        int i15 = iJ2;
                                                                        int i16 = i14;
                                                                        float fZ3 = uq1.z((float) Math.pow(1.0f - f23, 1.600000023841858d), 0.96f, 0.04f, fZ2);
                                                                        long j6 = j5;
                                                                        paint.setColor(hw4.j(hw4.h(j6, j3, f23)));
                                                                        paint.setAlpha(xu9.c((int) (fZ3 * 255.0f), 0, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                        paint.setStrokeWidth(f22 * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        j5 = j6;
                                                                        iJ2 = i15;
                                                                        f13 = f13;
                                                                        i14 = i16 + 1;
                                                                        iSaveLayer = iSaveLayer;
                                                                        f18 = f20;
                                                                        iJ3 = iJ3;
                                                                    }
                                                                    iJ3 = iJ3;
                                                                    iJ2 = iJ2;
                                                                    int i17 = iSaveLayer;
                                                                    j2 = j5;
                                                                    f8 = 1.0f;
                                                                    paint.setColor(iJ);
                                                                    if (f10 > 0.5f) {
                                                                        paint.setXfermode(kz5Var2.e);
                                                                        paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                        paint.setAlpha(255);
                                                                        paint.setStrokeWidth(f10 * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                    }
                                                                    paint.setXfermode(null);
                                                                    canvasA.restoreToCount(i17);
                                                                } else {
                                                                    canvasA = canvas;
                                                                    j2 = j5;
                                                                }
                                                            } else {
                                                                j2 = jH;
                                                                i10 = i13;
                                                            }
                                                        }
                                                        i13 = i10 + 1;
                                                        jH = j2;
                                                        zh3Var4 = zh3Var5;
                                                        fC = f3;
                                                        iSave = i9;
                                                        iJ3 = iJ3;
                                                        iJ2 = iJ2;
                                                        i12 = 0;
                                                        f9 = 0.4f;
                                                    }
                                                }
                                                int i18 = iSave;
                                                zh3Var3 = zh3Var4;
                                                f2 = fC;
                                                Paint paint2 = kz5Var2.a;
                                                Paint paint3 = kz5Var2.b;
                                                paint2.setShader(null);
                                                paint2.setColor(iJ);
                                                paint2.setStrokeWidth(f2 * 0.16f);
                                                paint2.setMaskFilter(kz5Var2.a(f2 * 0.1f));
                                                paint2.setAlpha(xu9.c((int) (fFloatValue * 0.2f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                paint3.setShader(null);
                                                paint3.setColor(iJ);
                                                paint3.setStrokeWidth(f2 * 0.06f);
                                                paint3.setMaskFilter(kz5Var2.a(f2 * 0.03f));
                                                paint3.setAlpha(xu9.c((int) (fFloatValue * 0.4f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint3);
                                                canvasA.restoreToCount(i18);
                                            }
                                            gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                        } else {
                                            tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                            float fI2 = fi5Var3.i();
                                            String[] strArr = hu0.a;
                                            ay0.c(runtimeShader, rs1Var2);
                                            float fI3 = ef1.i(tx6Var2.a);
                                            rs1Var = rs1Var2;
                                            long j7 = tx6Var2.a;
                                            runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j7), ef1.f(j7));
                                            long j8 = tx6Var2.b;
                                            runtimeShader.setFloatUniform("in_light", ef1.i(j8), ef1.h(j8), ef1.f(j8));
                                            long j9 = tx6Var2.c;
                                            runtimeShader.setFloatUniform("in_deep", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                                            runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                            runtimeShader.setFloatUniform("in_reach", fC);
                                            float f24 = 0.014f * fC;
                                            if (f24 < 1.0f) {
                                                f24 = 1.0f;
                                            }
                                            runtimeShader.setFloatUniform("in_hair", f24);
                                            float f25 = 0.035f * fC;
                                            if (f25 < 1.0f) {
                                                f25 = 1.0f;
                                            }
                                            runtimeShader.setFloatUniform("in_soft", f25);
                                            runtimeShader.setFloatUniform("in_gain", 1.7f);
                                            runtimeShader.setFloatUniform("in_bloom", 0.1f);
                                            runtimeShader.setFloatUniform("in_time", fI2);
                                            if (z11) {
                                                fB2 = 0.0f;
                                            } else {
                                                fB2 = 0.0f;
                                                int i19 = 0;
                                                while (i19 < 3) {
                                                    float f26 = fI2 - (i19 * f5);
                                                    if (f26 >= f6) {
                                                        fB2 = (hu0.b(f6, 0.14f, f26) * ((float) Math.pow(0.699999988079071d, i19)) * 0.8f * ((float) Math.exp((-f26) / 0.38f))) + fB2;
                                                    }
                                                    i19++;
                                                    f7 = f7;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            float f27 = f7;
                                            runtimeShader.setFloatUniform("in_pulse", fB2);
                                            runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? f27 : 0.0f);
                                            int i20 = 0;
                                            while (i20 < 3) {
                                                if (z11 || i20 >= 3) {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                } else {
                                                    float[] fArr6 = fArr;
                                                    if (hu0.d(fArr6, i20, fI2, f5, fC)) {
                                                        go6Var3 = go6Var2;
                                                        f4 = f5;
                                                        runtimeShader.setFloatUniform(strArr[i20], fArr6[0], fArr6[1], fArr6[2], fArr6[3]);
                                                    } else {
                                                        go6Var3 = go6Var2;
                                                        f4 = f5;
                                                        runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                    }
                                                }
                                                i20++;
                                                fI2 = fI2;
                                                go6Var2 = go6Var3;
                                                f5 = f4;
                                            }
                                            lj2.h0(lj2Var2, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                            lj2Var = lj2Var2;
                                        }
                                    } else {
                                        lj2Var = lj2Var2;
                                        rs1Var = rs1Var2;
                                    }
                                    zh3Var3 = zh3Var4;
                                    f2 = fC;
                                    oy4Var4 = oy4Var4;
                                    gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                }
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj4);
                objO5 = obj4;
            } else {
                final boolean z11 = z4;
                Object obj5 = new z83() { // from class: cu0
                    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        lj2 lj2Var;
                        rs1 rs1Var;
                        float f2;
                        zh3 zh3Var3;
                        int i9;
                        float f3;
                        int i10;
                        long j2;
                        go6 go6Var2;
                        float fB2;
                        go6 go6Var3;
                        float f4;
                        RuntimeShader runtimeShader = runtimeShaderA;
                        lj2 lj2Var2 = (lj2) obj6;
                        lj2Var2.getClass();
                        hi5Var.i();
                        float fFloatValue = ((Number) ljVar3.e()).floatValue();
                        rs1 rs1Var2 = (rs1) x83Var.c();
                        if (pt0.e(rs1Var2)) {
                            zh3 zh3Var4 = zh3Var;
                            if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                                float fC = lj2Var2.C(40.0f);
                                if (fC > 0.0f) {
                                    oy4 oy4Var4 = oy4Var2;
                                    if (fFloatValue > 0.001f) {
                                        int i11 = Build.VERSION.SDK_INT;
                                        boolean z12 = z11;
                                        float f5 = f;
                                        float f6 = 0.0f;
                                        fi5 fi5Var3 = fi5Var;
                                        float f7 = 1.0f;
                                        if (i11 < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var2)) {
                                            lj2Var = lj2Var2;
                                            float f8 = 1.0f;
                                            rs1Var = rs1Var2;
                                            int i12 = 0;
                                            tx6 tx6Var = (tx6) oy4Var4.getValue();
                                            float fI = fi5Var3.i();
                                            Canvas canvasA = zb.a(lj2Var.J().q());
                                            zf zfVarA = rs1Var.a();
                                            if (!(zfVarA instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            Path path = zfVarA.a;
                                            x16 x16VarA = pt0.a(rs1Var);
                                            if (x16VarA.c - x16VarA.a <= 0.0f || x16VarA.d - x16VarA.b <= 0.0f) {
                                                lj2Var = lj2Var;
                                            } else {
                                                long j3 = tx6Var.a;
                                                long j4 = tx6Var.d;
                                                int iJ = hw4.j(j3);
                                                int iJ2 = hw4.j(hw4.h(j3, j4, 0.35f));
                                                int iJ3 = hw4.j(hw4.h(j3, j4, 0.6f));
                                                long jH = hw4.h(j3, j4, 0.18f);
                                                int iSave = canvasA.save();
                                                canvasA.clipOutPath(path);
                                                kz5 kz5Var2 = kz5Var;
                                                float f9 = 0.4f;
                                                if (!z12) {
                                                    Paint paint = kz5Var2.c;
                                                    paint.setColor(iJ);
                                                    int i13 = 0;
                                                    while (i13 < 3) {
                                                        float fC2 = (fI - (i13 * f5)) / hu0.c(i13);
                                                        zh3 zh3Var5 = zh3Var4;
                                                        if (fC2 <= 0.0f || fC2 >= f8) {
                                                            iJ3 = iJ3;
                                                            i9 = iSave;
                                                            iJ2 = iJ2;
                                                            f3 = fC;
                                                            i10 = i13;
                                                            j2 = jH;
                                                        } else {
                                                            f3 = fC;
                                                            float fB3 = hu0.b(0.0f, 0.2f, fC2);
                                                            float fB4 = f8 - hu0.b(0.21f, 0.62f, fC2);
                                                            i9 = iSave;
                                                            float fB5 = (f8 - (hu0.b(0.15f, 0.41f, fC2) * f9)) * fB3 * fB4;
                                                            if (fB5 > 0.002f) {
                                                                Canvas canvas = canvasA;
                                                                double d = i13;
                                                                long j5 = jH;
                                                                i10 = i13;
                                                                float fPow = (float) Math.pow(0.699999988079071d, d);
                                                                float fA = hu0.c.a(fC2) * f3 * fPow;
                                                                float fZ = uq1.z(fB4, 0.5f, 0.5f, j33.a(fC2, 0.25f, 0.75f, f3 * fPow));
                                                                if (fZ > fA) {
                                                                    fZ = fA;
                                                                }
                                                                if (fZ >= 0.5f) {
                                                                    float f10 = fA - fZ;
                                                                    float f11 = fZ;
                                                                    float f12 = f8;
                                                                    float fC3 = kq5.c(fC2, 0.15f, 0.19999999f, 0.0f, f12);
                                                                    float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), f9, 0.6f, fFloatValue * fB5 * (((f12 - ((3.0f - (fC3 * 2.0f)) * (fC3 * fC3))) * 0.3f) + f12) * 0.32f);
                                                                    float f13 = f3 * 0.03f;
                                                                    float f14 = f11 * 0.25f;
                                                                    if (f13 > f14) {
                                                                        f13 = f14;
                                                                    }
                                                                    if (f13 < 1.0f) {
                                                                        f13 = 1.0f;
                                                                    }
                                                                    float f15 = (f11 - f13) / 10.0f;
                                                                    if (f15 < 0.0f) {
                                                                        f15 = 0.0f;
                                                                    }
                                                                    canvasA = canvas;
                                                                    int iSaveLayer = canvasA.saveLayer(null, null);
                                                                    paint.setXfermode(null);
                                                                    paint.setColor(iJ);
                                                                    paint.setAlpha(xu9.c((int) (fZ2 * 0.35f * 255.0f), i12, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(0.08f * f3));
                                                                    paint.setStrokeWidth(((0.05f * f3) + fA) * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    float f16 = 0.012f * f3;
                                                                    if (f16 < 1.0f) {
                                                                        f16 = 1.0f;
                                                                    }
                                                                    if (f16 > f13) {
                                                                        f16 = f13;
                                                                    }
                                                                    paint.setColor(iJ2);
                                                                    float f17 = f16;
                                                                    paint.setAlpha(xu9.c((int) (0.55f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(2.5f * f13));
                                                                    paint.setStrokeWidth(((1.5f * f13) + fA) * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    paint.setXfermode(kz5Var2.d);
                                                                    paint.setColor(iJ3);
                                                                    paint.setAlpha(xu9.c((int) (1.3f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(f17 * 0.5f));
                                                                    paint.setStrokeWidth(fA * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    paint.setColor(iJ2);
                                                                    paint.setAlpha(xu9.c((int) (1.1f * fZ2 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(0.7f * f13));
                                                                    float f18 = fA - f17;
                                                                    paint.setStrokeWidth(f18 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    int i14 = 0;
                                                                    while (i14 < 10) {
                                                                        float f19 = f18 - f13;
                                                                        float f20 = f18;
                                                                        float f21 = i14;
                                                                        float f22 = f19 - (f15 * f21);
                                                                        if (f22 <= 0.5f) {
                                                                            break;
                                                                        }
                                                                        float f23 = f21 / 9.0f;
                                                                        int i15 = iJ2;
                                                                        int i16 = i14;
                                                                        float fZ3 = uq1.z((float) Math.pow(1.0f - f23, 1.600000023841858d), 0.96f, 0.04f, fZ2);
                                                                        long j6 = j5;
                                                                        paint.setColor(hw4.j(hw4.h(j6, j3, f23)));
                                                                        paint.setAlpha(xu9.c((int) (fZ3 * 255.0f), 0, 255));
                                                                        paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                        paint.setStrokeWidth(f22 * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                        j5 = j6;
                                                                        iJ2 = i15;
                                                                        f13 = f13;
                                                                        i14 = i16 + 1;
                                                                        iSaveLayer = iSaveLayer;
                                                                        f18 = f20;
                                                                        iJ3 = iJ3;
                                                                    }
                                                                    iJ3 = iJ3;
                                                                    iJ2 = iJ2;
                                                                    int i17 = iSaveLayer;
                                                                    j2 = j5;
                                                                    f8 = 1.0f;
                                                                    paint.setColor(iJ);
                                                                    if (f10 > 0.5f) {
                                                                        paint.setXfermode(kz5Var2.e);
                                                                        paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                        paint.setAlpha(255);
                                                                        paint.setStrokeWidth(f10 * 2.0f);
                                                                        canvasA.drawPath(path, paint);
                                                                    }
                                                                    paint.setXfermode(null);
                                                                    canvasA.restoreToCount(i17);
                                                                } else {
                                                                    canvasA = canvas;
                                                                    j2 = j5;
                                                                }
                                                            } else {
                                                                j2 = jH;
                                                                i10 = i13;
                                                            }
                                                        }
                                                        i13 = i10 + 1;
                                                        jH = j2;
                                                        zh3Var4 = zh3Var5;
                                                        fC = f3;
                                                        iSave = i9;
                                                        iJ3 = iJ3;
                                                        iJ2 = iJ2;
                                                        i12 = 0;
                                                        f9 = 0.4f;
                                                    }
                                                }
                                                int i18 = iSave;
                                                zh3Var3 = zh3Var4;
                                                f2 = fC;
                                                Paint paint2 = kz5Var2.a;
                                                Paint paint3 = kz5Var2.b;
                                                paint2.setShader(null);
                                                paint2.setColor(iJ);
                                                paint2.setStrokeWidth(f2 * 0.16f);
                                                paint2.setMaskFilter(kz5Var2.a(f2 * 0.1f));
                                                paint2.setAlpha(xu9.c((int) (fFloatValue * 0.2f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                paint3.setShader(null);
                                                paint3.setColor(iJ);
                                                paint3.setStrokeWidth(f2 * 0.06f);
                                                paint3.setMaskFilter(kz5Var2.a(f2 * 0.03f));
                                                paint3.setAlpha(xu9.c((int) (fFloatValue * 0.4f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint3);
                                                canvasA.restoreToCount(i18);
                                            }
                                            gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                        } else {
                                            tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                            float fI2 = fi5Var3.i();
                                            String[] strArr = hu0.a;
                                            ay0.c(runtimeShader, rs1Var2);
                                            float fI3 = ef1.i(tx6Var2.a);
                                            rs1Var = rs1Var2;
                                            long j7 = tx6Var2.a;
                                            runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j7), ef1.f(j7));
                                            long j8 = tx6Var2.b;
                                            runtimeShader.setFloatUniform("in_light", ef1.i(j8), ef1.h(j8), ef1.f(j8));
                                            long j9 = tx6Var2.c;
                                            runtimeShader.setFloatUniform("in_deep", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                                            runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                            runtimeShader.setFloatUniform("in_reach", fC);
                                            float f24 = 0.014f * fC;
                                            if (f24 < 1.0f) {
                                                f24 = 1.0f;
                                            }
                                            runtimeShader.setFloatUniform("in_hair", f24);
                                            float f25 = 0.035f * fC;
                                            if (f25 < 1.0f) {
                                                f25 = 1.0f;
                                            }
                                            runtimeShader.setFloatUniform("in_soft", f25);
                                            runtimeShader.setFloatUniform("in_gain", 1.7f);
                                            runtimeShader.setFloatUniform("in_bloom", 0.1f);
                                            runtimeShader.setFloatUniform("in_time", fI2);
                                            if (z12) {
                                                fB2 = 0.0f;
                                            } else {
                                                fB2 = 0.0f;
                                                int i19 = 0;
                                                while (i19 < 3) {
                                                    float f26 = fI2 - (i19 * f5);
                                                    if (f26 >= f6) {
                                                        fB2 = (hu0.b(f6, 0.14f, f26) * ((float) Math.pow(0.699999988079071d, i19)) * 0.8f * ((float) Math.exp((-f26) / 0.38f))) + fB2;
                                                    }
                                                    i19++;
                                                    f7 = f7;
                                                    f6 = 0.0f;
                                                }
                                            }
                                            float f27 = f7;
                                            runtimeShader.setFloatUniform("in_pulse", fB2);
                                            runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? f27 : 0.0f);
                                            int i20 = 0;
                                            while (i20 < 3) {
                                                if (z12 || i20 >= 3) {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                } else {
                                                    float[] fArr6 = fArr;
                                                    if (hu0.d(fArr6, i20, fI2, f5, fC)) {
                                                        go6Var3 = go6Var2;
                                                        f4 = f5;
                                                        runtimeShader.setFloatUniform(strArr[i20], fArr6[0], fArr6[1], fArr6[2], fArr6[3]);
                                                    } else {
                                                        go6Var3 = go6Var2;
                                                        f4 = f5;
                                                        runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                    }
                                                }
                                                i20++;
                                                fI2 = fI2;
                                                go6Var2 = go6Var3;
                                                f5 = f4;
                                            }
                                            lj2.h0(lj2Var2, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                            lj2Var = lj2Var2;
                                        }
                                    } else {
                                        lj2Var = lj2Var2;
                                        rs1Var = rs1Var2;
                                    }
                                    zh3Var3 = zh3Var4;
                                    f2 = fC;
                                    oy4Var4 = oy4Var4;
                                    gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                }
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj5);
                objO5 = obj5;
            }
            return d79.b(lu4Var, (z83) objO5);
        }
        z2 = z7;
        ljVar = ljVar4;
        boolean z12 = (i & 196608) == 131072;
        int i9 = (29360128 & i) ^ 12582912;
        z3 = z2;
        zH = ((((i & 234881024) ^ 100663296) <= 67108864 && ra3Var.e(0L)) || (i & 100663296) == 67108864) | z12 | zH2 | ((i6 <= 1048576 && ra3Var.d(3)) || (i & 1572864) == 1048576) | ((i9 <= 8388608 && ra3Var.e(540L)) || (i & 12582912) == 8388608) | ra3Var.h(jz5Var2) | ra3Var.h(fArr2);
        Object objO110 = ra3Var.O();
        if (zH) {
            oy4Var = oy4Var3;
            i3 = 131072;
            t13Var2 = t13Var;
            ljVar2 = ljVar;
            at0Var = new at0(t13Var2, ljVar2, z3, jz5Var2, fArr2, oy4Var, oy4VarN, oy4Var2, fi5Var2, (rp1) null);
            z4 = z3;
            ra3Var.k0(at0Var);
        } else {
            oy4Var = oy4Var3;
            i3 = 131072;
            t13Var2 = t13Var;
            ljVar2 = ljVar;
            at0Var = new at0(t13Var2, ljVar2, z3, jz5Var2, fArr2, oy4Var, oy4VarN, oy4Var2, fi5Var2, (rp1) null);
            z4 = z3;
            ra3Var.k0(at0Var);
        }
        f79.d(t13Var2, boolValueOf, (n93) at0Var, ra3Var);
        boolean zH8 = ra3Var.h(ljVar2) | ra3Var.h(zh3Var2) | ra3Var.h(jz5Var2) | ra3Var.f(oy4VarN2) | ((i7 <= i3 && ra3Var.g(z4)) || (i & 196608) == i3);
        i4 = (i & 57344) ^ 24576;
        if (i4 > 16384) {
            i5 = i;
            if ((i5 & 24576) != 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            i5 = i;
            if ((i5 & 24576) != 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        zC = ((((i5 & 1879048192) ^ 805306368) <= 536870912 && ra3Var.c(130.0f)) || (i5 & 805306368) == 536870912) | zH8 | z5 | ra3Var.c(fB) | ((i9 <= 8388608 && ra3Var.e(540L)) || (i5 & 12582912) == 8388608) | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.h(fArr4) | ra3Var.h(fArr2) | ra3Var.h(fArr5) | ra3Var.h(rz5Var) | ra3Var.h(fArr3);
        Object objO22 = ra3Var.O();
        if (zC) {
            gu0Var = new gu0(ljVar2, zh3Var2, oy4Var, jz5Var2, z4, fB, fArr4, fArr2, fArr5, rz5Var, fArr3, fi5Var2, fi5Var, oy4VarN2, hi5Var, (rp1) null);
            zh3Var = zh3Var2;
            ra3Var.k0(gu0Var);
        } else {
            gu0Var = new gu0(ljVar2, zh3Var2, oy4Var, jz5Var2, z4, fB, fArr4, fArr2, fArr5, rz5Var, fArr3, fi5Var2, fi5Var, oy4VarN2, hi5Var, (rp1) null);
            zh3Var = zh3Var2;
            ra3Var.k0(gu0Var);
        }
        f79.c((n93) gu0Var, ra3Var, mm7.a);
        objO = ra3Var.O();
        if (objO == obj2) {
            objO = new kz5();
            ra3Var.k0(objO);
        }
        kz5Var = (kz5) objO;
        objO2 = ra3Var.O();
        if (objO2 == obj2) {
            if (Build.VERSION.SDK_INT >= 33) {
                vl2.g();
                objO2 = vl2.b(b);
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
                objO3 = null;
            } else {
                objO3 = null;
            }
            ra3Var.k0(objO3);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                objO3 = null;
            } else {
                objO3 = null;
            }
            ra3Var.k0(objO3);
        }
        go6Var = (go6) objO3;
        objO4 = ra3Var.O();
        if (objO4 == obj2) {
            objO4 = new float[4];
            ra3Var.k0(objO4);
        }
        fArr = (float[]) objO4;
        boolean zH9 = ra3Var.h(ljVar2);
        ljVar3 = ljVar2;
        if (((i5 & 112) ^ 48) <= 32) {
        }
        if ((i5 & 48) == 32) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean zH10 = zH9 | z6 | ra3Var.h(zh3Var) | ((i4 <= 16384 && ra3Var.c(40.0f)) || (i5 & 24576) == 16384) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(fArr);
        f = 0.54f;
        zC2 = ((i7 <= 131072 && ra3Var.g(z4)) || (i5 & 196608) == 131072) | zH10 | ((i6 <= 1048576 && ra3Var.d(3)) || (i5 & 1572864) == 1048576) | ra3Var.c(0.54f) | ra3Var.h(kz5Var);
        objO5 = ra3Var.O();
        if (zC2) {
            final boolean z13 = z4;
            Object obj6 = new z83() { // from class: cu0
                /* JADX WARN: Code duplicated, block: B:52:0x016d  */
                @Override // defpackage.z83
                public final Object n(Object obj7) {
                    lj2 lj2Var;
                    rs1 rs1Var;
                    float f2;
                    zh3 zh3Var3;
                    int i10;
                    float f3;
                    int i11;
                    long j2;
                    go6 go6Var2;
                    float fB2;
                    go6 go6Var3;
                    float f4;
                    RuntimeShader runtimeShader = runtimeShaderA;
                    lj2 lj2Var2 = (lj2) obj7;
                    lj2Var2.getClass();
                    hi5Var.i();
                    float fFloatValue = ((Number) ljVar3.e()).floatValue();
                    rs1 rs1Var2 = (rs1) x83Var.c();
                    if (pt0.e(rs1Var2)) {
                        zh3 zh3Var4 = zh3Var;
                        if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                            float fC = lj2Var2.C(40.0f);
                            if (fC > 0.0f) {
                                oy4 oy4Var4 = oy4Var2;
                                if (fFloatValue > 0.001f) {
                                    int i12 = Build.VERSION.SDK_INT;
                                    boolean z14 = z13;
                                    float f5 = f;
                                    float f6 = 0.0f;
                                    fi5 fi5Var3 = fi5Var;
                                    float f7 = 1.0f;
                                    if (i12 < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var2)) {
                                        lj2Var = lj2Var2;
                                        float f8 = 1.0f;
                                        rs1Var = rs1Var2;
                                        int i13 = 0;
                                        tx6 tx6Var = (tx6) oy4Var4.getValue();
                                        float fI = fi5Var3.i();
                                        Canvas canvasA = zb.a(lj2Var.J().q());
                                        zf zfVarA = rs1Var.a();
                                        if (!(zfVarA instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        Path path = zfVarA.a;
                                        x16 x16VarA = pt0.a(rs1Var);
                                        if (x16VarA.c - x16VarA.a <= 0.0f || x16VarA.d - x16VarA.b <= 0.0f) {
                                            lj2Var = lj2Var;
                                        } else {
                                            long j3 = tx6Var.a;
                                            long j4 = tx6Var.d;
                                            int iJ = hw4.j(j3);
                                            int iJ2 = hw4.j(hw4.h(j3, j4, 0.35f));
                                            int iJ3 = hw4.j(hw4.h(j3, j4, 0.6f));
                                            long jH = hw4.h(j3, j4, 0.18f);
                                            int iSave = canvasA.save();
                                            canvasA.clipOutPath(path);
                                            kz5 kz5Var2 = kz5Var;
                                            float f9 = 0.4f;
                                            if (!z14) {
                                                Paint paint = kz5Var2.c;
                                                paint.setColor(iJ);
                                                int i14 = 0;
                                                while (i14 < 3) {
                                                    float fC2 = (fI - (i14 * f5)) / hu0.c(i14);
                                                    zh3 zh3Var5 = zh3Var4;
                                                    if (fC2 <= 0.0f || fC2 >= f8) {
                                                        iJ3 = iJ3;
                                                        i10 = iSave;
                                                        iJ2 = iJ2;
                                                        f3 = fC;
                                                        i11 = i14;
                                                        j2 = jH;
                                                    } else {
                                                        f3 = fC;
                                                        float fB3 = hu0.b(0.0f, 0.2f, fC2);
                                                        float fB4 = f8 - hu0.b(0.21f, 0.62f, fC2);
                                                        i10 = iSave;
                                                        float fB5 = (f8 - (hu0.b(0.15f, 0.41f, fC2) * f9)) * fB3 * fB4;
                                                        if (fB5 > 0.002f) {
                                                            Canvas canvas = canvasA;
                                                            double d = i14;
                                                            long j5 = jH;
                                                            i11 = i14;
                                                            float fPow = (float) Math.pow(0.699999988079071d, d);
                                                            float fA = hu0.c.a(fC2) * f3 * fPow;
                                                            float fZ = uq1.z(fB4, 0.5f, 0.5f, j33.a(fC2, 0.25f, 0.75f, f3 * fPow));
                                                            if (fZ > fA) {
                                                                fZ = fA;
                                                            }
                                                            if (fZ >= 0.5f) {
                                                                float f10 = fA - fZ;
                                                                float f11 = fZ;
                                                                float f12 = f8;
                                                                float fC3 = kq5.c(fC2, 0.15f, 0.19999999f, 0.0f, f12);
                                                                float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), f9, 0.6f, fFloatValue * fB5 * (((f12 - ((3.0f - (fC3 * 2.0f)) * (fC3 * fC3))) * 0.3f) + f12) * 0.32f);
                                                                float f13 = f3 * 0.03f;
                                                                float f14 = f11 * 0.25f;
                                                                if (f13 > f14) {
                                                                    f13 = f14;
                                                                }
                                                                if (f13 < 1.0f) {
                                                                    f13 = 1.0f;
                                                                }
                                                                float f15 = (f11 - f13) / 10.0f;
                                                                if (f15 < 0.0f) {
                                                                    f15 = 0.0f;
                                                                }
                                                                canvasA = canvas;
                                                                int iSaveLayer = canvasA.saveLayer(null, null);
                                                                paint.setXfermode(null);
                                                                paint.setColor(iJ);
                                                                paint.setAlpha(xu9.c((int) (fZ2 * 0.35f * 255.0f), i13, 255));
                                                                paint.setMaskFilter(kz5Var2.a(0.08f * f3));
                                                                paint.setStrokeWidth(((0.05f * f3) + fA) * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                float f16 = 0.012f * f3;
                                                                if (f16 < 1.0f) {
                                                                    f16 = 1.0f;
                                                                }
                                                                if (f16 > f13) {
                                                                    f16 = f13;
                                                                }
                                                                paint.setColor(iJ2);
                                                                float f17 = f16;
                                                                paint.setAlpha(xu9.c((int) (0.55f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(2.5f * f13));
                                                                paint.setStrokeWidth(((1.5f * f13) + fA) * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                paint.setXfermode(kz5Var2.d);
                                                                paint.setColor(iJ3);
                                                                paint.setAlpha(xu9.c((int) (1.3f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(f17 * 0.5f));
                                                                paint.setStrokeWidth(fA * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                paint.setColor(iJ2);
                                                                paint.setAlpha(xu9.c((int) (1.1f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(0.7f * f13));
                                                                float f18 = fA - f17;
                                                                paint.setStrokeWidth(f18 * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                int i15 = 0;
                                                                while (i15 < 10) {
                                                                    float f19 = f18 - f13;
                                                                    float f20 = f18;
                                                                    float f21 = i15;
                                                                    float f22 = f19 - (f15 * f21);
                                                                    if (f22 <= 0.5f) {
                                                                        break;
                                                                    }
                                                                    float f23 = f21 / 9.0f;
                                                                    int i16 = iJ2;
                                                                    int i17 = i15;
                                                                    float fZ3 = uq1.z((float) Math.pow(1.0f - f23, 1.600000023841858d), 0.96f, 0.04f, fZ2);
                                                                    long j6 = j5;
                                                                    paint.setColor(hw4.j(hw4.h(j6, j3, f23)));
                                                                    paint.setAlpha(xu9.c((int) (fZ3 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                    paint.setStrokeWidth(f22 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    j5 = j6;
                                                                    iJ2 = i16;
                                                                    f13 = f13;
                                                                    i15 = i17 + 1;
                                                                    iSaveLayer = iSaveLayer;
                                                                    f18 = f20;
                                                                    iJ3 = iJ3;
                                                                }
                                                                iJ3 = iJ3;
                                                                iJ2 = iJ2;
                                                                int i18 = iSaveLayer;
                                                                j2 = j5;
                                                                f8 = 1.0f;
                                                                paint.setColor(iJ);
                                                                if (f10 > 0.5f) {
                                                                    paint.setXfermode(kz5Var2.e);
                                                                    paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                    paint.setAlpha(255);
                                                                    paint.setStrokeWidth(f10 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                }
                                                                paint.setXfermode(null);
                                                                canvasA.restoreToCount(i18);
                                                            } else {
                                                                canvasA = canvas;
                                                                j2 = j5;
                                                            }
                                                        } else {
                                                            j2 = jH;
                                                            i11 = i14;
                                                        }
                                                    }
                                                    i14 = i11 + 1;
                                                    jH = j2;
                                                    zh3Var4 = zh3Var5;
                                                    fC = f3;
                                                    iSave = i10;
                                                    iJ3 = iJ3;
                                                    iJ2 = iJ2;
                                                    i13 = 0;
                                                    f9 = 0.4f;
                                                }
                                            }
                                            int i19 = iSave;
                                            zh3Var3 = zh3Var4;
                                            f2 = fC;
                                            Paint paint2 = kz5Var2.a;
                                            Paint paint3 = kz5Var2.b;
                                            paint2.setShader(null);
                                            paint2.setColor(iJ);
                                            paint2.setStrokeWidth(f2 * 0.16f);
                                            paint2.setMaskFilter(kz5Var2.a(f2 * 0.1f));
                                            paint2.setAlpha(xu9.c((int) (fFloatValue * 0.2f * 255.0f), 0, 255));
                                            canvasA.drawPath(path, paint2);
                                            paint3.setShader(null);
                                            paint3.setColor(iJ);
                                            paint3.setStrokeWidth(f2 * 0.06f);
                                            paint3.setMaskFilter(kz5Var2.a(f2 * 0.03f));
                                            paint3.setAlpha(xu9.c((int) (fFloatValue * 0.4f * 255.0f), 0, 255));
                                            canvasA.drawPath(path, paint3);
                                            canvasA.restoreToCount(i19);
                                        }
                                        gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                    } else {
                                        tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                        float fI2 = fi5Var3.i();
                                        String[] strArr = hu0.a;
                                        ay0.c(runtimeShader, rs1Var2);
                                        float fI3 = ef1.i(tx6Var2.a);
                                        rs1Var = rs1Var2;
                                        long j7 = tx6Var2.a;
                                        runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j7), ef1.f(j7));
                                        long j8 = tx6Var2.b;
                                        runtimeShader.setFloatUniform("in_light", ef1.i(j8), ef1.h(j8), ef1.f(j8));
                                        long j9 = tx6Var2.c;
                                        runtimeShader.setFloatUniform("in_deep", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                                        runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                        runtimeShader.setFloatUniform("in_reach", fC);
                                        float f24 = 0.014f * fC;
                                        if (f24 < 1.0f) {
                                            f24 = 1.0f;
                                        }
                                        runtimeShader.setFloatUniform("in_hair", f24);
                                        float f25 = 0.035f * fC;
                                        if (f25 < 1.0f) {
                                            f25 = 1.0f;
                                        }
                                        runtimeShader.setFloatUniform("in_soft", f25);
                                        runtimeShader.setFloatUniform("in_gain", 1.7f);
                                        runtimeShader.setFloatUniform("in_bloom", 0.1f);
                                        runtimeShader.setFloatUniform("in_time", fI2);
                                        if (z14) {
                                            fB2 = 0.0f;
                                        } else {
                                            fB2 = 0.0f;
                                            int i110 = 0;
                                            while (i110 < 3) {
                                                float f26 = fI2 - (i110 * f5);
                                                if (f26 >= f6) {
                                                    fB2 = (hu0.b(f6, 0.14f, f26) * ((float) Math.pow(0.699999988079071d, i110)) * 0.8f * ((float) Math.exp((-f26) / 0.38f))) + fB2;
                                                }
                                                i110++;
                                                f7 = f7;
                                                f6 = 0.0f;
                                            }
                                        }
                                        float f27 = f7;
                                        runtimeShader.setFloatUniform("in_pulse", fB2);
                                        runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? f27 : 0.0f);
                                        int i20 = 0;
                                        while (i20 < 3) {
                                            if (z14 || i20 >= 3) {
                                                go6Var3 = go6Var2;
                                                f4 = f5;
                                                runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                            } else {
                                                float[] fArr6 = fArr;
                                                if (hu0.d(fArr6, i20, fI2, f5, fC)) {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], fArr6[0], fArr6[1], fArr6[2], fArr6[3]);
                                                } else {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                }
                                            }
                                            i20++;
                                            fI2 = fI2;
                                            go6Var2 = go6Var3;
                                            f5 = f4;
                                        }
                                        lj2.h0(lj2Var2, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                        lj2Var = lj2Var2;
                                    }
                                } else {
                                    lj2Var = lj2Var2;
                                    rs1Var = rs1Var2;
                                }
                                zh3Var3 = zh3Var4;
                                f2 = fC;
                                oy4Var4 = oy4Var4;
                                gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                            }
                        }
                    }
                    return mm7.a;
                }
            };
            ra3Var.k0(obj6);
            objO5 = obj6;
        } else {
            final boolean z14 = z4;
            Object obj7 = new z83() { // from class: cu0
                /* JADX WARN: Code duplicated, block: B:52:0x016d  */
                @Override // defpackage.z83
                public final Object n(Object obj8) {
                    lj2 lj2Var;
                    rs1 rs1Var;
                    float f2;
                    zh3 zh3Var3;
                    int i10;
                    float f3;
                    int i11;
                    long j2;
                    go6 go6Var2;
                    float fB2;
                    go6 go6Var3;
                    float f4;
                    RuntimeShader runtimeShader = runtimeShaderA;
                    lj2 lj2Var2 = (lj2) obj8;
                    lj2Var2.getClass();
                    hi5Var.i();
                    float fFloatValue = ((Number) ljVar3.e()).floatValue();
                    rs1 rs1Var2 = (rs1) x83Var.c();
                    if (pt0.e(rs1Var2)) {
                        zh3 zh3Var4 = zh3Var;
                        if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                            float fC = lj2Var2.C(40.0f);
                            if (fC > 0.0f) {
                                oy4 oy4Var4 = oy4Var2;
                                if (fFloatValue > 0.001f) {
                                    int i12 = Build.VERSION.SDK_INT;
                                    boolean z15 = z14;
                                    float f5 = f;
                                    float f6 = 0.0f;
                                    fi5 fi5Var3 = fi5Var;
                                    float f7 = 1.0f;
                                    if (i12 < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var2)) {
                                        lj2Var = lj2Var2;
                                        float f8 = 1.0f;
                                        rs1Var = rs1Var2;
                                        int i13 = 0;
                                        tx6 tx6Var = (tx6) oy4Var4.getValue();
                                        float fI = fi5Var3.i();
                                        Canvas canvasA = zb.a(lj2Var.J().q());
                                        zf zfVarA = rs1Var.a();
                                        if (!(zfVarA instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        Path path = zfVarA.a;
                                        x16 x16VarA = pt0.a(rs1Var);
                                        if (x16VarA.c - x16VarA.a <= 0.0f || x16VarA.d - x16VarA.b <= 0.0f) {
                                            lj2Var = lj2Var;
                                        } else {
                                            long j3 = tx6Var.a;
                                            long j4 = tx6Var.d;
                                            int iJ = hw4.j(j3);
                                            int iJ2 = hw4.j(hw4.h(j3, j4, 0.35f));
                                            int iJ3 = hw4.j(hw4.h(j3, j4, 0.6f));
                                            long jH = hw4.h(j3, j4, 0.18f);
                                            int iSave = canvasA.save();
                                            canvasA.clipOutPath(path);
                                            kz5 kz5Var2 = kz5Var;
                                            float f9 = 0.4f;
                                            if (!z15) {
                                                Paint paint = kz5Var2.c;
                                                paint.setColor(iJ);
                                                int i14 = 0;
                                                while (i14 < 3) {
                                                    float fC2 = (fI - (i14 * f5)) / hu0.c(i14);
                                                    zh3 zh3Var5 = zh3Var4;
                                                    if (fC2 <= 0.0f || fC2 >= f8) {
                                                        iJ3 = iJ3;
                                                        i10 = iSave;
                                                        iJ2 = iJ2;
                                                        f3 = fC;
                                                        i11 = i14;
                                                        j2 = jH;
                                                    } else {
                                                        f3 = fC;
                                                        float fB3 = hu0.b(0.0f, 0.2f, fC2);
                                                        float fB4 = f8 - hu0.b(0.21f, 0.62f, fC2);
                                                        i10 = iSave;
                                                        float fB5 = (f8 - (hu0.b(0.15f, 0.41f, fC2) * f9)) * fB3 * fB4;
                                                        if (fB5 > 0.002f) {
                                                            Canvas canvas = canvasA;
                                                            double d = i14;
                                                            long j5 = jH;
                                                            i11 = i14;
                                                            float fPow = (float) Math.pow(0.699999988079071d, d);
                                                            float fA = hu0.c.a(fC2) * f3 * fPow;
                                                            float fZ = uq1.z(fB4, 0.5f, 0.5f, j33.a(fC2, 0.25f, 0.75f, f3 * fPow));
                                                            if (fZ > fA) {
                                                                fZ = fA;
                                                            }
                                                            if (fZ >= 0.5f) {
                                                                float f10 = fA - fZ;
                                                                float f11 = fZ;
                                                                float f12 = f8;
                                                                float fC3 = kq5.c(fC2, 0.15f, 0.19999999f, 0.0f, f12);
                                                                float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), f9, 0.6f, fFloatValue * fB5 * (((f12 - ((3.0f - (fC3 * 2.0f)) * (fC3 * fC3))) * 0.3f) + f12) * 0.32f);
                                                                float f13 = f3 * 0.03f;
                                                                float f14 = f11 * 0.25f;
                                                                if (f13 > f14) {
                                                                    f13 = f14;
                                                                }
                                                                if (f13 < 1.0f) {
                                                                    f13 = 1.0f;
                                                                }
                                                                float f15 = (f11 - f13) / 10.0f;
                                                                if (f15 < 0.0f) {
                                                                    f15 = 0.0f;
                                                                }
                                                                canvasA = canvas;
                                                                int iSaveLayer = canvasA.saveLayer(null, null);
                                                                paint.setXfermode(null);
                                                                paint.setColor(iJ);
                                                                paint.setAlpha(xu9.c((int) (fZ2 * 0.35f * 255.0f), i13, 255));
                                                                paint.setMaskFilter(kz5Var2.a(0.08f * f3));
                                                                paint.setStrokeWidth(((0.05f * f3) + fA) * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                float f16 = 0.012f * f3;
                                                                if (f16 < 1.0f) {
                                                                    f16 = 1.0f;
                                                                }
                                                                if (f16 > f13) {
                                                                    f16 = f13;
                                                                }
                                                                paint.setColor(iJ2);
                                                                float f17 = f16;
                                                                paint.setAlpha(xu9.c((int) (0.55f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(2.5f * f13));
                                                                paint.setStrokeWidth(((1.5f * f13) + fA) * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                paint.setXfermode(kz5Var2.d);
                                                                paint.setColor(iJ3);
                                                                paint.setAlpha(xu9.c((int) (1.3f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(f17 * 0.5f));
                                                                paint.setStrokeWidth(fA * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                paint.setColor(iJ2);
                                                                paint.setAlpha(xu9.c((int) (1.1f * fZ2 * 255.0f), 0, 255));
                                                                paint.setMaskFilter(kz5Var2.a(0.7f * f13));
                                                                float f18 = fA - f17;
                                                                paint.setStrokeWidth(f18 * 2.0f);
                                                                canvasA.drawPath(path, paint);
                                                                int i15 = 0;
                                                                while (i15 < 10) {
                                                                    float f19 = f18 - f13;
                                                                    float f20 = f18;
                                                                    float f21 = i15;
                                                                    float f22 = f19 - (f15 * f21);
                                                                    if (f22 <= 0.5f) {
                                                                        break;
                                                                    }
                                                                    float f23 = f21 / 9.0f;
                                                                    int i16 = iJ2;
                                                                    int i17 = i15;
                                                                    float fZ3 = uq1.z((float) Math.pow(1.0f - f23, 1.600000023841858d), 0.96f, 0.04f, fZ2);
                                                                    long j6 = j5;
                                                                    paint.setColor(hw4.j(hw4.h(j6, j3, f23)));
                                                                    paint.setAlpha(xu9.c((int) (fZ3 * 255.0f), 0, 255));
                                                                    paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                    paint.setStrokeWidth(f22 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                    j5 = j6;
                                                                    iJ2 = i16;
                                                                    f13 = f13;
                                                                    i15 = i17 + 1;
                                                                    iSaveLayer = iSaveLayer;
                                                                    f18 = f20;
                                                                    iJ3 = iJ3;
                                                                }
                                                                iJ3 = iJ3;
                                                                iJ2 = iJ2;
                                                                int i18 = iSaveLayer;
                                                                j2 = j5;
                                                                f8 = 1.0f;
                                                                paint.setColor(iJ);
                                                                if (f10 > 0.5f) {
                                                                    paint.setXfermode(kz5Var2.e);
                                                                    paint.setMaskFilter(kz5Var2.a(f15 * 1.2f));
                                                                    paint.setAlpha(255);
                                                                    paint.setStrokeWidth(f10 * 2.0f);
                                                                    canvasA.drawPath(path, paint);
                                                                }
                                                                paint.setXfermode(null);
                                                                canvasA.restoreToCount(i18);
                                                            } else {
                                                                canvasA = canvas;
                                                                j2 = j5;
                                                            }
                                                        } else {
                                                            j2 = jH;
                                                            i11 = i14;
                                                        }
                                                    }
                                                    i14 = i11 + 1;
                                                    jH = j2;
                                                    zh3Var4 = zh3Var5;
                                                    fC = f3;
                                                    iSave = i10;
                                                    iJ3 = iJ3;
                                                    iJ2 = iJ2;
                                                    i13 = 0;
                                                    f9 = 0.4f;
                                                }
                                            }
                                            int i19 = iSave;
                                            zh3Var3 = zh3Var4;
                                            f2 = fC;
                                            Paint paint2 = kz5Var2.a;
                                            Paint paint3 = kz5Var2.b;
                                            paint2.setShader(null);
                                            paint2.setColor(iJ);
                                            paint2.setStrokeWidth(f2 * 0.16f);
                                            paint2.setMaskFilter(kz5Var2.a(f2 * 0.1f));
                                            paint2.setAlpha(xu9.c((int) (fFloatValue * 0.2f * 255.0f), 0, 255));
                                            canvasA.drawPath(path, paint2);
                                            paint3.setShader(null);
                                            paint3.setColor(iJ);
                                            paint3.setStrokeWidth(f2 * 0.06f);
                                            paint3.setMaskFilter(kz5Var2.a(f2 * 0.03f));
                                            paint3.setAlpha(xu9.c((int) (fFloatValue * 0.4f * 255.0f), 0, 255));
                                            canvasA.drawPath(path, paint3);
                                            canvasA.restoreToCount(i19);
                                        }
                                        gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                                    } else {
                                        tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                        float fI2 = fi5Var3.i();
                                        String[] strArr = hu0.a;
                                        ay0.c(runtimeShader, rs1Var2);
                                        float fI3 = ef1.i(tx6Var2.a);
                                        rs1Var = rs1Var2;
                                        long j7 = tx6Var2.a;
                                        runtimeShader.setFloatUniform("in_color", fI3, ef1.h(j7), ef1.f(j7));
                                        long j8 = tx6Var2.b;
                                        runtimeShader.setFloatUniform("in_light", ef1.i(j8), ef1.h(j8), ef1.f(j8));
                                        long j9 = tx6Var2.c;
                                        runtimeShader.setFloatUniform("in_deep", ef1.i(j9), ef1.h(j9), ef1.f(j9));
                                        runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                        runtimeShader.setFloatUniform("in_reach", fC);
                                        float f24 = 0.014f * fC;
                                        if (f24 < 1.0f) {
                                            f24 = 1.0f;
                                        }
                                        runtimeShader.setFloatUniform("in_hair", f24);
                                        float f25 = 0.035f * fC;
                                        if (f25 < 1.0f) {
                                            f25 = 1.0f;
                                        }
                                        runtimeShader.setFloatUniform("in_soft", f25);
                                        runtimeShader.setFloatUniform("in_gain", 1.7f);
                                        runtimeShader.setFloatUniform("in_bloom", 0.1f);
                                        runtimeShader.setFloatUniform("in_time", fI2);
                                        if (z15) {
                                            fB2 = 0.0f;
                                        } else {
                                            fB2 = 0.0f;
                                            int i110 = 0;
                                            while (i110 < 3) {
                                                float f26 = fI2 - (i110 * f5);
                                                if (f26 >= f6) {
                                                    fB2 = (hu0.b(f6, 0.14f, f26) * ((float) Math.pow(0.699999988079071d, i110)) * 0.8f * ((float) Math.exp((-f26) / 0.38f))) + fB2;
                                                }
                                                i110++;
                                                f7 = f7;
                                                f6 = 0.0f;
                                            }
                                        }
                                        float f27 = f7;
                                        runtimeShader.setFloatUniform("in_pulse", fB2);
                                        runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? f27 : 0.0f);
                                        int i20 = 0;
                                        while (i20 < 3) {
                                            if (z15 || i20 >= 3) {
                                                go6Var3 = go6Var2;
                                                f4 = f5;
                                                runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                            } else {
                                                float[] fArr6 = fArr;
                                                if (hu0.d(fArr6, i20, fI2, f5, fC)) {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], fArr6[0], fArr6[1], fArr6[2], fArr6[3]);
                                                } else {
                                                    go6Var3 = go6Var2;
                                                    f4 = f5;
                                                    runtimeShader.setFloatUniform(strArr[i20], 0.0f, 1.0f, 0.0f, 0.0f);
                                                }
                                            }
                                            i20++;
                                            fI2 = fI2;
                                            go6Var2 = go6Var3;
                                            f5 = f4;
                                        }
                                        lj2.h0(lj2Var2, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                        lj2Var = lj2Var2;
                                    }
                                } else {
                                    lj2Var = lj2Var2;
                                    rs1Var = rs1Var2;
                                }
                                zh3Var3 = zh3Var4;
                                f2 = fC;
                                oy4Var4 = oy4Var4;
                                gt0.a(lj2Var, zh3Var3, rs1Var, (tx6) oy4Var4.getValue(), f2);
                            }
                        }
                    }
                    return mm7.a;
                }
            };
            ra3Var.k0(obj7);
            objO5 = obj7;
        }
        return d79.b(lu4Var, (z83) objO5);
    }

    public static final float b(float f, float f2, float f3) {
        float fB = xu9.b((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return ((((6.0f * fB) - 15.0f) * fB) + 10.0f) * fB * fB * fB;
    }

    public static final float c(int i) {
        float f = 1.0f - (i * 0.08f);
        if (f < 0.4f) {
            f = 0.4f;
        }
        return f * 3.3f;
    }

    public static final boolean d(float[] fArr, int i, float f, float f2, float f3) {
        float fC = (f - (i * f2)) / c(i);
        if (fC > 0.0f && fC < 1.0f) {
            float fB = b(0.0f, 0.2f, fC);
            float fB2 = 1.0f - b(0.21f, 0.62f, fC);
            float fB3 = (1.0f - (b(0.15f, 0.41f, fC) * 0.4f)) * fB * fB2;
            if (fB3 > 0.002f) {
                double d = i;
                float fPow = (float) Math.pow(0.699999988079071d, d);
                float fA = c.a(fC) * f3 * fPow;
                float fZ = uq1.z(fB2, 0.5f, 0.5f, j33.a(fC, 0.25f, 0.75f, fPow * f3));
                if (fZ > fA) {
                    fZ = fA;
                }
                if (fZ >= 0.5f) {
                    float fC2 = kq5.c(fC, 0.15f, 0.19999999f, 0.0f, 1.0f);
                    float fZ2 = uq1.z((float) Math.pow(0.699999988079071d, d), 0.4f, 0.6f, (((1.0f - ((3.0f - (fC2 * 2.0f)) * (fC2 * fC2))) * 0.3f) + 1.0f) * fB3 * 0.32f);
                    fArr[0] = fA;
                    fArr[1] = fZ;
                    fArr[2] = fZ2;
                    fArr[3] = fC;
                    return true;
                }
            }
        }
        return false;
    }
}
