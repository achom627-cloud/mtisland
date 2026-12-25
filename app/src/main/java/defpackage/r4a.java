package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r4a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(x83 x83Var, lu4 lu4Var, boolean z, mo6 mo6Var, lq3 lq3Var, ra3 ra3Var, int i) {
        boolean z2;
        mo6 mo6Var2;
        lq3 lq3Var2;
        lq3 lq3Var3;
        boolean z3;
        mo6 mo6Var3;
        ra3Var.c0(-399178234);
        int i2 = i | 206208;
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                mo6 mo6VarB = vp6.b(6, ra3Var);
                fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
                lq3 lq3Var4 = fg1Var.d0;
                if (lq3Var4 == null) {
                    lq3 lq3Var5 = new lq3(hg1.d(fg1Var, 31), hg1.d(fg1Var, 14), ef1.b(0.1f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)));
                    fg1Var.d0 = lq3Var5;
                    lq3Var4 = lq3Var5;
                }
                lq3Var3 = lq3Var4;
                z3 = true;
                mo6Var3 = mo6VarB;
            } else {
                ra3Var.U();
                z3 = z;
                mo6Var3 = mo6Var;
                lq3Var3 = lq3Var;
            }
            ra3Var.q();
            d(x83Var, lu4Var, z3, mo6Var3, lq3Var3, ra3Var, 14352822);
            z2 = z3;
            mo6Var2 = mo6Var3;
            lq3Var2 = lq3Var3;
        } else {
            ra3Var.U();
            z2 = z;
            mo6Var2 = mo6Var;
            lq3Var2 = lq3Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g6(x83Var, lu4Var, z2, mo6Var2, lq3Var2, i, 5);
        }
    }

    public static final void b(final x83 x83Var, final lu4 lu4Var, boolean z, final lq3 lq3Var, nx4 nx4Var, final mo6 mo6Var, final ij1 ij1Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        ij1 ij1Var2;
        final boolean z2;
        final nx4 nx4Var2;
        boolean z3;
        ra3Var.c0(1413012038);
        if ((i & 6) == 0) {
            i3 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i & 3072) == 0) {
            i4 |= ra3Var.f(lq3Var) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= ra3Var.f(nx4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= ra3Var.f(mo6Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            ij1Var2 = ij1Var;
            i4 |= ra3Var.h(ij1Var2) ? 1048576 : 524288;
        } else {
            ij1Var2 = ij1Var;
        }
        if (ra3Var.R(i4 & 1, (599187 & i4) != 599186)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                nx4Var2 = i5 != 0 ? null : nx4Var;
                z3 = true;
            } else {
                ra3Var.U();
                z3 = z;
                nx4Var2 = nx4Var;
            }
            ra3Var.q();
            int i6 = i4 << 3;
            c(lu4Var, x83Var, z3, mo6Var, lq3Var, nx4Var2, ij1Var2, ra3Var, ((i4 >> 3) & 14) | (i6 & 112) | (i4 & 896) | ((i4 >> 6) & 7168) | (57344 & i6) | (i6 & 458752) | (i4 & 3670016));
            z2 = z3;
        } else {
            ra3Var.U();
            z2 = z;
            nx4Var2 = nx4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: mq3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r4a.b(x83Var, lu4Var, z2, lq3Var, nx4Var2, mo6Var, ij1Var, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(lu4 lu4Var, x83 x83Var, boolean z, mo6 mo6Var, lq3 lq3Var, nx4 nx4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        nx4 nx4Var2;
        ra3Var.c0(-1134296466);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(lq3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(nx4Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            if (nx4Var == null) {
                ra3Var.a0(976976045);
                Object objO = ra3Var.O();
                if (objO == wk1.a) {
                    objO = hi0.e(ra3Var);
                }
                nx4Var2 = (nx4) objO;
                ra3Var.p(false);
            } else {
                ra3Var.a0(862798698);
                ra3Var.p(false);
                nx4Var2 = nx4Var;
            }
            dl3 dl3Var = ty3.a;
            lu4 lu4VarC = u58.a(r48.d(ln8.e(nt6.j(ee9.a(40.0f, 40.0f), lu4Var.c(ct4.b)), mo6Var), z ? lq3Var.a : lq3Var.c, mo6Var), nx4Var2, k76.a(0L, mo6Var, 247), z, new y76(0), x83Var, 8).c(new va1(new c60(29)));
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            e39.a(ao1.a.a(new ef1(z ? lq3Var.b : lq3Var.d)), ij1Var, ra3Var, ((i3 >> 15) & 112) | 8);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ka1(lu4Var, x83Var, z, mo6Var, lq3Var, nx4Var, ij1Var, i);
        }
    }

    public static final void d(x83 x83Var, lu4 lu4Var, boolean z, mo6 mo6Var, lq3 lq3Var, ra3 ra3Var, int i) {
        x83 x83Var2;
        int i2;
        ra3Var.c0(-171935091);
        if ((i & 6) == 0) {
            x83Var2 = x83Var;
            i2 = (ra3Var.h(x83Var2) ? 4 : 2) | i;
        } else {
            x83Var2 = x83Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(lq3Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(null) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.f(null) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var.h(n19.a) ? 8388608 : 4194304;
        }
        byte b2 = 0;
        if (ra3Var.R(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new an3(7);
                ra3Var.k0(objO);
            }
            int i3 = i2 & 8078;
            int i4 = i2 << 9;
            int i5 = (i4 & 1879048192) | i3 | (234881024 & i4);
            l57.b(x83Var2, pk6.b(lu4Var, false, (z83) objO), z, mo6Var, z ? lq3Var.a : lq3Var.c, z ? lq3Var.b : lq3Var.d, 0.0f, 0.0f, null, null, i29.c(669231714, new xj1(23, b2), ra3Var), ra3Var, i5, 192);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new mk3(x83Var, lu4Var, z, mo6Var, lq3Var, i);
        }
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AutoDelete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(16.0f, 9.0f);
        bj5VarI.e(-0.7f, 0.0f, -1.37f, 0.1f, -2.0f, 0.29f);
        bj5VarI.n(7.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.f(4.0f);
        bj5VarI.d(2.9f, 5.0f, 2.0f, 5.9f, 2.0f, 7.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(5.68f);
        bj5VarI.e(1.12f, 2.36f, 3.53f, 4.0f, 6.32f, 4.0f);
        bj5VarI.e(3.87f, 0.0f, 7.0f, -3.13f, 7.0f, -7.0f);
        bj5VarI.d(23.0f, 12.13f, 19.87f, 9.0f, 16.0f, 9.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 21.0f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        bj5VarI.m(2.24f, -5.0f, 5.0f, -5.0f);
        bj5VarI.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarI.l(18.76f, 21.0f, 16.0f, 21.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI2 = j33.i(14.0f, 4.0f);
        bj5VarI2.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI2.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI2.g(-2.5f);
        bj5VarI2.i(-0.71f, -0.71f);
        bj5VarI2.d(10.61f, 1.11f, 10.35f, 1.0f, 10.09f, 1.0f);
        bj5VarI2.f(5.91f);
        bj5VarI2.d(5.65f, 1.0f, 5.39f, 1.11f, 5.21f, 1.29f);
        bj5VarI2.h(4.5f, 2.0f);
        bj5VarI2.f(2.0f);
        bj5VarI2.d(1.45f, 2.0f, 1.0f, 2.45f, 1.0f, 3.0f);
        bj5VarI2.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI2.f(14.0f);
        bj5VarI2.c();
        jt3.a(jt3Var, bj5VarI2.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarK = j33.k(15.75f, 12.0f, 15.75f, 12.0f);
        bj5VarK.d(15.34f, 12.0f, 15.0f, 12.34f, 15.0f, 12.75f);
        bj5VarK.o(3.68f);
        bj5VarK.e(0.0f, 0.36f, 0.19f, 0.68f, 0.5f, 0.86f);
        bj5VarK.i(2.52f, 1.47f);
        bj5VarK.e(0.33f, 0.19f, 0.75f, 0.09f, 0.96f, -0.22f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.23f, -0.34f, 0.12f, -0.81f, -0.24f, -1.02f);
        bj5VarK.h(16.5f, 16.2f);
        bj5VarK.o(-3.45f);
        bj5VarK.d(16.5f, 12.34f, 16.16f, 12.0f, 15.75f, 12.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 f() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Slideshow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(10.0f, 9.04f, 5.92f);
        bj5VarI.e(0.0f, 0.42f, 0.48f, 0.65f, 0.81f, 0.39f);
        bj5VarI.i(3.7f, -2.96f);
        bj5VarI.e(0.25f, -0.2f, 0.25f, -0.58f, 0.0f, -0.78f);
        bj5VarI.i(-3.7f, -2.96f);
        bj5VarI.e(-0.33f, -0.26f, -0.81f, -0.03f, -0.81f, 0.39f);
        hi0.y(bj5VarI, 19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(14.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(14.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(21.0f, 5.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarI, 18.0f, 19.0f, 6.0f, 19.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.h(5.0f, 6.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
