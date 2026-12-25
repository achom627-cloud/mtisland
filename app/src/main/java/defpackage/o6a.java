package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o6a {
    public static kt3 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static rp1 a(rp1 rp1Var, rp1 rp1Var2, n93 n93Var) {
        n93Var.getClass();
        if (n93Var instanceof u00) {
            return ((u00) n93Var).v(rp1Var2, rp1Var);
        }
        xq1 xq1VarI = rp1Var2.i();
        return xq1VarI == gr2.U ? new qz3(rp1Var2, rp1Var, n93Var) : new rz3(rp1Var2, xq1VarI, n93Var, rp1Var);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BluetoothConnected", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(7.0f, 12.0f, -2.0f, -2.0f);
        bj5VarW.i(-2.0f, 2.0f);
        j33.t(bj5VarW, 2.0f, 2.0f, 2.0f, -2.0f);
        bj5VarW.j(17.71f, 7.71f);
        uq1.B(bj5VarW, 12.0f, 2.0f, -1.0f, 7.59f);
        bj5VarW.h(6.41f, 5.0f);
        bj5VarW.h(5.0f, 6.41f);
        bj5VarW.h(10.59f, 12.0f);
        bj5VarW.h(5.0f, 17.59f);
        bj5VarW.h(6.41f, 19.0f);
        bj5VarW.h(11.0f, 14.41f);
        bj5VarW.h(11.0f, 22.0f);
        bj5VarW.g(1.0f);
        bj5VarW.i(5.71f, -5.71f);
        j33.t(bj5VarW, -4.3f, -4.29f, 4.3f, -4.29f);
        bj5VarW.j(13.0f, 5.83f);
        bj5VarW.i(1.88f, 1.88f);
        hi0.A(bj5VarW, 13.0f, 9.59f, 13.0f, 5.83f);
        bj5VarW.j(14.88f, 16.29f);
        bj5VarW.h(13.0f, 18.17f);
        bj5VarW.o(-3.76f);
        bj5VarW.i(1.88f, 1.88f);
        bj5VarW.c();
        bj5VarW.j(19.0f, 10.0f);
        bj5VarW.i(-2.0f, 2.0f);
        bj5VarW.i(2.0f, 2.0f);
        j33.t(bj5VarW, 2.0f, -2.0f, -2.0f, -2.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static rp1 c(rp1 rp1Var) {
        rp1Var.getClass();
        sp1 sp1Var = rp1Var instanceof sp1 ? (sp1) rp1Var : null;
        if (sp1Var == null || (rp1Var = sp1Var.W) != null) {
            return rp1Var;
        }
        zq1 zq1Var = (zq1) sp1Var.i().Q(sv4.W);
        rp1 ue2Var = zq1Var != null ? new ue2(zq1Var, sp1Var) : sp1Var;
        sp1Var.W = ue2Var;
        return ue2Var;
    }

    public static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            ev2.o("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static Object e(n93 n93Var, Object obj, rp1 rp1Var) {
        n93Var.getClass();
        xq1 xq1VarI = rp1Var.i();
        Object sz3Var = xq1VarI == gr2.U ? new sz3(rp1Var) : new tz3(rp1Var, xq1VarI);
        qj7.f(2, n93Var);
        return n93Var.k(obj, sz3Var);
    }
}
