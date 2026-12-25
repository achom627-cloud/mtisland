package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v4a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SlowMotionVideo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.05f, 9.79f);
        bj5Var.h(10.0f, 7.5f);
        bj5Var.o(9.0f);
        bj5Var.i(3.05f, -2.29f);
        bj5Var.h(16.0f, 12.0f);
        bj5Var.i(-2.95f, -2.21f);
        bj5Var.c();
        bj5Var.j(13.05f, 9.79f);
        bj5Var.h(10.0f, 7.5f);
        bj5Var.o(9.0f);
        bj5Var.i(3.05f, -2.29f);
        bj5Var.h(16.0f, 12.0f);
        bj5Var.i(-2.95f, -2.21f);
        bj5Var.c();
        bj5Var.j(13.05f, 9.79f);
        bj5Var.h(10.0f, 7.5f);
        bj5Var.o(9.0f);
        bj5Var.i(3.05f, -2.29f);
        bj5Var.h(16.0f, 12.0f);
        bj5Var.i(-2.95f, -2.21f);
        bj5Var.c();
        bj5Var.j(11.0f, 4.07f);
        bj5Var.h(11.0f, 2.05f);
        bj5Var.e(-2.01f, 0.2f, -3.84f, 1.0f, -5.32f, 2.21f);
        bj5Var.h(7.1f, 5.69f);
        bj5Var.e(1.11f, -0.86f, 2.44f, -1.44f, 3.9f, -1.62f);
        hi0.y(bj5Var, 5.69f, 7.1f, 4.26f, 5.68f);
        bj5Var.d(3.05f, 7.16f, 2.25f, 8.99f, 2.05f, 11.0f);
        bj5Var.g(2.02f);
        bj5Var.e(0.18f, -1.46f, 0.76f, -2.79f, 1.62f, -3.9f);
        hi0.y(bj5Var, 4.07f, 13.0f, 2.05f, 13.0f);
        bj5Var.e(0.2f, 2.01f, 1.0f, 3.84f, 2.21f, 5.32f);
        bj5Var.i(1.43f, -1.43f);
        bj5Var.e(-0.86f, -1.1f, -1.44f, -2.43f, -1.62f, -3.89f);
        bj5Var.c();
        bj5Var.j(5.68f, 19.74f);
        bj5Var.d(7.16f, 20.95f, 9.0f, 21.75f, 11.0f, 21.95f);
        bj5Var.o(-2.02f);
        bj5Var.e(-1.46f, -0.18f, -2.79f, -0.76f, -3.9f, -1.62f);
        bj5Var.i(-1.42f, 1.43f);
        bj5Var.c();
        bj5Var.j(22.0f, 12.0f);
        bj5Var.e(0.0f, 5.16f, -3.92f, 9.42f, -8.95f, 9.95f);
        bj5Var.o(-2.02f);
        bj5Var.d(16.97f, 19.41f, 20.0f, 16.05f, 20.0f, 12.0f);
        bj5Var.m(-3.03f, -7.41f, -6.95f, -7.93f);
        bj5Var.h(13.05f, 2.05f);
        bj5Var.d(18.08f, 2.58f, 22.0f, 6.84f, 22.0f, 12.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final CharSequence b(CharSequence charSequence) {
        if (charSequence.length() <= 5000) {
            return charSequence;
        }
        return (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? r27.X(charSequence, 4999) : r27.X(charSequence, 5000);
    }
}
