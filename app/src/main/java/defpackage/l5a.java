package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l5a {
    public static kt3 a;

    public static final void a(float f, x83 x83Var, z83 z83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        z83Var.getClass();
        ra3Var.c0(127147759);
        int i2 = (ra3Var.c(f) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Float.valueOf(f));
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            int i3 = ln4.i(((Number) oy4Var.getValue()).floatValue() * 100.0f);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new f55(27, x83Var);
                ra3Var.k0(objO2);
            }
            gb9.a((x83) objO2, 0.0f, false, i29.c(296024186, new k9(i3, dt7Var, oy4Var, x83Var, z83Var), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g9(f, x83Var, z83Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BatteryAlert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.67f, 4.0f, 14.0f, 4.0f);
        uq1.B(bj5VarK, 14.0f, 2.0f, -4.0f, 2.0f);
        bj5VarK.h(8.33f, 4.0f);
        bj5VarK.d(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        bj5VarK.o(15.33f);
        bj5VarK.d(7.0f, 21.4f, 7.6f, 22.0f, 8.33f, 22.0f);
        bj5VarK.g(7.33f);
        bj5VarK.e(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        bj5VarK.h(17.0f, 5.33f);
        bj5VarK.d(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
        uq1.t(bj5VarK, 13.0f, 18.0f, -2.0f, -2.0f);
        uq1.y(bj5VarK, 2.0f, 2.0f, 13.0f, 14.0f);
        uq1.C(bj5VarK, -2.0f, 11.0f, 9.0f, 2.0f);
        bj5VarK.o(5.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
