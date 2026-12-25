package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class caa {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Light", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 6.06f);
        bj5Var.n(4.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(0.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(2.06f);
        bj5Var.e(-4.5f, 0.5f, -8.0f, 4.31f, -8.0f, 8.93f);
        bj5Var.d(3.0f, 16.1f, 3.9f, 17.0f, 5.01f, 17.0f);
        bj5Var.h(8.0f, 17.0f);
        bj5Var.e(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        bj5Var.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5Var.i(2.99f, 0.0f);
        bj5Var.d(20.1f, 17.0f, 21.0f, 16.1f, 21.0f, 14.99f);
        bj5Var.d(21.0f, 10.37f, 17.5f, 6.56f, 13.0f, 6.06f);
        kq5.C(bj5Var, 12.0f, 15.0f, -7.0f, 0.0f);
        bj5Var.e(0.0f, -3.86f, 3.14f, -7.0f, 7.0f, -7.0f);
        bj5Var.m(7.0f, 3.14f, 7.0f, 7.0f);
        bj5Var.h(12.0f, 15.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static int b(int i, int i2, boolean z) {
        int i3 = z ? ((i2 - i) + 360) % 360 : (i2 + i) % 360;
        if (cba.f("CameraOrientationUtil", 2)) {
            StringBuilder sbN = hi0.n(i, i2, "getRelativeImageRotation: destRotationDegrees=", ", sourceRotationDegrees=", ", isOppositeFacing=");
            sbN.append(z);
            sbN.append(", result=");
            sbN.append(i3);
            cba.b("CameraOrientationUtil", sbN.toString());
        }
        return i3;
    }

    public static final wc7 c(ra3 ra3Var) {
        m53 m53Var = (m53) ra3Var.j(ol1.k);
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        d64 d64Var = (d64) ra3Var.j(ol1.n);
        boolean zF = ra3Var.f(m53Var) | ra3Var.f(dc2Var) | ra3Var.d(d64Var.ordinal()) | ra3Var.d(8);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new wc7(m53Var, dc2Var, d64Var);
            ra3Var.k0(objO);
        }
        return (wc7) objO;
    }

    public static int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        ev2.o(kq5.n("Unsupported surface rotation: ", i));
        return 0;
    }
}
