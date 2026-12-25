package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class op1 {
    public static final lp1 a;

    static {
        ql1 ql1Var = pg.a;
        long j = ef1.e;
        long j2 = ef1.b;
        a = new lp1(j, j2, j2, ef1.b(0.38f, j2), ef1.b(0.38f, j2));
    }

    public static final void a(lp1 lp1Var, lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4Var2;
        ra3Var.c0(-527864079);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lp1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            a30 a30Var = np1.a;
            lu4Var2 = lu4Var;
            lu4 lu4VarD = ak9.d(ze9.k(j99.d(r48.d(z2a.c(lu4Var2, 3.0f, t86.b(4.0f), 0L, 28), lp1Var.a, ej9.a)), 0.0f, np1.d, 1), ak9.c(ra3Var));
            int i3 = (i2 << 3) & 7168;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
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
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            ij1Var.h(ih1.a, ra3Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            ra3Var.p(true);
        } else {
            lu4Var2 = lu4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 6, lp1Var, lu4Var2, ij1Var);
        }
    }

    public static final void b(lu4 lu4Var, lp1 lp1Var, z83 z83Var, ra3 ra3Var, int i, int i2) {
        int i3;
        int i4;
        ra3Var.c0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (ra3Var.f(lp1Var) ? 32 : 16);
        }
        int i7 = i4 | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                lu4Var = iu4.b;
            }
            if (i6 != 0) {
                lp1Var = a;
            }
            a(lp1Var, lu4Var, i29.c(-250345048, new d71(15, z83Var, lp1Var), ra3Var), ra3Var, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            ra3Var.U();
        }
        lu4 lu4Var2 = lu4Var;
        lp1 lp1Var2 = lp1Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(lu4Var2, lp1Var2, z83Var, i, i2);
        }
    }

    public static final void c(String str, boolean z, lp1 lp1Var, lu4 lu4Var, o93 o93Var, x83 x83Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.f(lp1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.f(lu4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var2.h(o93Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i3 = i2;
        if (ra3Var2.R(i3 & 1, (74899 & i3) != 74898)) {
            a30 a30Var = np1.a;
            float f = np1.c;
            ls lsVar = new ls(f, true, new ev2(2));
            boolean z2 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object objO = ra3Var2.O();
            if (z2 || objO == wk1.a) {
                objO = new i71(z, x83Var, 2);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarK = ze9.k(nt6.l(nt6.c(u58.b(lu4Var, z, str, null, (x83) objO, 12), 1.0f), 112.0f, 48.0f, 280.0f, 48.0f), f, 0.0f, 2);
            f96 f96VarA = e96.a(lsVar, a30Var, ra3Var2, 54);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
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
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            if (o93Var == null) {
                ra3Var2.a0(-1597947094);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1597947093);
                float f2 = np1.e;
                lu4 lu4VarH = nt6.h(iu4.b, f2, 0.0f, f2, f2, 2);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarH);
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
                o93Var.h(new ef1(z ? lp1Var.c : lp1Var.e), ra3Var2, 0);
                ra3Var2.p(true);
                ra3Var2.p(false);
            }
            long j = z ? lp1Var.b : lp1Var.d;
            i5a.a(str, new k74(1.0f, true), new hd7(j, np1.h, np1.i, null, np1.k, np1.b, np1.j, null, 0, 16613240), 0, false, 1, 0, null, ra3Var2, (i3 & 14) | 1572864, 952);
            ra3Var2 = ra3Var2;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(str, z, lp1Var, lu4Var, o93Var, x83Var, i);
        }
    }
}
