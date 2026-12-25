package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d86 {
    public static final float[] a = new float[91];
    public static kt3 b;
    public static kt3 c;

    public static final void a(lu4 lu4Var, int i, long j, z83 z83Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2;
        lu4Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-872105804);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new j61(z83Var, j, 0);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = u58.b(lu4Var, false, null, null, (x83) objO, 15);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarK);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            lu4 lu4VarP = nt6.p(nt6.p(j33.e(ra3Var, lu4VarD2, xj1Var4, 1.0f, true), 3), 2);
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            lu4 lu4VarI = nt6.i(iu4Var, 24.0f);
            s86 s86Var = t86.a;
            o70.a(s27.d(r48.d(lu4VarI, j, s86Var), st6.t, ((hn4) ra3Var2.j(i07Var)).a.B, s86Var), ra3Var2, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k61(lu4Var, i, j, z83Var, i2);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LooksTwo", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5VarK, 5.0f, 5.0f, 14.0f, 14.0f);
        hi0.B(bj5VarK, 15.0f, 15.0f, -4.0f, -2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5VarK.h(15.0f, 9.0f);
        bj5VarK.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.B(bj5VarK, 9.0f, 7.0f, 2.0f, 4.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
        bj5VarK.o(4.0f);
        bj5VarK.g(6.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Translate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.65f, 15.67f);
        bj5VarI.e(0.14f, -0.36f, 0.05f, -0.77f, -0.23f, -1.05f);
        bj5VarI.i(-2.09f, -2.06f);
        bj5VarI.i(0.03f, -0.03f);
        bj5VarI.e(1.74f, -1.94f, 2.98f, -4.17f, 3.71f, -6.53f);
        bj5VarI.g(1.94f);
        bj5VarI.e(0.54f, 0.0f, 0.99f, -0.45f, 0.99f, -0.99f);
        bj5VarI.o(-0.02f);
        bj5VarI.e(0.0f, -0.54f, -0.45f, -0.99f, -0.99f, -0.99f);
        bj5VarI.h(10.0f, 4.0f);
        bj5VarI.h(10.0f, 3.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(1.0f);
        bj5VarI.h(1.99f, 4.0f);
        bj5VarI.e(-0.54f, 0.0f, -0.99f, 0.45f, -0.99f, 0.99f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 0.99f, 0.99f, 0.99f);
        bj5VarI.g(10.18f);
        bj5VarI.d(11.5f, 7.92f, 10.44f, 9.75f, 9.0f, 11.35f);
        bj5VarI.e(-0.81f, -0.89f, -1.49f, -1.86f, -2.06f, -2.88f);
        bj5VarI.e(-0.16f, -0.29f, -0.45f, -0.47f, -0.78f, -0.47f);
        bj5VarI.e(-0.69f, 0.0f, -1.13f, 0.75f, -0.79f, 1.35f);
        bj5VarI.e(0.63f, 1.13f, 1.4f, 2.21f, 2.3f, 3.21f);
        bj5VarI.h(3.3f, 16.87f);
        bj5VarI.e(-0.4f, 0.39f, -0.4f, 1.03f, 0.0f, 1.42f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.42f, 0.0f);
        bj5VarI.h(9.0f, 14.0f);
        bj5VarI.i(2.02f, 2.02f);
        bj5VarI.e(0.51f, 0.51f, 1.38f, 0.32f, 1.63f, -0.35f);
        bj5VarI.c();
        bj5VarI.j(17.5f, 10.0f);
        bj5VarI.e(-0.6f, 0.0f, -1.14f, 0.37f, -1.35f, 0.94f);
        bj5VarI.i(-3.67f, 9.8f);
        bj5VarI.e(-0.24f, 0.61f, 0.22f, 1.26f, 0.87f, 1.26f);
        bj5VarI.e(0.39f, 0.0f, 0.74f, -0.24f, 0.88f, -0.61f);
        bj5VarI.i(0.89f, -2.39f);
        bj5VarI.g(4.75f);
        bj5VarI.i(0.9f, 2.39f);
        bj5VarI.e(0.14f, 0.36f, 0.49f, 0.61f, 0.88f, 0.61f);
        bj5VarI.e(0.65f, 0.0f, 1.11f, -0.65f, 0.88f, -1.26f);
        bj5VarI.i(-3.67f, -9.8f);
        bj5VarI.e(-0.22f, -0.57f, -0.76f, -0.94f, -1.36f, -0.94f);
        kq5.C(bj5VarI, 15.88f, 17.0f, 1.62f, -4.33f);
        bj5VarI.h(19.12f, 17.0f);
        bj5VarI.g(-3.24f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
