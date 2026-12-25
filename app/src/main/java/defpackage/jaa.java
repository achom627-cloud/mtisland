package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jaa {
    public static volatile ng5 a;
    public static volatile ng5 b;
    public static volatile ng5 c;
    public static kt3 d;

    public static final void a(long j) {
        ld7[] ld7VarArr = kd7.b;
        if ((j & 1095216660480L) == 0) {
            xv3.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void b(long j, long j2) {
        ld7[] ld7VarArr = kd7.b;
        if ((j & 1095216660480L) == 0 || (1095216660480L & j2) == 0) {
            xv3.a("Cannot perform operation for Unspecified type.");
        }
        if (ld7.a(kd7.b(j), kd7.b(j2))) {
            return;
        }
        xv3.a("Cannot perform operation for " + ld7.b(kd7.b(j)) + " and " + ld7.b(kd7.b(j2)));
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(17.0f, 7.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.0f);
        bj5Var.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        bj5Var.m(-1.35f, 3.0f, -3.0f, 3.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.0f);
        bj5Var.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        bj5Var.m(-2.24f, -5.0f, -5.0f, -5.0f);
        hi0.y(bj5Var, 11.0f, 15.0f, 7.0f, 15.0f);
        bj5Var.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        bj5Var.m(1.35f, -3.0f, 3.0f, -3.0f);
        bj5Var.g(4.0f);
        bj5Var.h(11.0f, 7.0f);
        bj5Var.h(7.0f, 7.0f);
        bj5Var.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        bj5Var.m(2.24f, 5.0f, 5.0f, 5.0f);
        uq1.y(bj5Var, 4.0f, -2.0f, 8.0f, 11.0f);
        bj5Var.g(8.0f);
        bj5Var.o(2.0f);
        bj5Var.h(8.0f, 13.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final wl0 d(rp1 rp1Var) {
        if (!(rp1Var instanceof ue2)) {
            return new wl0(1, rp1Var);
        }
        wl0 wl0VarN = ((ue2) rp1Var).n();
        if (wl0VarN != null) {
            if (!wl0VarN.F()) {
                wl0VarN = null;
            }
            if (wl0VarN != null) {
                return wl0VarN;
            }
        }
        return new wl0(2, rp1Var);
    }

    public static final long e(double d2) {
        return g((float) d2, 4294967296L);
    }

    public static final long f(int i) {
        return g(i, 4294967296L);
    }

    public static final long g(float f, long j) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        ld7[] ld7VarArr = kd7.b;
        return jFloatToRawIntBits;
    }
}
