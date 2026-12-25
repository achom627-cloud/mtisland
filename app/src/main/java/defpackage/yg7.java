package defpackage;

import android.content.res.Configuration;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yg7 {
    public static final er3 a = er3.v0;
    public static final float b = 76.0f;
    public static final float c = 32.0f;

    public static final void a(lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-231426241);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(x83Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            lu4 lu4VarI = nt6.i(lu4Var, 34.0f);
            s86 s86Var = t86.a;
            lu4 lu4VarE = ln8.e(lu4VarI, s86Var);
            i07 i07Var = jn4.a;
            lu4 lu4VarB = u58.b(r48.d(lu4VarE, ((hn4) ra3Var.j(i07Var)).a.H, s86Var), false, null, new y76(0), x83Var, 11);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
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
            uq3.a(no8.e(R.drawable.ic_close_2, ra3Var, 6), p6a.c(R.string.accessibility_close_dialog, ra3Var), nt6.i(iu4.b, 22.0f), ((hn4) ra3Var.j(i07Var)).a.s, ra3Var, 384, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h31(i, 3, x83Var, lu4Var);
        }
    }

    public static final void b(int i, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(-1824507405);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = pk4.a(0.0f);
                ra3Var.k0(objO);
            }
            lj ljVar = (lj) objO;
            boolean zH = ra3Var.h(ljVar);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj) {
                objO2 = new qh5(ljVar, null, 18);
                ra3Var.k0(objO2);
            }
            f79.c((n93) objO2, ra3Var, mm7.a);
            bu1 bu1VarB = wd5.b(a, ra3Var, 6);
            float f = b;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarI = nt6.i(iu4Var, f);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarI);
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
            lu4 lu4VarB = t70.a.b(iu4Var);
            boolean zH2 = ra3Var.h(ljVar);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == obj) {
                objO3 = new wq(ljVar, 7);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB2 = j89.b(lu4VarB, (z83) objO3);
            dx5 dx5Var = jn4.a;
            o70.a(r48.d(lu4VarB2, ((hn4) ra3Var.j(dx5Var)).a.c, bu1VarB), ra3Var, 0);
            kt3 kt3VarE = no8.e(i, ra3Var, ((i3 << 3) & 112) | 6);
            long j = ((hn4) ra3Var.j(dx5Var)).a.d;
            lu4 lu4VarI2 = nt6.i(iu4Var, c);
            boolean zH3 = ra3Var.h(ljVar);
            Object objO4 = ra3Var.O();
            if (zH3 || objO4 == obj) {
                objO4 = new wq(ljVar, 8);
                ra3Var.k0(objO4);
            }
            uq3.a(kt3VarE, null, j89.b(lu4VarI2, (z83) objO4), j, ra3Var, 48, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hn6(i, i2, 1);
        }
    }

    public static final void c(int i, int i2, x83 x83Var, ra3 ra3Var, int i3) {
        ra3Var.c0(1568626393);
        int i4 = (ra3Var.d(i) ? 32 : 16) | i3 | (ra3Var.d(i2) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i4 & 1, (i4 & 1171) != 1170)) {
            ra3Var.W();
            if ((i3 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            d(i, i4 & 7294, x83Var, ra3Var, p6a.c(i2, ra3Var));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d60(i, i2, x83Var, i3);
        }
    }

    public static final void d(int i, int i2, x83 x83Var, ra3 ra3Var, String str) {
        int i3;
        boolean z;
        x83 x83Var2;
        x83 x83Var3 = x83Var;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        str.getClass();
        ra3Var2.c0(1603245588);
        int i4 = i2 & 6;
        iu4 iu4Var = iu4.b;
        if (i4 == 0) {
            i3 = (ra3Var2.f(iu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var2.h(x83Var3) ? 2048 : 1024;
        }
        int i5 = i3 | 24576;
        if (ra3Var2.R(i5 & 1, (i5 & 9363) != 9362)) {
            i07 i07Var = jn4.a;
            hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), n63.a0, null, 0L, jaa.f(20), null, null, vc4.c, 10354681);
            float f = et1.c;
            Configuration configuration = (Configuration) ra3Var2.j(id.a);
            boolean z2 = ((float) configuration.screenHeightDp) / ((dc2) ra3Var2.j(ol1.h)).o() < 680.0f;
            int i6 = configuration.orientation;
            js jsVar = i18.c;
            e04 e04Var = u64.M0;
            if (i6 != 1 || z2) {
                ra3Var2.a0(-1174217690);
                hh1 hh1VarA = gh1.a(jsVar, ro3.h0, ra3Var2, 0);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, hh1VarA);
                t58.e(xj1Var3, ra3Var2, qk5VarL);
                hi0.r(iHashCode, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD);
                f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, iu4Var);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, f96VarA);
                t58.e(xj1Var3, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var2, ra3Var2);
                int i7 = i5 >> 6;
                x83Var3 = x83Var;
                nc7.b(str, nt6.p(ze9.l(nt6.f(j33.e(ra3Var2, lu4VarD2, xj1Var, 1.0f, true), et1.d, Float.NaN), f + 4.0f, 8.0f, 4.0f, 8.0f), 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 2, 0, et1.a(ra3Var2), ra3Var2, i7 & 14, 24576, 113656);
                ra3Var2 = ra3Var2;
                if (x83Var3 != null) {
                    ra3Var2.a0(904234024);
                    a(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), x83Var3, ra3Var2, i7 & 112);
                    z = false;
                } else {
                    z = false;
                    ra3Var2.a0(-2033455783);
                }
                ra3Var2.p(z);
                ra3Var2.p(true);
                ra3Var2.a0(1164825309);
                ra3Var2.p(z);
                ra3Var2.p(true);
                ra3Var2.p(z);
            } else {
                ra3Var2.a0(-1174173616);
                lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                b30 b30Var = ro3.V;
                sn4 sn4VarD = o70.d(b30Var, false);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarC);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD);
                t58.e(xj1Var3, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD3);
                b30 b30Var2 = ro3.Z;
                t70 t70Var = t70.a;
                lu4 lu4VarC2 = nt6.c(ze9.l(t70Var.a(iu4Var, b30Var2), f, 14.0f + f, f, 22.0f), 1.0f);
                hh1 hh1VarA2 = gh1.a(jsVar, ro3.i0, ra3Var2, 48);
                int iHashCode4 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL4 = ra3Var2.l();
                lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarC2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, hh1VarA2);
                t58.e(xj1Var3, ra3Var2, qk5VarL4);
                hi0.r(iHashCode4, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var, ra3Var2, lu4VarD4);
                b(i, ra3Var2, (i5 >> 3) & 14);
                int i8 = i5 >> 6;
                nc7.b(str, ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, 22.0f, 16.0f, 0.0f, 8), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.c0, null, 0L, new z87(3), 0L, 0, false, 0, 0, et1.a(ra3Var2), ra3Var2, (i8 & 14) | 1572864, 0, 129976);
                ra3Var2 = ra3Var2;
                ra3Var2.a0(587356270);
                ra3Var2.p(false);
                ra3Var2.p(true);
                if (x83Var != null) {
                    ra3Var2.a0(1394397909);
                    x83Var2 = x83Var;
                    a(ze9.m(t70Var.a(iu4Var, b30Var), 14.0f, 14.0f, 0.0f, 0.0f, 12), x83Var2, ra3Var2, i8 & 112);
                    ra3Var2.p(false);
                } else {
                    x83Var2 = x83Var;
                    ra3Var2.a0(276838084);
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.p(false);
                x83Var3 = x83Var2;
            }
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new dn6(i, i2, x83Var3, str);
        }
    }
}
