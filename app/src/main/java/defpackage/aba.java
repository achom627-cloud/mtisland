package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aba {
    public static kt3 a;
    public static kt3 b;

    public static final boolean a(zz0 zz0Var) {
        zz0Var.getClass();
        if (zz0Var.equals(wz0.a) || zz0Var.equals(yz0.a)) {
            return false;
        }
        if (zz0Var instanceof xz0) {
            return true;
        }
        ev2.m();
        return false;
    }

    public static final boolean b(zz0 zz0Var) {
        g21 g21Var;
        k21 k21Var;
        zz0Var.getClass();
        x31 x31Var = null;
        xz0 xz0Var = zz0Var instanceof xz0 ? (xz0) zz0Var : null;
        if (xz0Var == null || (g21Var = xz0Var.a) == null) {
            return false;
        }
        if (!(g21Var instanceof w11)) {
            return g21Var instanceof a21;
        }
        y31 y31Var = (y31) df1.e0(((w11) g21Var).c);
        if (y31Var != null && (k21Var = y31Var.a) != null) {
            x31Var = k21Var.c;
        }
        return x31Var == x31.Y;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 13.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.m(-0.9f, -2.0f, -2.0f, -2.0f);
        hi0.t(bj5VarI, 18.0f, 8.0f, -1.0f);
        bj5VarI.h(17.0f, 6.0f);
        bj5VarI.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        bj5VarI.e(-2.28f, 0.0f, -4.27f, 1.54f, -4.84f, 3.75f);
        bj5VarI.e(-0.14f, 0.54f, 0.18f, 1.08f, 0.72f, 1.22f);
        bj5VarI.e(0.53f, 0.14f, 1.08f, -0.18f, 1.22f, -0.72f);
        bj5VarI.d(9.44f, 3.93f, 10.63f, 3.0f, 12.0f, 3.0f);
        bj5VarI.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        bj5VarI.o(2.0f);
        bj5VarI.h(6.0f, 8.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(20.0f, 10.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.c();
        bj5VarI.j(18.0f, 19.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.h(7.0f, 20.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(-8.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(10.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(8.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ThumbUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(13.12f, 2.06f, 7.58f, 7.6f);
        bj5VarK.e(-0.37f, 0.37f, -0.58f, 0.88f, -0.58f, 1.41f);
        bj5VarK.n(19.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(9.0f);
        bj5VarK.e(0.8f, 0.0f, 1.52f, -0.48f, 1.84f, -1.21f);
        bj5VarK.i(3.26f, -7.61f);
        bj5VarK.d(23.94f, 10.2f, 22.49f, 8.0f, 20.34f, 8.0f);
        bj5VarK.g(-5.65f);
        bj5VarK.i(0.95f, -4.58f);
        bj5VarK.e(0.1f, -0.5f, -0.05f, -1.01f, -0.41f, -1.37f);
        bj5VarK.e(-0.59f, -0.58f, -1.53f, -0.58f, -2.11f, 0.01f);
        bj5VarK.c();
        bj5VarK.j(3.0f, 21.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.o(-8.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(8.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean e(zz0 zz0Var) {
        g21 g21Var;
        k21 k21Var;
        zz0Var.getClass();
        x31 x31Var = null;
        xz0 xz0Var = zz0Var instanceof xz0 ? (xz0) zz0Var : null;
        if (xz0Var == null || (g21Var = xz0Var.a) == null) {
            return false;
        }
        if (!(g21Var instanceof w11)) {
            if (g21Var instanceof z11) {
                return ((z11) g21Var).b.r != null;
            }
            return g21Var instanceof d21;
        }
        y31 y31Var = (y31) df1.e0(((w11) g21Var).c);
        if (y31Var != null && (k21Var = y31Var.a) != null) {
            x31Var = k21Var.c;
        }
        return x31Var == x31.j0;
    }

    public static final boolean f(zz0 zz0Var) {
        zz0Var.getClass();
        xz0 xz0Var = zz0Var instanceof xz0 ? (xz0) zz0Var : null;
        g21 g21Var = xz0Var != null ? xz0Var.a : null;
        if (!(g21Var instanceof c21)) {
            if (g21Var instanceof f21) {
                return ((f21) g21Var).e;
            }
            if (!(g21Var instanceof a21) && !(g21Var instanceof z11) && !(g21Var instanceof b21) && !(g21Var instanceof x11) && !(g21Var instanceof v11) && !(g21Var instanceof d21) && (!(g21Var instanceof w11) || ((w11) g21Var).c.size() != 1)) {
                return false;
            }
        }
        return true;
    }

    public static final y31 g(g21 g21Var) {
        y31 y31Var;
        g21Var.getClass();
        w11 w11Var = g21Var instanceof w11 ? (w11) g21Var : null;
        if (w11Var != null && (y31Var = (y31) df1.e0(w11Var.c)) != null) {
            k21 k21Var = y31Var.a;
            if ((k21Var.e1 == uu6.V || wt6.b(k21Var)) && bt.K(new x31[]{x31.X, x31.Z, x31.a0}).contains(k21Var.c)) {
                return y31Var;
            }
        }
        return null;
    }
}
