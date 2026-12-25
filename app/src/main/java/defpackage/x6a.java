package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x6a {
    public static final void a(int i, dx2 dx2Var, int i2, oy4 oy4Var, sq1 sq1Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2 = ra3Var;
        dx2Var.getClass();
        oy4Var.getClass();
        sq1Var.getClass();
        mo6 mo6Var = sq1Var.U;
        ra3Var2.c0(-471910532);
        int i4 = i3 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.d(i2) ? 256 : 128);
        if (ra3Var2.R(i4 & 1, (i4 & 9363) != 9362)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            boolean zD = j89.d(ra3Var2);
            boolean zH = ra3Var2.h(dt7Var);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new ga5(19, dt7Var, oy4Var);
                ra3Var2.k0(objO);
            }
            x83 x83Var = (x83) objO;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.f(ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, sq1Var == sq1.V ? 0.0f : 2.0f, 16.0f, 0.0f, 8), st6.n, Float.NaN), mo6Var);
            boolean zH2 = ra3Var2.h(dt7Var);
            Object objO2 = ra3Var2.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new a51(dt7Var, 17);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarK = x79.k(lu4VarE, (x83) objO2);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = hi0.e(ra3Var2);
            }
            lu4 lu4VarA = u58.a(lu4VarK, (nx4) objO3, v76VarA, false, null, x83Var, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarL = ze9.l(r48.d(lu4VarA, ((hn4) ra3Var2.j(i07Var)).a.I, mo6Var), 16.0f, 16.0f, 8.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarL);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            s4a.b(iu4Var, dx2Var.c(zD), dx2Var.a(zD), i, ra3Var2, ((i4 << 9) & 7168) | 6);
            nc7.b(p6a.c(i2, ra3Var2), ze9.k(hi0.c(1.0f, nt6.p(iu4Var, 3), true), 16.0f, 0.0f, 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
            boolean zF = ra3Var2.f(x83Var);
            Object objO4 = ra3Var2.O();
            if (zF || objO4 == lo8Var) {
                objO4 = new cq0(8, x83Var);
                ra3Var2.k0(objO4);
            }
            z83 z83Var = (z83) objO4;
            boolean zH3 = ra3Var2.h(dt7Var);
            Object objO5 = ra3Var2.O();
            if (zH3 || objO5 == lo8Var) {
                objO5 = new a51(dt7Var, 18);
                ra3Var2.k0(objO5);
            }
            f68.a(zBooleanValue, z83Var, x79.k(iu4Var, (x83) objO5), false, null, ra3Var2, 0, 56);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(i, dx2Var, i2, oy4Var, sq1Var, i3);
        }
    }

    public static final void b(int i, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(986347543);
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
            i3 |= ra3Var2.h(ij1Var) ? 256 : 128;
        }
        if (ra3Var2.R(i3 & 1, (i3 & 147) != 146)) {
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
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
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.p(j33.e(ra3Var2, lu4VarD, m7a.Y, 1.0f, true), 3), 24.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(i, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            j33.r((i3 >> 6) & 14, ij1Var, ra3Var2, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new d60(i, i2, ij1Var);
        }
    }

    public static final void c(int i, int i2, boolean z, x83 x83Var, q93 q93Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2;
        q93Var.getClass();
        ra3Var.c0(253669943);
        int i4 = (ra3Var.g(z) ? 256 : 128) | i3 | (ra3Var.h(q93Var) ? 16384 : 8192);
        if (ra3Var.R(i4 & 1, (i4 & 9345) != 9344)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new v07(1, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1066852930, new j8(z, x83Var, q93Var, 11), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new lr0(i, i2, z, x83Var, q93Var, i3);
        }
    }

    public static final ll6 d(i14 i14Var, ob0 ob0Var, pj7 pj7Var) {
        t82 t82Var;
        Iterator h24Var;
        ob0Var.getClass();
        gb0 gb0Var = new gb0(ob0Var, null);
        p34 p34VarE = d2a.e(i14Var.b, t7a.a(pj7Var));
        o83 o83Var = new o83();
        o83Var.U = new ea1(gb0Var, fa1.a);
        c06 c06Var = new c06(o83Var, new char[16384], i14Var.a);
        if (c06Var.w() == 8) {
            c06Var.h((byte) 8);
            t82Var = t82.V;
        } else {
            t82Var = t82.U;
        }
        int iOrdinal = t82Var.ordinal();
        if (iOrdinal == 0) {
            h24Var = new h24(i14Var, c06Var, p34VarE);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    ev2.m();
                    return null;
                }
                ev2.r("AbstractJsonLexer.determineFormat must be called beforehand.");
                return null;
            }
            h24Var = new g24(i14Var, c06Var, p34VarE);
        }
        return new hn1(new v24(h24Var, 0));
    }
}
