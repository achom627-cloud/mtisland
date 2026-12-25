package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h2a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarV = j33.v(5.0f, 11.0f, 4.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.n(5.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.f(5.0f);
        bj5VarV.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarV.o(4.0f);
        bj5VarV.d(3.0f, 10.1f, 3.9f, 11.0f, 5.0f, 11.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarV2 = j33.v(5.0f, 21.0f, 4.0f);
        bj5VarV2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV2.o(-4.0f);
        bj5VarV2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV2.f(5.0f);
        bj5VarV2.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV2.o(4.0f);
        bj5VarV2.d(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
        bj5VarV2.c();
        jt3.a(jt3Var, bj5VarV2.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI = kq5.i(13.0f, 5.0f, 4.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(4.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.n(5.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.d(13.9f, 3.0f, 13.0f, 3.9f, 13.0f, 5.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarV3 = j33.v(15.0f, 21.0f, 4.0f);
        bj5VarV3.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV3.o(-4.0f);
        bj5VarV3.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV3.g(-4.0f);
        bj5VarV3.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV3.o(4.0f);
        bj5VarV3.d(13.0f, 20.1f, 13.9f, 21.0f, 15.0f, 21.0f);
        bj5VarV3.c();
        jt3.a(jt3Var, bj5VarV3.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SettingsBackupRestore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(14.0f, 12.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.m(0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.m(2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 3.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5VarI.h(0.0f, 12.0f);
        bj5VarI.i(4.0f, 4.0f);
        bj5VarI.i(4.0f, -4.0f);
        bj5VarI.h(5.0f, 12.0f);
        bj5VarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        bj5VarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        bj5VarI.m(-3.13f, 7.0f, -7.0f, 7.0f);
        bj5VarI.e(-1.51f, 0.0f, -2.91f, -0.49f, -4.06f, -1.3f);
        bj5VarI.i(-1.42f, 1.44f);
        bj5VarI.d(8.04f, 20.3f, 9.94f, 21.0f, 12.0f, 21.0f);
        bj5VarI.e(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        bj5VarI.m(-4.03f, -9.0f, -9.0f, -9.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void c(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }
}
