package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n5a {
    public static kt3 a;
    public static kt3 b;

    public static final boolean a(wu3 wu3Var) {
        return wu3Var.h && !wu3Var.d;
    }

    public static final boolean b(wu3 wu3Var) {
        return !wu3Var.h && wu3Var.d;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BatteryChargingFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.67f, 4.0f, 14.0f, 4.0f);
        bj5VarK.h(14.0f, 3.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(1.0f);
        bj5VarK.h(8.33f, 4.0f);
        bj5VarK.d(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        bj5VarK.o(15.33f);
        bj5VarK.d(7.0f, 21.4f, 7.6f, 22.0f, 8.34f, 22.0f);
        bj5VarK.g(7.32f);
        bj5VarK.e(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        bj5VarK.h(17.0f, 5.33f);
        bj5VarK.d(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
        kq5.C(bj5VarK, 14.61f, 13.24f, -2.67f, 5.0f);
        bj5VarK.e(-0.24f, 0.45f, -0.94f, 0.28f, -0.94f, -0.24f);
        bj5VarK.o(-3.5f);
        bj5VarK.h(9.83f, 14.5f);
        bj5VarK.e(-0.38f, 0.0f, -0.62f, -0.4f, -0.44f, -0.74f);
        bj5VarK.i(2.67f, -5.0f);
        bj5VarK.e(0.24f, -0.45f, 0.94f, -0.28f, 0.94f, 0.24f);
        bj5VarK.o(3.5f);
        bj5VarK.g(1.17f);
        bj5VarK.e(0.37f, 0.0f, 0.62f, 0.4f, 0.44f, 0.74f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.StarBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(19.65f, 9.04f, -4.84f, -0.42f);
        bj5VarW.i(-1.89f, -4.45f);
        bj5VarW.e(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        bj5VarW.h(9.19f, 8.63f);
        bj5VarW.i(-4.83f, 0.41f);
        bj5VarW.e(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        bj5VarW.i(3.67f, 3.18f);
        bj5VarW.i(-1.1f, 4.72f);
        bj5VarW.e(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        bj5VarW.i(4.15f, -2.5f);
        bj5VarW.i(4.15f, 2.51f);
        bj5VarW.e(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        bj5VarW.i(-1.1f, -4.73f);
        bj5VarW.i(3.67f, -3.18f);
        bj5VarW.e(0.67f, -0.58f, 0.32f, -1.68f, -0.56f, -1.75f);
        kq5.C(bj5VarW, 12.0f, 15.4f, -3.76f, 2.27f);
        bj5VarW.i(1.0f, -4.28f);
        bj5VarW.i(-3.32f, -2.88f);
        bj5VarW.i(4.38f, -0.38f);
        bj5VarW.h(12.0f, 6.1f);
        bj5VarW.i(1.71f, 4.04f);
        bj5VarW.i(4.38f, 0.38f);
        bj5VarW.i(-3.32f, 2.88f);
        j33.x(bj5VarW, 1.0f, 4.28f, 12.0f, 15.4f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final long e(wu3 wu3Var, vd5 vd5Var, vu3 vu3Var, boolean z) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        long j2 = wu3Var.g;
        if (vd5Var != null) {
            int i = vu3Var.a;
            if (i == 1) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (vd5Var == vd5.V) {
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = jFloatToRawIntBits2 << 32;
            } else {
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
                j = jFloatToRawIntBits3 << 32;
            }
            j2 = j | (jFloatToRawIntBits & 4294967295L);
        }
        long jG = p95.g(f(wu3Var, vd5Var, vu3Var), j2);
        if (z || !wu3Var.i) {
            return jG;
        }
        return 0L;
    }

    public static final long f(wu3 wu3Var, vd5 vd5Var, vu3 vu3Var) {
        float fIntBitsToFloat;
        long jFloatToRawIntBits;
        long j;
        if (vd5Var == null) {
            return wu3Var.c;
        }
        int i = vu3Var.a;
        if (i == 1) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (wu3Var.c >> 32));
        } else {
            if (i != 2) {
                return wu3Var.c;
            }
            fIntBitsToFloat = Float.intBitsToFloat((int) (wu3Var.c & 4294967295L));
        }
        if (vd5Var == vd5.V) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }
}
