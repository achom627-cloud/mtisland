package defpackage;

import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q8a {
    public static kt3 a;

    public static final void a(Logger logger, o87 o87Var, s87 s87Var, String str) {
        logger.fine(s87Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + o87Var.a);
    }

    public static final long b(float f, int i, long j, boolean z) {
        int iH = ((z || i == 2 || i == 4 || i == 5) && in1.d(j)) ? in1.h(j) : Integer.MAX_VALUE;
        if (in1.j(j) != iH) {
            iH = xu9.c(i9a.b(f), in1.j(j), iH);
        }
        return x39.e(0, iH, 0, in1.g(j));
    }

    public static final String c(long j) {
        String strP;
        if (j <= -999500000) {
            strP = j33.p(new StringBuilder(), (j - 500000000) / 1000000000, " s ");
        } else if (j <= -999500) {
            strP = j33.p(new StringBuilder(), (j - 500000) / 1000000, " ms");
        } else if (j <= 0) {
            strP = j33.p(new StringBuilder(), (j - 500) / 1000, " µs");
        } else if (j < 999500) {
            strP = j33.p(new StringBuilder(), (j + 500) / 1000, " µs");
        } else {
            strP = j < 999500000 ? j33.p(new StringBuilder(), (j + 500000) / 1000000, " ms") : j33.p(new StringBuilder(), (j + 500000000) / 1000000000, " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strP}, 1));
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Cached", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(19.0f, 8.0f);
        bj5Var.i(-4.0f, 4.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        bj5Var.e(-1.01f, 0.0f, -1.97f, -0.25f, -2.8f, -0.7f);
        bj5Var.i(-1.46f, 1.46f);
        bj5Var.d(8.97f, 19.54f, 10.43f, 20.0f, 12.0f, 20.0f);
        bj5Var.e(4.42f, 0.0f, 8.0f, -3.58f, 8.0f, -8.0f);
        bj5Var.g(3.0f);
        bj5Var.i(-4.0f, -4.0f);
        bj5Var.c();
        bj5Var.j(6.0f, 12.0f);
        bj5Var.e(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        bj5Var.e(1.01f, 0.0f, 1.97f, 0.25f, 2.8f, 0.7f);
        bj5Var.i(1.46f, -1.46f);
        bj5Var.d(15.03f, 4.46f, 13.57f, 4.0f, 12.0f, 4.0f);
        bj5Var.e(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        bj5Var.f(1.0f);
        bj5Var.i(4.0f, 4.0f);
        bj5Var.i(4.0f, -4.0f);
        bj5Var.f(6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
