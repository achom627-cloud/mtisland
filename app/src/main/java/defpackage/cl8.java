package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cl8 {
    public static final ij1 a = new ij1(-1762496298, false, new sj1(15));
    public static final ij1 b = new ij1(-608104872, false, new sj1(16));
    public static final ij1 c = new ij1(546286554, false, new sj1(17));
    public static final ij1 d = new ij1(1700677980, false, new sj1(18));
    public static final ij1 e = new ij1(1316119767, false, new sj1(19));
    public static final ij1 f = new ij1(-1824456103, false, new sj1(20));
    public static kt3 g;

    public static final void a(lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        lu4Var.getClass();
        ra3Var.c0(1341854778);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            i07 i07Var = jn4.a;
            lq3 lq3Var = new lq3(((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.b, ((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.b);
            s86 s86VarB = t86.b(20.0f);
            int i3 = st6.a;
            lu4 lu4VarC = z2a.c(x79.n(nt6.i(lu4Var, 56.0f)), 1.0f, t86.b(20.0f), 0L, 28);
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new s1(15, x83Var);
                ra3Var.k0(objO);
            }
            r4a.b((x83) objO, lu4VarC, false, lq3Var, null, s86VarB, lp8.a, ra3Var, 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h31(i, 1, x83Var, lu4Var);
        }
    }

    public static final void b(lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i) {
        lu4Var.getClass();
        ra3Var.c0(-2034129935);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            i07 i07Var = jn4.a;
            lq3 lq3Var = new lq3(((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.b, ((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.b);
            s86 s86VarB = t86.b(20.0f);
            int i3 = st6.a;
            lu4 lu4VarC = z2a.c(x79.n(nt6.i(lu4Var, 56.0f)), 1.0f, t86.b(20.0f), 0L, 28);
            boolean z = (i2 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new s1(16, x83Var);
                ra3Var.k0(objO);
            }
            r4a.b((x83) objO, lu4VarC, false, lq3Var, null, s86VarB, lp8.b, ra3Var, 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new jb1(i, 1, x83Var, lu4Var);
        }
    }

    public static final void c(lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i) {
        x83 x83Var2;
        ra3 ra3Var2;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var.c0(1937132247);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            z5a.a(x79.n(lu4Var), Integer.valueOf(R.drawable.ic_big_check), R.string.settings_done, x83Var2, t86.a(50), ra3Var2, (i2 << 6) & 7168, 0);
        } else {
            x83Var2 = x83Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new jb1(i, i3, x83Var2, lu4Var);
        }
    }

    public static final tt2 d(ct3 ct3Var, Throwable th) {
        lr3 lr3Var;
        if (th instanceof r85) {
            z83 z83Var = ct3Var.n;
            at3 at3Var = ct3Var.t;
            lr3Var = (lr3) z83Var.n(ct3Var);
            if (lr3Var == null) {
                lr3Var = (lr3) at3Var.j.n(ct3Var);
            }
            if (lr3Var == null && (lr3Var = (lr3) ct3Var.m.n(ct3Var)) == null) {
                lr3Var = (lr3) at3Var.i.n(ct3Var);
            }
        } else {
            lr3Var = (lr3) ct3Var.m.n(ct3Var);
            if (lr3Var == null) {
                lr3Var = (lr3) ct3Var.t.i.n(ct3Var);
            }
        }
        return new tt2(lr3Var, ct3Var, th);
    }

    public static final kt3 e() {
        kt3 kt3Var = g;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Microwave", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(20.0f, 4.0f, 4.0f);
        bj5VarJ.d(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        bj5VarJ.o(12.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(6.0f);
        bj5VarJ.d(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        uq1.t(bj5VarJ, 4.0f, 6.0f, 10.0f, 12.0f);
        bj5VarJ.f(4.0f);
        bj5VarJ.n(6.0f);
        bj5VarJ.c();
        bj5VarJ.j(20.0f, 18.0f);
        bj5VarJ.g(-4.0f);
        bj5VarJ.n(6.0f);
        bj5VarJ.g(4.0f);
        bj5VarJ.n(18.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 9.0f);
        bj5VarJ.g(-2.0f);
        bj5VarJ.n(7.0f);
        kq5.v(bj5VarJ, 2.0f, 9.0f, 18.0f, 13.0f);
        bj5VarJ.h(18.0f, 13.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(0.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.d(19.0f, 12.55f, 18.55f, 13.0f, 18.0f, 13.0f);
        hi0.y(bj5VarJ, 18.0f, 17.0f, 18.0f, 17.0f);
        bj5VarJ.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarJ.g(0.0f);
        bj5VarJ.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarJ.o(0.0f);
        bj5VarJ.d(19.0f, 16.55f, 18.55f, 17.0f, 18.0f, 17.0f);
        bj5VarJ.c();
        bj5VarJ.j(10.25f, 16.0f);
        bj5VarJ.e(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        bj5VarJ.d(8.13f, 15.12f, 7.94f, 15.0f, 7.75f, 15.0f);
        bj5VarJ.e(-0.37f, 0.0f, -0.8f, 0.41f, -0.95f, 0.61f);
        bj5VarJ.i(-1.42f, -1.42f);
        bj5VarJ.d(5.73f, 13.79f, 6.59f, 13.0f, 7.75f, 13.0f);
        bj5VarJ.e(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        bj5VarJ.d(9.87f, 13.88f, 10.07f, 14.0f, 10.25f, 14.0f);
        bj5VarJ.e(0.37f, 0.0f, 0.8f, -0.41f, 0.95f, -0.61f);
        bj5VarJ.i(1.42f, 1.42f);
        bj5VarJ.d(12.26f, 15.21f, 11.41f, 16.0f, 10.25f, 16.0f);
        bj5VarJ.c();
        bj5VarJ.j(10.25f, 11.0f);
        bj5VarJ.e(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        bj5VarJ.d(8.13f, 10.12f, 7.94f, 10.0f, 7.75f, 10.0f);
        bj5VarJ.e(-0.37f, 0.0f, -0.8f, 0.41f, -0.95f, 0.61f);
        bj5VarJ.h(5.37f, 9.19f);
        bj5VarJ.d(5.73f, 8.79f, 6.59f, 8.0f, 7.75f, 8.0f);
        bj5VarJ.e(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        bj5VarJ.d(9.87f, 8.88f, 10.07f, 9.0f, 10.25f, 9.0f);
        bj5VarJ.e(0.37f, 0.0f, 0.8f, -0.41f, 0.95f, -0.61f);
        bj5VarJ.i(1.42f, 1.42f);
        bj5VarJ.d(12.26f, 10.21f, 11.41f, 11.0f, 10.25f, 11.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        g = kt3VarB;
        return kt3VarB;
    }
}
