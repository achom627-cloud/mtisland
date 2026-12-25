package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zh9 {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(bp5 bp5Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        q05Var.getClass();
        ra3Var.c0(328700275);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                bp5Var = (bp5) fz8.c(m26.a(bp5.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i4 = i2 & (-15);
            ra3Var.q();
            xl4.b(bp5Var.c, q05Var, ra3Var, i4 & 112);
            boolean zH = ra3Var.h(bp5Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new yo5(bp5Var, 2);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(-500571384, new zo5(bp5Var, i3), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ap5(bp5Var, q05Var, i, 1);
        }
    }

    public static final void b(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        ra3Var.c0(-1284896);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.f(lu4Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            s86 s86VarB = t86.b(40.0f);
            zg5 zg5VarB = r89.b(i, ra3Var, i3 & 14);
            long jI = zg5VarB.i();
            int i4 = (int) (4294967295L & jI);
            float fIntBitsToFloat = Float.intBitsToFloat(i4) > 0.0f ? Float.intBitsToFloat((int) (jI >> 32)) / Float.intBitsToFloat(i4) : 1.0f;
            float f = et1.b;
            lu4 lu4VarD = s27.d(ln8.e(t18.b(fIntBitsToFloat, nt6.c(ze9.m(lu4Var, f, 0.0f, f, 0.0f, 10), 1.0f), false), s86VarB), 2.0f, ((hn4) ra3Var.j(jn4.a)).a.A, s86VarB);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            e5a.b(zg5VarB, null, nt6.c, null, yo1.a, 0.0f, null, ra3Var, 25016, 104);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rd(i, i2, lu4Var);
        }
    }

    public static final void c(ru5 ru5Var, lu4 lu4Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ru5Var.getClass();
        ra3Var.c0(1261213635);
        int i2 = (ra3Var.f(ru5Var) ? 4 : 2) | i | 48;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            s86 s86VarB = t86.b(40.0f);
            float f = et1.b;
            iu4 iu4Var = iu4.b;
            ra3Var2 = ra3Var;
            qj7.b(R.raw.pro_multiple_cards, s27.d(ln8.e(t18.b(1.6615385f, nt6.c(ze9.m(iu4Var, f, 0.0f, f, 0.0f, 10), 1.0f), false), s86VarB), 2.0f, ((hn4) ra3Var.j(jn4.a)).a.A, s86VarB), true, ra3Var2, 384, 0);
            lu4Var = iu4Var;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, ru5Var, lu4Var, 19);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Power", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(16.01f, 7.0f, 16.0f, 4.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(-4.0f);
        bj5VarK.n(4.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(-0.01f);
        bj5VarK.d(6.9f, 7.0f, 6.0f, 7.9f, 6.0f, 8.99f);
        bj5VarK.o(4.66f);
        bj5VarK.e(0.0f, 0.53f, 0.21f, 1.04f, 0.58f, 1.41f);
        bj5VarK.h(9.5f, 18.0f);
        bj5VarK.o(2.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(3.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.i(2.92f, -2.92f);
        bj5VarK.e(0.37f, -0.38f, 0.58f, -0.89f, 0.58f, -1.42f);
        bj5VarK.n(8.99f);
        bj5VarK.d(18.0f, 7.89f, 17.11f, 7.0f, 16.01f, 7.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
