package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t18 {
    public static w18 a;
    public static kt3 b;

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(-281345046);
        int i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            x6a.b(R.string.add_contact_shortcut_title, i29.c(-187578668, new t1(5, x83Var), ra3Var), ra3Var, 390);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 6, x83Var);
        }
    }

    public static final lu4 b(float f, lu4 lu4Var, boolean z) {
        return lu4Var.c(new gt(f, z));
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.TrendingDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(16.85f, 17.15f, 1.44f, -1.44f);
        bj5VarW.i(-4.88f, -4.88f);
        bj5VarW.i(-3.29f, 3.29f);
        bj5VarW.e(-0.39f, 0.39f, -1.02f, 0.39f, -1.41f, 0.0f);
        bj5VarW.i(-6.0f, -6.01f);
        bj5VarW.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarW.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarW.h(9.41f, 12.0f);
        bj5VarW.i(3.29f, -3.29f);
        bj5VarW.e(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        bj5VarW.i(5.59f, 5.58f);
        bj5VarW.i(1.44f, -1.44f);
        bj5VarW.e(0.31f, -0.31f, 0.85f, -0.09f, 0.85f, 0.35f);
        bj5VarW.o(4.29f);
        bj5VarW.e(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        bj5VarW.f(17.2f);
        bj5VarW.e(-0.44f, 0.01f, -0.66f, -0.53f, -0.35f, -0.84f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean d(int i, int i2, long j) {
        int iJ = in1.j(j);
        if (i > in1.h(j) || iJ > i) {
            return false;
        }
        return i2 <= in1.g(j) && in1.i(j) <= i2;
    }

    public static final zh4 e(ra3 ra3Var) {
        ra3Var.b0(2024497114);
        ra3Var.b0(-610207850);
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new zh4();
            ra3Var.k0(objO);
        }
        zh4 zh4Var = (zh4) objO;
        ra3Var.p(false);
        ra3Var.p(false);
        return zh4Var;
    }
}
