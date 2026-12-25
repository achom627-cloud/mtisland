package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o1a {
    public static kt3 a;

    public static final x16 a(ku4 ku4Var, boolean z, boolean z2) {
        if (!ku4Var.U.h0) {
            return x16.e;
        }
        if (z) {
            return x99.f(ku4Var, 8).C1();
        }
        z35 z35VarF = x99.f(ku4Var, 8);
        return g8a.d(z35VarF).Q(z35VarF, z2);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AirplanemodeActive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(21.48f, 13.7f);
        bj5Var.h(13.5f, 9.0f);
        bj5Var.n(3.5f);
        bj5Var.d(13.5f, 2.67f, 12.83f, 2.0f, 12.0f, 2.0f);
        bj5Var.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5Var.n(9.0f);
        bj5Var.i(-7.98f, 4.7f);
        bj5Var.d(2.2f, 13.88f, 2.0f, 14.23f, 2.0f, 14.6f);
        bj5Var.e(0.0f, 0.7f, 0.67f, 1.2f, 1.34f, 1.01f);
        bj5Var.i(7.16f, -2.1f);
        bj5Var.n(19.0f);
        bj5Var.i(-2.26f, 1.35f);
        bj5Var.d(8.09f, 20.44f, 8.0f, 20.61f, 8.0f, 20.78f);
        bj5Var.i(0.0f, 0.5f);
        bj5Var.g(0.0f);
        bj5Var.o(0.08f);
        bj5Var.e(0.0f, 0.33f, 0.31f, 0.57f, 0.62f, 0.49f);
        bj5Var.i(2.92f, -0.73f);
        bj5Var.h(12.0f, 21.0f);
        bj5Var.i(0.38f, 0.09f);
        bj5Var.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        bj5Var.i(0.42f, 0.11f);
        bj5Var.i(1.9f, 0.48f);
        bj5Var.i(0.0f, 0.0f);
        bj5Var.i(0.67f, 0.17f);
        bj5Var.e(0.32f, 0.08f, 0.62f, -0.16f, 0.62f, -0.49f);
        bj5Var.o(-0.37f);
        bj5Var.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        bj5Var.o(-0.21f);
        bj5Var.e(0.0f, -0.18f, -0.09f, -0.34f, -0.24f, -0.43f);
        bj5Var.h(13.5f, 19.0f);
        bj5Var.o(-5.5f);
        bj5Var.i(7.16f, 2.1f);
        bj5Var.d(21.33f, 15.8f, 22.0f, 15.3f, 22.0f, 14.6f);
        bj5Var.d(22.0f, 14.23f, 21.8f, 13.88f, 21.48f, 13.7f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void c(qk6 qk6Var) {
        x99.h(qk6Var).G();
    }

    public static final String d(float f) {
        if (Float.isNaN(f)) {
            return "NaN";
        }
        if (Float.isInfinite(f)) {
            return f < 0.0f ? "-Infinity" : "Infinity";
        }
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f2 = f * fPow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / fPow;
        return iMax > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }
}
