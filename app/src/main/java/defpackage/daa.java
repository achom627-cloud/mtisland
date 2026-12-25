package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class daa {
    public static kt3 a;

    public static String a(oh0 oh0Var, Integer num) {
        if (num == null) {
            return null;
        }
        if (num.intValue() == 1) {
            ii0.a("0");
            vi0 vi0VarB = oh0.b(oh0Var, "0");
            CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
            key.getClass();
            Integer num2 = (Integer) ((if0) vi0VarB).c(key);
            if (num2 != null && num2.intValue() == 1) {
                return "1";
            }
            return null;
        }
        if (num.intValue() != 0) {
            return null;
        }
        ii0.a("1");
        vi0 vi0VarB2 = oh0.b(oh0Var, "1");
        CameraCharacteristics.Key key2 = CameraCharacteristics.LENS_FACING;
        key2.getClass();
        Integer num3 = (Integer) ((if0) vi0VarB2).c(key2);
        if (num3 != null && num3.intValue() == 0) {
            return "0";
        }
        return null;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Light", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 6.06f);
        bj5Var.n(3.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(3.06f);
        bj5Var.e(-4.5f, 0.5f, -8.0f, 4.31f, -8.0f, 8.93f);
        bj5Var.d(3.0f, 16.1f, 3.9f, 17.0f, 5.01f, 17.0f);
        bj5Var.f(8.0f);
        bj5Var.e(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        bj5Var.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5Var.g(2.99f);
        bj5Var.d(20.1f, 17.0f, 21.0f, 16.1f, 21.0f, 14.99f);
        bj5Var.d(21.0f, 10.37f, 17.5f, 6.56f, 13.0f, 6.06f);
        bj5Var.c();
        bj5Var.j(12.0f, 19.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5Var.g(2.0f);
        bj5Var.g(2.0f);
        bj5Var.d(14.0f, 18.1f, 13.1f, 19.0f, 12.0f, 19.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 15.0f);
        bj5Var.f(5.0f);
        bj5Var.e(0.0f, -3.86f, 3.14f, -7.0f, 7.0f, -7.0f);
        bj5Var.m(7.0f, 3.14f, 7.0f, 7.0f);
        bj5Var.f(12.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static String c(int i) {
        if (i == 1) {
            return "Clip";
        }
        if (i == 2) {
            return "Ellipsis";
        }
        if (i == 5) {
            return "MiddleEllipsis";
        }
        if (i == 3) {
            return "Visible";
        }
        return i == 4 ? "StartEllipsis" : "Invalid";
    }
}
