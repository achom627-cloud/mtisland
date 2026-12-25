package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j33 {
    public static float a(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static ef1 b(long j, ra3 ra3Var) {
        ef1 ef1Var = new ef1(j);
        ra3Var.k0(ef1Var);
        return ef1Var;
    }

    public static ii1 c(int i, ra3 ra3Var, boolean z) {
        ra3Var.a0(i);
        ra3Var.p(z);
        return new ii1();
    }

    public static ii1 d(String str) {
        yv3.b(str);
        return new ii1();
    }

    public static k74 e(ra3 ra3Var, lu4 lu4Var, xj1 xj1Var, float f, boolean z) {
        t58.e(xj1Var, ra3Var, lu4Var);
        return new k74(f, z);
    }

    public static lu4 f(lu4 lu4Var) {
        return lu4Var.c(new ys7());
    }

    public static fi5 g(float f, ra3 ra3Var) {
        fi5 fi5Var = new fi5(f);
        ra3Var.k0(fi5Var);
        return fi5Var;
    }

    public static gi5 h(int i, ra3 ra3Var) {
        gi5 gi5Var = new gi5(i);
        ra3Var.k0(gi5Var);
        return gi5Var;
    }

    public static bj5 i(float f, float f2) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        return bj5Var;
    }

    public static bj5 j(float f, float f2, float f3) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        bj5Var.f(f3);
        return bj5Var;
    }

    public static bj5 k(float f, float f2, float f3, float f4) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        bj5Var.h(f3, f4);
        return bj5Var;
    }

    public static v47 l(ArrayList arrayList, v47 v47Var) {
        arrayList.add(v47Var);
        return new v47();
    }

    public static String m(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String n(long j, String str) {
        return str + j;
    }

    public static String o(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String p(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static void q(int i, int i2, int i3, int i4, int i5) {
        k7a.a(i);
        k7a.a(i2);
        k7a.a(i3);
        k7a.a(i4);
        k7a.a(i5);
    }

    public static void r(int i, ij1 ij1Var, ra3 ra3Var, boolean z) {
        ij1Var.k(ra3Var, Integer.valueOf(i));
        ra3Var.p(z);
    }

    public static void s(bj5 bj5Var, float f, float f2, float f3) {
        bj5Var.h(f, f2);
        bj5Var.o(f3);
        bj5Var.c();
    }

    public static void t(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.i(f, f2);
        bj5Var.i(f3, f4);
        bj5Var.c();
    }

    public static void u(v47 v47Var, z47 z47Var, y47 y47Var, w47 w47Var, b27 b27Var) {
        v47Var.a(z47Var);
        v47Var.a(hu4.f(y47Var, w47Var, b27Var));
    }

    public static bj5 v(float f, float f2, float f3) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        bj5Var.g(f3);
        return bj5Var;
    }

    public static bj5 w(float f, float f2, float f3, float f4) {
        bj5 bj5Var = new bj5(0);
        bj5Var.j(f, f2);
        bj5Var.i(f3, f4);
        return bj5Var;
    }

    public static void x(bj5 bj5Var, float f, float f2, float f3, float f4) {
        bj5Var.i(f, f2);
        bj5Var.h(f3, f4);
        bj5Var.c();
    }

    public static /* synthetic */ String y(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case 9:
                return "NULL";
            case 10:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
