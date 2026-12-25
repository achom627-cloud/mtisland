package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class et9 {
    public static final cw6 a = new cw6(0);
    public static kt3 b;
    public static kt3 c;

    public static final void a(boolean z, z83 z83Var, lu4 lu4Var, n93 n93Var, boolean z2, o67 o67Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4Var2;
        boolean z3;
        o67 o67Var2;
        o67 o67Var3;
        int i3;
        boolean z4;
        int i4;
        lu4 lu4VarC;
        ra3Var.c0(-263339167);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(n93Var) ? 2048 : 1024;
        }
        int i5 = i2 | 24576;
        if ((196608 & i) == 0) {
            i5 = 90112 | i2;
        }
        int i6 = 1572864 | i5;
        if (ra3Var.R(i6 & 1, (599187 & i6) != 599186)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                o67Var3 = fg1Var.f0;
                long j = fg1Var.p;
                if (o67Var3 == null) {
                    long jD = hg1.d(fg1Var, 9);
                    long jD2 = hg1.d(fg1Var, 25);
                    long j2 = ef1.i;
                    o67 o67Var4 = new o67(jD, jD2, j2, hg1.d(fg1Var, 10), hg1.d(fg1Var, 23), hg1.d(fg1Var, 38), hg1.d(fg1Var, 23), hg1.d(fg1Var, 38), hw4.f(ef1.b(1.0f, hg1.d(fg1Var, 34)), j), hw4.f(ef1.b(0.12f, hg1.d(fg1Var, 17)), j), j2, hw4.f(ef1.b(0.38f, hg1.d(fg1Var, 17)), j), hw4.f(ef1.b(0.38f, hg1.d(fg1Var, 17)), j), hw4.f(ef1.b(0.12f, hg1.d(fg1Var, 38)), j), hw4.f(ef1.b(0.12f, hg1.d(fg1Var, 17)), j), hw4.f(ef1.b(0.38f, hg1.d(fg1Var, 38)), j));
                    fg1Var.f0 = o67Var4;
                    o67Var3 = o67Var4;
                }
                i3 = i6 & (-458753);
                z4 = true;
            } else {
                ra3Var.U();
                i3 = i6 & (-458753);
                z4 = z2;
                o67Var3 = o67Var;
            }
            int i7 = i3;
            ra3Var.q();
            ra3Var.a0(1768510810);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            ra3Var.p(false);
            if (z83Var != null) {
                dl3 dl3Var = ty3.a;
                i4 = 2;
                lu4VarC = ct4.b.c(new yf7(z, nx4Var, z4, new y76(2), z83Var));
            } else {
                i4 = 2;
                lu4VarC = iu4.b;
            }
            lu4Var2 = lu4Var;
            int i8 = i7 << 3;
            b(nt6.g(nt6.q(lu4Var2.c(lu4VarC), i4), 52.0f, 32.0f), z, z4, o67Var3, n93Var, nx4Var, vp6.b(6, ra3Var), ra3Var, ((i7 >> 6) & 896) | (i8 & 112) | (i8 & 57344));
            z3 = z4;
            o67Var2 = o67Var3;
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
            z3 = z2;
            o67Var2 = o67Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ws1(z, z83Var, lu4Var2, n93Var, z3, o67Var2, i);
        }
    }

    public static final void b(final lu4 lu4Var, final boolean z, final boolean z2, o67 o67Var, n93 n93Var, final nx4 nx4Var, final mo6 mo6Var, ra3 ra3Var, final int i) {
        int i2;
        long j;
        long j2;
        int i3;
        long j3;
        long j4;
        final o67 o67Var2 = o67Var;
        final n93 n93Var2 = n93Var;
        ra3Var.c0(-670917213);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(o67Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(n93Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(nx4Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            if (z2) {
                j = z ? o67Var2.b : o67Var2.f;
            } else {
                j = z ? o67Var2.j : o67Var2.n;
            }
            if (z2) {
                j2 = z ? o67Var2.a : o67Var2.e;
            } else {
                j2 = z ? o67Var2.i : o67Var2.m;
            }
            mo6 mo6VarB = vp6.b(6, ra3Var);
            ql1 ql1Var = k76.a;
            ((x76) ra3Var.j(ql1Var)).getClass();
            if (z2) {
                i3 = i2;
                j3 = z ? o67Var2.c : o67Var2.g;
            } else {
                i3 = i2;
                j3 = z ? o67Var2.k : o67Var2.o;
            }
            lu4 lu4VarD = r48.d(s27.d(lu4Var, 2.0f, j3, mo6VarB), j, mo6VarB);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = lu4VarD.c(iu4Var);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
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
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            lu4 lu4VarC2 = t70.a.a(iu4Var, ro3.Y).c(new ue7(nx4Var, z, ox8.d(1, ra3Var)));
            ((x76) ra3Var.j(ql1Var)).getClass();
            lu4 lu4VarD3 = r48.d(nu3.a(lu4VarC2, nx4Var, k76.a(0L, null, 220)), j2, mo6Var);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarD3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            if (n93Var != null) {
                ra3Var.a0(1235836927);
                if (z2) {
                    o67Var2 = o67Var;
                    j4 = z ? o67Var2.d : o67Var2.h;
                } else {
                    o67Var2 = o67Var;
                    j4 = z ? o67Var2.l : o67Var2.p;
                }
                n93Var2 = n93Var;
                e39.a(ao1.a.a(new ef1(j4)), n93Var2, ra3Var, ((i3 >> 9) & 112) | 8);
                ra3Var.p(false);
            } else {
                o67Var2 = o67Var;
                n93Var2 = n93Var;
                ra3Var.a0(1236071411);
                ra3Var.p(false);
            }
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: s67
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    et9.b(lu4Var, z, z2, o67Var2, n93Var2, nx4Var, mo6Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Equalizer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(10.0f, 20.0f);
        bj5Var.g(4.0f);
        bj5Var.h(14.0f, 4.0f);
        uq1.y(bj5Var, -4.0f, 16.0f, 4.0f, 20.0f);
        hi0.u(bj5Var, 4.0f, -8.0f, 4.0f, 12.0f);
        bj5Var.o(8.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 9.0f);
        bj5Var.o(11.0f);
        bj5Var.g(4.0f);
        bj5Var.h(20.0f, 9.0f);
        bj5Var.g(-4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.QrCode2", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.0f, 21.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.n(21.0f);
        bj5Var.c();
        bj5Var.j(13.0f, 14.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(5.0f);
        bj5Var.g(2.0f);
        bj5Var.n(14.0f);
        bj5Var.c();
        hi0.B(bj5Var, 21.0f, 12.0f, -2.0f, 4.0f);
        kq5.v(bj5Var, 2.0f, 12.0f, 19.0f, 10.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.n(10.0f);
        bj5Var.c();
        bj5Var.j(7.0f, 12.0f);
        bj5Var.f(5.0f);
        bj5Var.o(2.0f);
        kq5.v(bj5Var, 2.0f, 12.0f, 5.0f, 10.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.n(10.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 5.0f);
        bj5Var.g(2.0f);
        bj5Var.n(3.0f);
        kq5.v(bj5Var, -2.0f, 5.0f, 4.5f, 4.5f);
        bj5Var.o(3.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(4.5f);
        bj5Var.c();
        bj5Var.j(8.0f, 9.0f);
        bj5Var.f(4.0f);
        bj5Var.d(3.45f, 9.0f, 3.0f, 8.55f, 3.0f, 8.0f);
        bj5Var.n(4.0f);
        bj5Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5Var.g(4.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5Var.o(4.0f);
        bj5Var.d(9.0f, 8.55f, 8.55f, 9.0f, 8.0f, 9.0f);
        bj5Var.c();
        bj5Var.j(4.5f, 16.5f);
        bj5Var.o(3.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(4.5f);
        bj5Var.c();
        bj5Var.j(8.0f, 21.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5Var.o(-4.0f);
        bj5Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5Var.g(4.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5Var.o(4.0f);
        bj5Var.d(9.0f, 20.55f, 8.55f, 21.0f, 8.0f, 21.0f);
        bj5Var.c();
        bj5Var.j(16.5f, 4.5f);
        bj5Var.o(3.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(16.5f);
        bj5Var.c();
        bj5Var.j(20.0f, 9.0f);
        bj5Var.g(-4.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5Var.n(4.0f);
        bj5Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5Var.g(4.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5Var.o(4.0f);
        bj5Var.d(21.0f, 8.55f, 20.55f, 9.0f, 20.0f, 9.0f);
        kq5.u(bj5Var, 19.0f, 19.0f, -3.0f);
        bj5Var.i(-4.0f, 0.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(3.0f);
        bj5Var.g(4.0f);
        bj5Var.o(-2.0f);
        bj5Var.f(19.0f);
        bj5Var.c();
        bj5Var.j(17.0f, 12.0f);
        bj5Var.i(-4.0f, 0.0f);
        bj5Var.o(2.0f);
        bj5Var.g(4.0f);
        bj5Var.n(12.0f);
        bj5Var.c();
        bj5Var.j(13.0f, 10.0f);
        bj5Var.f(7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.n(10.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 9.0f);
        bj5Var.n(7.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(5.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(4.0f);
        hi0.z(bj5Var, 14.0f, 9.0f, 6.75f, 5.25f);
        bj5Var.g(-1.5f);
        bj5Var.o(1.5f);
        bj5Var.g(1.5f);
        bj5Var.n(5.25f);
        bj5Var.c();
        hi0.B(bj5Var, 6.75f, 17.25f, -1.5f, 1.5f);
        kq5.v(bj5Var, 1.5f, 17.25f, 18.75f, 5.25f);
        bj5Var.g(-1.5f);
        bj5Var.o(1.5f);
        bj5Var.g(1.5f);
        bj5Var.n(5.25f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
