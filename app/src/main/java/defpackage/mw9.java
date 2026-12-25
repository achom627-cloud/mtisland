package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mw9 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static kt3 b;
    public static kt3 c;

    public static final void a(long j, long j2, long j3) {
        if (j2 < 0 || j3 > j) {
            StringBuilder sbS = kq5.s(j2, "startIndex (", ") and endIndex (");
            sbS.append(j3);
            sbS.append(") are not within the range [0..size(");
            sbS.append(j);
            sbS.append("))");
            throw new IndexOutOfBoundsException(sbS.toString());
        }
        if (j2 <= j3) {
            return;
        }
        StringBuilder sbS2 = kq5.s(j2, "startIndex (", ") > endIndex (");
        sbS2.append(j3);
        sbS2.append(')');
        throw new IllegalArgumentException(sbS2.toString());
    }

    public static final void b(long j, long j2) {
        if (0 > j || j < j2 || j2 < 0) {
            ev2.o(j33.p(kq5.s(j2, "offset (0) and byteCount (", ") are not within the range [0..size("), j, "))"));
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Extension", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(10.5f, 4.5f);
        bj5VarI.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarI.o(2.0f);
        bj5VarI.g(6.0f);
        bj5VarI.o(6.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarI.m(-0.22f, 0.5f, -0.5f, 0.5f);
        bj5VarI.g(-2.0f);
        bj5VarI.o(6.0f);
        bj5VarI.g(-2.12f);
        bj5VarI.e(-0.68f, -1.75f, -2.39f, -3.0f, -4.38f, -3.0f);
        bj5VarI.m(-3.7f, 1.25f, -4.38f, 3.0f);
        bj5VarI.f(4.0f);
        bj5VarI.o(-2.12f);
        bj5VarI.e(1.75f, -0.68f, 3.0f, -2.39f, 3.0f, -4.38f);
        bj5VarI.e(0.0f, -1.99f, -1.24f, -3.7f, -2.99f, -4.38f);
        bj5VarI.h(4.0f, 7.0f);
        bj5VarI.g(6.0f);
        bj5VarI.n(5.0f);
        bj5VarI.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        bj5VarI.k(0.0f, -2.0f);
        bj5VarI.d(9.12f, 2.5f, 8.0f, 3.62f, 8.0f, 5.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarI.o(3.8f);
        bj5VarI.g(0.29f);
        bj5VarI.e(1.49f, 0.0f, 2.7f, 1.21f, 2.7f, 2.7f);
        bj5VarI.m(-1.21f, 2.7f, -2.7f, 2.7f);
        bj5VarI.f(2.0f);
        bj5VarI.n(20.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(3.8f);
        bj5VarI.o(-0.3f);
        bj5VarI.e(0.0f, -1.49f, 1.21f, -2.7f, 2.7f, -2.7f);
        bj5VarI.m(2.7f, 1.21f, 2.7f, 2.7f);
        bj5VarI.o(0.3f);
        bj5VarI.f(17.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-4.0f);
        bj5VarI.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        bj5VarI.l(20.38f, 11.0f, 19.0f, 11.0f);
        bj5VarI.n(7.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.RemoveCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        hi0.y(bj5VarI, 16.0f, 13.0f, 8.0f, 13.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(8.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
