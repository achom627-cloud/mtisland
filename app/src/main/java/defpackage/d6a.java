package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d6a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Insights", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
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
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Stop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(8.0f, 6.0f, 8.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarV.f(8.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarV.n(8.0f);
        bj5VarV.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static String c(int i) {
        if (i == 0) {
            return "Clear";
        }
        if (i == 1) {
            return "Src";
        }
        if (i == 2) {
            return "Dst";
        }
        if (i == 3) {
            return "SrcOver";
        }
        if (i == 4) {
            return "DstOver";
        }
        if (i == 5) {
            return "SrcIn";
        }
        if (i == 6) {
            return "DstIn";
        }
        if (i == 7) {
            return "SrcOut";
        }
        if (i == 8) {
            return "DstOut";
        }
        if (i == 9) {
            return "SrcAtop";
        }
        if (i == 10) {
            return "DstAtop";
        }
        if (i == 11) {
            return "Xor";
        }
        if (i == 12) {
            return "Plus";
        }
        if (i == 13) {
            return "Modulate";
        }
        if (i == 14) {
            return "Screen";
        }
        if (i == 15) {
            return "Overlay";
        }
        if (i == 16) {
            return "Darken";
        }
        if (i == 17) {
            return "Lighten";
        }
        if (i == 18) {
            return "ColorDodge";
        }
        if (i == 19) {
            return "ColorBurn";
        }
        if (i == 20) {
            return "HardLight";
        }
        if (i == 21) {
            return "Softlight";
        }
        if (i == 22) {
            return "Difference";
        }
        if (i == 23) {
            return "Exclusion";
        }
        if (i == 24) {
            return "Multiply";
        }
        if (i == 25) {
            return "Hue";
        }
        if (i == 26) {
            return "Saturation";
        }
        if (i == 27) {
            return "Color";
        }
        return i == 28 ? "Luminosity" : "Unknown";
    }
}
