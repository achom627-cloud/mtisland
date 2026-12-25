package defpackage;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vz0 {
    public static final ns1 a = new ns1(0.05f, 0.7f, 0.1f, 1.0f);
    public static final ns1 b = new ns1(0.4f, 0.0f, 0.6f, 1.0f);

    public static final void a(float f, oy4 oy4Var, rz5 rz5Var, float[] fArr, ri5 ri5Var, int i, float f2, float f3, float f4, float f5) {
        float f6;
        float f7;
        rs1 rs1Var = (rs1) ((x83) oy4Var.getValue()).c();
        if (pt0.e(rs1Var)) {
            rq1 rq1VarB = ay0.b(rs1Var);
            float f8 = 40.0f * f;
            for (int i2 = 0; i2 < i; i2++) {
                x16 x16VarA = pt0.a(rs1Var);
                float f9 = x16VarA.c;
                float f10 = x16VarA.a;
                float f11 = f9 - f10;
                float f12 = x16VarA.d;
                float f13 = x16VarA.b;
                float f14 = f12 - f13;
                float f15 = f11 + f14;
                float fC = rz5Var.c() * 2.0f * f15;
                if (fC < f11) {
                    f6 = f10 + fC;
                    f7 = f13 - 2.0f;
                } else if (fC < f15) {
                    f6 = f9 + 2.0f;
                    f7 = f13 + (fC - f11);
                } else {
                    float f16 = f11 * 2.0f;
                    if (fC < f16 + f14) {
                        f6 = f9 - ((fC - f11) - f14);
                        f7 = f12 + 2.0f;
                    } else {
                        f6 = f10 - 2.0f;
                        f7 = f12 - ((fC - f16) - f14);
                    }
                }
                long jA = ay0.a(rs1Var, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), 0.0f);
                int i3 = (int) (jA >> 32);
                int i4 = (int) (jA & 4294967295L);
                float f17 = ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3) + 0.5f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4))) & 4294967295L), rq1VarB);
                float fIntBitsToFloat = Float.intBitsToFloat(i3) - 0.5f;
                float f18 = f17 - ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), rq1VarB);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i3);
                float f19 = ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) + 0.5f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32), rq1VarB) - ay0.f(rs1Var, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i3))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i4) - 0.5f)) & 4294967295L), rq1VarB);
                float fHypot = (float) Math.hypot(f18, f19);
                if (fHypot < 1.0E-5f) {
                    fHypot = 1.0E-5f;
                }
                fArr[0] = Float.intBitsToFloat(i3);
                fArr[1] = Float.intBitsToFloat(i4);
                fArr[2] = f18 / fHypot;
                fArr[3] = f19 / fHypot;
                float fC2 = (((f3 - f2) * rz5Var.c()) + f2) * 2.4f * f8;
                float fC3 = (rz5Var.c() - 0.5f) * 0.7f * fC2;
                float f20 = fArr[0];
                float f21 = fArr[2];
                float f22 = (f21 * 1.5f) + f20;
                float f23 = fArr[1];
                float f24 = fArr[3];
                float f25 = (1.5f * f24) + f23;
                float f26 = (f21 * fC2) - (f24 * fC3);
                float f27 = (f21 * fC3) + (f24 * fC2);
                float fB = uq1.b(f5, f4, rz5Var.c(), f4);
                float fC4 = ((rz5Var.c() * rz5Var.c() * rz5Var.c() * 0.6f) + 0.3f) * f;
                ri5Var.getClass();
                int i5 = ri5Var.m;
                if (i5 < 400) {
                    ri5Var.m = i5 + 1;
                    ri5Var.a[i5] = f22;
                    ri5Var.b[i5] = f25;
                    ri5Var.c[i5] = f22;
                    ri5Var.d[i5] = f25;
                    ri5Var.e[i5] = f26;
                    ri5Var.f[i5] = f27;
                    ri5Var.g[i5] = 0.0f;
                    ri5Var.h[i5] = fB;
                    ri5Var.i[i5] = fC4;
                    ri5Var.j[i5] = rz5Var.c() * 2.0f * 3.1415927f;
                    ri5Var.k[i5] = (rz5Var.c() * 7.0f) + 4.0f;
                    ri5Var.l[i5] = rz5Var.e(3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0068 -> B:18:0x006b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x007b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.x83 r13, defpackage.sp1 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.rz0
            if (r0 == 0) goto L13
            r0 = r14
            rz0 r0 = (defpackage.rz0) r0
            int r1 = r0.d0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d0 = r1
            goto L18
        L13:
            rz0 r0 = new rz0
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.c0
            int r1 = r0.d0
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 != r3) goto L32
            int r13 = r0.b0
            float r1 = r0.a0
            float r4 = r0.Z
            long r5 = r0.Y
            x83 r7 = r0.X
            defpackage.fy9.e(r14)
            r14 = r13
            r13 = r7
            goto L6b
        L32:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r13)
            r13 = 0
            return r13
        L39:
            defpackage.fy9.e(r14)
            long r4 = java.lang.System.nanoTime()
            r14 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1 = r14
            r5 = r4
            r4 = r1
            r14 = r2
        L46:
            c60 r7 = new c60
            r8 = 10
            r7.<init>(r8)
            r0.X = r13
            r0.Y = r5
            r0.Z = r4
            r0.a0 = r1
            r0.b0 = r14
            r0.d0 = r3
            xq1 r8 = r0.V
            r8.getClass()
            fi r8 = defpackage.op8.b(r8)
            java.lang.Object r7 = r8.a(r7, r0)
            hr1 r8 = defpackage.hr1.U
            if (r7 != r8) goto L6b
            return r8
        L6b:
            long r7 = java.lang.System.nanoTime()
            long r7 = r7 - r5
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r7 = r7 / r9
            r9 = 700(0x2bc, double:3.46E-321)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L7b
            goto Lb3
        L7b:
            java.lang.Object r9 = r13.c()
            rs1 r9 = (defpackage.rs1) r9
            x16 r9 = defpackage.pt0.a(r9)
            float r10 = r9.b
            float r11 = r9.d
            float r12 = r9.a
            float r9 = r9.c
            float r9 = r9 - r12
            float r4 = r9 - r4
            float r4 = java.lang.Math.abs(r4)
            r12 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 >= 0) goto La7
            float r4 = r11 - r10
            float r4 = r4 - r1
            float r1 = java.lang.Math.abs(r4)
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 >= 0) goto La7
            int r14 = r14 + r3
            goto La8
        La7:
            r14 = r2
        La8:
            float r1 = r11 - r10
            r10 = 120(0x78, double:5.93E-322)
            int r4 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r4 < 0) goto Lb6
            r4 = 3
            if (r14 < r4) goto Lb6
        Lb3:
            mm7 r13 = defpackage.mm7.a
            return r13
        Lb6:
            r4 = r9
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz0.b(x83, sp1):java.lang.Object");
    }

    public static final float c(long j, long j2) {
        if (j2 <= 0) {
            return 1.0f;
        }
        float f = j / j2;
        if (f < 0.6666667f) {
            return 0.6666667f;
        }
        return f;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024b  */
    /* JADX WARN: Code duplicated, block: B:106:0x026d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0283  */
    /* JADX WARN: Code duplicated, block: B:112:0x028c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0292 A[PHI: r9
      0x0292: PHI (r9v12 x83) = (r9v10 x83), (r9v13 x83) binds: [B:114:0x0290, B:110:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x0294  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:126:0x02be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146 A[PHI: r4 r28
      0x0146: PHI (r4v19 boolean) = (r4v5 boolean), (r4v20 boolean) binds: [B:54:0x0144, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x0146: PHI (r28v7 boolean) = (r28v4 boolean), (r28v8 boolean) binds: [B:54:0x0144, B:50:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:78:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:95:0x022a A[PHI: r7
      0x022a: PHI (r7v5 int) = (r7v2 int), (r7v7 int) binds: [B:94:0x0228, B:92:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x022c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0244  */
    public static final lu4 d(lu4 lu4Var, x83 x83Var, t13 t13Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean zF;
        Object objO;
        oy4 oy4Var;
        Object obj;
        t13 t13Var2;
        lj ljVar;
        oy4 oy4Var2;
        rz5 rz5Var;
        int i4;
        boolean z5;
        boolean zC;
        Object objO2;
        Object obj2;
        Object objO3;
        se3 se3Var;
        x83 x83Var2;
        boolean z6;
        boolean zH;
        Object objO4;
        lu4Var.getClass();
        x83Var.getClass();
        t13Var.getClass();
        long j = ((hn4) ra3Var.j(jn4.a)).a.a;
        ns1 ns1Var = mn1.a;
        boolean z7 = (i2 & 16) != 0 ? ((ed0) ra3Var.j(xq7.c)).Q : z;
        float fB = ((dc2) ra3Var.j(ol1.h)).b();
        oy4 oy4VarN = a5a.n(x83Var, ra3Var);
        oy4 oy4VarN2 = a5a.n(new ef1(j), ra3Var);
        Object objO5 = ra3Var.O();
        Object obj3 = wk1.a;
        if (objO5 == obj3) {
            objO5 = a5a.k(e(j, true));
            ra3Var.k0(objO5);
        }
        oy4 oy4Var3 = (oy4) objO5;
        Object objO6 = ra3Var.O();
        if (objO6 == obj3) {
            objO6 = pk4.a(0.0f);
            ra3Var.k0(objO6);
        }
        lj ljVar2 = (lj) objO6;
        Object objO7 = ra3Var.O();
        if (objO7 == obj3) {
            objO7 = pk4.a(0.0f);
            ra3Var.k0(objO7);
        }
        lj ljVar3 = (lj) objO7;
        Object objO8 = ra3Var.O();
        if (objO8 == obj3) {
            objO8 = new ri5();
            ra3Var.k0(objO8);
        }
        ri5 ri5Var = (ri5) objO8;
        Object objO9 = ra3Var.O();
        if (objO9 == obj3) {
            objO9 = new hi5(0L);
            ra3Var.k0(objO9);
        }
        hi5 hi5Var = (hi5) objO9;
        Object objO10 = ra3Var.O();
        if (objO10 == obj3) {
            objO10 = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO10);
        }
        oy4 oy4Var4 = (oy4) objO10;
        Object objO11 = ra3Var.O();
        if (objO11 == obj3) {
            objO11 = vu9.b(System.nanoTime());
            ra3Var.k0(objO11);
        }
        rz5 rz5Var2 = (rz5) objO11;
        Object objO12 = ra3Var.O();
        if (objO12 == obj3) {
            objO12 = new float[4];
            ra3Var.k0(objO12);
        }
        float[] fArr = (float[]) objO12;
        Boolean boolValueOf = Boolean.valueOf(z7);
        boolean zH2 = ((((i & 896) ^ 384) > 256 && ra3Var.h(t13Var)) || (i & 384) == 256) | ra3Var.h(ljVar2) | ra3Var.f(oy4VarN2) | ((((234881024 & i) ^ 100663296) > 67108864 && ra3Var.e(700L)) || (i & 100663296) == 67108864);
        if (((458752 & i) ^ 196608) > 131072) {
            z2 = z7;
            z3 = zH2;
            if (ra3Var.g(z2)) {
                z4 = true;
            }
            i3 = (57344 & i) ^ 24576;
            zF = z3 | z4 | ra3Var.f(oy4VarN) | ra3Var.h(ljVar3) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr) | ra3Var.h(ri5Var) | ((((i & 3670016) ^ 1572864) <= 1048576 && ra3Var.d(140)) || (i & 1572864) == 1048576);
            objO = ra3Var.O();
            if (!zF || objO == obj3) {
                oy4Var = oy4Var3;
                obj = obj3;
                boolean z8 = z2;
                t13Var2 = t13Var;
                objO = new tz0(t13Var2, ljVar2, oy4Var4, oy4VarN2, oy4Var, z8, oy4VarN, ljVar3, fB, rz5Var2, fArr, ri5Var, null);
                ljVar = ljVar3;
                oy4Var2 = oy4Var4;
                rz5Var = rz5Var2;
                ra3Var.k0(objO);
            } else {
                t13Var2 = t13Var;
                rz5Var = rz5Var2;
                obj = obj3;
                oy4Var = oy4Var3;
                ljVar = ljVar3;
                oy4Var2 = oy4Var4;
            }
            f79.d(t13Var2, boolValueOf, (n93) objO, ra3Var);
            boolean zH3 = ra3Var.h(ljVar2) | ra3Var.h(ri5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(45.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN);
            if (i3 > 16384 || !ra3Var.c(40.0f)) {
                i4 = i;
                if ((i4 & 24576) != 16384) {
                    z5 = false;
                }
                zC = zH3 | z5 | ra3Var.c(fB) | ra3Var.h(rz5Var) | ra3Var.h(fArr);
                objO2 = ra3Var.O();
                if (!zC) {
                    obj2 = obj;
                    if (objO2 == obj2) {
                    }
                    f79.c((n93) objO2, ra3Var, mm7.a);
                    objO3 = ra3Var.O();
                    if (objO3 == obj2) {
                        objO3 = new se3();
                        ra3Var.k0(objO3);
                    }
                    se3Var = (se3) objO3;
                    boolean zH4 = ra3Var.h(ljVar2);
                    if (((i4 & 112) ^ 48) > 32) {
                        x83Var2 = x83Var;
                        if (!ra3Var.f(x83Var2)) {
                            z6 = true;
                        }
                        zH = zH4 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                        objO4 = ra3Var.O();
                        if (zH || objO4 == obj2) {
                            Object is0Var = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                            ra3Var.k0(is0Var);
                            objO4 = is0Var;
                        }
                        return d79.b(lu4Var, (z83) objO4);
                    }
                    x83Var2 = x83Var;
                    if ((i4 & 48) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zH = zH4 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                    objO4 = ra3Var.O();
                    if (zH) {
                        Object is0Var2 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var2);
                        objO4 = is0Var2;
                    } else {
                        Object is0Var3 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var3);
                        objO4 = is0Var3;
                    }
                    return d79.b(lu4Var, (z83) objO4);
                }
                obj2 = obj;
                Object bu0Var = new bu0(ljVar2, ri5Var, oy4Var2, fB, oy4VarN, rz5Var, fArr, hi5Var, (rp1) null);
                ri5Var = ri5Var;
                ra3Var.k0(bu0Var);
                objO2 = bu0Var;
                f79.c((n93) objO2, ra3Var, mm7.a);
                objO3 = ra3Var.O();
                if (objO3 == obj2) {
                    objO3 = new se3();
                    ra3Var.k0(objO3);
                }
                se3Var = (se3) objO3;
                boolean zH5 = ra3Var.h(ljVar2);
                if (((i4 & 112) ^ 48) > 32) {
                    x83Var2 = x83Var;
                    if (!ra3Var.f(x83Var2)) {
                        z6 = true;
                    }
                    zH = zH5 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                    objO4 = ra3Var.O();
                    if (zH) {
                        Object is0Var4 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var4);
                        objO4 = is0Var4;
                    } else {
                        Object is0Var5 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var5);
                        objO4 = is0Var5;
                    }
                    return d79.b(lu4Var, (z83) objO4);
                }
                x83Var2 = x83Var;
                if ((i4 & 48) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zH = zH5 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                objO4 = ra3Var.O();
                if (zH) {
                    Object is0Var6 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var6);
                    objO4 = is0Var6;
                } else {
                    Object is0Var7 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var7);
                    objO4 = is0Var7;
                }
                return d79.b(lu4Var, (z83) objO4);
            }
            i4 = i;
            z5 = true;
            zC = zH3 | z5 | ra3Var.c(fB) | ra3Var.h(rz5Var) | ra3Var.h(fArr);
            objO2 = ra3Var.O();
            if (!zC) {
                obj2 = obj;
                if (objO2 == obj2) {
                }
                f79.c((n93) objO2, ra3Var, mm7.a);
                objO3 = ra3Var.O();
                if (objO3 == obj2) {
                    objO3 = new se3();
                    ra3Var.k0(objO3);
                }
                se3Var = (se3) objO3;
                boolean zH6 = ra3Var.h(ljVar2);
                if (((i4 & 112) ^ 48) > 32) {
                    x83Var2 = x83Var;
                    if (!ra3Var.f(x83Var2)) {
                        z6 = true;
                    }
                    zH = zH6 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                    objO4 = ra3Var.O();
                    if (zH) {
                        Object is0Var8 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var8);
                        objO4 = is0Var8;
                    } else {
                        Object is0Var9 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                        ra3Var.k0(is0Var9);
                        objO4 = is0Var9;
                    }
                    return d79.b(lu4Var, (z83) objO4);
                }
                x83Var2 = x83Var;
                if ((i4 & 48) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zH = zH6 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                objO4 = ra3Var.O();
                if (zH) {
                    Object is0Var10 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var10);
                    objO4 = is0Var10;
                } else {
                    Object is0Var11 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var11);
                    objO4 = is0Var11;
                }
                return d79.b(lu4Var, (z83) objO4);
            }
            obj2 = obj;
            Object bu0Var2 = new bu0(ljVar2, ri5Var, oy4Var2, fB, oy4VarN, rz5Var, fArr, hi5Var, (rp1) null);
            ri5Var = ri5Var;
            ra3Var.k0(bu0Var2);
            objO2 = bu0Var2;
            f79.c((n93) objO2, ra3Var, mm7.a);
            objO3 = ra3Var.O();
            if (objO3 == obj2) {
                objO3 = new se3();
                ra3Var.k0(objO3);
            }
            se3Var = (se3) objO3;
            boolean zH7 = ra3Var.h(ljVar2);
            if (((i4 & 112) ^ 48) > 32) {
                x83Var2 = x83Var;
                if (!ra3Var.f(x83Var2)) {
                    z6 = true;
                }
                zH = zH7 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                objO4 = ra3Var.O();
                if (zH) {
                    Object is0Var12 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var12);
                    objO4 = is0Var12;
                } else {
                    Object is0Var13 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var13);
                    objO4 = is0Var13;
                }
                return d79.b(lu4Var, (z83) objO4);
            }
            x83Var2 = x83Var;
            if ((i4 & 48) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zH = zH7 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
            objO4 = ra3Var.O();
            if (zH) {
                Object is0Var14 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var14);
                objO4 = is0Var14;
            } else {
                Object is0Var15 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var15);
                objO4 = is0Var15;
            }
            return d79.b(lu4Var, (z83) objO4);
        }
        z2 = z7;
        z3 = zH2;
        if ((i & 196608) == 131072) {
            z4 = true;
        } else {
            z4 = false;
        }
        i3 = (57344 & i) ^ 24576;
        zF = z3 | z4 | ra3Var.f(oy4VarN) | ra3Var.h(ljVar3) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i & 24576) == 16384) | ra3Var.c(fB) | ra3Var.h(rz5Var2) | ra3Var.h(fArr) | ra3Var.h(ri5Var) | ((((i & 3670016) ^ 1572864) <= 1048576 && ra3Var.d(140)) || (i & 1572864) == 1048576);
        objO = ra3Var.O();
        if (zF) {
            oy4Var = oy4Var3;
            obj = obj3;
            boolean z9 = z2;
            t13Var2 = t13Var;
            objO = new tz0(t13Var2, ljVar2, oy4Var4, oy4VarN2, oy4Var, z9, oy4VarN, ljVar3, fB, rz5Var2, fArr, ri5Var, null);
            ljVar = ljVar3;
            oy4Var2 = oy4Var4;
            rz5Var = rz5Var2;
            ra3Var.k0(objO);
        } else {
            oy4Var = oy4Var3;
            obj = obj3;
            boolean z10 = z2;
            t13Var2 = t13Var;
            objO = new tz0(t13Var2, ljVar2, oy4Var4, oy4VarN2, oy4Var, z10, oy4VarN, ljVar3, fB, rz5Var2, fArr, ri5Var, null);
            ljVar = ljVar3;
            oy4Var2 = oy4Var4;
            rz5Var = rz5Var2;
            ra3Var.k0(objO);
        }
        f79.d(t13Var2, boolValueOf, (n93) objO, ra3Var);
        boolean zH8 = ra3Var.h(ljVar2) | ra3Var.h(ri5Var) | ((((i & 29360128) ^ 12582912) <= 8388608 && ra3Var.c(45.0f)) || (i & 12582912) == 8388608) | ra3Var.f(oy4VarN);
        if (i3 > 16384) {
            i4 = i;
            if ((i4 & 24576) != 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            i4 = i;
            if ((i4 & 24576) != 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        zC = zH8 | z5 | ra3Var.c(fB) | ra3Var.h(rz5Var) | ra3Var.h(fArr);
        objO2 = ra3Var.O();
        if (!zC) {
            obj2 = obj;
            if (objO2 == obj2) {
            }
            f79.c((n93) objO2, ra3Var, mm7.a);
            objO3 = ra3Var.O();
            if (objO3 == obj2) {
                objO3 = new se3();
                ra3Var.k0(objO3);
            }
            se3Var = (se3) objO3;
            boolean zH9 = ra3Var.h(ljVar2);
            if (((i4 & 112) ^ 48) > 32) {
                x83Var2 = x83Var;
                if (!ra3Var.f(x83Var2)) {
                    z6 = true;
                }
                zH = zH9 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
                objO4 = ra3Var.O();
                if (zH) {
                    Object is0Var16 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var16);
                    objO4 = is0Var16;
                } else {
                    Object is0Var17 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                    ra3Var.k0(is0Var17);
                    objO4 = is0Var17;
                }
                return d79.b(lu4Var, (z83) objO4);
            }
            x83Var2 = x83Var;
            if ((i4 & 48) == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zH = zH9 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
            objO4 = ra3Var.O();
            if (zH) {
                Object is0Var18 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var18);
                objO4 = is0Var18;
            } else {
                Object is0Var19 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var19);
                objO4 = is0Var19;
            }
            return d79.b(lu4Var, (z83) objO4);
        }
        obj2 = obj;
        Object bu0Var3 = new bu0(ljVar2, ri5Var, oy4Var2, fB, oy4VarN, rz5Var, fArr, hi5Var, (rp1) null);
        ri5Var = ri5Var;
        ra3Var.k0(bu0Var3);
        objO2 = bu0Var3;
        f79.c((n93) objO2, ra3Var, mm7.a);
        objO3 = ra3Var.O();
        if (objO3 == obj2) {
            objO3 = new se3();
            ra3Var.k0(objO3);
        }
        se3Var = (se3) objO3;
        boolean zH10 = ra3Var.h(ljVar2);
        if (((i4 & 112) ^ 48) > 32) {
            x83Var2 = x83Var;
            if (!ra3Var.f(x83Var2)) {
                z6 = true;
            }
            zH = zH10 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
            objO4 = ra3Var.O();
            if (zH) {
                Object is0Var110 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var110);
                objO4 = is0Var110;
            } else {
                Object is0Var111 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
                ra3Var.k0(is0Var111);
                objO4 = is0Var111;
            }
            return d79.b(lu4Var, (z83) objO4);
        }
        x83Var2 = x83Var;
        if ((i4 & 48) == 32) {
            z6 = true;
        } else {
            z6 = false;
        }
        zH = zH10 | z6 | ra3Var.h(ri5Var) | ((i3 <= 16384 && ra3Var.c(40.0f)) || (i4 & 24576) == 16384) | ra3Var.h(se3Var) | ra3Var.h(ljVar);
        objO4 = ra3Var.O();
        if (zH) {
            Object is0Var112 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
            ra3Var.k0(is0Var112);
            objO4 = is0Var112;
        } else {
            Object is0Var113 = new is0(ljVar2, x83Var2, ri5Var, se3Var, ljVar, hi5Var, oy4Var);
            ra3Var.k0(is0Var113);
            objO4 = is0Var113;
        }
        return d79.b(lu4Var, (z83) objO4);
    }

    public static final tx6 e(long j, boolean z) {
        float[] fArr = new float[3];
        ng1.f(hw4.j(j), fArr);
        if (Math.max(ef1.i(j), Math.max(ef1.h(j), ef1.f(j))) - Math.min(ef1.i(j), Math.min(ef1.h(j), ef1.f(j))) < 0.06f) {
            float fB = xu9.b(fArr[2], z ? 0.55f : 0.15f, 0.92f);
            return new tx6(f(0.0f, 0.0f, fB), f(0.0f, 0.0f, 0.08f + fB), f(0.0f, 0.0f, fB - 0.06f), (z || fB >= 0.5f) ? ef1.e : ef1.b);
        }
        float f = fArr[0];
        float fB2 = xu9.b(fArr[1], 0.55f, 0.9f);
        float fB3 = xu9.b(fArr[2], 0.55f, 0.68f);
        return new tx6(f(f, fB2, fB3), f(f - 18.0f, 0.9f * fB2, 0.14f + fB3), f(f + 18.0f, fB2 * 1.1f, fB3 - 0.02f), ef1.e);
    }

    public static final long f(float f, float f2, float f3) {
        int iRound;
        int iRound2;
        int iRound3 = 0;
        float[] fArr = {(f + 360.0f) % 360.0f, xu9.b(f2, 0.0f, 1.0f), xu9.b(f3, 0.0f, 1.0f)};
        ThreadLocal threadLocal = ng1.a;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float fAbs = (1.0f - Math.abs((f6 * 2.0f) - 1.0f)) * f5;
        float f7 = f6 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f4 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f4) / 60) {
            case 0:
                iRound3 = Math.round((fAbs + f7) * 255.0f);
                iRound = Math.round((fAbs2 + f7) * 255.0f);
                iRound2 = Math.round(f7 * 255.0f);
                break;
            case 1:
                iRound3 = Math.round((fAbs2 + f7) * 255.0f);
                iRound = Math.round((fAbs + f7) * 255.0f);
                iRound2 = Math.round(f7 * 255.0f);
                break;
            case 2:
                iRound3 = Math.round(f7 * 255.0f);
                iRound = Math.round((fAbs + f7) * 255.0f);
                iRound2 = Math.round((fAbs2 + f7) * 255.0f);
                break;
            case 3:
                iRound3 = Math.round(f7 * 255.0f);
                iRound = Math.round((fAbs2 + f7) * 255.0f);
                iRound2 = Math.round((fAbs + f7) * 255.0f);
                break;
            case 4:
                iRound3 = Math.round((fAbs2 + f7) * 255.0f);
                iRound = Math.round(f7 * 255.0f);
                iRound2 = Math.round((fAbs + f7) * 255.0f);
                break;
            case 5:
            case 6:
                iRound3 = Math.round((fAbs + f7) * 255.0f);
                iRound = Math.round(f7 * 255.0f);
                iRound2 = Math.round((fAbs2 + f7) * 255.0f);
                break;
            default:
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return hw4.b(Color.rgb(ng1.i(iRound3), ng1.i(iRound), ng1.i(iRound2)));
    }
}
