package defpackage;

import android.content.res.Configuration;
import android.opengl.Matrix;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r58 {
    public static kt3 a;
    public static kt3 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        int i2;
        ra3 ra3Var2;
        Object obj;
        int i3;
        Object obj2;
        boolean z2;
        ra3 ra3Var3 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var3.c0(1613544457);
        if ((i & 6) == 0) {
            i2 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var3.g(z) ? 32 : 16;
        }
        int i4 = i2 | (ra3Var3.h(x83Var) ? 256 : 128);
        if (ra3Var3.R(i4 & 1, (i4 & 147) != 146)) {
            String strC = p6a.c(R.string.accessibility_create, ra3Var3);
            bu1 bu1VarB = wd5.b(er3.X, ra3Var3, 6);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z3 = ra3Var3.S;
            x83 x83Var2 = u64.M0;
            if (z3) {
                ra3Var3.k(x83Var2);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var3, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var3, lu4VarD);
            dt7 dt7Var = (dt7) ra3Var3.j(xq7.f);
            Object objO = ra3Var3.O();
            Object obj3 = wk1.a;
            Object objE = objO;
            if (objO == obj3) {
                objE = hi0.e(ra3Var3);
            }
            nx4 nx4Var = (nx4) objE;
            qz6 qz6VarB = wj.b(((Boolean) lj9.b(nx4Var, ra3Var3).getValue()).booleanValue() ? 0.97f : 1.0f, null, "fab_scale", ra3Var3, 3072, 22);
            dx5 dx5Var = jn4.a;
            long j = ((hn4) ra3Var3.j(dx5Var)).a.d;
            long j2 = ((hn4) ra3Var3.j(dx5Var)).a.c;
            boolean zF = ra3Var3.f(qz6VarB);
            Object objO2 = ra3Var3.O();
            if (zF || objO2 == obj3) {
                Object yqVar = new yq(qz6VarB, 4);
                ra3Var3.k0(yqVar);
                obj = yqVar;
            } else {
                obj = objO2;
            }
            lu4 lu4VarI = nt6.i(ln8.e(ze9.m(s1a.a(j89.b(lu4Var, (z83) obj), z ? 0.5f : 1.0f), 0.0f, 20.0f - (st6.l / 2.0f), 0.0f, 0.0f, 13), bu1VarB), st6.g);
            boolean zF2 = ra3Var3.f(strC);
            Object objO3 = ra3Var3.O();
            Object obj4 = objO3;
            if (zF2 || objO3 == obj3) {
                Object m5Var = new m5(strC, 6);
                ra3Var3.k0(m5Var);
                obj4 = m5Var;
            }
            lu4 lu4VarB = pk6.b(lu4VarI, false, (z83) obj4);
            boolean zH = ra3Var3.h(dt7Var);
            Object objO4 = ra3Var3.O();
            Object obj5 = objO4;
            if (zH || objO4 == obj3) {
                Object a51Var = new a51(dt7Var, 0);
                ra3Var3.k0(a51Var);
                obj5 = a51Var;
            }
            lu4 lu4VarK = x79.k(lu4VarB, (x83) obj5);
            boolean zH2 = ((i4 & 896) == 256) | ra3Var3.h(dt7Var);
            Object objO5 = ra3Var3.O();
            if (zH2 || objO5 == obj3) {
                i3 = 0;
                Object b51Var = new b51(dt7Var, x83Var, i3);
                ra3Var3.k0(b51Var);
                obj2 = b51Var;
            } else {
                i3 = 0;
                obj2 = objO5;
            }
            ra3 ra3Var4 = ra3Var3;
            boolean z4 = i3;
            nz9.a((x83) obj2, lu4VarK, null, j2, j, null, nx4Var, ro8.a, ra3Var4, 14155776, 36);
            if (z) {
                ra3Var4.a0(287382524);
                lu4 lu4VarD2 = r48.d(nt6.i(iu4Var, 24.0f), ((hn4) ra3Var4.j(dx5Var)).a.c, t86.a);
                b30 b30Var2 = ro3.d0;
                t70 t70Var = t70.a;
                lu4 lu4VarA = t70Var.a(lu4VarD2, b30Var2);
                sn4 sn4VarD2 = o70.d(b30Var, z4);
                int iHashCode2 = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL2 = ra3Var4.l();
                lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarA);
                ra3Var4.e0();
                if (ra3Var4.S) {
                    ra3Var4.k(x83Var2);
                } else {
                    ra3Var4.n0();
                }
                t58.e(xj1Var, ra3Var4, sn4VarD2);
                t58.e(xj1Var2, ra3Var4, qk5VarL2);
                hi0.r(iHashCode2, ra3Var4, xj1Var3, ra3Var4);
                t58.e(xj1Var4, ra3Var4, lu4VarD3);
                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var4, z4 ? 1 : 0), "system", g0a.b(t70Var.a(iu4Var, ro3.Z), 0.9f, 0.9f), ((hn4) ra3Var4.j(dx5Var)).a.d, ra3Var4, 56, 0);
                z2 = true;
                ra3Var4.p(true);
                ra3Var4.p(z4);
            } else {
                z2 = true;
                ra3Var4.a0(319408959);
                ra3Var4.p(z4);
            }
            ra3Var4.p(z2);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ch(lu4Var, z, x83Var, i, 1);
        }
    }

    public static final void b(lu4 lu4Var, y31 y31Var, x83 x83Var, List list, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        lu4 lu4VarK;
        boolean z;
        ij1 ij1Var2 = ij1Var;
        y31Var.getClass();
        k21 k21Var = y31Var.a;
        x83Var.getClass();
        list.getClass();
        ra3Var.c0(1689344098);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(y31Var) : ra3Var.h(y31Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(ij1Var2) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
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
            s86 s86VarB = t86.b(st6.j);
            iu4 iu4Var = iu4.b;
            int i3 = i2;
            lu4 lu4VarE = rk3.e(u58.b(iu4Var, false, null, null, x83Var, 15), list, s86VarB);
            float f = st6.l;
            float f2 = f / 2.0f;
            float f3 = 20.0f - f2;
            if (k21Var.R0) {
                ra3Var.a0(-40130834);
                i07 i07Var = jn4.a;
                lu4VarK = ze9.k(r48.d(s27.d(ln8.e(nt6.e(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, f3, 16.0f, f2), st6.i), s86VarB), st6.k, ((hn4) ra3Var.j(i07Var)).a.a, s86VarB).c(lu4VarE), ((hn4) ra3Var.j(i07Var)).a.D, s86VarB), 16.0f, 0.0f, 2);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-40600918);
                lu4VarK = ze9.k(ln8.e(r48.d(nt6.e(ze9.l(nt6.c(iu4Var, 1.0f), 16.0f, f3, 16.0f, f2), st6.i), ((hn4) ra3Var.j(jn4.a)).a.D, s86VarB), s86VarB).c(lu4VarE), 16.0f, 0.0f, 2);
                ra3Var.p(false);
            }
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
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            ij1Var2 = ij1Var;
            j33.r((i3 >> 12) & 14, ij1Var2, ra3Var, true);
            if (k21Var.R0) {
                ra3Var.a0(-39364948);
                i07 i07Var2 = jn4.a;
                ((hn4) ra3Var.j(i07Var2)).a.getClass();
                ((hn4) ra3Var.j(i07Var2)).a.getClass();
                String strC = p6a.c(R.string.gesture_is_start_position, ra3Var);
                long j = ((hn4) ra3Var.j(i07Var2)).a.b;
                lu4 lu4VarA = t70.a.a(r48.d(nt6.e(iu4Var, f), ((hn4) ra3Var.j(i07Var2)).a.a, t86.b(f2)), ro3.c0);
                sn4 sn4VarD2 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, lu4VarA);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, sn4VarD2);
                t58.e(xj1Var2, ra3Var, qk5VarL3);
                hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD3);
                z = true;
                nc7.b(strC, rv4.a(ze9.j(iu4Var, 16.0f, 0.0f), null, 3), j, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var2)).b.n, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                ra3Var2.p(false);
            } else {
                ra3Var2 = ra3Var;
                z = true;
                ra3Var2.a0(-38305926);
                ra3Var2.p(false);
            }
            ra3Var2.p(z);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(lu4Var, y31Var, x83Var, list, ij1Var2, i);
        }
    }

    public static final void c(p51 p51Var, q05 q05Var, ra3 ra3Var, int i) {
        p51 p51Var2;
        int i2;
        ra3Var.c0(-2058627127);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    p51Var2 = (p51) fz8.c(m26.a(p51.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                p51Var2 = p51Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(p51Var2.e, ra3Var);
            oy4 oy4VarC2 = a5a.c(p51Var2.f, ra3Var);
            oy4 oy4VarC3 = a5a.c(p51Var2.d, ra3Var);
            oy4 oy4VarC4 = a5a.c(p51Var2.c.k, ra3Var);
            oy4 oy4VarC5 = a5a.c(p51Var2.l, ra3Var);
            oy4 oy4VarC6 = a5a.c(p51Var2.j, ra3Var);
            oy4 oy4VarC7 = a5a.c(p51Var2.i, ra3Var);
            xl4.b(p51Var2.h, q05Var, ra3Var, i2 & 112);
            int i4 = 6;
            if (((mk4) oy4VarC5.getValue()).a) {
                ra3Var.a0(1639277568);
                boolean zH = ra3Var.h(q05Var);
                Object objO = ra3Var.O();
                lo8 lo8Var = wk1.a;
                if (zH || objO == lo8Var) {
                    objO = new u5(q05Var, 5);
                    ra3Var.k0(objO);
                }
                x83 x83Var = (x83) objO;
                boolean zH2 = ra3Var.h(q05Var);
                Object objO2 = ra3Var.O();
                if (zH2 || objO2 == lo8Var) {
                    objO2 = new u5(q05Var, i4);
                    ra3Var.k0(objO2);
                }
                x83 x83Var2 = (x83) objO2;
                boolean zH3 = ra3Var.h(q05Var);
                Object objO3 = ra3Var.O();
                if (zH3 || objO3 == lo8Var) {
                    objO3 = new u5(q05Var, 7);
                    ra3Var.k0(objO3);
                }
                n04 n04VarB = lb9.b(x83Var, x83Var2, (x83) objO3);
                boolean zH4 = ra3Var.h(p51Var2);
                Object objO4 = ra3Var.O();
                if (zH4 || objO4 == lo8Var) {
                    objO4 = new x41(p51Var2, 2);
                    ra3Var.k0(objO4);
                }
                s6a.b(n04VarB, (x83) objO4, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-721704071);
                ra3Var.p(false);
            }
            ((mk4) oy4VarC5.getValue()).getClass();
            g69.b(i29.c(2089274385, new kl2(q05Var, p51Var2, oy4VarC7, oy4VarC3, oy4VarC, oy4VarC2, oy4VarC4, oy4VarC6), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            p51Var2 = p51Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, p51Var2, q05Var, 11);
        }
    }

    public static final void d(int i, ra3 ra3Var) {
        boolean z;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-152249373);
        if (ra3Var2.R(i & 1, i != 0)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(nt6.q(iu4Var, 3), 87.0f);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarE);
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
            nc7.b(p6a.c(R.string.main_screen_please_click, ra3Var2), nt6.p(ze9.k(r48.d(ln8.e(nt6.e(nt6.r(iu4Var), 87.0f), t86.a(100)), p58.f(ra3Var2).D, ej9.a), 43.5f, 0.0f, 2), 2), p58.f(ra3Var2).q, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 130040);
            cs7 cs7VarD = do8.d(no8.e(R.drawable.cat_3_3, ra3Var, 6), ra3Var);
            cs7 cs7VarD2 = do8.d(no8.e(R.drawable.cat_3_2, ra3Var, 6), ra3Var);
            cs7 cs7VarD3 = do8.d(no8.e(R.drawable.cat_3_1, ra3Var, 6), ra3Var);
            float f = (st6.t * 4.0f) - 59.12f;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                z = true;
                objO = bd9.e(iu4Var, 0.0f, f, 1);
                ra3Var.k0(objO);
            } else {
                z = true;
            }
            lu4 lu4Var = (lu4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = "cat";
                ra3Var.k0("cat");
            }
            String str = (String) objO2;
            e5a.b(cs7VarD, str, lu4Var, null, null, 0.0f, new o40(5, p58.f(ra3Var).D), ra3Var, 440, 56);
            ra3Var2 = ra3Var;
            e5a.b(cs7VarD2, str, lu4Var, null, null, 0.0f, new o40(5, p58.f(ra3Var).f), ra3Var2, 440, 56);
            e5a.b(cs7VarD3, str, lu4Var, null, null, 0.0f, new o40(5, p58.f(ra3Var).f), ra3Var2, 440, 56);
            ra3Var2.p(z);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new z4(i, 17);
        }
    }

    public static final void e(final p51 p51Var, final q05 q05Var, final boolean z, final boolean z2, final boolean z3, final pg1 pg1Var, final List list, final List list2, ra3 ra3Var, final int i) {
        q05Var.getClass();
        pg1Var.getClass();
        list.getClass();
        ra3Var.c0(1150468015);
        int i2 = i | (ra3Var.h(p51Var) ? 4 : 2) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.f(list2) ? 8388608 : 4194304);
        int i3 = 0;
        boolean z4 = true;
        if (ra3Var.R(i2 & 1, (4194435 & i2) != 4194434)) {
            lu4 lu4VarC = x79.e(iu4.b, 22.0f, 0.0f, 0.0f, ra3Var, 14).c(nt6.c);
            float fH = x79.h(ra3Var) + 20.0f;
            int i4 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, fH + 64.0f + 22.0f, 7);
            z20 z20Var = ro3.i0;
            boolean z5 = ((i2 & 896) == 256) | ((29360128 & i2) == 8388608);
            if ((i2 & 14) != 4 && !ra3Var.h(p51Var)) {
                z4 = false;
            }
            boolean z6 = z5 | z4;
            Object objO = ra3Var.O();
            if (z6 || objO == wk1.a) {
                objO = new y41(z, list2, p51Var, i3);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarC, null, wf5VarD, null, z20Var, null, false, null, (z83) objO, ra3Var, 196608, 474);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(q05Var, z, z2, z3, pg1Var, list, list2, i) { // from class: z41
                public final /* synthetic */ q05 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ pg1 Z;
                public final /* synthetic */ List a0;
                public final /* synthetic */ List b0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(9);
                    r58.e(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(p51 p51Var, ra3 ra3Var, int i) {
        float fH;
        boolean z;
        ra3Var.c0(-1145117809);
        int i2 = (ra3Var.h(p51Var) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            xz2 xz2Var = nt6.c;
            if (((Configuration) ra3Var.j(id.a)).orientation == 1) {
                ra3Var.a0(-946580094);
                fH = x79.h(ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-946579247);
                ra3Var.p(false);
                fH = 0.0f;
            }
            lu4 lu4VarL = ze9.l(xz2Var, 16.0f, 0.0f, 16.0f, fH);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarL);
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
            t70 t70Var = t70.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarA = t70Var.a(nt6.q(iu4Var, 3), b30Var);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            d(0, ra3Var);
            h5a.b(ra3Var, nt6.e(iu4Var, 8.0f));
            boolean z3 = (i2 & 14) == 4 || ra3Var.h(p51Var);
            Object objO = ra3Var.O();
            if (z3 || objO == wk1.a) {
                z = false;
                objO = new x41(p51Var, 0 == true ? 1 : 0);
                ra3Var.k0(objO);
            } else {
                z = false;
            }
            a(54, (x83) objO, ra3Var, iu4Var, z);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(p51Var, i, 10);
        }
    }

    public static final kt3 g() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.Chat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 4.0f);
        bj5Var.g(16.0f);
        bj5Var.o(12.0f);
        bj5Var.h(5.17f, 16.0f);
        bj5Var.h(4.0f, 17.17f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.k(0.0f, -2.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 22.0f);
        bj5Var.i(4.0f, -4.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 4.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.z(bj5Var, 4.0f, 2.0f, 6.0f, 12.0f);
        hi0.u(bj5Var, 8.0f, 2.0f, 6.0f, 14.0f);
        bj5Var.o(-2.0f);
        bj5Var.c();
        bj5Var.j(6.0f, 9.0f);
        bj5Var.g(12.0f);
        bj5Var.o(2.0f);
        hi0.A(bj5Var, 6.0f, 11.0f, 6.0f, 9.0f);
        hi0.B(bj5Var, 6.0f, 6.0f, 12.0f, 2.0f);
        hi0.A(bj5Var, 6.0f, 8.0f, 6.0f, 6.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 h() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Update", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(11.0f, 8.75f, 3.68f);
        bj5VarI.e(0.0f, 0.35f, 0.19f, 0.68f, 0.49f, 0.86f);
        bj5VarI.i(3.12f, 1.85f);
        bj5VarI.e(0.36f, 0.21f, 0.82f, 0.09f, 1.03f, -0.26f);
        bj5VarI.e(0.21f, -0.36f, 0.1f, -0.82f, -0.26f, -1.03f);
        bj5VarI.i(-2.87f, -1.71f);
        bj5VarI.o(-3.4f);
        bj5VarI.d(12.5f, 8.34f, 12.16f, 8.0f, 11.75f, 8.0f);
        bj5VarI.l(11.0f, 8.34f, 11.0f, 8.75f);
        bj5VarI.c();
        bj5VarI.j(21.0f, 9.5f);
        bj5VarI.n(4.21f);
        bj5VarI.e(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        bj5VarI.i(-1.78f, 1.78f);
        bj5VarI.e(-1.81f, -1.81f, -4.39f, -2.85f, -7.21f, -2.6f);
        bj5VarI.e(-4.19f, 0.38f, -7.64f, 3.75f, -8.1f, 7.94f);
        bj5VarI.d(2.46f, 16.4f, 6.69f, 21.0f, 12.0f, 21.0f);
        bj5VarI.e(4.59f, 0.0f, 8.38f, -3.44f, 8.93f, -7.88f);
        bj5VarI.e(0.07f, -0.6f, -0.4f, -1.12f, -1.0f, -1.12f);
        bj5VarI.e(-0.5f, 0.0f, -0.92f, 0.37f, -0.98f, 0.86f);
        bj5VarI.e(-0.43f, 3.49f, -3.44f, 6.19f, -7.05f, 6.14f);
        bj5VarI.e(-3.71f, -0.05f, -6.84f, -3.18f, -6.9f, -6.9f);
        bj5VarI.d(4.94f, 8.2f, 8.11f, 5.0f, 12.0f, 5.0f);
        bj5VarI.e(1.93f, 0.0f, 3.68f, 0.79f, 4.95f, 2.05f);
        bj5VarI.i(-2.09f, 2.09f);
        bj5VarI.d(14.54f, 9.46f, 14.76f, 10.0f, 15.21f, 10.0f);
        bj5VarI.g(5.29f);
        bj5VarI.d(20.78f, 10.0f, 21.0f, 9.78f, 21.0f, 9.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static void i(float[] fArr, float f) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void j(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }
}
