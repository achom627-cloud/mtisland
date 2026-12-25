package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FormatItalic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(10.0f, 5.5f);
        bj5VarI.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        bj5VarI.g(0.71f);
        bj5VarI.i(-3.42f, 8.0f);
        bj5VarI.f(7.5f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.l(6.67f, 18.0f, 7.5f, 18.0f);
        bj5VarI.g(5.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.m(-0.67f, -1.5f, -1.5f, -1.5f);
        bj5VarI.g(-0.71f);
        bj5VarI.i(3.42f, -8.0f);
        bj5VarI.g(1.29f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.l(17.33f, 4.0f, 16.5f, 4.0f);
        bj5VarI.g(-5.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final int b(mg6 mg6Var, byte b2, int i, int i2) {
        if (i < 0 || i >= mg6Var.b()) {
            ev2.g(String.valueOf(i));
            return 0;
        }
        if (i > i2 || i2 > mg6Var.b()) {
            ev2.g(String.valueOf(i2));
            return 0;
        }
        int i3 = mg6Var.b;
        byte[] bArr = mg6Var.a;
        while (i < i2) {
            if (bArr[i3 + i] == b2) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
