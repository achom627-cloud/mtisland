package defpackage;

import android.content.res.Configuration;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs9 {
    public static Boolean a;

    public static final void a(s70 s70Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        s70Var.getClass();
        ra3Var.c0(1640042247);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(s70Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var2 = ra3Var;
            b7a.a(s70Var.b(iu4.b), null, i29.c(-526756387, new kn6(ij1Var, i3), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, s70Var, ij1Var, 14);
        }
    }

    public static final void b(int i, ArrayList arrayList, z83 z83Var, x83 x83Var, lu4 lu4Var, ra3 ra3Var, int i2) {
        float fH;
        ra3Var.c0(735811468);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.f(arrayList) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024) | (ra3Var.f(lu4Var) ? 16384 : 8192);
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = ((Configuration) ra3Var.j(id.a)).orientation == 1;
            lu4 lu4VarC = nt6.c(lu4Var, 1.0f);
            if (z) {
                ra3Var.a0(-1554770945);
                fH = x79.h(ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1554770098);
                ra3Var.p(false);
                fH = 0.0f;
            }
            lu4 lu4VarM = ze9.m(lu4VarC, 0.0f, 0.0f, 0.0f, 20.0f + fH, 7);
            f96 f96VarA = e96.a(i18.d, ro3.e0, ra3Var, 6);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            x83 x83Var2 = u64.M0;
            if (z2) {
                ra3Var.k(x83Var2);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            int i4 = st6.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarR = nt6.r(ze9.k(nt6.e(iu4Var, 64.0f), 16.0f, 0.0f, 2));
            f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarR);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            gt9.b(ze9.m(nt6.k(iu4Var, 216.0f, 64.0f), 0.0f, 0.0f, 16.0f, 0.0f, 11), arrayList, i, new ra4(null, null, null, new ef1(((hn4) ra3Var.j(jn4.a)).a.H), new ch2(32.0f), new ch2(8.0f), new ch2(0.0f), false, 295), false, false, false, z83Var, ra3Var, (i3 & 112) | ((i3 << 6) & 896) | ((i3 << 15) & 29360128), 112);
            String strC = p6a.c(R.string.accessibility_save, ra3Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new bq5(strC, 3);
                ra3Var.k0(objO);
            }
            cl8.a(pk6.b(iu4Var, false, (z83) objO), x83Var, ra3Var, (i3 >> 6) & 112);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(i, arrayList, z83Var, x83Var, lu4Var, i2);
        }
    }

    public static final void c(List list, m85 m85Var, q05 q05Var, ra3 ra3Var, int i) {
        list.getClass();
        q05Var.getClass();
        ra3Var.c0(-39968914);
        int i2 = 16;
        int i3 = i | (ra3Var.f(list) ? 32 : 16) | (ra3Var.h(m85Var) ? 256 : 128) | (ra3Var.h(q05Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            xl4.b(m85Var.i, q05Var, ra3Var, (i3 >> 6) & 112);
            int iA = m85Var.k.a();
            boolean z = iA != 0;
            boolean z2 = (i3 & 896) == 256 || ra3Var.h(m85Var);
            Object objO = ra3Var.O();
            if (z2 || objO == wk1.a) {
                objO = new t21(m85Var, i2);
                ra3Var.k0(objO);
            }
            j79.a(z, null, (x83) objO, ra3Var, 0, 2);
            xz2 xz2Var = nt6.c;
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, xz2Var);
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
            t58.e(xj1Var4, ra3Var, lu4VarD);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, xz2Var);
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
            ln4.b(Integer.valueOf(iA), xz2Var, new g1(28), null, "settings_page", null, i29.c(125859944, new in6(1, list), ra3Var), ra3Var, 1597488, 40);
            ra3Var.p(true);
            a(t70.a, i29.c(-1293191787, new ug6(iA, 1, list, m85Var, q05Var), ra3Var), ra3Var, 54);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new d85(list, m85Var, q05Var, i);
        }
    }

    public static final void d(List list, u10 u10Var, q05 q05Var, ra3 ra3Var, int i) {
        int i2;
        u10Var.getClass();
        q05Var.getClass();
        ra3Var.c0(1279680039);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(list) : ra3Var.h(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(u10Var) : ra3Var.h(u10Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(q05Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            oy4 oy4VarC = a5a.c(u10Var.o, ra3Var);
            oy4 oy4VarC2 = a5a.c(u10Var.p, ra3Var);
            oy4 oy4VarC3 = a5a.c(u10Var.h, ra3Var);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            Object objO = ra3Var.O();
            rp1 rp1Var = null;
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            int i4 = i2 & 112;
            boolean z = i4 == 32 || ((i2 & 64) != 0 && ra3Var.h(u10Var));
            Object objO2 = ra3Var.O();
            if (z || objO2 == lo8Var) {
                objO2 = new zx5(u10Var, oy4Var, rp1Var, 9);
                ra3Var.k0(objO2);
            }
            mm7 mm7Var = mm7.a;
            f79.c((n93) objO2, ra3Var, mm7Var);
            xl4.b(u10Var.r, q05Var, ra3Var, (i2 >> 3) & 112);
            boolean z2 = ((Number) oy4VarC3.getValue()).intValue() != 0;
            boolean z3 = i4 == 32 || ((i2 & 64) != 0 && ra3Var.h(u10Var));
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new ls4(u10Var, i3);
                ra3Var.k0(objO3);
            }
            int i5 = i2;
            j79.a(z2, null, (x83) objO3, ra3Var, 0, 2);
            boolean zG = (i4 == 32 || ((i5 & 64) != 0 && ra3Var.h(u10Var))) | ra3Var.g(zBooleanValue);
            Object objO4 = ra3Var.O();
            if (zG || objO4 == lo8Var) {
                objO4 = new n10(u10Var, zBooleanValue, null, i3);
                ra3Var.k0(objO4);
            }
            f79.c((n93) objO4, ra3Var, mm7Var);
            boolean zH = ra3Var.h(q05Var) | (i4 == 32 || ((i5 & 64) != 0 && ra3Var.h(u10Var)));
            Object objO5 = ra3Var.O();
            if (zH || objO5 == lo8Var) {
                objO5 = new ga5(10, q05Var, u10Var);
                ra3Var.k0(objO5);
            }
            xq7.c((x83) objO5, ra3Var, 0);
            i69.a(((n31) oy4VarC.getValue()).f, 0, i29.c(-1766289127, new si3(oy4VarC2, oy4VarC3, u10Var, q05Var, oy4VarC, list, oy4Var), ra3Var), ra3Var, 384);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 18, list, u10Var, q05Var);
        }
    }

    public static final void e(s70 s70Var, boolean z, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        float fH;
        ra3Var.c0(-984028043);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(s70Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = ((Configuration) ra3Var.j(id.a)).orientation == 1;
            int i3 = st6.a;
            if (z2) {
                ra3Var.a0(-758136280);
                fH = x79.h(ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-758135433);
                ra3Var.p(false);
                fH = 0.0f;
            }
            lu4 lu4VarM = ze9.m(s70Var.a(iu4.b, ro3.c0), 0.0f, 0.0f, 0.0f, 96.0f + fH, 7);
            ys2 ys2VarE = ts2.e(u2a.f(160, 0, null, 6), 2);
            xy6 xy6VarE = u2a.e(0.7f, 400.0f, null, 4);
            Object objO = ra3Var.O();
            int i4 = 24;
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new g1(i4);
                ra3Var.k0(objO);
            }
            ys2 ys2VarA = ys2VarE.a(ts2.m(xy6VarE, (z83) objO)).a(ts2.h(u2a.e(0.6f, 400.0f, null, 4), 0.8f, 4));
            zw2 zw2VarG = ts2.g(u2a.f(140, 0, null, 6), 2);
            lj7 lj7VarF = u2a.f(180, 0, null, 6);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new g1(i4);
                ra3Var.k0(objO2);
            }
            do4.d(z, lu4VarM, ys2VarA, zw2VarG.a(new zw2(new ei7((by2) null, new tt6(lj7VarF, new ss2(3, (z83) objO2)), (o81) null, (lb6) null, (LinkedHashMap) null, 125))).a(ts2.i(u2a.f(160, 0, null, 6), 0.9f, 4)), null, i29.c(-1180170419, new kq0(8, x83Var), ra3Var), ra3Var, ((i2 >> 3) & 14) | 200064, 16);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(s70Var, z, x83Var, i, 7);
        }
    }

    public abstract void f(Throwable th);

    public abstract void g(gh5 gh5Var);
}
