package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class naa {
    public static kt3 a;

    public static final void a(lu4 lu4Var, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-932836462);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            h5a.b(ra3Var, d79.b(lu4Var, z83Var));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(lu4Var, z83Var, i, i3);
        }
    }

    public static final void b(lu4 lu4Var, int i, int i2, x83 x83Var, ra3 ra3Var, int i3) {
        int i4;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var2.c0(1525818220);
        if ((i3 & 6) == 0) {
            i4 = (ra3Var2.f(lu4Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ra3Var2.d(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ra3Var2.d(R.string.multiple_cards_swipe_apply) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= ra3Var2.h(x83Var) ? 16384 : 8192;
        }
        if (ra3Var2.R(i4 & 1, (i4 & 9363) != 9362)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            lu4 lu4VarF = nt6.f(nt6.c(lu4Var, 1.0f), st6.c, Float.NaN);
            i07 i07Var = jn4.a;
            lu4 lu4VarK = ze9.k(r48.d(lu4VarF, ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a), 16.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            int i5 = i4;
            lu4 lu4VarK2 = ze9.k(new k74(1.0f, true), 0.0f, 16.0f, 1);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarK2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            nc7.b(p6a.c(i, ra3Var2), null, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131066);
            ra3Var2 = ra3Var;
            iu4 iu4Var = iu4.b;
            if (i2 != -1) {
                ra3Var2.a0(-1109420548);
                lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
                nc7.b(p6a.c(i2, ra3Var2), lu4VarM, ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1109082276);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            lu4 lu4VarM2 = ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean zH = ra3Var2.h(dt7Var) | ((i5 & 57344) == 16384);
            Object objO = ra3Var2.O();
            if (zH || objO == wk1.a) {
                objO = new b51(dt7Var, x83Var, 5);
                ra3Var2.k0(objO);
            }
            x7a.b((x83) objO, lu4VarM2, false, null, null, null, null, i29.c(29991202, new wj1(17), ra3Var2), ra3Var2, 805306368, 508);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new bt1(i, i2, i3, x83Var, lu4Var);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Thermostat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.0f, 13.0f, 15.0f, 5.0f);
        bj5VarK.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarK.l(9.0f, 3.34f, 9.0f, 5.0f);
        bj5VarK.o(8.0f);
        bj5VarK.e(-1.21f, 0.91f, -2.0f, 2.37f, -2.0f, 4.0f);
        bj5VarK.e(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        bj5VarK.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarK.e(0.0f, -1.63f, -0.79f, -3.09f, -2.0f, -4.0f);
        hi0.t(bj5VarK, 13.0f, 11.0f, -2.0f);
        bj5VarK.h(11.0f, 5.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.g(-0.5f);
        bj5VarK.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        bj5VarK.m(0.22f, 0.5f, 0.5f, 0.5f);
        bj5VarK.g(0.5f);
        bj5VarK.o(2.0f);
        bj5VarK.g(-0.5f);
        bj5VarK.e(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        bj5VarK.m(0.22f, 0.5f, 0.5f, 0.5f);
        bj5VarK.g(0.5f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
