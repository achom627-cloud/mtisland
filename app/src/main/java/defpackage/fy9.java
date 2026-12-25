package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fy9 {
    public static kt3 a;

    public static final boolean a(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbS = kq5.s(j, "size=", " offset=");
            sbS.append(j2);
            sbS.append(" byteCount=");
            sbS.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbS.toString());
        }
    }

    public static final g66 c(Throwable th) {
        th.getClass();
        return new g66(th);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.0f, 21.35f, -1.45f, -1.32f);
        bj5VarW.d(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
        bj5VarW.d(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
        bj5VarW.e(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
        bj5VarW.d(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
        bj5VarW.d(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
        bj5VarW.e(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
        bj5VarW.h(12.0f, 21.35f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void e(Object obj) {
        if (obj instanceof g66) {
            throw ((g66) obj).U;
        }
    }

    public static final String f(int i) {
        if (i == 0) {
            return "0";
        }
        char[] cArr = hd.a;
        int i2 = 0;
        char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
        while (i2 < 8 && cArr2[i2] == '0') {
            i2++;
        }
        return y27.k(cArr2, i2, 8);
    }
}
