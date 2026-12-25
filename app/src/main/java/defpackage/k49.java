package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k49 {
    public static final ij1 a = new ij1(-1881616267, false, new uj1(21));
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:53:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void a(int i, boolean z, x83 x83Var, x83 x83Var2, o93 o93Var, ra3 ra3Var, int i2, int i3) {
        o93 o93Var2;
        boolean z2;
        o93 o93Var3;
        m16 m16VarT;
        boolean z3;
        Object objO;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-1443140352);
        int i4 = (ra3Var2.d(i) ? 4 : 2) | i2 | (ra3Var2.h(x83Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var2.h(x83Var2) ? 16384 : 8192;
        }
        int i5 = i3 & 32;
        if (i5 == 0) {
            if ((196608 & i2) == 0) {
                o93Var2 = o93Var;
                i4 |= ra3Var2.h(o93Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            if ((74771 & i4) != 74770) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var2.R(i4 & 1, z2)) {
                if (i5 != 0) {
                    o93Var2 = sp8.a;
                }
                iu4 iu4Var = iu4.b;
                lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                int i6 = st6.a;
                lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                f96 f96VarA = e96.a(i18.d, ro3.f0, ra3Var2, 54);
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
                t58.e(m7a.Y, ra3Var2, lu4VarD);
                lu4 lu4VarM = ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14);
                h96 h96Var = h96.a;
                lu4 lu4VarA = h96Var.a(lu4VarM);
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO = ra3Var2.O();
                if (z3 || objO == wk1.a) {
                    objO = new s1(19, x83Var);
                    ra3Var2.k0(objO);
                }
                kk8.a(lu4VarA, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
                lu4 lu4VarP = nt6.p(ze9.m(nt6.b(g96.b(nt6.c(iu4Var, 1.0f), 1.0f), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                String strC = p6a.c(i, ra3Var2);
                i07 i07Var = jn4.a;
                o93 o93Var4 = o93Var2;
                nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
                ra3Var2 = ra3Var;
                o93Var4.h(h96Var, ra3Var2, Integer.valueOf(((i4 >> 12) & 112) | 6));
                do4.e(z, null, mn1.s, mn1.t, null, i29.c(1376684356, new kq0(1, x83Var2), ra3Var2), ra3Var2, 1572918, 18);
                ra3Var2.p(true);
                o93Var3 = o93Var4;
            } else {
                ra3Var2.U();
                o93Var3 = o93Var2;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new xn1(i, z, x83Var, x83Var2, o93Var3, i2, i3);
            }
        }
        i4 |= 196608;
        o93Var2 = o93Var;
        if ((74771 & i4) != 74770) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var2.R(i4 & 1, z2)) {
            if (i5 != 0) {
                o93Var2 = sp8.a;
            }
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarC2 = nt6.c(iu4Var2, 1.0f);
            int i7 = st6.a;
            lu4 lu4VarE2 = nt6.e(lu4VarC2, 56.0f);
            f96 f96VarA2 = e96.a(i18.d, ro3.f0, ra3Var2, 54);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE2);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA2);
            t58.e(m7a.Z, ra3Var2, qk5VarL2);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(iu4Var2, 24.0f, 0.0f, 0.0f, 0.0f, 14);
            h96 h96Var2 = h96.a;
            lu4 lu4VarA2 = h96Var2.a(lu4VarM2);
            if ((i4 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO = ra3Var2.O();
            if (z3) {
                objO = new s1(19, x83Var);
                ra3Var2.k0(objO);
            } else {
                objO = new s1(19, x83Var);
                ra3Var2.k0(objO);
            }
            kk8.a(lu4VarA2, R.drawable.ic_arrow_back, (x83) objO, ra3Var2, 0);
            lu4 lu4VarP2 = nt6.p(ze9.m(nt6.b(g96.b(nt6.c(iu4Var2, 1.0f), 1.0f), 1.0f), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC2 = p6a.c(i, ra3Var2);
            i07 i07Var2 = jn4.a;
            o93 o93Var5 = o93Var2;
            nc7.b(strC2, lu4VarP2, ((hn4) ra3Var2.j(i07Var2)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var2)).b.g, ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            o93Var5.h(h96Var2, ra3Var2, Integer.valueOf(((i4 >> 12) & 112) | 6));
            do4.e(z, null, mn1.s, mn1.t, null, i29.c(1376684356, new kq0(1, x83Var2), ra3Var2), ra3Var2, 1572918, 18);
            ra3Var2.p(true);
            o93Var3 = o93Var5;
        } else {
            ra3Var2.U();
            o93Var3 = o93Var2;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xn1(i, z, x83Var, x83Var2, o93Var3, i2, i3);
        }
    }

    public static final ku4 b(ob2 ob2Var, int i) {
        ku4 ku4Var = ((ku4) ob2Var).U.Z;
        if (ku4Var == null || (ku4Var.X & i) == 0) {
            return null;
        }
        while (ku4Var != null) {
            int i2 = ku4Var.W;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return ku4Var;
            }
            ku4Var = ku4Var.Z;
        }
        return null;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Widgets", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(16.66f, 4.52f, 2.83f, 2.83f);
        bj5VarW.i(-2.83f, 2.83f);
        bj5VarW.i(-2.83f, -2.83f);
        bj5VarW.i(2.83f, -2.83f);
        bj5VarW.j(9.0f, 5.0f);
        bj5VarW.o(4.0f);
        bj5VarW.h(5.0f, 9.0f);
        bj5VarW.h(5.0f, 5.0f);
        bj5VarW.g(4.0f);
        bj5VarW.k(10.0f, 10.0f);
        bj5VarW.o(4.0f);
        bj5VarW.g(-4.0f);
        bj5VarW.o(-4.0f);
        bj5VarW.g(4.0f);
        bj5VarW.j(9.0f, 15.0f);
        bj5VarW.o(4.0f);
        bj5VarW.h(5.0f, 19.0f);
        bj5VarW.o(-4.0f);
        bj5VarW.g(4.0f);
        bj5VarW.k(7.66f, -13.31f);
        bj5VarW.h(11.0f, 7.34f);
        bj5VarW.h(16.66f, 13.0f);
        j33.t(bj5VarW, 5.66f, -5.66f, -5.66f, -5.65f);
        bj5VarW.j(11.0f, 3.0f);
        kq5.B(bj5VarW, 3.0f, 3.0f, 8.0f, 8.0f);
        hi0.z(bj5VarW, 11.0f, 3.0f, 21.0f, 13.0f);
        bj5VarW.g(-8.0f);
        bj5VarW.o(8.0f);
        bj5VarW.g(8.0f);
        bj5VarW.o(-8.0f);
        bj5VarW.c();
        bj5VarW.j(11.0f, 13.0f);
        kq5.B(bj5VarW, 3.0f, 13.0f, 8.0f, 8.0f);
        bj5VarW.o(-8.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
