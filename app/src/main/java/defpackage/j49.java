package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j49 {
    public static final ij1 a = new ij1(-647731199, false, new lj1(28));
    public static kt3 b;
    public static kt3 c;

    public static final void a(ch2 ch2Var, ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(833809310);
        if (ra3Var.R(i & 1, (i & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            s86 s86VarB = t86.b(st6.d);
            lu4 lu4VarE = iu4.b;
            lu4 lu4VarL = ze9.l(nt6.c(lu4VarE, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f);
            if (ch2Var != null) {
                lu4VarE = nt6.e(lu4VarE, ch2Var.U);
            }
            lu4 lu4VarE2 = ln8.e(s27.d(r48.d(lu4VarL.c(lu4VarE), ef1.b, s86VarB), st6.t, ((hn4) ra3Var.j(jn4.a)).a.B, s86VarB), s86VarB);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            j33.r(6, ij1Var, ra3Var, true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, ch2Var, ij1Var, 17);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.NetworkCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(15.9f, 5.0f);
        bj5VarI.e(-0.17f, 0.0f, -0.32f, 0.09f, -0.41f, 0.23f);
        bj5VarI.i(-0.07f, 0.15f);
        bj5VarI.i(-5.18f, 11.65f);
        bj5VarI.e(-0.16f, 0.29f, -0.26f, 0.61f, -0.26f, 0.96f);
        bj5VarI.e(0.0f, 1.11f, 0.9f, 2.01f, 2.01f, 2.01f);
        bj5VarI.e(0.96f, 0.0f, 1.77f, -0.68f, 1.96f, -1.59f);
        bj5VarI.i(0.01f, -0.03f);
        bj5VarI.h(16.4f, 5.5f);
        bj5VarI.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        kq5.C(bj5VarI, 1.0f, 9.0f, 2.0f, 2.0f);
        bj5VarI.e(2.88f, -2.88f, 6.79f, -4.08f, 10.53f, -3.62f);
        bj5VarI.i(1.19f, -2.68f);
        bj5VarI.d(9.89f, 3.84f, 4.74f, 5.27f, 1.0f, 9.0f);
        kq5.C(bj5VarI, 21.0f, 11.0f, 2.0f, -2.0f);
        bj5VarI.e(-1.64f, -1.64f, -3.55f, -2.82f, -5.59f, -3.57f);
        bj5VarI.i(-0.53f, 2.82f);
        bj5VarI.e(1.5f, 0.62f, 2.9f, 1.53f, 4.12f, 2.75f);
        kq5.C(bj5VarI, 17.0f, 15.0f, 2.0f, -2.0f);
        bj5VarI.e(-0.8f, -0.8f, -1.7f, -1.42f, -2.66f, -1.89f);
        bj5VarI.i(-0.55f, 2.92f);
        bj5VarI.e(0.42f, 0.27f, 0.83f, 0.59f, 1.21f, 0.97f);
        kq5.C(bj5VarI, 5.0f, 13.0f, 2.0f, 2.0f);
        bj5VarI.e(1.13f, -1.13f, 2.56f, -1.79f, 4.03f, -2.0f);
        bj5VarI.i(1.28f, -2.88f);
        bj5VarI.e(-2.63f, -0.08f, -5.3f, 0.87f, -7.31f, 2.88f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Widgets", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(13.0f, 14.0f, 6.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-6.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.g(-6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        hi0.t(bj5VarI, 4.0f, 21.0f, 6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-6.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(4.0f, 13.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(6.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        kq5.u(bj5VarI, 3.0f, 4.0f, 6.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(11.0f, 4.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(4.0f, 3.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        hi0.y(bj5VarI, 15.95f, 2.4f, 11.7f, 6.64f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.i(4.25f, 4.25f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.i(4.25f, -4.25f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(17.37f, 2.4f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.42f, 0.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
