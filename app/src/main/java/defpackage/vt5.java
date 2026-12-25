package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vt5 {
    public static final i07 a = new i07(new ba5(14));

    public static final void a(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x83Var.getClass();
        ra3Var.c0(-762352352);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(x83Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, iu4.b);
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
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ra3Var2 = ra3Var;
            nq.a(lq.MINI_CAPSULE_SIDES, null, null, ra3Var2, 6, 6);
            b(z, x83Var, ra3Var2, i2 & 126);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new py(i, 3, x83Var, z);
        }
    }

    public static final void b(boolean z, x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(-65089990);
        int i2 = (ra3Var2.g(z) ? 4 : 2) | i | (ra3Var2.h(x83Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            String strK = hi0.k(" ", p6a.c(R.string.add_card_preview, ra3Var2));
            boolean z2 = (i2 & 14) == 4;
            Object objO = ra3Var2.O();
            if (z2 || objO == wk1.a) {
                objO = Integer.valueOf(z ? R.string.add_card_preview_night : R.string.add_card_preview_day);
                ra3Var2.k0(objO);
            }
            String strC = p6a.c(((Number) objO).intValue(), ra3Var2);
            boolean z3 = z != j89.d(ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, ((ch2) ra3Var2.j(a)).U, 0.0f, 0.0f, 13);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var2, 0);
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
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            d99.a(ze9.m(nt6.q(iu4Var, 3), 24.0f, 0.0f, 0.0f, 0.0f, 14), strK, strC, false, ra3Var2, 0);
            h5a.b(ra3Var2, g96.b(iu4Var, 1.0f));
            do4.e(z3, null, ts2.e(null, 3), ts2.g(null, 3), null, i29.c(273623670, new kq0(6, x83Var), ra3Var2), ra3Var, 1600518, 18);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new py(i, 4, x83Var, z);
        }
    }

    public static final void c(int i, ra3 ra3Var, int i2) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1494152810);
        int i3 = i2 | (ra3Var2.d(i) ? 4 : 2);
        if (ra3Var2.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4.b, 1.0f), 3), 24.0f, ((ch2) ra3Var2.j(a)).U, 0.0f, 0.0f, 12);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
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
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            String strK = uq1.k(p6a.c(R.string.state_preview_prefix, ra3Var2), " ");
            i07 i07Var = jn4.a;
            nc7.b(strK, null, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 24576, 114682);
            ra3Var2 = ra3Var;
            ln4.b(p6a.c(i, ra3Var), null, mn1.r, null, "statePreviewTitle", null, q39.a, ra3Var2, 1597440, 42);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new z61(i, i2, 9);
        }
    }
}
