package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ip8 {
    public static final ij1 a = new ij1(-1870394786, false, new lj1(14));
    public static kt3 b;
    public static kt3 c;

    public static final void a(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                fv9.a(th, th2);
            }
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ModeFanOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(18.0f, 8.0f);
        bj5VarI.e(-1.06f, 0.0f, -1.64f, 0.29f, -3.91f, 1.19f);
        bj5VarI.e(-0.19f, -0.14f, -0.4f, -0.27f, -0.62f, -0.37f);
        bj5VarI.e(0.25f, -1.03f, 0.61f, -1.53f, 1.33f, -2.04f);
        bj5VarI.d(15.61f, 6.21f, 16.0f, 5.44f, 16.0f, 4.5f);
        bj5VarI.d(16.0f, 3.28f, 15.05f, 2.0f, 13.4f, 2.0f);
        bj5VarI.e(-3.08f, 0.0f, -4.92f, 1.47f, -5.32f, 3.26f);
        bj5VarI.i(2.33f, 2.33f);
        bj5VarI.d(10.07f, 6.69f, 10.0f, 6.38f, 10.0f, 6.0f);
        bj5VarI.e(0.0f, -1.18f, 1.4f, -2.0f, 3.4f, -2.0f);
        bj5VarI.d(13.97f, 4.0f, 14.0f, 4.42f, 14.0f, 4.5f);
        bj5VarI.e(0.0f, 0.27f, -0.05f, 0.43f, -0.35f, 0.65f);
        bj5VarI.e(-1.27f, 0.9f, -1.83f, 1.91f, -2.16f, 3.39f);
        bj5VarI.i(-0.02f, 0.1f);
        bj5VarI.i(7.25f, 7.25f);
        bj5VarI.d(18.96f, 15.95f, 19.22f, 16.0f, 19.5f, 16.0f);
        bj5VarI.e(1.22f, 0.0f, 2.5f, -0.95f, 2.5f, -2.6f);
        bj5VarI.d(22.0f, 9.91f, 20.11f, 8.0f, 18.0f, 8.0f);
        bj5VarI.c();
        bj5VarI.j(19.5f, 14.0f);
        bj5VarI.e(-0.27f, 0.0f, -0.43f, -0.05f, -0.65f, -0.35f);
        bj5VarI.e(-0.9f, -1.27f, -1.91f, -1.83f, -3.39f, -2.16f);
        bj5VarI.e(-0.03f, -0.22f, -0.08f, -0.42f, -0.15f, -0.62f);
        bj5VarI.d(17.11f, 10.12f, 17.49f, 10.0f, 18.0f, 10.0f);
        bj5VarI.e(1.18f, 0.0f, 2.0f, 1.4f, 2.0f, 3.4f);
        bj5VarI.d(20.0f, 13.97f, 19.58f, 14.0f, 19.5f, 14.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(1.39f, 4.22f, 3.89f, 3.89f);
        bj5VarW.d(5.04f, 8.05f, 4.78f, 8.0f, 4.5f, 8.0f);
        bj5VarW.d(3.28f, 8.0f, 2.0f, 8.95f, 2.0f, 10.6f);
        bj5VarW.d(2.0f, 14.09f, 3.89f, 16.0f, 6.0f, 16.0f);
        bj5VarW.e(1.06f, 0.0f, 1.64f, -0.29f, 3.91f, -1.19f);
        bj5VarW.e(0.19f, 0.14f, 0.4f, 0.27f, 0.62f, 0.37f);
        bj5VarW.e(-0.25f, 1.03f, -0.61f, 1.53f, -1.33f, 2.04f);
        bj5VarW.d(8.39f, 17.79f, 8.0f, 18.56f, 8.0f, 19.5f);
        bj5VarW.e(0.0f, 1.22f, 0.95f, 2.5f, 2.6f, 2.5f);
        bj5VarW.e(3.08f, 0.0f, 4.92f, -1.47f, 5.32f, -3.26f);
        bj5VarW.i(3.86f, 3.86f);
        bj5VarW.i(1.41f, -1.41f);
        hi0.A(bj5VarW, 2.81f, 2.81f, 1.39f, 4.22f);
        bj5VarW.j(12.52f, 15.46f);
        bj5VarW.e(0.03f, 0.0f, 0.06f, -0.02f, 0.09f, -0.02f);
        bj5VarW.i(0.97f, 0.97f);
        bj5VarW.d(13.93f, 17.31f, 14.0f, 17.62f, 14.0f, 18.0f);
        bj5VarW.e(0.0f, 1.18f, -1.4f, 2.0f, -3.4f, 2.0f);
        bj5VarW.e(-0.57f, 0.0f, -0.6f, -0.42f, -0.6f, -0.5f);
        bj5VarW.e(0.0f, -0.27f, 0.05f, -0.43f, 0.35f, -0.65f);
        bj5VarW.d(11.63f, 17.96f, 12.18f, 16.94f, 12.52f, 15.46f);
        bj5VarW.c();
        bj5VarW.j(8.54f, 12.52f);
        bj5VarW.e(0.03f, 0.22f, 0.08f, 0.42f, 0.15f, 0.62f);
        bj5VarW.d(6.89f, 13.88f, 6.51f, 14.0f, 6.0f, 14.0f);
        bj5VarW.e(-1.18f, 0.0f, -2.0f, -1.4f, -2.0f, -3.4f);
        bj5VarW.d(4.0f, 10.03f, 4.42f, 10.0f, 4.5f, 10.0f);
        bj5VarW.e(0.27f, 0.0f, 0.43f, 0.05f, 0.65f, 0.35f);
        bj5VarW.d(6.04f, 11.63f, 7.06f, 12.18f, 8.54f, 12.52f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ViewCarousel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(3.0f, 7.0f, 2.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.f(3.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.n(8.0f);
        bj5VarV.d(2.0f, 7.45f, 2.45f, 7.0f, 3.0f, 7.0f);
        hi0.t(bj5VarV, 8.0f, 19.0f, 8.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.n(6.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.f(8.0f);
        bj5VarV.d(7.45f, 5.0f, 7.0f, 5.45f, 7.0f, 6.0f);
        bj5VarV.o(12.0f);
        bj5VarV.d(7.0f, 18.55f, 7.45f, 19.0f, 8.0f, 19.0f);
        hi0.t(bj5VarV, 19.0f, 7.0f, 2.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.g(-2.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.n(8.0f);
        bj5VarV.d(18.0f, 7.45f, 18.45f, 7.0f, 19.0f, 7.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
