package defpackage;

import android.app.Activity;
import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f7a {
    public static kt3 a = null;
    public static final int b = 9;
    public static final int c = 10;
    public static final int d = 12;

    public static final void a(b47 b47Var, ra3 ra3Var, int i) {
        int i2;
        b47 b47Var2;
        ra3Var.c0(1403113791);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(b47Var) : ra3Var.h(b47Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) ra3Var.j(id.b);
            String strC = p6a.c(R.string.support_screen_error, ra3Var);
            String strC2 = p6a.c(R.string.purchase_pending_toast, ra3Var);
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !ra3Var.h(b47Var))) {
                z = false;
            }
            boolean zH = ra3Var.h(context) | z | ra3Var.f(strC) | ra3Var.f(strC2);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                b47Var2 = b47Var;
                hf hfVar = new hf(b47Var2, context, strC, strC2, null, 25);
                ra3Var.k0(hfVar);
                objO = hfVar;
            } else {
                b47Var2 = b47Var;
            }
            f79.c((n93) objO, ra3Var, mm7.a);
        } else {
            b47Var2 = b47Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ge3(b47Var2, i, 5);
        }
    }

    public static final void b(int i, ra3 ra3Var, int i2) {
        ra3Var.c0(-1549685196);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2);
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarK = ze9.k(nt6.p(nt6.c(iu4.b, 1.0f), 3), 16.0f, 0.0f, 2);
            i07 i07Var = jn4.a;
            nc7.b(p6a.c(i, ra3Var), ze9.i(r48.d(lu4VarK, ((hn4) ra3Var.j(i07Var)).a.H, t86.b(st6.d)), 16.0f), ((hn4) ra3Var.j(i07Var)).a.s, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new z61(i, i2, 11);
        }
    }

    public static final void c(int i, ra3 ra3Var, boolean z) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(208316059);
        int i2 = i | (ra3Var.g(z) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 32.0f, 0.0f, 16.0f, 5);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            if (z) {
                ra3Var2.a0(-1725047278);
                lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
                String strC = p6a.c(R.string.support_screen_unavailable, ra3Var2);
                i07 i07Var = jn4.a;
                nc7.b(strC, lu4VarK, ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1724696358);
                hw5.a(null, 0L, 0.0f, 0L, 0, 0.0f, ra3Var2, 0);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new io2(i, 8, z);
        }
    }

    public static final void d(int i, boolean z, x83 x83Var, ra3 ra3Var, int i2) {
        int i3;
        int i4;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(2072896388);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var2.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.h(x83Var) ? 256 : 128;
        }
        if (ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(s1a.a(nt6.e(nt6.c(ze9.l(iu4Var, 16.0f, 16.0f, 16.0f, 16.0f), 1.0f), st6.E), z ? 1.0f : 0.4f), t86.a(100));
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.a, ej9.a);
            boolean z2 = (i3 & 896) == 256;
            Object objO = ra3Var2.O();
            if (z2 || objO == wk1.a) {
                objO = new v07(3, x83Var);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarB = u58.b(lu4VarD, z, null, null, (x83) objO, 14);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarB);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            i4 = i2;
            nc7.b(p6a.c(i, ra3Var2), t70.a.a(iu4Var, ro3.Z), ((hn4) ra3Var2.j(i07Var)).a.b, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var2, 0, 0, 130040);
            ra3Var2 = ra3Var2;
            ra3Var2.p(true);
        } else {
            i4 = i2;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new kd0(i, i4, x83Var, z);
        }
    }

    public static final void e(q05 q05Var, b47 b47Var, ra3 ra3Var, int i) {
        b47 b47Var2;
        b47 b47Var3;
        q05Var.getClass();
        ra3Var.c0(-1477355831);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                b47Var3 = (b47) fz8.c(m26.a(b47.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                b47Var3 = b47Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(b47Var3.c, ra3Var);
            oy4 oy4VarC2 = a5a.c(b47Var3.f, ra3Var);
            oy4 oy4VarC3 = a5a.c(b47Var3.h, ra3Var);
            oy4 oy4VarC4 = a5a.c(b47Var3.j, ra3Var);
            Activity activity = (Activity) ra3Var.j(ye4.a);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            a(b47Var3, ra3Var, 8);
            boolean zH = ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new ak4(q05Var, 21);
                ra3Var.k0(objO);
            }
            a5 a5Var = new a5(q05Var, oy4VarC3, oy4VarC, oy4VarC4, oy4VarC2, dt7Var, b47Var3, activity);
            b47Var2 = b47Var3;
            gb9.a((x83) objO, 0.0f, false, i29.c(-1026096354, a5Var, ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
            b47Var2 = b47Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ds6(i, q05Var, b47Var2, 2);
        }
    }

    public static final void f(x83 x83Var, ra3 ra3Var, int i) {
        x83 x83Var2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1366482237);
        int i2 = i | (ra3Var2.h(x83Var) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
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
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarK = ze9.k(iu4Var, 16.0f, 0.0f, 2);
            String strC = p6a.c(R.string.support_screen_thanks_title, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarK, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.f, ra3Var, 0, 0, 130040);
            ra3Var2 = ra3Var;
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 16.0f, 0.0f, 0.0f, 13);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            b(R.string.support_screen_thanks_message, ra3Var2, 0);
            ra3Var2.p(true);
            x83Var2 = x83Var;
            d(R.string.dialog_guide_close_button, true, x83Var2, ra3Var2, ((i2 << 6) & 896) | 48);
            ra3Var2.p(true);
        } else {
            x83Var2 = x83Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 12, x83Var2);
        }
    }

    public static final kt3 g() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BrightnessHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 8.69f);
        bj5Var.h(20.0f, 4.0f);
        bj5Var.g(-4.69f);
        bj5Var.h(12.0f, 0.69f);
        bj5Var.h(8.69f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.o(4.69f);
        bj5Var.h(0.69f, 12.0f);
        bj5Var.h(4.0f, 15.31f);
        bj5Var.h(4.0f, 20.0f);
        bj5Var.g(4.69f);
        bj5Var.h(12.0f, 23.31f);
        bj5Var.h(15.31f, 20.0f);
        bj5Var.h(20.0f, 20.0f);
        bj5Var.o(-4.69f);
        hi0.A(bj5Var, 23.31f, 12.0f, 20.0f, 8.69f);
        bj5Var.j(18.0f, 14.48f);
        bj5Var.h(18.0f, 18.0f);
        bj5Var.g(-3.52f);
        bj5Var.h(12.0f, 20.48f);
        bj5Var.h(9.52f, 18.0f);
        bj5Var.h(6.0f, 18.0f);
        bj5Var.o(-3.52f);
        bj5Var.h(3.52f, 12.0f);
        bj5Var.h(6.0f, 9.52f);
        bj5Var.h(6.0f, 6.0f);
        bj5Var.g(3.52f);
        bj5Var.h(12.0f, 3.52f);
        bj5Var.h(14.48f, 6.0f);
        bj5Var.h(18.0f, 6.0f);
        bj5Var.o(3.52f);
        hi0.A(bj5Var, 20.48f, 12.0f, 18.0f, 14.48f);
        bj5Var.j(12.0f, 6.0f);
        bj5Var.e(-3.31f, 0.0f, -6.0f, 2.69f, -6.0f, 6.0f);
        bj5Var.m(2.69f, 6.0f, 6.0f, 6.0f);
        bj5Var.m(6.0f, -2.69f, 6.0f, -6.0f);
        bj5Var.m(-2.69f, -6.0f, -6.0f, -6.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 16.0f);
        bj5Var.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        bj5Var.m(1.79f, -4.0f, 4.0f, -4.0f);
        bj5Var.m(4.0f, 1.79f, 4.0f, 4.0f);
        bj5Var.m(-1.79f, 4.0f, -4.0f, 4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 12.0f));
        arrayList.add(new tj5(-2.5f, 0.0f));
        arrayList.add(new pj5(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList.add(new pj5(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
