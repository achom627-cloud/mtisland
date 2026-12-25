package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro8 {
    public static final ij1 a = new ij1(196160257, false, new lj1(11));
    public static kt3 b;

    public static final void a(th7 th7Var, lq5 lq5Var) {
        jj4 jj4Var = (jj4) th7Var.V;
        jj4Var.getClass();
        qs7 qs7Var = (qs7) jj4Var.W;
        qs7 qs7Var2 = (qs7) jj4Var.V;
        boolean zC = ag9.c(lq5Var);
        long j = lq5Var.b;
        if (zC) {
            mv1[] mv1VarArr = qs7Var2.d;
            bt.s(0, mv1VarArr.length, null, mv1VarArr);
            qs7Var2.e = 0;
            mv1[] mv1VarArr2 = qs7Var.d;
            bt.s(0, mv1VarArr2.length, null, mv1VarArr2);
            qs7Var.e = 0;
            jj4Var.U = 0L;
        }
        if (!ag9.e(lq5Var)) {
            List listB = lq5Var.b();
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                fk3 fk3Var = (fk3) listB.get(i);
                jj4Var.g(fk3Var.a, p95.h(fk3Var.e, 0L));
            }
            jj4Var.g(j, p95.h(lq5Var.n, 0L));
        }
        if (ag9.e(lq5Var) && j - jj4Var.U > 40) {
            mv1[] mv1VarArr3 = qs7Var2.d;
            bt.s(0, mv1VarArr3.length, null, mv1VarArr3);
            qs7Var2.e = 0;
            mv1[] mv1VarArr4 = qs7Var.d;
            bt.s(0, mv1VarArr4.length, null, mv1VarArr4);
            qs7Var.e = 0;
            jj4Var.U = 0L;
        }
        jj4Var.U = j;
    }

    public static final float b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.MobileFriendly", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 1.0f, 9.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(2.0f);
        bj5VarJ.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarJ.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.g(10.0f);
        bj5VarJ.o(16.0f);
        bj5VarJ.f(9.0f);
        bj5VarJ.o(-1.0f);
        bj5VarJ.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarJ.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarJ.o(2.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(10.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(3.0f);
        bj5VarJ.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5VarJ, 7.01f, 13.47f, -1.92f, -1.92f);
        bj5VarJ.e(-0.35f, -0.35f, -0.92f, -0.35f, -1.27f, 0.0f);
        bj5VarJ.m(-0.35f, 0.92f, 0.0f, 1.27f);
        bj5VarJ.i(2.47f, 2.47f);
        bj5VarJ.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarJ.i(5.85f, -5.85f);
        bj5VarJ.e(0.35f, -0.35f, 0.35f, -0.92f, 0.0f, -1.27f);
        bj5VarJ.m(-0.92f, -0.35f, -1.27f, 0.0f);
        bj5VarJ.i(-5.27f, 5.3f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final float d(long j) {
        long j2 = j % 60000;
        return (j2 + (60000 & (((j2 ^ 60000) & ((-j2) | j2)) >> 63))) / 60000.0f;
    }

    public static final void e(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            vv3.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            bt.l(fArr4[i9], fArr7, 0, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float fB = b(fArr7, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr8[i11] * fB);
                }
            }
            float fSqrt = (float) Math.sqrt(b(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f = 1.0f / fSqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr9 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < i9 ? 0.0f : b(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float fB2 = b(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    fB2 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = fB2 / fArr10[i14];
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    public static final x83 f(ji4 ji4Var, td1 td1Var, long j, boolean z, float f, ra3 ra3Var, int i, int i2) {
        zh4 zh4Var;
        boolean z2;
        boolean z3;
        Object ad1Var;
        fi5 fi5Var;
        Object objO;
        td1Var.getClass();
        float f2 = (i2 & 16) != 0 ? 1.0f : f;
        td1 td1Var2 = td1.U;
        Object obj = wk1.a;
        boolean z4 = true;
        if (td1Var != td1Var2) {
            ra3Var.a0(-459231537);
            int i3 = (i & 14) | ((i >> 3) & 112) | ((i >> 6) & 896);
            zh4 zh4VarE = t18.e(ra3Var);
            Object objN = a5a.n(Long.valueOf((j >= 0 ? j : 0L) / 60000), ra3Var);
            Float fValueOf = Float.valueOf(f2);
            boolean zH = ra3Var.h(ji4Var) | ra3Var.f(zh4VarE);
            if ((((i3 & 896) ^ 384) <= 256 || !ra3Var.c(f2)) && (i3 & 384) != 256) {
                z4 = false;
            }
            boolean zF = zH | z4 | ra3Var.f(objN);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj) {
                zh4Var = zh4VarE;
                Object xjVar = new xj(ji4Var, zh4Var, f2, objN, (rp1) null, 4);
                ra3Var.k0(xjVar);
                objO2 = xjVar;
            } else {
                zh4Var = zh4VarE;
            }
            f79.d(ji4Var, fValueOf, (n93) objO2, ra3Var);
            boolean zF2 = ra3Var.f(zh4Var);
            Object objO3 = ra3Var.O();
            if (zF2 || objO3 == obj) {
                objO3 = new rd0(zh4Var, 2);
                ra3Var.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            ra3Var.p(false);
            return x83Var;
        }
        ra3Var.a0(-459233734);
        boolean z5 = f2 > 0.0f;
        int i4 = i >> 6;
        Object objO4 = ra3Var.O();
        if (objO4 == obj) {
            objO4 = j33.g(z5 ? d(j) : 0.0f, ra3Var);
        }
        fi5 fi5Var2 = (fi5) objO4;
        Long lValueOf = Long.valueOf(j);
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z5);
        boolean zG = ra3Var.g(z5) | ((((i4 & 14) ^ 6) > 4 && ra3Var.e(j)) || (i4 & 6) == 4);
        if (((i4 & 112) ^ 48) > 32) {
            z2 = z;
            if (!ra3Var.g(z2)) {
            }
            z3 = zG | z4;
            Object objO5 = ra3Var.O();
            if (!z3 || objO5 == obj) {
                fi5Var = fi5Var2;
                ad1Var = new ad1(z5, fi5Var, j, z2, null);
                ra3Var.k0(ad1Var);
            } else {
                ad1Var = objO5;
                fi5Var = fi5Var2;
            }
            f79.e(lValueOf, boolValueOf, boolValueOf2, (n93) ad1Var, ra3Var);
            objO = ra3Var.O();
            if (objO == obj) {
                objO = new dj(fi5Var, 5);
                ra3Var.k0(objO);
            }
            x83 x83Var2 = (x83) objO;
            ra3Var.p(false);
            return x83Var2;
        }
        z2 = z;
        if ((i4 & 48) != 32) {
            z4 = false;
        }
        z3 = zG | z4;
        Object objO6 = ra3Var.O();
        if (z3) {
            fi5Var = fi5Var2;
            ad1Var = new ad1(z5, fi5Var, j, z2, null);
            ra3Var.k0(ad1Var);
        } else {
            fi5Var = fi5Var2;
            ad1Var = new ad1(z5, fi5Var, j, z2, null);
            ra3Var.k0(ad1Var);
        }
        f79.e(lValueOf, boolValueOf, boolValueOf2, (n93) ad1Var, ra3Var);
        objO = ra3Var.O();
        if (objO == obj) {
            objO = new dj(fi5Var, 5);
            ra3Var.k0(objO);
        }
        x83 x83Var3 = (x83) objO;
        ra3Var.p(false);
        return x83Var3;
    }
}
