package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xj9 {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(String str, lu4 lu4Var, x83 x83Var, x83 x83Var2, long j, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        lu4 lu4Var3;
        ra3Var.c0(-2078815310);
        int i2 = i | (ra3Var.f(str) ? 4 : 2) | 48 | (ra3Var.h(x83Var) ? 256 : 128) | (ra3Var.h(x83Var2) ? 2048 : 1024) | (ra3Var.e(j) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.W();
            int i3 = i & 1;
            lu4 lu4VarB = iu4.b;
            if (i3 == 0 || ra3Var.A()) {
                lu4Var3 = lu4VarB;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
            }
            ra3Var.q();
            if (j != 16) {
                ra3Var.a0(-853219337);
                lo8 lo8Var = wk1.a;
                if (x83Var != null) {
                    ra3Var.a0(-853120974);
                    int i4 = i2 & 896;
                    boolean z = i4 == 256;
                    Object objO = ra3Var.O();
                    if (z || objO == lo8Var) {
                        objO = new un1(4, x83Var);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarA = h67.a(lu4VarB, x83Var, (PointerInputEventHandler) objO);
                    boolean z2 = ((i2 & 14) == 4) | (i4 == 256);
                    Object objO2 = ra3Var.O();
                    if (z2 || objO2 == lo8Var) {
                        objO2 = new ut4(str, x83Var, 1);
                        ra3Var.k0(objO2);
                    }
                    lu4VarB = pk6.b(lu4VarA, true, (z83) objO2);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(-852623672);
                    ra3Var.p(false);
                }
                lu4 lu4VarC = lu4Var3.c(nt6.c).c(lu4VarB);
                boolean z3 = ((((57344 & i2) ^ 24576) > 16384 && ra3Var.e(j)) || (i2 & 24576) == 16384) | ((i2 & 7168) == 2048);
                Object objO3 = ra3Var.O();
                if (z3 || objO3 == lo8Var) {
                    objO3 = new l41(j, x83Var2);
                    ra3Var.k0(objO3);
                }
                naa.a(lu4VarC, (z83) objO3, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-852426512);
                ra3Var.p(false);
            }
            lu4Var2 = lu4Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t25(str, lu4Var2, x83Var, x83Var2, j, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Preview", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 3.0f, 5.0f);
        bj5VarJ.d(3.89f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.d(21.0f, 3.9f, 20.11f, 3.0f, 19.0f, 3.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 19.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.n(7.0f);
        kq5.v(bj5VarJ, 14.0f, 19.0f, 13.5f, 13.0f);
        bj5VarJ.e(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarJ.m(-1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarJ.e(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        bj5VarJ.l(13.5f, 12.17f, 13.5f, 13.0f);
        bj5VarJ.c();
        bj5VarJ.j(12.0f, 9.0f);
        bj5VarJ.e(-2.73f, 0.0f, -5.06f, 1.66f, -6.0f, 4.0f);
        bj5VarJ.e(0.94f, 2.34f, 3.27f, 4.0f, 6.0f, 4.0f);
        bj5VarJ.m(5.06f, -1.66f, 6.0f, -4.0f);
        bj5VarJ.d(17.06f, 10.66f, 14.73f, 9.0f, 12.0f, 9.0f);
        bj5VarJ.c();
        bj5VarJ.j(12.0f, 15.5f);
        bj5VarJ.e(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        bj5VarJ.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        bj5VarJ.e(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        bj5VarJ.d(14.5f, 14.38f, 13.38f, 15.5f, 12.0f, 15.5f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
