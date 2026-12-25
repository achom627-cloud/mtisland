package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hi0 {
    public static void A(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.h(f, f2);
        bj5Var.h(f3, f4);
        bj5Var.c();
    }

    public static void B(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.j(f, f2);
        bj5Var.g(f3);
        bj5Var.o(f4);
    }

    public static /* synthetic */ String C(int i) {
        if (i == 1) {
            return "PENDING_OPEN";
        }
        if (i == 2) {
            return "OPENING";
        }
        if (i == 3) {
            return "OPEN";
        }
        if (i != 4) {
            return i != 5 ? "null" : "CLOSED";
        }
        return "CLOSING";
    }

    public static int a(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static int b(pq3 pq3Var, int i, int i2) {
        return (pq3Var.hashCode() + i) * i2;
    }

    public static lu4 c(float f, lu4 lu4Var, boolean z) {
        return lu4Var.c(new k74(f, z));
    }

    public static lu4 d(z20 z20Var, lu4 lu4Var) {
        return lu4Var.c(new bl3(z20Var));
    }

    public static nx4 e(ra3 ra3Var) {
        nx4 nx4Var = new nx4();
        ra3Var.k0(nx4Var);
        return nx4Var;
    }

    public static hx5 f(yu1 yu1Var, int i) {
        return ng2.a(new xu1(yu1Var, i, 0));
    }

    public static hx5 g(av1 av1Var, bv1 bv1Var, int i) {
        return ng2.a(new vu1(i, av1Var, bv1Var, 2));
    }

    public static hx5 h(gv1 gv1Var, int i) {
        return ng2.a(new xu1(gv1Var, i, 1));
    }

    public static String i(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String j(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String k(String str, String str2) {
        return str + str2;
    }

    public static String l(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String m(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static StringBuilder n(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder o(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder p(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static List q(boolean z, int i, x83 x83Var, boolean z2) {
        return qz8.k(new vf7(z, i, x83Var, z2));
    }

    public static void r(int i, ra3 ra3Var, xj1 xj1Var, ra3 ra3Var2) {
        t58.e(xj1Var, ra3Var, Integer.valueOf(i));
        t58.d(ra3Var2);
    }

    public static void s(int i, dy4 dy4Var, bs5 bs5Var) {
        dy4Var.e(bs5Var, new Integer(i));
    }

    public static void t(bj5 bj5Var, float f, float f2, float f3) {
        bj5Var.c();
        bj5Var.j(f, f2);
        bj5Var.g(f3);
    }

    public static void u(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.g(f);
        bj5Var.o(f2);
        bj5Var.h(f3, f4);
    }

    public static void v(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }

    public static void w(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static int x(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static void y(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.c();
        bj5Var.j(f, f2);
        bj5Var.h(f3, f4);
    }

    public static void z(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.h(f, f2);
        bj5Var.c();
        bj5Var.j(f3, f4);
    }
}
