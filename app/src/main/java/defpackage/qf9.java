package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qf9 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DriveFileMove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 6.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-2.0f, -2.0f);
        bj5Var.f(4.0f);
        bj5Var.d(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(8.0f);
        bj5Var.d(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        bj5Var.c();
        bj5Var.j(20.0f, 18.0f);
        bj5Var.f(4.0f);
        bj5Var.n(6.0f);
        bj5Var.g(5.17f);
        bj5Var.i(1.41f, 1.41f);
        bj5Var.h(11.17f, 8.0f);
        bj5Var.f(20.0f);
        bj5Var.n(18.0f);
        bj5Var.c();
        bj5Var.j(12.16f, 12.0f);
        bj5Var.f(8.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.16f);
        bj5Var.i(-1.59f, 1.59f);
        bj5Var.h(11.99f, 17.0f);
        bj5Var.h(16.0f, 13.01f);
        bj5Var.h(11.99f, 9.0f);
        j33.x(bj5Var, -1.41f, 1.41f, 12.16f, 12.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final int b(rl6 rl6Var, rl6[] rl6VarArr) {
        rl6VarArr.getClass();
        int iHashCode = (rl6Var.b().hashCode() * 31) + Arrays.hashCode(rl6VarArr);
        int iD = rl6Var.d();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iD > 0)) {
                break;
            }
            int i2 = iD - 1;
            int i3 = i * 31;
            String strB = rl6Var.j(rl6Var.d() - iD).b();
            if (strB != null) {
                iHashCode2 = strB.hashCode();
            }
            i = i3 + iHashCode2;
            iD = i2;
        }
        int iD2 = rl6Var.d();
        int iHashCode3 = 1;
        while (true) {
            if (!(iD2 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iD2 - 1;
            int i5 = iHashCode3 * 31;
            c2a c2aVarC = rl6Var.j(rl6Var.d() - iD2).c();
            iHashCode3 = i5 + (c2aVarC != null ? c2aVarC.hashCode() : 0);
            iD2 = i4;
        }
    }

    public static final String c(rl6 rl6Var) {
        return df1.O(xu9.i(0, rl6Var.d()), ", ", rl6Var.b() + '(', ")", new h84(21, rl6Var), 24);
    }
}
