package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u99 {
    public static final o83 a = new o83(new wd1(18));
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(sp1 sp1Var) {
        nb2 nb2Var;
        if (sp1Var instanceof nb2) {
            nb2Var = (nb2) sp1Var;
            int i = nb2Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                nb2Var.Y = i - Integer.MIN_VALUE;
            } else {
                nb2Var = new nb2(sp1Var);
            }
        } else {
            nb2Var = new nb2(sp1Var);
        }
        Object obj = nb2Var.X;
        int i2 = nb2Var.Y;
        if (i2 == 0) {
            fy9.e(obj);
            nb2Var.Y = 1;
            wl0 wl0Var = new wl0(1, o6a.c(nb2Var));
            wl0Var.x();
            if (wl0Var.v() == hr1.U) {
                return;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            fy9.e(obj);
        }
        ev2.q();
    }

    public static final Object b(long j, rp1 rp1Var) {
        if (j > 0) {
            wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
            wl0Var.x();
            if (j < Long.MAX_VALUE) {
                d(wl0Var.Y).g(j, wl0Var);
            }
            Object objV = wl0Var.v();
            if (objV == hr1.U) {
                return objV;
            }
        }
        return mm7.a;
    }

    public static final Object c(long j, sp1 sp1Var) {
        Object objB = b(f(j), sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static final mb2 d(xq1 xq1Var) {
        vq1 vq1VarQ = xq1Var.Q(sv4.W);
        mb2 mb2Var = vq1VarQ instanceof mb2 ? (mb2) vq1VarQ : null;
        return mb2Var == null ? f92.a : mb2Var;
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.People", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(16.0f, 11.0f);
        bj5VarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        bj5VarI.l(17.66f, 5.0f, 16.0f, 5.0f);
        bj5VarI.m(-3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(8.0f, 11.0f);
        bj5VarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        bj5VarI.l(9.66f, 5.0f, 8.0f, 5.0f);
        bj5VarI.l(5.0f, 6.34f, 5.0f, 8.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(8.0f, 13.0f);
        bj5VarI.e(-2.33f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        bj5VarI.h(1.0f, 18.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-1.5f);
        bj5VarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 13.0f);
        bj5VarI.e(-0.29f, 0.0f, -0.62f, 0.02f, -0.97f, 0.05f);
        bj5VarI.e(0.02f, 0.01f, 0.03f, 0.03f, 0.04f, 0.04f);
        bj5VarI.e(1.14f, 0.83f, 1.93f, 1.94f, 1.93f, 3.41f);
        bj5VarI.h(17.0f, 18.0f);
        bj5VarI.e(0.0f, 0.35f, -0.07f, 0.69f, -0.18f, 1.0f);
        bj5VarI.h(22.0f, 19.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-1.5f);
        bj5VarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final long f(long j) {
        wd1 wd1Var = rk2.V;
        boolean z = j > 0;
        if (z) {
            return rk2.c(rk2.f(j, ag9.k(999999L, wk2.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        ev2.m();
        return 0L;
    }

    public static void g(int i, int i2) {
        String strE;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strE = z99.e("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
                    return;
                }
                strE = z99.e("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strE);
        }
    }

    public static void h(int i, int i2, int i3) {
        String strI;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strI = i(i, i3, "start index");
            } else {
                strI = (i2 < 0 || i2 > i3) ? i(i2, i3, "end index") : z99.e("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strI);
        }
    }

    public static String i(int i, int i2, String str) {
        if (i < 0) {
            return z99.e("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return z99.e("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.l(i2, "negative size: ", new StringBuilder(String.valueOf(i2).length() + 15)));
        return null;
    }
}
