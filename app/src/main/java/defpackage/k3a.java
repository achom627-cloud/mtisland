package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k3a {
    public static kt3 a;
    public static kt3 b;

    public static int a(byte[] bArr, int i, qs qsVar) throws yz3 {
        int iH = h(bArr, i, qsVar);
        int i2 = qsVar.a;
        if (i2 < 0) {
            throw yz3.e();
        }
        if (i2 > bArr.length - iH) {
            throw yz3.g();
        }
        if (i2 == 0) {
            qsVar.c = ec0.V;
            return iH;
        }
        qsVar.c = ec0.e(bArr, iH, i2);
        return iH + i2;
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long c(int i, byte[] bArr) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int d(wb6 wb6Var, byte[] bArr, int i, int i2, int i3, qs qsVar) throws yz3 {
        hb3 hb3VarD = wb6Var.d();
        int iM = m(hb3VarD, wb6Var, bArr, i, i2, i3, qsVar);
        wb6Var.b(hb3VarD);
        qsVar.c = hb3VarD;
        return iM;
    }

    public static int e(wb6 wb6Var, int i, byte[] bArr, int i2, int i3, vy3 vy3Var, qs qsVar) throws yz3 {
        hb3 hb3VarD = wb6Var.d();
        wb6 wb6Var2 = wb6Var;
        byte[] bArr2 = bArr;
        int i4 = i3;
        qs qsVar2 = qsVar;
        int iN = n(hb3VarD, wb6Var2, bArr2, i2, i4, qsVar2);
        wb6Var2.b(hb3VarD);
        qsVar2.c = hb3VarD;
        vy3Var.add(hb3VarD);
        while (iN < i4) {
            qs qsVar3 = qsVar2;
            int i5 = i4;
            int iH = h(bArr2, iN, qsVar3);
            if (i != qsVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            wb6 wb6Var3 = wb6Var2;
            hb3 hb3VarD2 = wb6Var3.d();
            iN = n(hb3VarD2, wb6Var3, bArr3, iH, i5, qsVar3);
            wb6Var2 = wb6Var3;
            bArr2 = bArr3;
            i4 = i5;
            qsVar2 = qsVar3;
            wb6Var2.b(hb3VarD2);
            qsVar2.c = hb3VarD2;
            vy3Var.add(hb3VarD2);
        }
        return iN;
    }

    public static int f(int i, byte[] bArr, int i2, int i3, vm7 vm7Var, qs qsVar) throws yz3 {
        if ((i >>> 3) == 0) {
            throw yz3.a();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iJ = j(bArr, i2, qsVar);
            vm7Var.d(i, Long.valueOf(qsVar.b));
            return iJ;
        }
        if (i4 == 1) {
            vm7Var.d(i, Long.valueOf(c(i2, bArr)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iH = h(bArr, i2, qsVar);
            int i5 = qsVar.a;
            if (i5 < 0) {
                throw yz3.e();
            }
            if (i5 > bArr.length - iH) {
                throw yz3.g();
            }
            if (i5 == 0) {
                vm7Var.d(i, ec0.V);
            } else {
                vm7Var.d(i, ec0.e(bArr, iH, i5));
            }
            return iH + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw yz3.a();
            }
            vm7Var.d(i, Integer.valueOf(b(i2, bArr)));
            return i2 + 4;
        }
        vm7 vm7VarC = vm7.c();
        int i6 = (i & (-8)) | 4;
        int i7 = qsVar.d + 1;
        qsVar.d = i7;
        if (i7 >= 100) {
            throw new yz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i8 = 0;
        while (i2 < i3) {
            int iH2 = h(bArr, i2, qsVar);
            i8 = qsVar.a;
            if (i8 == i6) {
                i2 = iH2;
                break;
            }
            i2 = f(i8, bArr, iH2, i3, vm7VarC, qsVar);
        }
        qsVar.d--;
        if (i2 > i3 || i8 != i6) {
            throw yz3.f();
        }
        vm7Var.d(i, vm7VarC);
        return i2;
    }

    public static int g(int i, byte[] bArr, int i2, qs qsVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            qsVar.a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i2 + 2;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            qsVar.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i2 + 3;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            qsVar.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i2 + 4;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            qsVar.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                qsVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int h(byte[] bArr, int i, qs qsVar) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return g(b2, bArr, i2, qsVar);
        }
        qsVar.a = b2;
        return i2;
    }

    public static int i(int i, byte[] bArr, int i2, int i3, vy3 vy3Var, qs qsVar) {
        ex3 ex3Var = (ex3) vy3Var;
        int iH = h(bArr, i2, qsVar);
        ex3Var.c(qsVar.a);
        while (iH < i3) {
            int iH2 = h(bArr, iH, qsVar);
            if (i != qsVar.a) {
                break;
            }
            iH = h(bArr, iH2, qsVar);
            ex3Var.c(qsVar.a);
        }
        return iH;
    }

    public static int j(byte[] bArr, int i, qs qsVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            qsVar.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        qsVar.b = j2;
        return i3;
    }

    public static final kt3 k() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Help", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        uq1.t(bj5VarI, 13.0f, 19.0f, -2.0f, -2.0f);
        uq1.y(bj5VarI, 2.0f, 2.0f, 15.07f, 11.25f);
        bj5VarI.i(-0.9f, 0.92f);
        bj5VarI.d(13.45f, 12.9f, 13.0f, 13.5f, 13.0f, 15.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.o(-0.5f);
        bj5VarI.e(0.0f, -1.1f, 0.45f, -2.1f, 1.17f, -2.83f);
        bj5VarI.i(1.24f, -1.26f);
        bj5VarI.e(0.37f, -0.36f, 0.59f, -0.86f, 0.59f, -1.41f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.h(8.0f, 9.0f);
        bj5VarI.e(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        bj5VarI.m(4.0f, 1.79f, 4.0f, 4.0f);
        bj5VarI.e(0.0f, 0.88f, -0.36f, 1.68f, -0.93f, 2.25f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 l() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ShareLocation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarK = j33.k(13.02f, 20.77f, 13.02f, 20.77f);
        bj5VarK.e(0.0f, 0.64f, 0.59f, 1.13f, 1.21f, 0.99f);
        bj5VarK.e(1.12f, -0.26f, 2.18f, -0.7f, 3.12f, -1.3f);
        bj5VarK.e(0.53f, -0.34f, 0.61f, -1.1f, 0.16f, -1.55f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(-0.32f, -0.32f, -0.83f, -0.4f, -1.21f, -0.16f);
        bj5VarK.e(-0.77f, 0.49f, -1.62f, 0.85f, -2.53f, 1.05f);
        bj5VarK.d(13.32f, 19.9f, 13.02f, 20.31f, 13.02f, 20.77f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI = j33.i(4.03f, 12.0f);
        bj5VarI.e(0.0f, -3.79f, 2.65f, -6.97f, 6.2f, -7.79f);
        bj5VarI.e(0.44f, -0.1f, 0.75f, -0.51f, 0.75f, -0.96f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, -0.64f, -0.6f, -1.13f, -1.22f, -0.98f);
        bj5VarI.d(5.33f, 3.29f, 2.03f, 7.26f, 2.03f, 12.0f);
        bj5VarI.e(0.0f, 4.74f, 3.3f, 8.71f, 7.73f, 9.74f);
        bj5VarI.e(0.62f, 0.15f, 1.22f, -0.34f, 1.22f, -0.98f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, -0.46f, -0.31f, -0.86f, -0.75f, -0.96f);
        bj5VarI.d(6.68f, 18.97f, 4.03f, 15.79f, 4.03f, 12.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarK2 = j33.k(20.79f, 11.0f, 20.79f, 11.0f);
        bj5VarK2.e(0.64f, 0.0f, 1.13f, -0.59f, 0.99f, -1.21f);
        bj5VarK2.e(-0.26f, -1.12f, -0.7f, -2.17f, -1.3f, -3.12f);
        bj5VarK2.e(-0.34f, -0.54f, -1.1f, -0.61f, -1.55f, -0.16f);
        bj5VarK2.i(0.0f, 0.0f);
        bj5VarK2.e(-0.32f, 0.32f, -0.4f, 0.83f, -0.15f, 1.21f);
        bj5VarK2.e(0.49f, 0.76f, 0.85f, 1.61f, 1.05f, 2.53f);
        bj5VarK2.d(19.92f, 10.7f, 20.33f, 11.0f, 20.79f, 11.0f);
        bj5VarK2.c();
        jt3.a(jt3Var, bj5VarK2.a, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarI2 = j33.i(17.35f, 3.55f);
        bj5VarI2.e(-0.95f, -0.6f, -2.0f, -1.04f, -3.12f, -1.3f);
        bj5VarI2.e(-0.62f, -0.14f, -1.21f, 0.35f, -1.21f, 0.98f);
        bj5VarI2.o(0.0f);
        bj5VarI2.e(0.0f, 0.45f, 0.3f, 0.87f, 0.74f, 0.96f);
        bj5VarI2.e(0.91f, 0.2f, 1.77f, 0.57f, 2.53f, 1.05f);
        bj5VarI2.e(0.39f, 0.24f, 0.89f, 0.17f, 1.21f, -0.16f);
        bj5VarI2.i(0.0f, 0.0f);
        bj5VarI2.d(17.96f, 4.64f, 17.89f, 3.89f, 17.35f, 3.55f);
        bj5VarI2.c();
        jt3.a(jt3Var, bj5VarI2.a, 0, ex6Var4);
        ex6 ex6Var5 = new ex6(j);
        bj5 bj5VarK3 = j33.k(18.92f, 17.49f, 18.92f, 17.49f);
        bj5VarK3.e(0.45f, 0.45f, 1.21f, 0.38f, 1.55f, -0.16f);
        bj5VarK3.e(0.6f, -0.94f, 1.04f, -2.0f, 1.3f, -3.12f);
        bj5VarK3.e(0.14f, -0.62f, -0.35f, -1.21f, -0.98f, -1.21f);
        bj5VarK3.g(0.0f);
        bj5VarK3.e(-0.45f, 0.0f, -0.87f, 0.3f, -0.96f, 0.74f);
        bj5VarK3.e(-0.2f, 0.91f, -0.57f, 1.77f, -1.05f, 2.53f);
        bj5VarK3.d(18.52f, 16.66f, 18.6f, 17.17f, 18.92f, 17.49f);
        bj5VarK3.c();
        jt3.a(jt3Var, bj5VarK3.a, 0, ex6Var5);
        ex6 ex6Var6 = new ex6(j);
        bj5 bj5VarI3 = j33.i(16.0f, 11.1f);
        bj5VarI3.d(16.0f, 8.61f, 14.1f, 7.0f, 12.0f, 7.0f);
        bj5VarI3.m(-4.0f, 1.61f, -4.0f, 4.1f);
        bj5VarI3.e(0.0f, 1.51f, 1.1f, 3.28f, 3.31f, 5.3f);
        bj5VarI3.e(0.39f, 0.36f, 0.98f, 0.36f, 1.38f, 0.0f);
        bj5VarI3.d(14.9f, 14.37f, 16.0f, 12.61f, 16.0f, 11.1f);
        bj5VarI3.c();
        bj5VarI3.j(12.0f, 12.0f);
        bj5VarI3.e(-0.59f, 0.0f, -1.07f, -0.48f, -1.07f, -1.07f);
        bj5VarI3.e(0.0f, -0.59f, 0.48f, -1.07f, 1.07f, -1.07f);
        bj5VarI3.m(1.07f, 0.48f, 1.07f, 1.07f);
        bj5VarI3.d(13.07f, 11.52f, 12.59f, 12.0f, 12.0f, 12.0f);
        bj5VarI3.c();
        jt3.a(jt3Var, bj5VarI3.a, 0, ex6Var6);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static int m(Object obj, wb6 wb6Var, byte[] bArr, int i, int i2, int i3, qs qsVar) throws yz3 {
        yq4 yq4Var = (yq4) wb6Var;
        int i4 = qsVar.d + 1;
        qsVar.d = i4;
        if (i4 >= 100) {
            throw new yz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = yq4Var.E(obj, bArr, i, i2, i3, qsVar);
        qsVar.d--;
        qsVar.c = obj;
        return iE;
    }

    public static int n(Object obj, wb6 wb6Var, byte[] bArr, int i, int i2, qs qsVar) throws yz3 {
        int iG = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iG = g(i3, bArr, iG, qsVar);
            i3 = qsVar.a;
        }
        int i4 = iG;
        if (i3 < 0 || i3 > i2 - i4) {
            throw yz3.g();
        }
        int i5 = qsVar.d + 1;
        qsVar.d = i5;
        if (i5 >= 100) {
            throw new yz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i6 = i4 + i3;
        wb6Var.h(obj, bArr, i4, i6, qsVar);
        qsVar.d--;
        qsVar.c = obj;
        return i6;
    }
}
