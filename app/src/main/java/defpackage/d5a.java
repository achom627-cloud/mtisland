package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d5a {
    public static kt3 a;

    public static final void a(lu4 lu4Var, boolean z, x83 x83Var, k21 k21Var, pg1 pg1Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        k21Var.getClass();
        ra3Var.c0(389329397);
        int i2 = (ra3Var.g(z) ? 32 : 16) | i | (ra3Var.h(x83Var) ? 256 : 128) | (ra3Var.h(k21Var) ? 2048 : 1024) | (ra3Var.f(pg1Var) ? 16384 : 8192);
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i3 = st6.a;
            int i4 = i2 << 6;
            e49.a(lu4Var, 124.0f, z, x83Var, i29.c(-1234661618, new wz(k21Var, pg1Var, z), ra3Var), ra3Var, (i4 & 7168) | 196662 | (i4 & 57344));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g6(lu4Var, z, x83Var, k21Var, pg1Var, i);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(21.0f, 19.0f);
        bj5Var.n(5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.f(5.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        kq5.C(bj5Var, 8.9f, 13.98f, 2.1f, 2.53f);
        bj5Var.i(3.1f, -3.99f);
        bj5Var.e(0.2f, -0.26f, 0.6f, -0.26f, 0.8f, 0.01f);
        bj5Var.i(3.51f, 4.68f);
        bj5Var.e(0.25f, 0.33f, 0.01f, 0.8f, -0.4f, 0.8f);
        bj5Var.f(6.02f);
        bj5Var.e(-0.42f, 0.0f, -0.65f, -0.48f, -0.39f, -0.81f);
        bj5Var.h(8.12f, 14.0f);
        bj5Var.e(0.19f, -0.26f, 0.57f, -0.27f, 0.78f, -0.02f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
