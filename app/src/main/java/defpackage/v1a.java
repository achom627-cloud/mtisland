package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v1a {
    public static kt3 a;

    /* JADX WARN: Code duplicated, block: B:83:0x02ee  */
    public static final void a(final int i, final boolean z, final boolean z2, z83 z83Var, ra3 ra3Var, final int i2) {
        lo8 lo8Var;
        boolean zH;
        Object objO;
        final z83 z83Var2 = z83Var;
        ra3 ra3Var2 = ra3Var;
        z83Var2.getClass();
        ra3Var2.c0(2086704048);
        int i3 = (ra3Var2.d(i) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.g(z2) ? 256 : 128;
        }
        int i4 = i3 | (ra3Var2.h(z83Var2) ? 2048 : 1024);
        if (ra3Var2.R(i4 & 1, (i4 & 1171) != 1170)) {
            dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z3 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z3) {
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
            lu4 lu4VarP = nt6.p(nt6.c(ze9.m(iu4Var, 16.0f, 22.0f, 16.0f, 0.0f, 8), 1.0f), 3);
            int i5 = st6.a;
            lu4 lu4VarE = ln8.e(nt6.f(lu4VarP, 72.0f, Float.NaN), t86.a(100));
            i07 i07Var = jn4.a;
            lu4 lu4VarD2 = r48.d(lu4VarE, ((hn4) ra3Var2.j(i07Var)).a.c, ej9.a);
            boolean zH2 = ra3Var2.h(dt7Var);
            Object objO2 = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (zH2 || objO2 == lo8Var2) {
                objO2 = new a51(dt7Var, 9);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarK = x79.k(lu4VarD2, (x83) objO2);
            int i6 = i4 & 7168;
            boolean zH3 = ((i4 & 896) == 256) | ra3Var2.h(dt7Var) | (i6 == 2048);
            Object objO3 = ra3Var2.O();
            if (zH3 || objO3 == lo8Var2) {
                objO3 = new yv2(dt7Var, z83Var2, z2, 1);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarM = ze9.m(u58.b(lu4VarK, false, null, null, (x83) objO3, 15), 32.0f, 0.0f, 20.0f, 0.0f, 10);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            float f = 1.0f;
            lu4 lu4VarM2 = ze9.m(j33.e(ra3Var2, lu4VarD3, xj1Var4, 1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
            if (z) {
                float f2 = gn1.a;
            } else {
                float f3 = gn1.a;
                f = 0.5f;
            }
            nc7.b(p6a.c(i, ra3Var2), nt6.p(s1a.a(lu4VarM2, f), 2), ((hn4) ra3Var2.j(i07Var)).a.d, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            if (z) {
                ra3Var2.a0(-478025076);
                boolean zH4 = ra3Var2.h(dt7Var) | (i6 == 2048);
                Object objO4 = ra3Var2.O();
                if (zH4) {
                    lo8Var = lo8Var2;
                } else {
                    lo8Var = lo8Var2;
                    if (objO4 != lo8Var) {
                        z83Var2 = z83Var;
                    }
                    z83 z83Var3 = (z83) objO4;
                    zH = ra3Var2.h(dt7Var);
                    objO = ra3Var2.O();
                    if (zH || objO == lo8Var) {
                        objO = new a51(dt7Var, 10);
                        ra3Var2.k0(objO);
                    }
                    et9.a(z2, z83Var3, x79.k(iu4Var, (x83) objO), i29.c(-687399506, new io2(3, z2), ra3Var2), false, null, ra3Var2, ((i4 >> 6) & 14) | 3072);
                    ra3Var2.p(false);
                }
                z83Var2 = z83Var;
                objO4 = new gl2(z83Var2, dt7Var, 2);
                ra3Var2.k0(objO4);
                z83 z83Var4 = (z83) objO4;
                zH = ra3Var2.h(dt7Var);
                objO = ra3Var2.O();
                if (zH) {
                    objO = new a51(dt7Var, 10);
                    ra3Var2.k0(objO);
                } else {
                    objO = new a51(dt7Var, 10);
                    ra3Var2.k0(objO);
                }
                et9.a(z2, z83Var4, x79.k(iu4Var, (x83) objO), i29.c(-687399506, new io2(3, z2), ra3Var2), false, null, ra3Var2, ((i4 >> 6) & 14) | 3072);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-478608124);
                lu4 lu4VarD4 = r48.d(nt6.i(iu4Var, 24.0f), ((hn4) ra3Var2.j(i07Var)).a.f, t86.a);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarD4);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD);
                t58.e(xj1Var2, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD5);
                uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var2, 0), "system", g0a.b(t70.a.a(iu4Var, ro3.Z), 0.9f, 0.9f), ((hn4) ra3Var2.j(i07Var)).a.g, ra3Var2, 56, 0);
                ra3Var2.p(true);
                ra3Var2.p(false);
                z83Var2 = z83Var;
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: yc3
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v1a.a(i, z, z2, z83Var2, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final boolean b(nk6 nk6Var) {
        yk6 yk6Var = wk6.s;
        hy4 hy4Var = nk6Var.U;
        Object objG = hy4Var.g(yk6Var);
        if (objG == null) {
            objG = null;
        }
        if (oz3.d(objG, ro3.k0)) {
            return false;
        }
        return hy4Var.b(mk6.g) || hy4Var.b(mk6.h);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SensorDoor", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 4.0f);
        bj5Var.o(16.0f);
        bj5Var.f(6.0f);
        bj5Var.n(4.0f);
        bj5Var.f(18.0f);
        bj5Var.j(18.0f, 2.0f);
        bj5Var.f(6.0f);
        bj5Var.d(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
        bj5Var.o(18.0f);
        bj5Var.g(16.0f);
        bj5Var.n(4.0f);
        bj5Var.d(20.0f, 2.9f, 19.1f, 2.0f, 18.0f, 2.0f);
        hi0.z(bj5Var, 18.0f, 2.0f, 15.5f, 10.5f);
        bj5Var.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5Var.m(0.67f, 1.5f, 1.5f, 1.5f);
        bj5Var.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5Var.l(16.33f, 10.5f, 15.5f, 10.5f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
