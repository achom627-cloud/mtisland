package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n3a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(int i, int i2) {
        if (i <= i2) {
            return;
        }
        ev2.j(kq5.k(i, i2, "toIndex (", ") is greater than size (", ")."));
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.HighlightOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(14.59f, 8.0f, 12.0f, 10.59f);
        bj5VarK.h(9.41f, 8.0f);
        bj5VarK.h(8.0f, 9.41f);
        bj5VarK.h(10.59f, 12.0f);
        bj5VarK.h(8.0f, 14.59f);
        bj5VarK.h(9.41f, 16.0f);
        bj5VarK.h(12.0f, 13.41f);
        bj5VarK.h(14.59f, 16.0f);
        bj5VarK.h(16.0f, 14.59f);
        bj5VarK.h(13.41f, 12.0f);
        hi0.A(bj5VarK, 16.0f, 9.41f, 14.59f, 8.0f);
        bj5VarK.j(12.0f, 2.0f);
        bj5VarK.d(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f);
        bj5VarK.m(4.47f, 10.0f, 10.0f, 10.0f);
        bj5VarK.m(10.0f, -4.47f, 10.0f, -10.0f);
        bj5VarK.l(17.53f, 2.0f, 12.0f, 2.0f);
        bj5VarK.c();
        bj5VarK.j(12.0f, 20.0f);
        bj5VarK.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5VarK.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5VarK.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5VarK.m(-3.59f, 8.0f, -8.0f, 8.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(11.3f, 2.26f, -6.0f, 2.25f);
        bj5VarW.d(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        bj5VarW.o(4.7f);
        bj5VarW.e(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        bj5VarW.e(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        bj5VarW.e(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        bj5VarW.o(-4.7f);
        bj5VarW.e(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        bj5VarW.i(-6.0f, -2.25f);
        bj5VarW.d(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
