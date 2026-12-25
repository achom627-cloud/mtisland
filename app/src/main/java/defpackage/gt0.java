package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RuntimeShader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gt0 {
    public static final String a = uq1.k(ok7.b(), (String) ok7.g.getValue());

    public static final void a(lj2 lj2Var, zh3 zh3Var, rs1 rs1Var, tx6 tx6Var, float f) {
        long j;
        lj2Var.getClass();
        zh3Var.getClass();
        float[] fArr = zh3Var.f;
        tx6Var.getClass();
        if (zh3Var.l == 0) {
            return;
        }
        rq1 rq1VarB = ay0.b(rs1Var);
        int i = zh3Var.l;
        for (int i2 = 0; i2 < i; i2++) {
            float f2 = fArr[i2] / zh3Var.g[i2];
            float fMin = Math.min(1.0f, 6.0f * f2);
            float f3 = 1.0f - f2;
            float f4 = f3 * f3;
            float fSin = (((float) Math.sin((fArr[i2] * zh3Var.j[i2]) + zh3Var.i[i2])) * 0.4f) + 0.6f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(zh3Var.c[i2])) & 4294967295L) | (((long) Float.floatToRawIntBits(zh3Var.b[i2])) << 32);
            float f5 = ay0.f(rs1Var, jFloatToRawIntBits, rq1VarB);
            if (f5 >= 0.0f) {
                float fB = fMin * f4 * fSin * (1.0f - xu9.b((f5 - (f * 0.6f)) / (0.4f * f), 0.0f, 1.0f));
                if (fB > 0.01f) {
                    int i3 = zh3Var.k[i2];
                    long j2 = i3 != 0 ? i3 != 1 ? tx6Var.c : tx6Var.b : tx6Var.a;
                    float f6 = zh3Var.h[i2];
                    if (f6 > lj2Var.b() * 0.6f) {
                        j = jFloatToRawIntBits;
                        lj2.x(lj2Var, ef1.b(0.25f * fB, j2), f6 * 1.8f, j, null, 0, 120);
                    } else {
                        j = jFloatToRawIntBits;
                    }
                    lj2.x(lj2Var, ef1.b(fB * 0.85f, hw4.h(j2, tx6Var.d, 0.45f)), f6, j, null, 0, 120);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:101:0x0244  */
    /* JADX WARN: Code duplicated, block: B:106:0x027c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0280  */
    /* JADX WARN: Code duplicated, block: B:109:0x028a  */
    /* JADX WARN: Code duplicated, block: B:113:0x029c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x029e  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02de  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:138:0x0301  */
    /* JADX WARN: Code duplicated, block: B:140:0x0307  */
    /* JADX WARN: Code duplicated, block: B:146:0x0314  */
    /* JADX WARN: Code duplicated, block: B:148:0x031c  */
    /* JADX WARN: Code duplicated, block: B:154:0x032f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0337  */
    /* JADX WARN: Code duplicated, block: B:162:0x0353  */
    /* JADX WARN: Code duplicated, block: B:164:0x035b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0369 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x036b  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01bb A[PHI: r3 r17 r20
      0x01bb: PHI (r3v16 int) = (r3v12 int), (r3v17 int) binds: [B:71:0x01b9, B:69:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r17v7 zh3) = (r17v3 zh3), (r17v9 zh3) binds: [B:71:0x01b9, B:69:0x01aa] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r20v4 boolean) = (r20v2 boolean), (r20v5 boolean) binds: [B:71:0x01b9, B:69:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Code duplicated, block: B:94:0x022c  */
    public static final lu4 b(lu4 lu4Var, final x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        Object obj;
        boolean z2;
        boolean z3;
        boolean zH;
        Object objO;
        lj ljVar;
        boolean z4;
        Object objO2;
        zh3 zh3Var;
        Object objO3;
        final hi5 hi5Var;
        Object objO4;
        rz5 rz5Var;
        Object objO5;
        float[] fArr;
        Object objO6;
        float[] fArr2;
        zh3 zh3Var2;
        boolean z5;
        int i3;
        boolean z6;
        lj ljVar2;
        boolean zH2;
        Object ft0Var;
        lj ljVar3;
        Object objO7;
        final RuntimeShader runtimeShaderA;
        boolean zF;
        Object objO8;
        final go6 go6Var;
        Object objO9;
        final float[] fArr3;
        Object objO10;
        final yh3 yh3Var;
        final lj ljVar4;
        boolean z7;
        boolean zH3;
        Object objO11;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        boolean z8 = (i2 & 8) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        oy4 oy4VarN = a5a.n(new ef1(j), ra3Var);
        oy4 oy4VarN2 = a5a.n(x83Var, ra3Var);
        float fB = ((dc2) ra3Var.j(ol1.h)).b();
        Object objO12 = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO12 == obj2) {
            objO12 = a5a.k(vz0.e(j, true));
            ra3Var.k0(objO12);
        }
        final oy4 oy4Var = (oy4) objO12;
        Object objO13 = ra3Var.O();
        if (objO13 == obj2) {
            objO13 = pk4.a(0.0f);
            ra3Var.k0(objO13);
        }
        lj ljVar5 = (lj) objO13;
        Object objO14 = ra3Var.O();
        if (objO14 == obj2) {
            objO14 = j33.g(0.0f, ra3Var);
        }
        final fi5 fi5Var = (fi5) objO14;
        Object objO15 = ra3Var.O();
        if (objO15 == obj2) {
            objO15 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO15);
        }
        oy4 oy4Var2 = (oy4) objO15;
        Object objO16 = ra3Var.O();
        if (objO16 == obj2) {
            xh3 xh3Var = new xh3();
            xh3Var.a = -1L;
            ra3Var.k0(xh3Var);
            obj = xh3Var;
        } else {
            obj = objO16;
        }
        xh3 xh3Var2 = (xh3) obj;
        Object objO17 = ra3Var.O();
        if (objO17 == obj2) {
            objO17 = j33.g(1.0f, ra3Var);
        }
        fi5 fi5Var2 = (fi5) objO17;
        Boolean boolValueOf = Boolean.valueOf(z8);
        boolean zH4 = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar5) | ra3Var.f(oy4VarN);
        int i4 = (57344 & i) ^ 24576;
        if (i4 <= 16384 || !ra3Var.g(z8)) {
            z2 = z8;
            if ((i & 24576) != 16384) {
                z3 = false;
            }
            zH = z3 | zH4 | ra3Var.h(xh3Var2);
            objO = ra3Var.O();
            if (!zH || objO == obj2) {
                boolean z9 = z2;
                Object at0Var = new at0(t13Var, ljVar5, z9, xh3Var2, oy4Var2, oy4VarN, oy4Var, fi5Var2, fi5Var, (rp1) null);
                ljVar = ljVar5;
                z4 = z9;
                oy4Var2 = oy4Var2;
                ra3Var.k0(at0Var);
                objO = at0Var;
            } else {
                z4 = z2;
                ljVar = ljVar5;
            }
            f79.d(t13Var, boolValueOf, (n93) objO, ra3Var);
            objO2 = ra3Var.O();
            if (objO2 == r6) {
                objO2 = new zh3(240);
                ra3Var.k0(objO2);
            }
            zh3Var = (zh3) objO2;
            objO3 = ra3Var.O();
            if (objO3 == r6) {
                objO3 = new hi5(0L);
                ra3Var.k0(objO3);
            }
            hi5Var = (hi5) objO3;
            objO4 = ra3Var.O();
            if (objO4 == r6) {
                objO4 = vu9.b(System.nanoTime());
                ra3Var.k0(objO4);
            }
            rz5Var = (rz5) objO4;
            objO5 = ra3Var.O();
            if (objO5 == r6) {
                objO5 = new float[4];
                ra3Var.k0(objO5);
            }
            fArr = (float[]) objO5;
            objO6 = ra3Var.O();
            if (objO6 == r6) {
                objO6 = new float[6];
                ra3Var.k0(objO6);
            }
            fArr2 = (float[]) objO6;
            boolean zH5 = ra3Var.h(ljVar) | ra3Var.h(zh3Var) | ra3Var.h(xh3Var2) | ra3Var.f(oy4VarN2);
            if (i4 > 16384 || !ra3Var.g(z4)) {
                zh3Var2 = zh3Var;
                z5 = z4;
                i3 = i;
                if ((i3 & 24576) != 16384) {
                    z6 = false;
                }
                boolean zH6 = ((((234881024 & i3) ^ 100663296) <= 67108864 && ra3Var.c(90.0f)) || (i3 & 100663296) == 67108864) | zH5 | z6 | ra3Var.h(fArr);
                int i5 = (29360128 & i3) ^ 12582912;
                boolean zC = zH6 | ((i5 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608) | ra3Var.c(fB) | ra3Var.h(rz5Var);
                int i6 = (i3 & 458752) ^ 196608;
                ljVar2 = ljVar;
                zH2 = zC | ((i6 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ra3Var.h(fArr2);
                Object objO18 = ra3Var.O();
                if (!zH2 || objO18 == obj2) {
                    ft0Var = new ft0(ljVar2, zh3Var2, oy4Var2, xh3Var2, z5, fArr, fB, fi5Var2, fi5Var, oy4VarN2, rz5Var, fArr2, hi5Var, null);
                    ljVar3 = ljVar2;
                    ra3Var.k0(ft0Var);
                } else {
                    ft0Var = objO18;
                    ljVar3 = ljVar2;
                }
                f79.c((n93) ft0Var, ra3Var, mm7.a);
                objO7 = ra3Var.O();
                if (objO7 == r6) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        vl2.g();
                        objO7 = vl2.b(a);
                    } else {
                        objO7 = null;
                    }
                    ra3Var.k0(objO7);
                }
                runtimeShaderA = vl2.a(objO7);
                zF = ra3Var.f(runtimeShaderA);
                objO8 = ra3Var.O();
                if (zF || objO8 == r6) {
                    if (Build.VERSION.SDK_INT >= 33 || runtimeShaderA == null) {
                        objO8 = null;
                    } else {
                        objO8 = new y80(runtimeShaderA);
                    }
                    ra3Var.k0(objO8);
                }
                go6Var = (go6) objO8;
                objO9 = ra3Var.O();
                if (objO9 == r6) {
                    objO9 = new float[4];
                    ra3Var.k0(objO9);
                }
                fArr3 = (float[]) objO9;
                objO10 = ra3Var.O();
                if (objO10 == r6) {
                    objO10 = new yh3();
                    ra3Var.k0(objO10);
                }
                yh3Var = (yh3) objO10;
                boolean zH7 = ra3Var.h(ljVar3);
                ljVar4 = ljVar3;
                if (((i3 & 112) ^ 48) <= 32 && ra3Var.f(x83Var)) {
                    z7 = true;
                } else if ((i3 & 48) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zH3 = ((i4 <= 16384 && ra3Var.g(z5)) || (i3 & 24576) == 16384) | zH7 | z7 | ra3Var.h(zh3Var2) | ra3Var.h(fArr3) | ((i6 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ((((3670016 & i3) ^ 1572864) <= 1048576 && ra3Var.c(2.0f)) || (i3 & 1572864) == 1048576) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(yh3Var) | ((i5 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608);
                objO11 = ra3Var.O();
                if (zH3 || objO11 == r6) {
                    final boolean z10 = z5;
                    final zh3 zh3Var3 = zh3Var2;
                    Object obj3 = new z83() { // from class: ys0
                        @Override // defpackage.z83
                        public final Object n(Object obj4) {
                            oy4 oy4Var3;
                            int i7;
                            float f;
                            float f2;
                            go6 go6Var2;
                            RuntimeShader runtimeShader = runtimeShaderA;
                            lj2 lj2Var = (lj2) obj4;
                            lj2Var.getClass();
                            hi5Var.i();
                            float fFloatValue = ((Number) ljVar4.e()).floatValue();
                            rs1 rs1Var = (rs1) x83Var.c();
                            if (pt0.e(rs1Var)) {
                                zh3 zh3Var4 = zh3Var3;
                                if (fFloatValue > 0.001f || zh3Var4.l != 0) {
                                    oy4 oy4Var4 = oy4Var;
                                    if (fFloatValue > 0.001f) {
                                        vr vrVarD = gt0.d(rs1Var);
                                        float f3 = vrVarD.V;
                                        float fI = fi5Var.i();
                                        float[] fArr4 = fArr3;
                                        float fC = gt0.c(fArr4, fI, f3, z10);
                                        float fC2 = lj2Var.C(10.0f);
                                        float fC3 = lj2Var.C(2.0f);
                                        float f4 = 0.0f;
                                        if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var)) {
                                            oy4Var3 = oy4Var4;
                                            tx6 tx6Var = (tx6) oy4Var3.getValue();
                                            yh3 yh3Var2 = yh3Var;
                                            Paint paint = yh3Var2.h;
                                            Path path = yh3Var2.b;
                                            Paint paint2 = yh3Var2.g;
                                            tx6Var.getClass();
                                            long j2 = tx6Var.a;
                                            float[] fArr5 = yh3Var2.c;
                                            PathMeasure pathMeasure = yh3Var2.a;
                                            if (!rs1Var.equals(yh3Var2.d)) {
                                                yh3Var2.d = rs1Var;
                                                zf zfVarA = rs1Var.a();
                                                if (!(zfVarA instanceof zf)) {
                                                    b66.o("Unable to obtain android.graphics.Path");
                                                    return null;
                                                }
                                                pathMeasure.setPath(zfVarA.a, true);
                                                yh3Var2.e = pathMeasure.getLength();
                                                float f5 = (rs1Var.c / 2.0f) + rs1Var.a;
                                                float f6 = (rs1Var.d / 2.0f) + rs1Var.b;
                                                float f7 = Float.MAX_VALUE;
                                                for (float f8 = 0.0f; f8 < yh3Var2.e; f8 += 2.0f) {
                                                    pathMeasure.getPosTan(f8, fArr5, null);
                                                    if (fArr5[1] > f6 && Math.abs(fArr5[0] - f5) < f7) {
                                                        float fAbs = Math.abs(fArr5[0] - f5);
                                                        yh3Var2.f = f8;
                                                        f7 = fAbs;
                                                    }
                                                }
                                            }
                                            if (yh3Var2.e > 0.0f) {
                                                Canvas canvasA = zb.a(lj2Var.J().q());
                                                zf zfVarA2 = rs1Var.a();
                                                if (!(zfVarA2 instanceof zf)) {
                                                    b66.o("Unable to obtain android.graphics.Path");
                                                    return null;
                                                }
                                                Path path2 = zfVarA2.a;
                                                int iSave = canvasA.save();
                                                canvasA.clipOutPath(path2);
                                                if (fC > 0.001f) {
                                                    paint2.setColor(hw4.j(j2));
                                                    paint2.setStrokeWidth(3.0f * fC3);
                                                    paint2.setMaskFilter(yh3Var2.a(1.5f * fC3));
                                                    paint2.setAlpha(xu9.c((int) (fFloatValue * fC * 255.0f), 0, 255));
                                                    canvasA.drawPath(path2, paint2);
                                                }
                                                float f9 = fArr4[2] * fFloatValue;
                                                if (f9 > 0.002f) {
                                                    float f10 = yh3Var2.e / f3;
                                                    float f11 = (fArr4[0] * f10) + yh3Var2.f;
                                                    float f12 = fArr4[1] * f10;
                                                    int i8 = 0;
                                                    while (true) {
                                                        f = f9;
                                                        if (i8 >= 12) {
                                                            break;
                                                        }
                                                        float f13 = i8 / 12.0f;
                                                        int i9 = i8 + 1;
                                                        path.reset();
                                                        float f14 = f11 - ((i9 / 12.0f) * f12);
                                                        float f15 = f11 - (f12 * f13);
                                                        while (f14 < f4) {
                                                            float f16 = f14;
                                                            float f17 = yh3Var2.e;
                                                            f15 += f17;
                                                            f14 = f16 + f17;
                                                        }
                                                        float f18 = f15;
                                                        float f19 = f14;
                                                        float f20 = f12;
                                                        while (true) {
                                                            f2 = yh3Var2.e;
                                                            if (f19 < f2) {
                                                                break;
                                                            }
                                                            f19 -= f2;
                                                            f18 -= f2;
                                                        }
                                                        if (f18 <= f2) {
                                                            pathMeasure.getSegment(f19, f18, path, true);
                                                        } else {
                                                            pathMeasure.getSegment(f19, f2, path, true);
                                                            pathMeasure.getSegment(f4, f18 - yh3Var2.e, path, true);
                                                        }
                                                        float f21 = 1.0f - f13;
                                                        float f22 = f * f21 * f21;
                                                        paint2.setColor(hw4.j(hw4.h(j2, tx6Var.c, f13 * 0.6f)));
                                                        paint2.setStrokeWidth(((f21 * 0.3f) + 0.1f) * fC2);
                                                        paint2.setMaskFilter(yh3Var2.a(((f21 * 0.16f) + 0.08f) * fC2));
                                                        paint2.setAlpha(xu9.c((int) (0.45f * f22 * 255.0f), 0, 255));
                                                        canvasA.drawPath(path, paint2);
                                                        paint2.setStrokeWidth(fC3 * 2.0f);
                                                        paint2.setMaskFilter(yh3Var2.a(fC3 * 0.5f));
                                                        paint2.setAlpha(xu9.c((int) (f22 * 0.9f * 255.0f), 0, 255));
                                                        canvasA.drawPath(path, paint2);
                                                        iSave = iSave;
                                                        f9 = f;
                                                        i8 = i9;
                                                        f12 = f20;
                                                        f11 = f11;
                                                        f4 = 0.0f;
                                                    }
                                                    float f23 = f11;
                                                    i7 = iSave;
                                                    float f24 = yh3Var2.e;
                                                    pathMeasure.getPosTan(((f23 % f24) + f24) % f24, fArr5, null);
                                                    paint.setColor(hw4.j(tx6Var.b));
                                                    paint.setMaskFilter(yh3Var2.a(fC2 * 0.35f));
                                                    paint.setAlpha(xu9.c((int) (f * 0.7f * 255.0f), 0, 255));
                                                    canvasA.drawCircle(fArr5[0], fArr5[1], fC2 * 0.3f, paint);
                                                } else {
                                                    i7 = iSave;
                                                }
                                                canvasA.restoreToCount(i7);
                                            }
                                        } else {
                                            tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                            ay0.c(runtimeShader, rs1Var);
                                            float fI2 = ef1.i(tx6Var2.a);
                                            oy4Var3 = oy4Var4;
                                            float f25 = fC3;
                                            long j3 = tx6Var2.a;
                                            runtimeShader.setFloatUniform("in_color", fI2, ef1.h(j3), ef1.f(j3));
                                            long j4 = tx6Var2.b;
                                            runtimeShader.setFloatUniform("in_light", ef1.i(j4), ef1.h(j4), ef1.f(j4));
                                            long j5 = tx6Var2.c;
                                            runtimeShader.setFloatUniform("in_deep", ef1.i(j5), ef1.h(j5), ef1.f(j5));
                                            runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                            runtimeShader.setFloatUniform("in_reach", fC2);
                                            if (f25 < 0.75f) {
                                                f25 = 0.75f;
                                            }
                                            runtimeShader.setFloatUniform("in_rim", f25);
                                            runtimeShader.setFloatUniform("in_perim", f3);
                                            runtimeShader.setFloatUniform("in_r", vrVarD.U);
                                            runtimeShader.setFloatUniform("in_head", fArr4[0], fArr4[1], fArr4[2], 0.0f);
                                            runtimeShader.setFloatUniform("in_flat", fC);
                                            runtimeShader.setFloatUniform("in_gain", 1.7f);
                                            runtimeShader.setFloatUniform("in_rimk", 0.85f);
                                            runtimeShader.setFloatUniform("in_glowk", 0.45f);
                                            runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? 1.0f : 0.0f);
                                            lj2Var = lj2Var;
                                            lj2.h0(lj2Var, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                        }
                                        rs1Var = rs1Var;
                                        zh3Var4 = zh3Var4;
                                    } else {
                                        rs1Var = rs1Var;
                                        zh3Var4 = zh3Var4;
                                        oy4Var3 = oy4Var4;
                                    }
                                    gt0.a(lj2Var, zh3Var4, rs1Var, (tx6) oy4Var3.getValue(), lj2Var.C(16.0f));
                                }
                            }
                            return mm7.a;
                        }
                    };
                    ra3Var.k0(obj3);
                    objO11 = obj3;
                }
                return d79.b(lu4Var, (z83) objO11);
            }
            zh3Var2 = zh3Var;
            z5 = z4;
            i3 = i;
            z6 = true;
            boolean zH8 = ((((234881024 & i3) ^ 100663296) <= 67108864 && ra3Var.c(90.0f)) || (i3 & 100663296) == 67108864) | zH5 | z6 | ra3Var.h(fArr);
            int i7 = (29360128 & i3) ^ 12582912;
            boolean zC2 = zH8 | ((i7 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608) | ra3Var.c(fB) | ra3Var.h(rz5Var);
            int i8 = (i3 & 458752) ^ 196608;
            ljVar2 = ljVar;
            zH2 = zC2 | ((i8 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ra3Var.h(fArr2);
            Object objO19 = ra3Var.O();
            if (zH2) {
                ft0Var = new ft0(ljVar2, zh3Var2, oy4Var2, xh3Var2, z5, fArr, fB, fi5Var2, fi5Var, oy4VarN2, rz5Var, fArr2, hi5Var, null);
                ljVar3 = ljVar2;
                ra3Var.k0(ft0Var);
            } else {
                ft0Var = new ft0(ljVar2, zh3Var2, oy4Var2, xh3Var2, z5, fArr, fB, fi5Var2, fi5Var, oy4VarN2, rz5Var, fArr2, hi5Var, null);
                ljVar3 = ljVar2;
                ra3Var.k0(ft0Var);
            }
            f79.c((n93) ft0Var, ra3Var, mm7.a);
            objO7 = ra3Var.O();
            if (objO7 == r6) {
                if (Build.VERSION.SDK_INT >= 33) {
                    vl2.g();
                    objO7 = vl2.b(a);
                } else {
                    objO7 = null;
                }
                ra3Var.k0(objO7);
            }
            runtimeShaderA = vl2.a(objO7);
            zF = ra3Var.f(runtimeShaderA);
            objO8 = ra3Var.O();
            if (zF) {
                if (Build.VERSION.SDK_INT >= 33) {
                    objO8 = null;
                } else {
                    objO8 = null;
                }
                ra3Var.k0(objO8);
            } else {
                if (Build.VERSION.SDK_INT >= 33) {
                    objO8 = null;
                } else {
                    objO8 = null;
                }
                ra3Var.k0(objO8);
            }
            go6Var = (go6) objO8;
            objO9 = ra3Var.O();
            if (objO9 == r6) {
                objO9 = new float[4];
                ra3Var.k0(objO9);
            }
            fArr3 = (float[]) objO9;
            objO10 = ra3Var.O();
            if (objO10 == r6) {
                objO10 = new yh3();
                ra3Var.k0(objO10);
            }
            yh3Var = (yh3) objO10;
            boolean zH9 = ra3Var.h(ljVar3);
            ljVar4 = ljVar3;
            if (((i3 & 112) ^ 48) <= 32) {
            }
            if ((i3 & 48) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            zH3 = ((i4 <= 16384 && ra3Var.g(z5)) || (i3 & 24576) == 16384) | zH9 | z7 | ra3Var.h(zh3Var2) | ra3Var.h(fArr3) | ((i8 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ((((3670016 & i3) ^ 1572864) <= 1048576 && ra3Var.c(2.0f)) || (i3 & 1572864) == 1048576) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(yh3Var) | ((i7 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608);
            objO11 = ra3Var.O();
            if (zH3) {
                final boolean z11 = z5;
                final zh3 zh3Var4 = zh3Var2;
                Object obj4 = new z83() { // from class: ys0
                    @Override // defpackage.z83
                    public final Object n(Object obj5) {
                        oy4 oy4Var3;
                        int i9;
                        float f;
                        float f2;
                        go6 go6Var2;
                        RuntimeShader runtimeShader = runtimeShaderA;
                        lj2 lj2Var = (lj2) obj5;
                        lj2Var.getClass();
                        hi5Var.i();
                        float fFloatValue = ((Number) ljVar4.e()).floatValue();
                        rs1 rs1Var = (rs1) x83Var.c();
                        if (pt0.e(rs1Var)) {
                            zh3 zh3Var5 = zh3Var4;
                            if (fFloatValue > 0.001f || zh3Var5.l != 0) {
                                oy4 oy4Var4 = oy4Var;
                                if (fFloatValue > 0.001f) {
                                    vr vrVarD = gt0.d(rs1Var);
                                    float f3 = vrVarD.V;
                                    float fI = fi5Var.i();
                                    float[] fArr4 = fArr3;
                                    float fC = gt0.c(fArr4, fI, f3, z11);
                                    float fC2 = lj2Var.C(10.0f);
                                    float fC3 = lj2Var.C(2.0f);
                                    float f4 = 0.0f;
                                    if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var)) {
                                        oy4Var3 = oy4Var4;
                                        tx6 tx6Var = (tx6) oy4Var3.getValue();
                                        yh3 yh3Var2 = yh3Var;
                                        Paint paint = yh3Var2.h;
                                        Path path = yh3Var2.b;
                                        Paint paint2 = yh3Var2.g;
                                        tx6Var.getClass();
                                        long j2 = tx6Var.a;
                                        float[] fArr5 = yh3Var2.c;
                                        PathMeasure pathMeasure = yh3Var2.a;
                                        if (!rs1Var.equals(yh3Var2.d)) {
                                            yh3Var2.d = rs1Var;
                                            zf zfVarA = rs1Var.a();
                                            if (!(zfVarA instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            pathMeasure.setPath(zfVarA.a, true);
                                            yh3Var2.e = pathMeasure.getLength();
                                            float f5 = (rs1Var.c / 2.0f) + rs1Var.a;
                                            float f6 = (rs1Var.d / 2.0f) + rs1Var.b;
                                            float f7 = Float.MAX_VALUE;
                                            for (float f8 = 0.0f; f8 < yh3Var2.e; f8 += 2.0f) {
                                                pathMeasure.getPosTan(f8, fArr5, null);
                                                if (fArr5[1] > f6 && Math.abs(fArr5[0] - f5) < f7) {
                                                    float fAbs = Math.abs(fArr5[0] - f5);
                                                    yh3Var2.f = f8;
                                                    f7 = fAbs;
                                                }
                                            }
                                        }
                                        if (yh3Var2.e > 0.0f) {
                                            Canvas canvasA = zb.a(lj2Var.J().q());
                                            zf zfVarA2 = rs1Var.a();
                                            if (!(zfVarA2 instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            Path path2 = zfVarA2.a;
                                            int iSave = canvasA.save();
                                            canvasA.clipOutPath(path2);
                                            if (fC > 0.001f) {
                                                paint2.setColor(hw4.j(j2));
                                                paint2.setStrokeWidth(3.0f * fC3);
                                                paint2.setMaskFilter(yh3Var2.a(1.5f * fC3));
                                                paint2.setAlpha(xu9.c((int) (fFloatValue * fC * 255.0f), 0, 255));
                                                canvasA.drawPath(path2, paint2);
                                            }
                                            float f9 = fArr4[2] * fFloatValue;
                                            if (f9 > 0.002f) {
                                                float f10 = yh3Var2.e / f3;
                                                float f11 = (fArr4[0] * f10) + yh3Var2.f;
                                                float f12 = fArr4[1] * f10;
                                                int i10 = 0;
                                                while (true) {
                                                    f = f9;
                                                    if (i10 >= 12) {
                                                        break;
                                                    }
                                                    float f13 = i10 / 12.0f;
                                                    int i11 = i10 + 1;
                                                    path.reset();
                                                    float f14 = f11 - ((i11 / 12.0f) * f12);
                                                    float f15 = f11 - (f12 * f13);
                                                    while (f14 < f4) {
                                                        float f16 = f14;
                                                        float f17 = yh3Var2.e;
                                                        f15 += f17;
                                                        f14 = f16 + f17;
                                                    }
                                                    float f18 = f15;
                                                    float f19 = f14;
                                                    float f20 = f12;
                                                    while (true) {
                                                        f2 = yh3Var2.e;
                                                        if (f19 < f2) {
                                                            break;
                                                        }
                                                        f19 -= f2;
                                                        f18 -= f2;
                                                    }
                                                    if (f18 <= f2) {
                                                        pathMeasure.getSegment(f19, f18, path, true);
                                                    } else {
                                                        pathMeasure.getSegment(f19, f2, path, true);
                                                        pathMeasure.getSegment(f4, f18 - yh3Var2.e, path, true);
                                                    }
                                                    float f21 = 1.0f - f13;
                                                    float f22 = f * f21 * f21;
                                                    paint2.setColor(hw4.j(hw4.h(j2, tx6Var.c, f13 * 0.6f)));
                                                    paint2.setStrokeWidth(((f21 * 0.3f) + 0.1f) * fC2);
                                                    paint2.setMaskFilter(yh3Var2.a(((f21 * 0.16f) + 0.08f) * fC2));
                                                    paint2.setAlpha(xu9.c((int) (0.45f * f22 * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint2);
                                                    paint2.setStrokeWidth(fC3 * 2.0f);
                                                    paint2.setMaskFilter(yh3Var2.a(fC3 * 0.5f));
                                                    paint2.setAlpha(xu9.c((int) (f22 * 0.9f * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint2);
                                                    iSave = iSave;
                                                    f9 = f;
                                                    i10 = i11;
                                                    f12 = f20;
                                                    f11 = f11;
                                                    f4 = 0.0f;
                                                }
                                                float f23 = f11;
                                                i9 = iSave;
                                                float f24 = yh3Var2.e;
                                                pathMeasure.getPosTan(((f23 % f24) + f24) % f24, fArr5, null);
                                                paint.setColor(hw4.j(tx6Var.b));
                                                paint.setMaskFilter(yh3Var2.a(fC2 * 0.35f));
                                                paint.setAlpha(xu9.c((int) (f * 0.7f * 255.0f), 0, 255));
                                                canvasA.drawCircle(fArr5[0], fArr5[1], fC2 * 0.3f, paint);
                                            } else {
                                                i9 = iSave;
                                            }
                                            canvasA.restoreToCount(i9);
                                        }
                                    } else {
                                        tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                        ay0.c(runtimeShader, rs1Var);
                                        float fI2 = ef1.i(tx6Var2.a);
                                        oy4Var3 = oy4Var4;
                                        float f25 = fC3;
                                        long j3 = tx6Var2.a;
                                        runtimeShader.setFloatUniform("in_color", fI2, ef1.h(j3), ef1.f(j3));
                                        long j4 = tx6Var2.b;
                                        runtimeShader.setFloatUniform("in_light", ef1.i(j4), ef1.h(j4), ef1.f(j4));
                                        long j5 = tx6Var2.c;
                                        runtimeShader.setFloatUniform("in_deep", ef1.i(j5), ef1.h(j5), ef1.f(j5));
                                        runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                        runtimeShader.setFloatUniform("in_reach", fC2);
                                        if (f25 < 0.75f) {
                                            f25 = 0.75f;
                                        }
                                        runtimeShader.setFloatUniform("in_rim", f25);
                                        runtimeShader.setFloatUniform("in_perim", f3);
                                        runtimeShader.setFloatUniform("in_r", vrVarD.U);
                                        runtimeShader.setFloatUniform("in_head", fArr4[0], fArr4[1], fArr4[2], 0.0f);
                                        runtimeShader.setFloatUniform("in_flat", fC);
                                        runtimeShader.setFloatUniform("in_gain", 1.7f);
                                        runtimeShader.setFloatUniform("in_rimk", 0.85f);
                                        runtimeShader.setFloatUniform("in_glowk", 0.45f);
                                        runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? 1.0f : 0.0f);
                                        lj2Var = lj2Var;
                                        lj2.h0(lj2Var, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                    }
                                    rs1Var = rs1Var;
                                    zh3Var5 = zh3Var5;
                                } else {
                                    rs1Var = rs1Var;
                                    zh3Var5 = zh3Var5;
                                    oy4Var3 = oy4Var4;
                                }
                                gt0.a(lj2Var, zh3Var5, rs1Var, (tx6) oy4Var3.getValue(), lj2Var.C(16.0f));
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj4);
                objO11 = obj4;
            } else {
                final boolean z12 = z5;
                final zh3 zh3Var5 = zh3Var2;
                Object obj5 = new z83() { // from class: ys0
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        oy4 oy4Var3;
                        int i9;
                        float f;
                        float f2;
                        go6 go6Var2;
                        RuntimeShader runtimeShader = runtimeShaderA;
                        lj2 lj2Var = (lj2) obj6;
                        lj2Var.getClass();
                        hi5Var.i();
                        float fFloatValue = ((Number) ljVar4.e()).floatValue();
                        rs1 rs1Var = (rs1) x83Var.c();
                        if (pt0.e(rs1Var)) {
                            zh3 zh3Var6 = zh3Var5;
                            if (fFloatValue > 0.001f || zh3Var6.l != 0) {
                                oy4 oy4Var4 = oy4Var;
                                if (fFloatValue > 0.001f) {
                                    vr vrVarD = gt0.d(rs1Var);
                                    float f3 = vrVarD.V;
                                    float fI = fi5Var.i();
                                    float[] fArr4 = fArr3;
                                    float fC = gt0.c(fArr4, fI, f3, z12);
                                    float fC2 = lj2Var.C(10.0f);
                                    float fC3 = lj2Var.C(2.0f);
                                    float f4 = 0.0f;
                                    if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var)) {
                                        oy4Var3 = oy4Var4;
                                        tx6 tx6Var = (tx6) oy4Var3.getValue();
                                        yh3 yh3Var2 = yh3Var;
                                        Paint paint = yh3Var2.h;
                                        Path path = yh3Var2.b;
                                        Paint paint2 = yh3Var2.g;
                                        tx6Var.getClass();
                                        long j2 = tx6Var.a;
                                        float[] fArr5 = yh3Var2.c;
                                        PathMeasure pathMeasure = yh3Var2.a;
                                        if (!rs1Var.equals(yh3Var2.d)) {
                                            yh3Var2.d = rs1Var;
                                            zf zfVarA = rs1Var.a();
                                            if (!(zfVarA instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            pathMeasure.setPath(zfVarA.a, true);
                                            yh3Var2.e = pathMeasure.getLength();
                                            float f5 = (rs1Var.c / 2.0f) + rs1Var.a;
                                            float f6 = (rs1Var.d / 2.0f) + rs1Var.b;
                                            float f7 = Float.MAX_VALUE;
                                            for (float f8 = 0.0f; f8 < yh3Var2.e; f8 += 2.0f) {
                                                pathMeasure.getPosTan(f8, fArr5, null);
                                                if (fArr5[1] > f6 && Math.abs(fArr5[0] - f5) < f7) {
                                                    float fAbs = Math.abs(fArr5[0] - f5);
                                                    yh3Var2.f = f8;
                                                    f7 = fAbs;
                                                }
                                            }
                                        }
                                        if (yh3Var2.e > 0.0f) {
                                            Canvas canvasA = zb.a(lj2Var.J().q());
                                            zf zfVarA2 = rs1Var.a();
                                            if (!(zfVarA2 instanceof zf)) {
                                                b66.o("Unable to obtain android.graphics.Path");
                                                return null;
                                            }
                                            Path path2 = zfVarA2.a;
                                            int iSave = canvasA.save();
                                            canvasA.clipOutPath(path2);
                                            if (fC > 0.001f) {
                                                paint2.setColor(hw4.j(j2));
                                                paint2.setStrokeWidth(3.0f * fC3);
                                                paint2.setMaskFilter(yh3Var2.a(1.5f * fC3));
                                                paint2.setAlpha(xu9.c((int) (fFloatValue * fC * 255.0f), 0, 255));
                                                canvasA.drawPath(path2, paint2);
                                            }
                                            float f9 = fArr4[2] * fFloatValue;
                                            if (f9 > 0.002f) {
                                                float f10 = yh3Var2.e / f3;
                                                float f11 = (fArr4[0] * f10) + yh3Var2.f;
                                                float f12 = fArr4[1] * f10;
                                                int i10 = 0;
                                                while (true) {
                                                    f = f9;
                                                    if (i10 >= 12) {
                                                        break;
                                                    }
                                                    float f13 = i10 / 12.0f;
                                                    int i11 = i10 + 1;
                                                    path.reset();
                                                    float f14 = f11 - ((i11 / 12.0f) * f12);
                                                    float f15 = f11 - (f12 * f13);
                                                    while (f14 < f4) {
                                                        float f16 = f14;
                                                        float f17 = yh3Var2.e;
                                                        f15 += f17;
                                                        f14 = f16 + f17;
                                                    }
                                                    float f18 = f15;
                                                    float f19 = f14;
                                                    float f20 = f12;
                                                    while (true) {
                                                        f2 = yh3Var2.e;
                                                        if (f19 < f2) {
                                                            break;
                                                        }
                                                        f19 -= f2;
                                                        f18 -= f2;
                                                    }
                                                    if (f18 <= f2) {
                                                        pathMeasure.getSegment(f19, f18, path, true);
                                                    } else {
                                                        pathMeasure.getSegment(f19, f2, path, true);
                                                        pathMeasure.getSegment(f4, f18 - yh3Var2.e, path, true);
                                                    }
                                                    float f21 = 1.0f - f13;
                                                    float f22 = f * f21 * f21;
                                                    paint2.setColor(hw4.j(hw4.h(j2, tx6Var.c, f13 * 0.6f)));
                                                    paint2.setStrokeWidth(((f21 * 0.3f) + 0.1f) * fC2);
                                                    paint2.setMaskFilter(yh3Var2.a(((f21 * 0.16f) + 0.08f) * fC2));
                                                    paint2.setAlpha(xu9.c((int) (0.45f * f22 * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint2);
                                                    paint2.setStrokeWidth(fC3 * 2.0f);
                                                    paint2.setMaskFilter(yh3Var2.a(fC3 * 0.5f));
                                                    paint2.setAlpha(xu9.c((int) (f22 * 0.9f * 255.0f), 0, 255));
                                                    canvasA.drawPath(path, paint2);
                                                    iSave = iSave;
                                                    f9 = f;
                                                    i10 = i11;
                                                    f12 = f20;
                                                    f11 = f11;
                                                    f4 = 0.0f;
                                                }
                                                float f23 = f11;
                                                i9 = iSave;
                                                float f24 = yh3Var2.e;
                                                pathMeasure.getPosTan(((f23 % f24) + f24) % f24, fArr5, null);
                                                paint.setColor(hw4.j(tx6Var.b));
                                                paint.setMaskFilter(yh3Var2.a(fC2 * 0.35f));
                                                paint.setAlpha(xu9.c((int) (f * 0.7f * 255.0f), 0, 255));
                                                canvasA.drawCircle(fArr5[0], fArr5[1], fC2 * 0.3f, paint);
                                            } else {
                                                i9 = iSave;
                                            }
                                            canvasA.restoreToCount(i9);
                                        }
                                    } else {
                                        tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                        ay0.c(runtimeShader, rs1Var);
                                        float fI2 = ef1.i(tx6Var2.a);
                                        oy4Var3 = oy4Var4;
                                        float f25 = fC3;
                                        long j3 = tx6Var2.a;
                                        runtimeShader.setFloatUniform("in_color", fI2, ef1.h(j3), ef1.f(j3));
                                        long j4 = tx6Var2.b;
                                        runtimeShader.setFloatUniform("in_light", ef1.i(j4), ef1.h(j4), ef1.f(j4));
                                        long j5 = tx6Var2.c;
                                        runtimeShader.setFloatUniform("in_deep", ef1.i(j5), ef1.h(j5), ef1.f(j5));
                                        runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                        runtimeShader.setFloatUniform("in_reach", fC2);
                                        if (f25 < 0.75f) {
                                            f25 = 0.75f;
                                        }
                                        runtimeShader.setFloatUniform("in_rim", f25);
                                        runtimeShader.setFloatUniform("in_perim", f3);
                                        runtimeShader.setFloatUniform("in_r", vrVarD.U);
                                        runtimeShader.setFloatUniform("in_head", fArr4[0], fArr4[1], fArr4[2], 0.0f);
                                        runtimeShader.setFloatUniform("in_flat", fC);
                                        runtimeShader.setFloatUniform("in_gain", 1.7f);
                                        runtimeShader.setFloatUniform("in_rimk", 0.85f);
                                        runtimeShader.setFloatUniform("in_glowk", 0.45f);
                                        runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? 1.0f : 0.0f);
                                        lj2Var = lj2Var;
                                        lj2.h0(lj2Var, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                    }
                                    rs1Var = rs1Var;
                                    zh3Var6 = zh3Var6;
                                } else {
                                    rs1Var = rs1Var;
                                    zh3Var6 = zh3Var6;
                                    oy4Var3 = oy4Var4;
                                }
                                gt0.a(lj2Var, zh3Var6, rs1Var, (tx6) oy4Var3.getValue(), lj2Var.C(16.0f));
                            }
                        }
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj5);
                objO11 = obj5;
            }
            return d79.b(lu4Var, (z83) objO11);
        }
        z2 = z8;
        z3 = true;
        zH = z3 | zH4 | ra3Var.h(xh3Var2);
        objO = ra3Var.O();
        if (zH) {
            boolean z13 = z2;
            Object at0Var2 = new at0(t13Var, ljVar5, z13, xh3Var2, oy4Var2, oy4VarN, oy4Var, fi5Var2, fi5Var, (rp1) null);
            ljVar = ljVar5;
            z4 = z13;
            oy4Var2 = oy4Var2;
            ra3Var.k0(at0Var2);
            objO = at0Var2;
        } else {
            boolean z14 = z2;
            Object at0Var3 = new at0(t13Var, ljVar5, z14, xh3Var2, oy4Var2, oy4VarN, oy4Var, fi5Var2, fi5Var, (rp1) null);
            ljVar = ljVar5;
            z4 = z14;
            oy4Var2 = oy4Var2;
            ra3Var.k0(at0Var3);
            objO = at0Var3;
        }
        f79.d(t13Var, boolValueOf, (n93) objO, ra3Var);
        objO2 = ra3Var.O();
        if (objO2 == r6) {
            objO2 = new zh3(240);
            ra3Var.k0(objO2);
        }
        zh3Var = (zh3) objO2;
        objO3 = ra3Var.O();
        if (objO3 == r6) {
            objO3 = new hi5(0L);
            ra3Var.k0(objO3);
        }
        hi5Var = (hi5) objO3;
        objO4 = ra3Var.O();
        if (objO4 == r6) {
            objO4 = vu9.b(System.nanoTime());
            ra3Var.k0(objO4);
        }
        rz5Var = (rz5) objO4;
        objO5 = ra3Var.O();
        if (objO5 == r6) {
            objO5 = new float[4];
            ra3Var.k0(objO5);
        }
        fArr = (float[]) objO5;
        objO6 = ra3Var.O();
        if (objO6 == r6) {
            objO6 = new float[6];
            ra3Var.k0(objO6);
        }
        fArr2 = (float[]) objO6;
        boolean zH10 = ra3Var.h(ljVar) | ra3Var.h(zh3Var) | ra3Var.h(xh3Var2) | ra3Var.f(oy4VarN2);
        if (i4 > 16384) {
            zh3Var2 = zh3Var;
            z5 = z4;
            i3 = i;
            if ((i3 & 24576) != 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            zh3Var2 = zh3Var;
            z5 = z4;
            i3 = i;
            if ((i3 & 24576) != 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        boolean zH11 = ((((234881024 & i3) ^ 100663296) <= 67108864 && ra3Var.c(90.0f)) || (i3 & 100663296) == 67108864) | zH10 | z6 | ra3Var.h(fArr);
        int i9 = (29360128 & i3) ^ 12582912;
        boolean zC3 = zH11 | ((i9 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608) | ra3Var.c(fB) | ra3Var.h(rz5Var);
        int i10 = (i3 & 458752) ^ 196608;
        ljVar2 = ljVar;
        zH2 = zC3 | ((i10 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ra3Var.h(fArr2);
        Object objO110 = ra3Var.O();
        if (zH2) {
            ft0Var = new ft0(ljVar2, zh3Var2, oy4Var2, xh3Var2, z5, fArr, fB, fi5Var2, fi5Var, oy4VarN2, rz5Var, fArr2, hi5Var, null);
            ljVar3 = ljVar2;
            ra3Var.k0(ft0Var);
        } else {
            ft0Var = new ft0(ljVar2, zh3Var2, oy4Var2, xh3Var2, z5, fArr, fB, fi5Var2, fi5Var, oy4VarN2, rz5Var, fArr2, hi5Var, null);
            ljVar3 = ljVar2;
            ra3Var.k0(ft0Var);
        }
        f79.c((n93) ft0Var, ra3Var, mm7.a);
        objO7 = ra3Var.O();
        if (objO7 == r6) {
            if (Build.VERSION.SDK_INT >= 33) {
                vl2.g();
                objO7 = vl2.b(a);
            } else {
                objO7 = null;
            }
            ra3Var.k0(objO7);
        }
        runtimeShaderA = vl2.a(objO7);
        zF = ra3Var.f(runtimeShaderA);
        objO8 = ra3Var.O();
        if (zF) {
            if (Build.VERSION.SDK_INT >= 33) {
                objO8 = null;
            } else {
                objO8 = null;
            }
            ra3Var.k0(objO8);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                objO8 = null;
            } else {
                objO8 = null;
            }
            ra3Var.k0(objO8);
        }
        go6Var = (go6) objO8;
        objO9 = ra3Var.O();
        if (objO9 == r6) {
            objO9 = new float[4];
            ra3Var.k0(objO9);
        }
        fArr3 = (float[]) objO9;
        objO10 = ra3Var.O();
        if (objO10 == r6) {
            objO10 = new yh3();
            ra3Var.k0(objO10);
        }
        yh3Var = (yh3) objO10;
        boolean zH12 = ra3Var.h(ljVar3);
        ljVar4 = ljVar3;
        if (((i3 & 112) ^ 48) <= 32) {
        }
        if ((i3 & 48) == 32) {
            z7 = true;
        } else {
            z7 = false;
        }
        zH3 = ((i4 <= 16384 && ra3Var.g(z5)) || (i3 & 24576) == 16384) | zH12 | z7 | ra3Var.h(zh3Var2) | ra3Var.h(fArr3) | ((i10 <= 131072 && ra3Var.c(10.0f)) || (i3 & 196608) == 131072) | ((((3670016 & i3) ^ 1572864) <= 1048576 && ra3Var.c(2.0f)) || (i3 & 1572864) == 1048576) | ra3Var.h(runtimeShaderA) | ra3Var.f(go6Var) | ra3Var.h(yh3Var) | ((i9 <= 8388608 && ra3Var.c(16.0f)) || (i3 & 12582912) == 8388608);
        objO11 = ra3Var.O();
        if (zH3) {
            final boolean z15 = z5;
            final zh3 zh3Var6 = zh3Var2;
            Object obj6 = new z83() { // from class: ys0
                @Override // defpackage.z83
                public final Object n(Object obj7) {
                    oy4 oy4Var3;
                    int i11;
                    float f;
                    float f2;
                    go6 go6Var2;
                    RuntimeShader runtimeShader = runtimeShaderA;
                    lj2 lj2Var = (lj2) obj7;
                    lj2Var.getClass();
                    hi5Var.i();
                    float fFloatValue = ((Number) ljVar4.e()).floatValue();
                    rs1 rs1Var = (rs1) x83Var.c();
                    if (pt0.e(rs1Var)) {
                        zh3 zh3Var7 = zh3Var6;
                        if (fFloatValue > 0.001f || zh3Var7.l != 0) {
                            oy4 oy4Var4 = oy4Var;
                            if (fFloatValue > 0.001f) {
                                vr vrVarD = gt0.d(rs1Var);
                                float f3 = vrVarD.V;
                                float fI = fi5Var.i();
                                float[] fArr4 = fArr3;
                                float fC = gt0.c(fArr4, fI, f3, z15);
                                float fC2 = lj2Var.C(10.0f);
                                float fC3 = lj2Var.C(2.0f);
                                float f4 = 0.0f;
                                if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var)) {
                                    oy4Var3 = oy4Var4;
                                    tx6 tx6Var = (tx6) oy4Var3.getValue();
                                    yh3 yh3Var2 = yh3Var;
                                    Paint paint = yh3Var2.h;
                                    Path path = yh3Var2.b;
                                    Paint paint2 = yh3Var2.g;
                                    tx6Var.getClass();
                                    long j2 = tx6Var.a;
                                    float[] fArr5 = yh3Var2.c;
                                    PathMeasure pathMeasure = yh3Var2.a;
                                    if (!rs1Var.equals(yh3Var2.d)) {
                                        yh3Var2.d = rs1Var;
                                        zf zfVarA = rs1Var.a();
                                        if (!(zfVarA instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        pathMeasure.setPath(zfVarA.a, true);
                                        yh3Var2.e = pathMeasure.getLength();
                                        float f5 = (rs1Var.c / 2.0f) + rs1Var.a;
                                        float f6 = (rs1Var.d / 2.0f) + rs1Var.b;
                                        float f7 = Float.MAX_VALUE;
                                        for (float f8 = 0.0f; f8 < yh3Var2.e; f8 += 2.0f) {
                                            pathMeasure.getPosTan(f8, fArr5, null);
                                            if (fArr5[1] > f6 && Math.abs(fArr5[0] - f5) < f7) {
                                                float fAbs = Math.abs(fArr5[0] - f5);
                                                yh3Var2.f = f8;
                                                f7 = fAbs;
                                            }
                                        }
                                    }
                                    if (yh3Var2.e > 0.0f) {
                                        Canvas canvasA = zb.a(lj2Var.J().q());
                                        zf zfVarA2 = rs1Var.a();
                                        if (!(zfVarA2 instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        Path path2 = zfVarA2.a;
                                        int iSave = canvasA.save();
                                        canvasA.clipOutPath(path2);
                                        if (fC > 0.001f) {
                                            paint2.setColor(hw4.j(j2));
                                            paint2.setStrokeWidth(3.0f * fC3);
                                            paint2.setMaskFilter(yh3Var2.a(1.5f * fC3));
                                            paint2.setAlpha(xu9.c((int) (fFloatValue * fC * 255.0f), 0, 255));
                                            canvasA.drawPath(path2, paint2);
                                        }
                                        float f9 = fArr4[2] * fFloatValue;
                                        if (f9 > 0.002f) {
                                            float f10 = yh3Var2.e / f3;
                                            float f11 = (fArr4[0] * f10) + yh3Var2.f;
                                            float f12 = fArr4[1] * f10;
                                            int i12 = 0;
                                            while (true) {
                                                f = f9;
                                                if (i12 >= 12) {
                                                    break;
                                                }
                                                float f13 = i12 / 12.0f;
                                                int i13 = i12 + 1;
                                                path.reset();
                                                float f14 = f11 - ((i13 / 12.0f) * f12);
                                                float f15 = f11 - (f12 * f13);
                                                while (f14 < f4) {
                                                    float f16 = f14;
                                                    float f17 = yh3Var2.e;
                                                    f15 += f17;
                                                    f14 = f16 + f17;
                                                }
                                                float f18 = f15;
                                                float f19 = f14;
                                                float f20 = f12;
                                                while (true) {
                                                    f2 = yh3Var2.e;
                                                    if (f19 < f2) {
                                                        break;
                                                    }
                                                    f19 -= f2;
                                                    f18 -= f2;
                                                }
                                                if (f18 <= f2) {
                                                    pathMeasure.getSegment(f19, f18, path, true);
                                                } else {
                                                    pathMeasure.getSegment(f19, f2, path, true);
                                                    pathMeasure.getSegment(f4, f18 - yh3Var2.e, path, true);
                                                }
                                                float f21 = 1.0f - f13;
                                                float f22 = f * f21 * f21;
                                                paint2.setColor(hw4.j(hw4.h(j2, tx6Var.c, f13 * 0.6f)));
                                                paint2.setStrokeWidth(((f21 * 0.3f) + 0.1f) * fC2);
                                                paint2.setMaskFilter(yh3Var2.a(((f21 * 0.16f) + 0.08f) * fC2));
                                                paint2.setAlpha(xu9.c((int) (0.45f * f22 * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                paint2.setStrokeWidth(fC3 * 2.0f);
                                                paint2.setMaskFilter(yh3Var2.a(fC3 * 0.5f));
                                                paint2.setAlpha(xu9.c((int) (f22 * 0.9f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                iSave = iSave;
                                                f9 = f;
                                                i12 = i13;
                                                f12 = f20;
                                                f11 = f11;
                                                f4 = 0.0f;
                                            }
                                            float f23 = f11;
                                            i11 = iSave;
                                            float f24 = yh3Var2.e;
                                            pathMeasure.getPosTan(((f23 % f24) + f24) % f24, fArr5, null);
                                            paint.setColor(hw4.j(tx6Var.b));
                                            paint.setMaskFilter(yh3Var2.a(fC2 * 0.35f));
                                            paint.setAlpha(xu9.c((int) (f * 0.7f * 255.0f), 0, 255));
                                            canvasA.drawCircle(fArr5[0], fArr5[1], fC2 * 0.3f, paint);
                                        } else {
                                            i11 = iSave;
                                        }
                                        canvasA.restoreToCount(i11);
                                    }
                                } else {
                                    tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                    ay0.c(runtimeShader, rs1Var);
                                    float fI2 = ef1.i(tx6Var2.a);
                                    oy4Var3 = oy4Var4;
                                    float f25 = fC3;
                                    long j3 = tx6Var2.a;
                                    runtimeShader.setFloatUniform("in_color", fI2, ef1.h(j3), ef1.f(j3));
                                    long j4 = tx6Var2.b;
                                    runtimeShader.setFloatUniform("in_light", ef1.i(j4), ef1.h(j4), ef1.f(j4));
                                    long j5 = tx6Var2.c;
                                    runtimeShader.setFloatUniform("in_deep", ef1.i(j5), ef1.h(j5), ef1.f(j5));
                                    runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                    runtimeShader.setFloatUniform("in_reach", fC2);
                                    if (f25 < 0.75f) {
                                        f25 = 0.75f;
                                    }
                                    runtimeShader.setFloatUniform("in_rim", f25);
                                    runtimeShader.setFloatUniform("in_perim", f3);
                                    runtimeShader.setFloatUniform("in_r", vrVarD.U);
                                    runtimeShader.setFloatUniform("in_head", fArr4[0], fArr4[1], fArr4[2], 0.0f);
                                    runtimeShader.setFloatUniform("in_flat", fC);
                                    runtimeShader.setFloatUniform("in_gain", 1.7f);
                                    runtimeShader.setFloatUniform("in_rimk", 0.85f);
                                    runtimeShader.setFloatUniform("in_glowk", 0.45f);
                                    runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? 1.0f : 0.0f);
                                    lj2Var = lj2Var;
                                    lj2.h0(lj2Var, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                }
                                rs1Var = rs1Var;
                                zh3Var7 = zh3Var7;
                            } else {
                                rs1Var = rs1Var;
                                zh3Var7 = zh3Var7;
                                oy4Var3 = oy4Var4;
                            }
                            gt0.a(lj2Var, zh3Var7, rs1Var, (tx6) oy4Var3.getValue(), lj2Var.C(16.0f));
                        }
                    }
                    return mm7.a;
                }
            };
            ra3Var.k0(obj6);
            objO11 = obj6;
        } else {
            final boolean z16 = z5;
            final zh3 zh3Var7 = zh3Var2;
            Object obj7 = new z83() { // from class: ys0
                @Override // defpackage.z83
                public final Object n(Object obj8) {
                    oy4 oy4Var3;
                    int i11;
                    float f;
                    float f2;
                    go6 go6Var2;
                    RuntimeShader runtimeShader = runtimeShaderA;
                    lj2 lj2Var = (lj2) obj8;
                    lj2Var.getClass();
                    hi5Var.i();
                    float fFloatValue = ((Number) ljVar4.e()).floatValue();
                    rs1 rs1Var = (rs1) x83Var.c();
                    if (pt0.e(rs1Var)) {
                        zh3 zh3Var8 = zh3Var7;
                        if (fFloatValue > 0.001f || zh3Var8.l != 0) {
                            oy4 oy4Var4 = oy4Var;
                            if (fFloatValue > 0.001f) {
                                vr vrVarD = gt0.d(rs1Var);
                                float f3 = vrVarD.V;
                                float fI = fi5Var.i();
                                float[] fArr4 = fArr3;
                                float fC = gt0.c(fArr4, fI, f3, z16);
                                float fC2 = lj2Var.C(10.0f);
                                float fC3 = lj2Var.C(2.0f);
                                float f4 = 0.0f;
                                if (Build.VERSION.SDK_INT < 33 || runtimeShader == null || (go6Var2 = go6Var) == null || !z2a.a(lj2Var)) {
                                    oy4Var3 = oy4Var4;
                                    tx6 tx6Var = (tx6) oy4Var3.getValue();
                                    yh3 yh3Var2 = yh3Var;
                                    Paint paint = yh3Var2.h;
                                    Path path = yh3Var2.b;
                                    Paint paint2 = yh3Var2.g;
                                    tx6Var.getClass();
                                    long j2 = tx6Var.a;
                                    float[] fArr5 = yh3Var2.c;
                                    PathMeasure pathMeasure = yh3Var2.a;
                                    if (!rs1Var.equals(yh3Var2.d)) {
                                        yh3Var2.d = rs1Var;
                                        zf zfVarA = rs1Var.a();
                                        if (!(zfVarA instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        pathMeasure.setPath(zfVarA.a, true);
                                        yh3Var2.e = pathMeasure.getLength();
                                        float f5 = (rs1Var.c / 2.0f) + rs1Var.a;
                                        float f6 = (rs1Var.d / 2.0f) + rs1Var.b;
                                        float f7 = Float.MAX_VALUE;
                                        for (float f8 = 0.0f; f8 < yh3Var2.e; f8 += 2.0f) {
                                            pathMeasure.getPosTan(f8, fArr5, null);
                                            if (fArr5[1] > f6 && Math.abs(fArr5[0] - f5) < f7) {
                                                float fAbs = Math.abs(fArr5[0] - f5);
                                                yh3Var2.f = f8;
                                                f7 = fAbs;
                                            }
                                        }
                                    }
                                    if (yh3Var2.e > 0.0f) {
                                        Canvas canvasA = zb.a(lj2Var.J().q());
                                        zf zfVarA2 = rs1Var.a();
                                        if (!(zfVarA2 instanceof zf)) {
                                            b66.o("Unable to obtain android.graphics.Path");
                                            return null;
                                        }
                                        Path path2 = zfVarA2.a;
                                        int iSave = canvasA.save();
                                        canvasA.clipOutPath(path2);
                                        if (fC > 0.001f) {
                                            paint2.setColor(hw4.j(j2));
                                            paint2.setStrokeWidth(3.0f * fC3);
                                            paint2.setMaskFilter(yh3Var2.a(1.5f * fC3));
                                            paint2.setAlpha(xu9.c((int) (fFloatValue * fC * 255.0f), 0, 255));
                                            canvasA.drawPath(path2, paint2);
                                        }
                                        float f9 = fArr4[2] * fFloatValue;
                                        if (f9 > 0.002f) {
                                            float f10 = yh3Var2.e / f3;
                                            float f11 = (fArr4[0] * f10) + yh3Var2.f;
                                            float f12 = fArr4[1] * f10;
                                            int i12 = 0;
                                            while (true) {
                                                f = f9;
                                                if (i12 >= 12) {
                                                    break;
                                                }
                                                float f13 = i12 / 12.0f;
                                                int i13 = i12 + 1;
                                                path.reset();
                                                float f14 = f11 - ((i13 / 12.0f) * f12);
                                                float f15 = f11 - (f12 * f13);
                                                while (f14 < f4) {
                                                    float f16 = f14;
                                                    float f17 = yh3Var2.e;
                                                    f15 += f17;
                                                    f14 = f16 + f17;
                                                }
                                                float f18 = f15;
                                                float f19 = f14;
                                                float f20 = f12;
                                                while (true) {
                                                    f2 = yh3Var2.e;
                                                    if (f19 < f2) {
                                                        break;
                                                    }
                                                    f19 -= f2;
                                                    f18 -= f2;
                                                }
                                                if (f18 <= f2) {
                                                    pathMeasure.getSegment(f19, f18, path, true);
                                                } else {
                                                    pathMeasure.getSegment(f19, f2, path, true);
                                                    pathMeasure.getSegment(f4, f18 - yh3Var2.e, path, true);
                                                }
                                                float f21 = 1.0f - f13;
                                                float f22 = f * f21 * f21;
                                                paint2.setColor(hw4.j(hw4.h(j2, tx6Var.c, f13 * 0.6f)));
                                                paint2.setStrokeWidth(((f21 * 0.3f) + 0.1f) * fC2);
                                                paint2.setMaskFilter(yh3Var2.a(((f21 * 0.16f) + 0.08f) * fC2));
                                                paint2.setAlpha(xu9.c((int) (0.45f * f22 * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                paint2.setStrokeWidth(fC3 * 2.0f);
                                                paint2.setMaskFilter(yh3Var2.a(fC3 * 0.5f));
                                                paint2.setAlpha(xu9.c((int) (f22 * 0.9f * 255.0f), 0, 255));
                                                canvasA.drawPath(path, paint2);
                                                iSave = iSave;
                                                f9 = f;
                                                i12 = i13;
                                                f12 = f20;
                                                f11 = f11;
                                                f4 = 0.0f;
                                            }
                                            float f23 = f11;
                                            i11 = iSave;
                                            float f24 = yh3Var2.e;
                                            pathMeasure.getPosTan(((f23 % f24) + f24) % f24, fArr5, null);
                                            paint.setColor(hw4.j(tx6Var.b));
                                            paint.setMaskFilter(yh3Var2.a(fC2 * 0.35f));
                                            paint.setAlpha(xu9.c((int) (f * 0.7f * 255.0f), 0, 255));
                                            canvasA.drawCircle(fArr5[0], fArr5[1], fC2 * 0.3f, paint);
                                        } else {
                                            i11 = iSave;
                                        }
                                        canvasA.restoreToCount(i11);
                                    }
                                } else {
                                    tx6 tx6Var2 = (tx6) oy4Var4.getValue();
                                    ay0.c(runtimeShader, rs1Var);
                                    float fI2 = ef1.i(tx6Var2.a);
                                    oy4Var3 = oy4Var4;
                                    float f25 = fC3;
                                    long j3 = tx6Var2.a;
                                    runtimeShader.setFloatUniform("in_color", fI2, ef1.h(j3), ef1.f(j3));
                                    long j4 = tx6Var2.b;
                                    runtimeShader.setFloatUniform("in_light", ef1.i(j4), ef1.h(j4), ef1.f(j4));
                                    long j5 = tx6Var2.c;
                                    runtimeShader.setFloatUniform("in_deep", ef1.i(j5), ef1.h(j5), ef1.f(j5));
                                    runtimeShader.setFloatUniform("in_alpha", fFloatValue);
                                    runtimeShader.setFloatUniform("in_reach", fC2);
                                    if (f25 < 0.75f) {
                                        f25 = 0.75f;
                                    }
                                    runtimeShader.setFloatUniform("in_rim", f25);
                                    runtimeShader.setFloatUniform("in_perim", f3);
                                    runtimeShader.setFloatUniform("in_r", vrVarD.U);
                                    runtimeShader.setFloatUniform("in_head", fArr4[0], fArr4[1], fArr4[2], 0.0f);
                                    runtimeShader.setFloatUniform("in_flat", fC);
                                    runtimeShader.setFloatUniform("in_gain", 1.7f);
                                    runtimeShader.setFloatUniform("in_rimk", 0.85f);
                                    runtimeShader.setFloatUniform("in_glowk", 0.45f);
                                    runtimeShader.setFloatUniform("in_dark", ef1.d(tx6Var2.d, ef1.b) ? 1.0f : 0.0f);
                                    lj2Var = lj2Var;
                                    lj2.h0(lj2Var, go6Var2, 0L, 0L, 0.0f, null, 0, 126);
                                }
                                rs1Var = rs1Var;
                                zh3Var8 = zh3Var8;
                            } else {
                                rs1Var = rs1Var;
                                zh3Var8 = zh3Var8;
                                oy4Var3 = oy4Var4;
                            }
                            gt0.a(lj2Var, zh3Var8, rs1Var, (tx6) oy4Var3.getValue(), lj2Var.C(16.0f));
                        }
                    }
                    return mm7.a;
                }
            };
            ra3Var.k0(obj7);
            objO11 = obj7;
        }
        return d79.b(lu4Var, (z83) objO11);
    }

    public static final float c(float[] fArr, float f, float f2, boolean z) {
        if (z) {
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            return (1.0f - h(0.9f, 1.4f, f)) * h(0.0f, 0.3f, f) * 0.6f;
        }
        float fB = xu9.b(f, 0.0f, 2.2f);
        float f3 = fB / 2.2f;
        float fI = i(fB, f2) + (0.5f * f2);
        float fCos = (((float) Math.cos(9.424778f * f3)) * 0.1f) + (((float) Math.cos(3.1415927f * f3)) * 0.45f) + 1.0f;
        float f4 = fCos >= 0.1f ? fCos : 0.1f;
        float fH = (1.0f - h(1.7800001f, 2.2f, fB)) * (i(fB, f2) - i(fB - 0.88000005f, f2));
        if (fH < 1.0f) {
            fH = 1.0f;
        }
        float fH2 = (1.0f - h(1.99f, 2.2f, fB)) * h(0.0f, 0.18f, fB);
        fArr[0] = fI % f2;
        fArr[1] = fH;
        float f5 = (0.15f * f4) + 0.85f;
        if (f5 > 1.15f) {
            f5 = 1.15f;
        }
        fArr[2] = fH2 * f5;
        fArr[3] = f4;
        return 0.0f;
    }

    public static final vr d(rs1 rs1Var) {
        rq1 rq1VarB = ay0.b(rs1Var);
        float f = rs1Var.c / 2.0f;
        float f2 = rs1Var.d / 2.0f;
        float f3 = rq1VarB.a;
        float fMin = Math.min(uq1.b(rq1VarB.c, f3, 0.5f, f3), Math.min(f, f2));
        float fMax = Math.max(f - fMin, 0.0f);
        return new vr(fMin, (6.2831855f * fMin) + (Math.max(f2 - fMin, 0.0f) * 4.0f) + (fMax * 4.0f));
    }

    public static final void e(rs1 rs1Var, vr vrVar, float f, float[] fArr) {
        fArr.getClass();
        float f2 = rs1Var.a;
        float f3 = rs1Var.c / 2.0f;
        float f4 = f3 + f2;
        float f5 = rs1Var.b;
        float f6 = rs1Var.d / 2.0f;
        float f7 = f6 + f5;
        float f8 = vrVar.U;
        float fMax = Math.max(f3 - f8, 0.0f);
        float fMax2 = Math.max(f6 - f8, 0.0f);
        float f9 = fMax + f8;
        float f10 = fMax2 + f8;
        float f11 = f8 * 3.1415927f * 0.5f;
        float f12 = vrVar.V;
        float f13 = ((f % f12) + f12) % f12;
        if (f13 < fMax) {
            g(fArr, f4, f7, f13, f10, 0.0f, 1.0f, 1.0f, 0.0f);
            return;
        }
        float f14 = f13 - fMax;
        if (f14 < f11) {
            f(f8, fArr, f4, f7, fMax, fMax2, 1.5707964f - (f14 / f8));
            return;
        }
        float f15 = f14 - f11;
        float f16 = fMax2 * 2.0f;
        if (f15 < f16) {
            g(fArr, f4, f7, f9, fMax2 - f15, 1.0f, 0.0f, 0.0f, -1.0f);
            return;
        }
        float f17 = f15 - f16;
        if (f17 < f11) {
            f(f8, fArr, f4, f7, fMax, -fMax2, (-f17) / f8);
            return;
        }
        float f18 = f17 - f11;
        float f19 = 2.0f * fMax;
        if (f18 < f19) {
            g(fArr, f4, f7, fMax - f18, -f10, 0.0f, -1.0f, -1.0f, 0.0f);
            return;
        }
        float f20 = f18 - f19;
        if (f20 < f11) {
            f(f8, fArr, f4, f7, -fMax, -fMax2, (-1.5707964f) - (f20 / f8));
            return;
        }
        float f21 = f20 - f11;
        if (f21 < f16) {
            g(fArr, f4, f7, -f9, (-fMax2) + f21, -1.0f, 0.0f, 0.0f, 1.0f);
            return;
        }
        float f22 = f21 - f16;
        if (f22 < f11) {
            f(f8, fArr, f4, f7, -fMax, fMax2, 3.1415927f - (f22 / f8));
        } else {
            g(fArr, f4, f7, (-fMax) + (f22 - f11), f10, 0.0f, 1.0f, 1.0f, 0.0f);
        }
    }

    public static final void f(float f, float[] fArr, float f2, float f3, float f4, float f5, float f6) {
        double d = f6;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        g(fArr, f2, f3, (f * fCos) + f4, (f * fSin) + f5, fCos, fSin, fSin, -fCos);
    }

    public static final void g(float[] fArr, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        fArr[0] = f + f3;
        fArr[1] = f2 + f4;
        fArr[2] = f5;
        fArr[3] = f6;
        fArr[4] = f7;
        fArr[5] = f8;
    }

    public static final float h(float f, float f2, float f3) {
        float fB = xu9.b((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return ((((6.0f * fB) - 15.0f) * fB) + 10.0f) * fB * fB * fB;
    }

    public static final float i(float f, float f2) {
        float fB = xu9.b(f / 2.2f, 0.0f, 1.0f);
        return (((((float) Math.sin(fB * 9.424778f)) * 0.1f) / 9.424778f) + ((((float) Math.sin(fB * 3.1415927f)) * 0.45f) / 3.1415927f) + fB) * f2 * 1.0f;
    }
}
