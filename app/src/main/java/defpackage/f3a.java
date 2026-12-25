package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f3a {
    public static kt3 a;
    public static kt3 b;

    public static y86 a(int i, int i2) {
        if ((i2 & 1) != 0) {
            i = 8;
        }
        int i3 = i;
        if (i3 >= 3) {
            return ry9.b(i3, 1.0f / ((float) Math.cos(qq7.b / i3)), 0.0f, 0.0f, new oq1(2, 1.0f), null, 32);
        }
        ev2.o("Circle must have at least three vertices");
        return null;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Apps", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 8.0f);
        bj5Var.g(4.0f);
        bj5Var.h(8.0f, 4.0f);
        j33.s(bj5Var, 4.0f, 4.0f, 4.0f);
        hi0.B(bj5Var, 10.0f, 20.0f, 4.0f, -4.0f);
        uq1.y(bj5Var, -4.0f, 4.0f, 4.0f, 20.0f);
        hi0.u(bj5Var, 4.0f, -4.0f, 4.0f, 16.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        bj5Var.j(4.0f, 14.0f);
        bj5Var.g(4.0f);
        bj5Var.o(-4.0f);
        bj5Var.h(4.0f, 10.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        hi0.B(bj5Var, 10.0f, 14.0f, 4.0f, -4.0f);
        uq1.y(bj5Var, -4.0f, 4.0f, 16.0f, 4.0f);
        bj5Var.o(4.0f);
        bj5Var.g(4.0f);
        bj5Var.h(20.0f, 4.0f);
        bj5Var.g(-4.0f);
        bj5Var.c();
        bj5Var.j(10.0f, 8.0f);
        bj5Var.g(4.0f);
        uq1.A(bj5Var, 14.0f, 4.0f, -4.0f, 4.0f);
        hi0.B(bj5Var, 16.0f, 14.0f, 4.0f, -4.0f);
        uq1.y(bj5Var, -4.0f, 4.0f, 16.0f, 20.0f);
        bj5Var.g(4.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Hearing", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(17.0f, 20.0f);
        bj5VarI.e(-0.29f, 0.0f, -0.56f, -0.06f, -0.76f, -0.15f);
        bj5VarI.e(-0.71f, -0.37f, -1.21f, -0.88f, -1.71f, -2.38f);
        bj5VarI.e(-0.51f, -1.56f, -1.47f, -2.29f, -2.39f, -3.0f);
        bj5VarI.e(-0.79f, -0.61f, -1.61f, -1.24f, -2.32f, -2.53f);
        bj5VarI.d(9.29f, 10.98f, 9.0f, 9.93f, 9.0f, 9.0f);
        bj5VarI.e(0.0f, -2.8f, 2.2f, -5.0f, 5.0f, -5.0f);
        bj5VarI.e(2.56f, 0.0f, 4.63f, 1.85f, 4.95f, 4.31f);
        bj5VarI.e(0.06f, 0.4f, 0.41f, 0.69f, 0.82f, 0.69f);
        bj5VarI.g(0.34f);
        bj5VarI.e(0.5f, 0.0f, 0.89f, -0.44f, 0.83f, -0.94f);
        bj5VarI.d(20.49f, 4.59f, 17.61f, 2.0f, 14.0f, 2.0f);
        bj5VarI.e(-3.93f, 0.0f, -7.0f, 3.07f, -7.0f, 7.0f);
        bj5VarI.e(0.0f, 1.26f, 0.38f, 2.65f, 1.07f, 3.9f);
        bj5VarI.e(0.91f, 1.65f, 1.98f, 2.48f, 2.85f, 3.15f);
        bj5VarI.e(0.81f, 0.62f, 1.39f, 1.07f, 1.71f, 2.05f);
        bj5VarI.e(0.6f, 1.82f, 1.37f, 2.84f, 2.73f, 3.55f);
        bj5VarI.e(0.51f, 0.23f, 1.07f, 0.35f, 1.64f, 0.35f);
        bj5VarI.e(1.84f, 0.0f, 3.39f, -1.24f, 3.86f, -2.93f);
        bj5VarI.e(0.14f, -0.54f, -0.25f, -1.07f, -0.81f, -1.07f);
        bj5VarI.g(-0.35f);
        bj5VarI.e(-0.38f, 0.0f, -0.68f, 0.27f, -0.81f, 0.63f);
        bj5VarI.e(-0.26f, 0.79f, -1.01f, 1.37f, -1.89f, 1.37f);
        bj5VarI.c();
        bj5VarI.j(6.97f, 1.97f);
        bj5VarI.e(-0.43f, -0.43f, -1.12f, -0.39f, -1.5f, 0.07f);
        bj5VarI.d(3.93f, 3.94f, 3.0f, 6.36f, 3.0f, 9.0f);
        bj5VarI.m(0.93f, 5.06f, 2.47f, 6.95f);
        bj5VarI.e(0.38f, 0.46f, 1.07f, 0.5f, 1.49f, 0.08f);
        bj5VarI.e(0.36f, -0.36f, 0.39f, -0.93f, 0.07f, -1.32f);
        bj5VarI.d(5.77f, 13.16f, 5.0f, 11.17f, 5.0f, 9.0f);
        bj5VarI.m(0.77f, -4.16f, 2.04f, -5.7f);
        bj5VarI.e(0.33f, -0.4f, 0.29f, -0.97f, -0.07f, -1.33f);
        bj5VarI.c();
        bj5VarI.j(11.5f, 9.0f);
        bj5VarI.e(0.0f, 1.38f, 1.12f, 2.5f, 2.5f, 2.5f);
        bj5VarI.m(2.5f, -1.12f, 2.5f, -2.5f);
        bj5VarI.m(-1.12f, -2.5f, -2.5f, -2.5f);
        bj5VarI.m(-2.5f, 1.12f, -2.5f, 2.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static y86 d(int i, float f, float f2, oq1 oq1Var, oq1 oq1Var2, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        ArrayList arrayList = null;
        if ((i2 & 16) != 0) {
            oq1Var2 = null;
        }
        float f3 = (i2 & 64) != 0 ? 0.0f : 63.0f;
        float f4 = (i2 & 128) != 0 ? 0.0f : 63.0f;
        oq1Var.getClass();
        if (f <= 0.0f || f2 <= 0.0f) {
            ev2.o("Star radii must both be greater than 0");
            return null;
        }
        if (f2 >= f) {
            ev2.o("innerRadius must be less than radius");
            return null;
        }
        if (oq1Var2 != null) {
            ox3 ox3VarI = xu9.i(0, i);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ox3VarI.iterator();
            while (((nx3) it).X) {
                ((m91) it).nextInt();
                df1.w(arrayList2, qz8.l(oq1Var, oq1Var2));
            }
            arrayList = arrayList2;
        }
        float[] fArr = new float[i * 4];
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            float f5 = qq7.b / i;
            long jD = qq7.d(f, 2.0f * f5 * i4);
            fArr[i3] = xf9.e(jD) + f3;
            fArr[i3 + 1] = xf9.f(jD) + f4;
            long jD2 = qq7.d(f2, f5 * ((i4 * 2) + 1));
            int i5 = i3 + 3;
            fArr[i3 + 2] = xf9.e(jD2) + f3;
            i3 += 4;
            fArr[i5] = xf9.f(jD2) + f4;
        }
        return ry9.a(fArr, oq1Var, arrayList, f3, f4);
    }
}
