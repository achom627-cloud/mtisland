package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n6a {
    public static kt3 a;

    public static final int a(int i, ty4 ty4Var) {
        int i2 = ty4Var.W - 1;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = ((i2 - i3) / 2) + i3;
            Object[] objArr = ty4Var.U;
            int i5 = ((cz3) objArr[i4]).a;
            if (i5 != i) {
                if (i5 < i) {
                    i3 = i4 + 1;
                    if (i < ((cz3) objArr[i3]).a) {
                    }
                } else {
                    i2 = i4 - 1;
                }
            }
            return i4;
        }
        return i3;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BluetoothConnected", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.0f, 13.0f);
        bj5VarI.e(0.55f, -0.55f, 0.55f, -1.44f, 0.0f, -1.99f);
        bj5VarI.h(6.0f, 11.0f);
        bj5VarI.e(-0.55f, -0.55f, -1.45f, -0.55f, -2.0f, 0.0f);
        bj5VarI.m(-0.55f, 1.45f, 0.0f, 2.0f);
        bj5VarI.m(1.45f, 0.55f, 2.0f, 0.0f);
        bj5VarI.c();
        bj5VarI.j(20.0f, 11.0f);
        bj5VarI.e(-0.56f, -0.56f, -1.45f, -0.56f, -2.0f, -0.01f);
        bj5VarI.h(18.0f, 11.0f);
        bj5VarI.e(-0.55f, 0.55f, -0.55f, 1.44f, 0.0f, 1.99f);
        bj5VarI.h(18.0f, 13.0f);
        bj5VarI.e(0.55f, 0.55f, 1.44f, 0.55f, 1.99f, 0.0f);
        bj5VarI.h(20.0f, 13.0f);
        bj5VarI.e(0.55f, -0.55f, 0.55f, -1.45f, 0.0f, -2.0f);
        kq5.C(bj5VarI, 17.0f, 7.0f, -4.29f, -4.29f);
        bj5VarI.e(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        bj5VarI.o(6.18f);
        bj5VarI.h(7.11f, 5.7f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.h(10.59f, 12.0f);
        bj5VarI.h(5.7f, 16.89f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.h(11.0f, 14.41f);
        bj5VarI.o(6.18f);
        bj5VarI.e(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        bj5VarI.h(17.0f, 17.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        bj5VarI.h(13.41f, 12.0f);
        bj5VarI.h(17.0f, 8.42f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        hi0.y(bj5VarI, 14.88f, 16.29f, 13.0f, 18.17f);
        bj5VarI.o(-3.76f);
        bj5VarI.i(1.88f, 1.88f);
        bj5VarI.c();
        bj5VarI.j(13.0f, 9.59f);
        bj5VarI.h(13.0f, 5.83f);
        j33.x(bj5VarI, 1.88f, 1.88f, 13.0f, 9.59f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
