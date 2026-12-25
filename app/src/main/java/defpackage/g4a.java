package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g4a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AttachFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(16.5f, 6.75f, 10.58f);
        bj5VarI.e(0.0f, 2.09f, -1.53f, 3.95f, -3.61f, 4.15f);
        bj5VarI.e(-2.39f, 0.23f, -4.39f, -1.64f, -4.39f, -3.98f);
        bj5VarI.n(5.14f);
        bj5VarI.e(0.0f, -1.31f, 0.94f, -2.5f, 2.24f, -2.63f);
        bj5VarI.e(1.5f, -0.15f, 2.76f, 1.02f, 2.76f, 2.49f);
        bj5VarI.o(10.5f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.n(6.75f);
        bj5VarI.e(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        bj5VarI.m(-0.75f, 0.34f, -0.75f, 0.75f);
        bj5VarI.o(8.61f);
        bj5VarI.e(0.0f, 1.31f, 0.94f, 2.5f, 2.24f, 2.63f);
        bj5VarI.e(1.5f, 0.15f, 2.76f, -1.02f, 2.76f, -2.49f);
        bj5VarI.n(5.17f);
        bj5VarI.e(0.0f, -2.09f, -1.53f, -3.95f, -3.61f, -4.15f);
        bj5VarI.d(9.01f, 0.79f, 7.0f, 2.66f, 7.0f, 5.0f);
        bj5VarI.o(12.27f);
        bj5VarI.e(0.0f, 2.87f, 2.1f, 5.44f, 4.96f, 5.71f);
        bj5VarI.e(3.29f, 0.3f, 6.04f, -2.26f, 6.04f, -5.48f);
        bj5VarI.n(6.75f);
        bj5VarI.e(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        bj5VarI.m(-0.75f, 0.34f, -0.75f, 0.75f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(6.0f, 18.0f, 8.5f, -6.0f);
        j33.s(bj5VarW, 6.0f, 6.0f, 12.0f);
        bj5VarW.j(8.0f, 9.86f);
        bj5VarW.h(11.03f, 12.0f);
        hi0.A(bj5VarW, 8.0f, 14.14f, 8.0f, 9.86f);
        hi0.B(bj5VarW, 16.0f, 6.0f, 2.0f, 12.0f);
        bj5VarW.g(-2.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static int c(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        e83.i(hi0.i(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }
}
