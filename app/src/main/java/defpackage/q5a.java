package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q5a {
    public static kt3 a;
    public static kt3 b;

    public static final jv3 a(lv3 lv3Var, float f, float f2, iv3 iv3Var, String str, ra3 ra3Var, int i, int i2) {
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        int i3 = (i & 1022) | 32768 | ((i << 3) & 458752);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = new jv3(lv3Var, fValueOf, fValueOf2, iv3Var);
            ra3Var.k0(objO);
        }
        jv3 jv3Var = (jv3) objO;
        boolean z = true;
        boolean z2 = (((i3 & 112) ^ 48) > 32 && ra3Var.h(fValueOf)) || (i3 & 48) == 32;
        if ((((i3 & 896) ^ 384) <= 256 || !ra3Var.h(fValueOf2)) && (i3 & 384) != 256) {
            z = false;
        }
        boolean zH = z2 | z | ra3Var.h(iv3Var);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj) {
            Object xdVar = new xd(fValueOf, jv3Var, fValueOf2, iv3Var, 8);
            ra3Var.k0(xdVar);
            objO2 = xdVar;
        }
        f79.g((x83) objO2, ra3Var);
        boolean zH2 = ra3Var.h(lv3Var);
        Object objO3 = ra3Var.O();
        if (zH2 || objO3 == obj) {
            objO3 = new s61(28, lv3Var, jv3Var);
            ra3Var.k0(objO3);
        }
        f79.a(jv3Var, (z83) objO3, ra3Var);
        return jv3Var;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BatteryFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.67f, 4.0f);
        bj5Var.f(14.0f);
        bj5Var.n(3.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-2.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(1.0f);
        bj5Var.f(8.33f);
        bj5Var.d(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        bj5Var.o(15.33f);
        bj5Var.d(7.0f, 21.4f, 7.6f, 22.0f, 8.34f, 22.0f);
        bj5Var.g(7.32f);
        bj5Var.e(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        bj5Var.n(5.33f);
        bj5Var.d(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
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
        jt3 jt3Var = new jt3("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.0f, 17.27f, 4.15f, 2.51f);
        bj5VarW.e(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        bj5VarW.i(-1.1f, -4.72f);
        bj5VarW.i(3.67f, -3.18f);
        bj5VarW.e(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        bj5VarW.i(-4.83f, -0.41f);
        bj5VarW.i(-1.89f, -4.46f);
        bj5VarW.e(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        bj5VarW.h(9.19f, 8.63f);
        bj5VarW.h(4.36f, 9.04f);
        bj5VarW.e(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        bj5VarW.i(3.67f, 3.18f);
        bj5VarW.i(-1.1f, 4.72f);
        bj5VarW.e(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        bj5VarW.h(12.0f, 17.27f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final lv3 d(String str, ra3 ra3Var, int i) {
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new lv3();
            ra3Var.k0(objO);
        }
        lv3 lv3Var = (lv3) objO;
        lv3Var.a(0, ra3Var);
        return lv3Var;
    }
}
