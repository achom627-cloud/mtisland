package defpackage;

import android.graphics.BlendMode;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e6a {
    public static e68 a;
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Insights", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(21.0f, 8.0f);
        bj5VarI.e(-1.45f, 0.0f, -2.26f, 1.44f, -1.93f, 2.51f);
        bj5VarI.i(-3.55f, 3.56f);
        bj5VarI.e(-0.3f, -0.09f, -0.74f, -0.09f, -1.04f, 0.0f);
        bj5VarI.i(-2.55f, -2.55f);
        bj5VarI.d(12.27f, 10.45f, 11.46f, 9.0f, 10.0f, 9.0f);
        bj5VarI.e(-1.45f, 0.0f, -2.27f, 1.44f, -1.93f, 2.52f);
        bj5VarI.i(-4.56f, 4.55f);
        bj5VarI.d(2.44f, 15.74f, 1.0f, 16.55f, 1.0f, 18.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.e(1.45f, 0.0f, 2.26f, -1.44f, 1.93f, -2.51f);
        bj5VarI.i(4.55f, -4.56f);
        bj5VarI.e(0.3f, 0.09f, 0.74f, 0.09f, 1.04f, 0.0f);
        bj5VarI.i(2.55f, 2.55f);
        bj5VarI.d(12.73f, 16.55f, 13.54f, 18.0f, 15.0f, 18.0f);
        bj5VarI.e(1.45f, 0.0f, 2.27f, -1.44f, 1.93f, -2.52f);
        bj5VarI.i(3.56f, -3.55f);
        bj5VarI.d(21.56f, 12.26f, 23.0f, 11.45f, 23.0f, 10.0f);
        bj5VarI.d(23.0f, 8.9f, 22.1f, 8.0f, 21.0f, 8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(15.0f, 9.0f, 0.94f, -2.07f);
        bj5VarW.i(2.06f, -0.93f);
        bj5VarW.i(-2.06f, -0.93f);
        bj5VarW.i(-0.94f, -2.07f);
        bj5VarW.i(-0.92f, 2.07f);
        j33.t(bj5VarW, -2.08f, 0.93f, 2.08f, 0.93f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarW2 = j33.w(3.5f, 11.0f, 0.5f, -2.0f);
        bj5VarW2.i(2.0f, -0.5f);
        bj5VarW2.i(-2.0f, -0.5f);
        bj5VarW2.i(-0.5f, -2.0f);
        bj5VarW2.i(-0.5f, 2.0f);
        j33.t(bj5VarW2, -2.0f, 0.5f, 2.0f, 0.5f);
        jt3.a(jt3Var, bj5VarW2.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(16.0f, 8.0f);
        bj5Var.o(8.0f);
        bj5Var.f(8.0f);
        bj5Var.n(8.0f);
        bj5Var.g(8.0f);
        bj5Var.k(2.0f, -2.0f);
        bj5Var.f(6.0f);
        bj5Var.o(12.0f);
        bj5Var.g(12.0f);
        bj5Var.n(6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static BlendMode c(int i) {
        switch (uq1.D(i)) {
            case 0:
                return BlendMode.CLEAR;
            case 1:
                return BlendMode.SRC;
            case 2:
                return BlendMode.DST;
            case 3:
                return BlendMode.SRC_OVER;
            case 4:
                return BlendMode.DST_OVER;
            case 5:
                return BlendMode.SRC_IN;
            case 6:
                return BlendMode.DST_IN;
            case 7:
                return BlendMode.SRC_OUT;
            case 8:
                return BlendMode.DST_OUT;
            case 9:
                return BlendMode.SRC_ATOP;
            case 10:
                return BlendMode.DST_ATOP;
            case 11:
                return BlendMode.XOR;
            case 12:
                return BlendMode.PLUS;
            case 13:
                return BlendMode.MODULATE;
            case 14:
                return BlendMode.SCREEN;
            case 15:
                return BlendMode.OVERLAY;
            case 16:
                return BlendMode.DARKEN;
            case 17:
                return BlendMode.LIGHTEN;
            case 18:
                return BlendMode.COLOR_DODGE;
            case 19:
                return BlendMode.COLOR_BURN;
            case 20:
                return BlendMode.HARD_LIGHT;
            case 21:
                return BlendMode.SOFT_LIGHT;
            case 22:
                return BlendMode.DIFFERENCE;
            case 23:
                return BlendMode.EXCLUSION;
            case 24:
                return BlendMode.MULTIPLY;
            case 25:
                return BlendMode.HUE;
            case 26:
                return BlendMode.SATURATION;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return BlendMode.COLOR;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }
}
