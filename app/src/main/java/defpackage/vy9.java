package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vy9 {
    public static kt3 a;

    public static final void a(lj2 lj2Var, float f, long j, py5 py5Var, gg2 gg2Var) {
        long j2;
        int iOrdinal = gg2Var.ordinal();
        if (iOrdinal == 0) {
            j2 = j;
            long j3 = py5Var.b;
            float f2 = 7.0f * f;
            long jB = e4a.b(f2, f2);
            float f3 = f * 2.0f;
            lj2.K(lj2Var, j3, j2, jB, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 0.0f, 240);
            float f4 = f * 5.0f;
            lj2.K(lj2Var, py5Var.a, p95.h(j2, d79.a(f, f)), e4a.b(f4, f4), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), null, 0.0f, 240);
        } else if (iOrdinal != 1) {
            j2 = j;
        } else {
            float f5 = 7.0f * f;
            j2 = j;
            lj2.x0(lj2Var, py5Var.b, j2, e4a.b(f5, f5), 0.0f, null, 0, 120);
            float f6 = f * 5.0f;
            lj2.x0(lj2Var, py5Var.a, p95.h(j2, d79.a(f, f)), e4a.b(f6, f6), 0.0f, null, 0, 120);
        }
        float f7 = f * 2.0f;
        float f8 = f * 3.0f;
        lj2.x0(lj2Var, py5Var.b, p95.h(j2, d79.a(f7, f7)), e4a.b(f8, f8), 0.0f, null, 0, 120);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AccessTime", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.99f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        bj5VarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        bj5VarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        hi0.t(bj5VarI, 11.78f, 7.0f, -0.06f);
        bj5VarI.e(-0.4f, 0.0f, -0.72f, 0.32f, -0.72f, 0.72f);
        bj5VarI.o(4.72f);
        bj5VarI.e(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
        bj5VarI.i(4.15f, 2.49f);
        bj5VarI.e(0.34f, 0.2f, 0.78f, 0.1f, 0.98f, -0.24f);
        bj5VarI.e(0.21f, -0.34f, 0.1f, -0.79f, -0.25f, -0.99f);
        bj5VarI.i(-3.87f, -2.3f);
        bj5VarI.h(12.5f, 7.72f);
        bj5VarI.e(0.0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final un4 c(c96 c96Var, int i, int i2, int i3, int i4, int i5, vn4 vn4Var, List list, tl5[] tl5VarArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        float f;
        int i10;
        int i11;
        int i12;
        List list2 = list;
        long j = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = i6;
        int iMax = 0;
        int i15 = 0;
        int i16 = 0;
        int iMin = 0;
        float f2 = 0.0f;
        while (i14 < i7) {
            nn4 nn4Var = (nn4) list2.get(i14);
            float fE = ty9.e(ty9.d(nn4Var));
            if (fE > 0.0f) {
                f2 += fE;
                i15++;
                i10 = i14;
            } else {
                int i17 = i3 - i16;
                tl5 tl5VarE = tl5VarArr[i14];
                if (tl5VarE == null) {
                    if (i3 == Integer.MAX_VALUE) {
                        i10 = i14;
                        i11 = i15;
                        i12 = Integer.MAX_VALUE;
                    } else {
                        i10 = i14;
                        i11 = i15;
                        i12 = i17 < 0 ? 0 : i17;
                    }
                    tl5VarE = nn4Var.e(c96Var.d(0, i12, i4, false));
                } else {
                    i10 = i14;
                    i11 = i15;
                }
                tl5 tl5Var = tl5VarE;
                int iH = c96Var.h(tl5Var);
                int iE = c96Var.e(tl5Var);
                iArr2[i10 - i6] = iH;
                int i18 = i17 - iH;
                if (i18 < 0) {
                    i18 = 0;
                }
                iMin = Math.min(i5, i18);
                i16 += iH + iMin;
                iMax = Math.max(iMax, iE);
                tl5VarArr[i10] = tl5Var;
                i15 = i11;
            }
            i14 = i10 + 1;
            j = j;
        }
        long j2 = j;
        int i19 = i15;
        if (i19 == 0) {
            i16 -= iMin;
            i9 = 0;
        } else {
            long j3 = ((long) (i19 - 1)) * j2;
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i16)) - j3;
            if (jRound < 0) {
                jRound = 0;
            }
            float f3 = jRound / f2;
            for (int i20 = i6; i20 < i7; i20++) {
                jRound -= (long) Math.round(ty9.e(ty9.d((nn4) list2.get(i20))) * f3);
            }
            int i21 = i6;
            int i22 = iMax;
            int i23 = 0;
            while (i21 < i7) {
                if (tl5VarArr[i21] == null) {
                    nn4 nn4Var2 = (nn4) list2.get(i21);
                    f = f3;
                    d96 d96VarD = ty9.d(nn4Var2);
                    float fE2 = ty9.e(d96VarD);
                    if (fE2 <= 0.0f) {
                        tv3.b("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    long j4 = jRound - ((long) iSignum);
                    int iMax2 = Math.max(0, Math.round(fE2 * f) + iSignum);
                    tl5 tl5VarE2 = nn4Var2.e(c96Var.d((!(d96VarD != null ? d96VarD.b : true) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2, iMax2, i4, true));
                    int iH2 = c96Var.h(tl5VarE2);
                    int iE2 = c96Var.e(tl5VarE2);
                    iArr2[i21 - i6] = iH2;
                    i23 += iH2;
                    int iMax3 = Math.max(i22, iE2);
                    tl5VarArr[i21] = tl5VarE2;
                    i22 = iMax3;
                    jRound = j4;
                } else {
                    f = f3;
                }
                i21++;
                list2 = list;
                f3 = f;
            }
            i9 = (int) (((long) i23) + j3);
            int i24 = i3 - i16;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i24) {
                i9 = i24;
            }
            iMax = i22;
        }
        int i25 = i9 + i16;
        if (i25 < 0) {
            i25 = 0;
        }
        int iMax4 = Math.max(i25, i);
        int iMax5 = Math.max(iMax, Math.max(i2, 0));
        int[] iArr3 = new int[i13];
        c96Var.c(iMax4, iArr2, iArr3, vn4Var);
        return c96Var.j(tl5VarArr, vn4Var, iArr3, iMax4, iMax5, iArr, i8, i6, i7);
    }
}
