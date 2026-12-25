package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i8a {
    public static kt3 a;

    public static final int a(ah4 ah4Var, p9 p9Var) {
        ah4 ah4VarB0 = ah4Var.B0();
        if (ah4VarB0 == null) {
            vv3.b("Child of " + ah4Var + " cannot be null when calculating alignment line");
        }
        if (ah4Var.M0().a().containsKey(p9Var)) {
            Integer num = (Integer) ah4Var.M0().a().get(p9Var);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iI0 = ah4VarB0.i0(p9Var);
            if (iI0 != Integer.MIN_VALUE) {
                boolean z = ah4Var.h0;
                boolean z2 = ah4Var.i0;
                ah4VarB0.h0 = true;
                ah4Var.i0 = true;
                ah4Var.S0();
                ah4VarB0.h0 = z;
                ah4Var.i0 = z2;
                return iI0 + ((int) (p9Var instanceof dl3 ? ah4VarB0.O0() & 4294967295L : ah4VarB0.O0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.TableRows", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 8.0f, 5.0f);
        bj5VarJ.d(3.9f, 8.0f, 3.0f, 7.1f, 3.0f, 6.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.d(21.0f, 7.1f, 20.1f, 8.0f, 19.0f, 8.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 10.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.d(21.0f, 10.9f, 20.1f, 10.0f, 19.0f, 10.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 16.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.d(21.0f, 16.9f, 20.1f, 16.0f, 19.0f, 16.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
