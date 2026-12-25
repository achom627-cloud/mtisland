package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(w64 w64Var, float f, long j, float f2, float f3, a37 a37Var, long j2) {
        float fMin = Math.min(a37Var.a, w64Var.C(f2));
        float f4 = a37Var.a;
        int i = (int) (j >> 32);
        float fIntBitsToFloat = (Float.intBitsToFloat(i) - fMin) - (fMin == f4 ? 0.0f : f4 / 4.0f);
        float fIntBitsToFloat2 = (Float.intBitsToFloat(i) * f) + f3;
        if (fIntBitsToFloat <= fIntBitsToFloat2) {
            fMin = Math.max(0.0f, fMin - (fIntBitsToFloat2 - fIntBitsToFloat));
            fIntBitsToFloat = fIntBitsToFloat2;
        }
        if (fMin > 0.0f) {
            if (a37Var.c == 1) {
                float f5 = fMin / 2.0f;
                lj2.x(w64Var, j2, f5, (((long) Float.floatToRawIntBits(fIntBitsToFloat + f5)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L), null, 0, 120);
            } else {
                lj2.x0(w64Var, j2, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (j & 4294967295L)) - fMin) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMin)) & 4294967295L), 0.0f, null, 0, 120);
            }
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DeveloperMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 5.0f);
        bj5Var.g(10.0f);
        bj5Var.o(1.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.h(19.0f, 3.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
        bj5Var.h(7.0f, 1.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.m(1.0f, -0.45f, 1.0f, -1.0f);
        hi0.z(bj5Var, 7.0f, 5.0f, 16.12f, 15.88f);
        bj5Var.i(3.17f, -3.17f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.i(-3.17f, -3.17f);
        bj5Var.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.h(17.17f, 12.0f);
        bj5Var.i(-2.47f, 2.47f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        hi0.y(bj5Var, 9.29f, 14.46f, 6.83f, 12.0f);
        bj5Var.i(2.46f, -2.46f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5Var.h(4.7f, 11.3f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(3.17f, 3.17f);
        bj5Var.e(0.39f, 0.39f, 1.03f, 0.39f, 1.42f, 0.0f);
        bj5Var.e(0.4f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        hi0.y(bj5Var, 17.0f, 19.0f, 7.0f, 19.0f);
        bj5Var.o(-1.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(10.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-3.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PersonOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 5.9f);
        bj5VarI.e(1.16f, 0.0f, 2.1f, 0.94f, 2.1f, 2.1f);
        bj5VarI.m(-0.94f, 2.1f, -2.1f, 2.1f);
        bj5VarI.l(9.9f, 9.16f, 9.9f, 8.0f);
        bj5VarI.m(0.94f, -2.1f, 2.1f, -2.1f);
        bj5VarI.k(0.0f, 9.0f);
        bj5VarI.e(2.97f, 0.0f, 6.1f, 1.46f, 6.1f, 2.1f);
        bj5VarI.o(1.1f);
        bj5VarI.h(5.9f, 18.1f);
        bj5VarI.h(5.9f, 17.0f);
        bj5VarI.e(0.0f, -0.64f, 3.13f, -2.1f, 6.1f, -2.1f);
        bj5VarI.j(12.0f, 4.0f);
        bj5VarI.d(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        bj5VarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 13.0f);
        bj5VarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(14.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
