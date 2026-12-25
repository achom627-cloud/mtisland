package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db9 {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, 132, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    public static kt3 e;
    public static kt3 f;

    /* JADX WARN: Code duplicated, block: B:104:0x021b  */
    public static void a(b40 b40Var, rt2 rt2Var, us7 us7Var, int i, lb0 lb0Var) {
        int i2;
        boolean zD;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte[][] bArr = lb0Var.a;
        int i9 = lb0Var.b;
        int i10 = lb0Var.c;
        for (byte[] bArr2 : bArr) {
            Arrays.fill(bArr2, (byte) -1);
        }
        int length = a[0].length;
        d(0, 0, lb0Var);
        int i11 = i9 - length;
        d(i11, 0, lb0Var);
        d(0, i11, lb0Var);
        c(0, 7, lb0Var);
        int i12 = i9 - 8;
        c(i12, 7, lb0Var);
        c(0, i12, lb0Var);
        e(7, 0, lb0Var);
        int i13 = i10 - 8;
        e(i13, 0, lb0Var);
        int i14 = i10 - 7;
        e(7, i14, lb0Var);
        if (lb0Var.a(8, i13) == 0) {
            throw new k30();
        }
        lb0Var.b(8, i13, 1);
        int i15 = us7Var.a;
        int i16 = 5;
        if (i15 < 2) {
            i2 = 0;
        } else {
            int[] iArr = c[i15 - 1];
            i2 = 0;
            int length2 = iArr.length;
            int i17 = 0;
            while (i17 < length2) {
                int i18 = iArr[i17];
                if (i18 >= 0) {
                    int length3 = iArr.length;
                    int i19 = 0;
                    while (i19 < length3) {
                        int i20 = iArr[i19];
                        if (i20 >= 0 && h(lb0Var.a(i20, i18))) {
                            int i21 = i20 - 2;
                            int i22 = i18 - 2;
                            int i23 = 0;
                            while (i23 < i16) {
                                int[] iArr2 = b[i23];
                                int i24 = i23;
                                int i25 = 0;
                                while (i25 < i16) {
                                    int i26 = i25;
                                    lb0Var.b(i21 + i25, i22 + i24, iArr2[i26]);
                                    i25 = i26 + 1;
                                    i9 = i9;
                                    i16 = 5;
                                }
                                i23 = i24 + 1;
                                i16 = 5;
                            }
                        }
                        i19++;
                        i9 = i9;
                        i16 = 5;
                    }
                }
                i17++;
                i9 = i9;
                i16 = 5;
            }
        }
        int i27 = i9;
        int i28 = 8;
        while (i28 < i12) {
            int i29 = i28 + 1;
            int i30 = i29 % 2;
            if (h(lb0Var.a(i28, 6))) {
                lb0Var.b(i28, 6, i30);
            }
            if (h(lb0Var.a(6, i28))) {
                lb0Var.b(6, i28, i30);
            }
            i28 = i29;
        }
        b40 b40Var2 = new b40();
        if (i < 0 || i >= 8) {
            throw new k30("Invalid mask pattern");
        }
        int i31 = (rt2Var.U << 3) | i;
        b40Var2.b(i31, 5);
        b40Var2.b(b(i31, 1335), 10);
        b40 b40Var3 = new b40();
        b40Var3.b(21522, 15);
        if (b40Var2.V != b40Var3.V) {
            ev2.o("Sizes don't match");
            return;
        }
        int i32 = i2;
        while (true) {
            int[] iArr3 = b40Var2.U;
            if (i32 >= iArr3.length) {
                break;
            }
            iArr3[i32] = iArr3[i32] ^ b40Var3.U[i32];
            i32++;
        }
        if (b40Var2.V != 15) {
            throw new k30("should not happen but we got: " + b40Var2.V);
        }
        int i33 = i2;
        while (true) {
            int i34 = b40Var2.V;
            if (i33 >= i34) {
                break;
            }
            boolean zD2 = b40Var2.d((i34 - 1) - i33);
            int[] iArr4 = d[i33];
            lb0Var.c(iArr4[i2], iArr4[1], zD2);
            if (i33 < 8) {
                i8 = (i27 - i33) - 1;
                i7 = 8;
            } else {
                i7 = (i33 - 8) + i14;
                i8 = 8;
            }
            lb0Var.c(i8, i7, zD2);
            i33++;
        }
        if (i15 >= 7) {
            b40 b40Var4 = new b40();
            b40Var4.b(i15, 6);
            b40Var4.b(b(i15, 7973), 12);
            if (b40Var4.V != 18) {
                throw new k30("should not happen but we got: " + b40Var4.V);
            }
            int i35 = 17;
            for (int i36 = i2; i36 < 6; i36++) {
                for (int i37 = i2; i37 < 3; i37++) {
                    boolean zD3 = b40Var4.d(i35);
                    i35--;
                    int i38 = (i10 - 11) + i37;
                    lb0Var.c(i36, i38, zD3);
                    lb0Var.c(i38, i36, zD3);
                }
            }
        }
        int i39 = i27 - 1;
        int i40 = i10 - 1;
        int i41 = i2;
        int i42 = -1;
        while (i39 > 0) {
            if (i39 == 6) {
                i39--;
            }
            while (i40 >= 0 && i40 < i10) {
                for (int i43 = i2; i43 < 2; i43++) {
                    int i44 = i39 - i43;
                    if (h(lb0Var.a(i44, i40))) {
                        if (i41 < b40Var.V) {
                            zD = b40Var.d(i41);
                            i41++;
                        } else {
                            zD = i2;
                        }
                        if (i != -1) {
                            switch (i) {
                                case 0:
                                    i3 = i40 + i44;
                                    i4 = i3 & 1;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 1:
                                    i4 = i40 & 1;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 2:
                                    i4 = i44 % 3;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 3:
                                    i4 = (i40 + i44) % 3;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 4:
                                    i4 = ((i44 / 3) + (i40 / 2)) & 1;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 5:
                                    int i45 = i40 * i44;
                                    i4 = (i45 % 3) + (i45 & 1);
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 6:
                                    int i46 = i40 * i44;
                                    i5 = i46 & 1;
                                    i6 = i46 % 3;
                                    i3 = i6 + i5;
                                    i4 = i3 & 1;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                case 7:
                                    i6 = (i40 * i44) % 3;
                                    i5 = (i40 + i44) & 1;
                                    i3 = i6 + i5;
                                    i4 = i3 & 1;
                                    if (i4 == 0) {
                                        zD = !zD;
                                    }
                                    break;
                                default:
                                    ev2.o(kq5.n("Invalid mask pattern: ", i));
                                    return;
                            }
                        }
                        lb0Var.c(i44, i40, zD);
                    }
                }
                i40 += i42;
            }
            i42 = -i42;
            i40 += i42;
            i39 -= 2;
        }
        if (i41 == b40Var.V) {
            return;
        }
        throw new k30("Not all bits consumed: " + i41 + '/' + b40Var.V);
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            ev2.o("0 polynomial");
            return 0;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
        int i3 = 32 - iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2 = i << (31 - iNumberOfLeadingZeros);
        while (32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2) >= i3) {
            iNumberOfLeadingZeros2 ^= i2 << ((32 - Integer.numberOfLeadingZeros(iNumberOfLeadingZeros2)) - i3);
        }
        return iNumberOfLeadingZeros2;
    }

    public static void c(int i, int i2, lb0 lb0Var) throws k30 {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!h(lb0Var.a(i4, i2))) {
                throw new k30();
            }
            lb0Var.b(i4, i2, 0);
        }
    }

    public static void d(int i, int i2, lb0 lb0Var) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                lb0Var.b(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void e(int i, int i2, lb0 lb0Var) throws k30 {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!h(lb0Var.a(i, i4))) {
                throw new k30();
            }
            lb0Var.b(i, i4, 0);
        }
    }

    public static final kt3 f() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Devices", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(4.0f, 7.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(16.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(4.0f, 4.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(11.0f);
        bj5VarI.g(-0.5f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.l(0.67f, 20.0f, 1.5f, 20.0f);
        bj5VarI.h(14.0f, 20.0f);
        bj5VarI.o(-3.0f);
        hi0.A(bj5VarI, 4.0f, 17.0f, 4.0f, 7.0f);
        bj5VarI.j(23.0f, 8.0f);
        bj5VarI.g(-6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(24.0f, 9.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        uq1.t(bj5VarI, 22.0f, 17.0f, -4.0f, -7.0f);
        bj5VarI.g(4.0f);
        bj5VarI.o(7.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 g() {
        kt3 kt3Var = f;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PersonRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(14.0f, 8.0f);
        bj5VarI.e(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.l(6.0f, 5.79f, 6.0f, 8.0f);
        bj5VarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.l(14.0f, 10.21f, 14.0f, 8.0f);
        kq5.u(bj5VarI, 2.0f, 18.0f, 1.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(14.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-1.0f);
        bj5VarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        bj5VarI.l(2.0f, 15.34f, 2.0f, 18.0f);
        hi0.t(bj5VarI, 18.0f, 10.0f, 4.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(0.0f);
        bj5VarI.d(17.0f, 10.45f, 17.45f, 10.0f, 18.0f, 10.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        f = kt3VarB;
        return kt3VarB;
    }

    public static boolean h(int i) {
        return i == -1;
    }
}
